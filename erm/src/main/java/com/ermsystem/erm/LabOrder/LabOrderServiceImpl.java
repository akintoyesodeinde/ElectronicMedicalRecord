package com.ermsystem.erm.LabOrder;


import com.ermsystem.erm.TestResult.TestResult;
import com.ermsystem.erm.TestResult.TestResultMapper;
import com.ermsystem.erm.TestResult.TestResultRepository;
import com.ermsystem.erm.dto.ApproveResultRequest;
import com.ermsystem.erm.dto.ResultSubmissionRequest;
import com.ermsystem.erm.dto.SpecimenCollectionRequest;
import com.ermsystem.erm.entity.Patient;
import com.ermsystem.erm.enums.OrderStatus;
import com.ermsystem.erm.exception.NotFoundException;
import com.ermsystem.erm.exception.ResourceNotFoundException;
import com.ermsystem.erm.repository.PatientRepository;
import com.ermsystem.erm.service.ActivityLogService;
import lombok.RequiredArgsConstructor;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.io.ByteArrayOutputStream;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.util.List;
import java.util.UUID;



@Service
@RequiredArgsConstructor
@Transactional
public class LabOrderServiceImpl implements LabOrderService {

    private final LabOrderRepository labOrderRepository;
    private final TestResultRepository testResultRepository;
    private final LabAttachmentRepository attachmentRepository;
    private final PatientRepository patientRepository;
    private final com.ermsystem.erm.LIS_RIS.ImagingResultRepository imagingResultRepository;
    private final ActivityLogService logService;

    private final com.ermsystem.erm.LIS_RIS.ImagingResultService imagingResultService;

    private final LabOrderMapper orderMapper;
    private final TestResultMapper resultMapper;

    // Create Lab Order -> status = PENDING
    @Override
    public LabOrderDto createOrder(LabOrderCreateRequest req) {
        // snapshot patient data if available

        Patient patient = patientRepository.findByMrn(req.getMrn())
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found: " + req.getMrn()));

        LabOrder order = orderMapper.fromCreateRequest(req);
        if (!StringUtils.hasText(order.getRequestedAt() == null ? null : order.getRequestedAt().toString())) {
            order.setRequestedAt(LocalDateTime.now());
        }

        // If patientAge not provided, compute from patient record
        if (order.getPatientAge() == null || order.getPatientAge() == 0) {
            if (patient.getDateOfBirth() != null) {
                int computed = Period.between(patient.getDateOfBirth(), LocalDate.now()).getYears();
                order.setPatientAge(computed);
            }
        }
        if (!StringUtils.hasText(order.getPatientName())) {
            order.setPatientName(patient.getFirstName() + " " + patient.getLastName());
        }
        if (!StringUtils.hasText(order.getPatientGender())){
            order.setPatientGender(patient.getSex());
        }


        order.setStatus(OrderStatus.PENDING);
        if (order.getRequestedAt() == null) order.setRequestedAt(LocalDateTime.now());


        LabOrder saved = labOrderRepository.save(order);

        

        logService.log("CREATE_LAB_ORDER", req.getMrn(),
                "Lab Order Patient: " + patient.getFirstName() + " " + patient.getLastName());
                
                
        
        return orderMapper.toDto(saved);
    }

    // Take specimen: update order specimen info and mark as SPECIMEN_COLLECTED
    @Override
    public LabOrderDto takeSpecimen(Long labOrderId, SpecimenCollectionRequest req) {
        LabOrder order = labOrderRepository.findById(labOrderId)
                .orElseThrow(() -> new com.ermsystem.erm.exception.NotFoundException("LabOrder not found: " + labOrderId));

        order.setSpecimen(req.getSpecimen());
        order.setSpecimenNotes(req.getSpecimenNotes());
        order.setTakenBy(req.getTakenBy());
        order.setSpecimenTakenAt(LocalDateTime.now());
        order.setStatus(OrderStatus.SPECIMEN_COLLECTED);

        LabOrder saved = labOrderRepository.save(order);

        logService.log("TAKE_SPECIMEN", req.getMrn(),
                "Take Specimen for Lab Order Test for Patient: ");



        return orderMapper.toDto(saved);
    }

    // Submit result: lab user submits result, status -> AWAITING_APPROVAL, create TestResult (partial)
    @Override
    public LabOrderDto submitResult(Long labOrderId, ResultSubmissionRequest req) {
        LabOrder order = labOrderRepository.findById(labOrderId)
                .orElseThrow(() -> new com.ermsystem.erm.exception.NotFoundException("LabOrder not found: " + labOrderId));

        //LabAttachment Attach = labAttachmentRepository.findById(labOrderId).orElseThrow(() -> new com.ermsystem.erm.exception.NotFoundException("LabOrder not found: " + labOrderId));


        // update order submission meta
        order.setSubmittedBy(req.getSubmittedBy());
        order.setSubmittedAt(req.getPerformedAt() != null ? req.getPerformedAt() : LocalDateTime.now());
        order.setStatus(OrderStatus.AWAITING_APPROVAL);

        // create a TestResult record (in awaiting state)
        TestResult tr = TestResult.builder()
                .mrn(order.getMrn())
                .patientName(order.getPatientName())
                .patientAge(order.getPatientAge())
                .testName(order.getTestName())
                .testCategory(order.getTestCategory())
                .result(req.getResult())
                .flag(req.getFlag())
                .takenBy(order.getTakenBy())
                .submittedBy(req.getSubmittedBy())
                .normalRange(req.getNormalRange())
                .units(req.getUnits())
                .submittedAt(order.getSubmittedAt())
                .performedAt(req.getPerformedAt())
                .requestedBy(order.getRequestedBy())
                .clinicName(order.getClinicName())
                .requestedAt(order.getRequestedAt())
                .status(OrderStatus.AWAITING_APPROVAL)
                .labReference(req.getLabReference())
                .build();
        //Attach.getPayload();
        TestResult savedResult = testResultRepository.save(tr);

        //order.getAttachments(); // unchanged
        labOrderRepository.save(order);

        logService.log("SUBMIT_TEST_RESULT", req.getMrn(),
                "Submit Patient Test Result: " + order.getPatientName());


        return orderMapper.toDto(order);
    }

    // Approve the result: status -> APPROVED, update TestResult approvedBy/approvedAt and order approved fields
    @Override
    public LabOrderDto approveResult(Long labOrderId, ApproveResultRequest req) {
        LabOrder order = labOrderRepository.findById(labOrderId)
                .orElseThrow(() -> new com.ermsystem.erm.exception.NotFoundException("LabOrder not found: " + labOrderId));

        // find latest awaiting test result for this order/mrn
        List<TestResult> pendingResults = testResultRepository.findByMrn(order.getMrn());
        TestResult toApprove = pendingResults.stream()
                .filter(r -> r.getStatus() == OrderStatus.AWAITING_APPROVAL)
                .findFirst()
                .orElse(null);

        if (toApprove == null) {
            // create a minimal TestResult if missing (allow approval of order with provided data)
            toApprove = TestResult.builder()
                    .mrn(order.getMrn())
                    .patientName(order.getPatientName())
                    .patientAge(order.getPatientAge())
                    .testName(order.getTestName())
                    .testCategory(order.getTestCategory())
                    .requestedBy(order.getRequestedBy())
                    .clinicName(order.getClinicName())
                    .requestedAt(order.getRequestedAt())
                    .status(OrderStatus.APPROVED)
                    .approvedBy(req.getApprovedBy())
                    .approvedAt(LocalDateTime.now())
                    .build();
            testResultRepository.save(toApprove);
        } else {
            toApprove.setApprovedBy(req.getApprovedBy());
            toApprove.setApprovedAt(LocalDateTime.now());
            toApprove.setStatus(OrderStatus.APPROVED);
            testResultRepository.save(toApprove);
        }

        // mark order approved
        order.setApprovedBy(req.getApprovedBy());
        order.setApprovedAt(LocalDateTime.now());
        order.setStatus(OrderStatus.APPROVED);
        labOrderRepository.save(order);

        logService.log("APPROVE_TEST_RESULT", req.getMrn(),
                "Approve Patient Test Result: " + order.getPatientName());

        return orderMapper.toDto(order);
    }

    // Reject order
    @Override
    public LabOrderDto rejectOrder(Long labOrderId, String reason, String performedBy) {
        LabOrder order = labOrderRepository.findById(labOrderId)
                .orElseThrow(() -> new com.ermsystem.erm.exception.NotFoundException("LabOrder not found: " + labOrderId));
        order.setRejected(true);
        order.setRejectionReason(reason);
        order.setStatus(OrderStatus.REJECTION);
        order.setApprovedBy(performedBy); // store who rejected in approvedBy or a separate field - we set approvedBy here for audit
        labOrderRepository.save(order);

        logService.log("REJECT_LAB_ORDER_TEST", order.getMrn(),
                "Reject Patient Lab Order Test: " + order.getPatientName());


        return orderMapper.toDto(order);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LabOrderDto> getAllOrders() {
        return labOrderRepository.findAll().stream().map(orderMapper::toDto).toList();
    }

    // Get a single order by ID
    @Override
    @Transactional(readOnly = true)
    public LabOrderDto getOrderById(Long id) {
        LabOrder order = labOrderRepository.findById(id)
                .orElseThrow(() -> new com.ermsystem.erm.exception.NotFoundException("LabOrder not found: " + id));

        return orderMapper.toDto(order);
    }

    //  Get all orders for a patient by MRN
    @Override
    @Transactional(readOnly = true)
    public List<LabOrderDto> getOrdersByMrn(String mrn) {
        return labOrderRepository.findByMrn(mrn)
                .stream()
                .map(orderMapper::toDto)
                .toList();
    }




    @Override
    @Transactional(readOnly = true)
    public List<LabOrderDto> getOrdersByStatus(OrderStatus status) {
        return labOrderRepository.findByStatus(status).stream().map(orderMapper::toDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public long countPendingOrders() {
        return labOrderRepository.countByStatus(OrderStatus.PENDING);
    }




    // ==================================
    //   LAB ORDER PDF GENERATION
    // ==================================
    @Override
    public byte[] generateLabOrderPdf(Long id) {

        LabOrder tr = labOrderRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Lab Order not found"));

        try (PDDocument doc = new PDDocument()) {

            PDPage page = new PDPage();
            doc.addPage(page);
            PDFont headerFont = PDType1Font.HELVETICA_BOLD;
            PDFont textFont = PDType1Font.HELVETICA;

            PDPageContentStream cs = new PDPageContentStream(doc, page);

            // HEADER
            cs.beginText();
            cs.setFont(headerFont, 22);
            cs.newLineAtOffset(50, 750);
            cs.showText("LAB ORDER");
            cs.endText();

            // HOSPITAL INFO
            cs.beginText();
            cs.setFont(textFont, 12);
            cs.newLineAtOffset(50, 720);
            cs.showText("Facility: HelloHealth Medical Center");
            cs.newLineAtOffset(0, -16);
            cs.showText("Address: 10 Lagos Mainland, Nigeria");
            cs.newLineAtOffset(0, -16);
            cs.showText("Phone: +234-800-123-4567");
            cs.endText();

            // LINE SEPARATOR
            cs.moveTo(40, 690);
            cs.lineTo(560, 690);
            cs.stroke();

            // PATIENT INFO
            cs.beginText();
            cs.setFont(headerFont, 14);
            cs.newLineAtOffset(50, 660);
            cs.showText("Patient Information");
            cs.endText();

            cs.beginText();
            cs.setFont(textFont, 12);
            cs.newLineAtOffset(50, 635);
            cs.showText("MRN: " + tr.getMrn());
            cs.newLineAtOffset(0, -16);
            cs.showText("Patient Name: " + tr.getPatientName());
            cs.newLineAtOffset(0, -16);
            cs.showText("Requested Test: " + tr.getTestName());
            cs.endText();

            // TEST ORDER DETAILS
            cs.beginText();
            cs.setFont(headerFont, 14);
            cs.newLineAtOffset(50, 580);
            cs.showText("Order Details");
            cs.endText();

            cs.beginText();
            cs.setFont(textFont, 12);
            cs.newLineAtOffset(50, 555);
            cs.showText("Order ID: " + tr.getId());
            cs.newLineAtOffset(0, -16);
            cs.showText("Status: Pending / Request Sent");
            cs.newLineAtOffset(0, -16);
            cs.showText("Date Requested: " + tr.getRequestedAt());
            cs.endText();

            cs.close();

            ByteArrayOutputStream out = new ByteArrayOutputStream();
            doc.save(out);

            // 🔥 SAVE INTO DOCUMENTS TABLE (new unified DocumentService)
            byte[] finalPdf = out.toByteArray();

            try {
                LabOrderAttachment attachment = LabOrderAttachment.builder()
                        .filename(tr.getTestName() + "Lab Order")
                        .contentType("application/pdf")
                        .fileSize(1000000000L)
                        .data(finalPdf)
                        .labOrder(tr) //  byte[] goes here
                        .build();

                LabOrderAttachment saved = attachmentRepository.saveAndFlush(attachment);

                // ensure bidirectional relationship is updated
                if (tr.getAttachments() != null) {
                    tr.getAttachments().add(saved);
                } else {
                    tr.setAttachments(List.of(saved));
                }

                labOrderRepository.saveAndFlush(tr);

                logService.log("GENERATE_LAB_ORDER_TEST_PDF", tr.getMrn(),
                        "Generate Patient Lab Order Test Pdf: " + tr.getPatientName());


            } catch (Exception e) {
                throw new RuntimeException("Failed to store attachment", e);
            }


            return finalPdf;
            //return out.toByteArray();

        } catch (Exception e) {
            throw new RuntimeException("Failed to generate lab order PDF", e);
        }
    }




    // updated method:
    @Transactional(readOnly = true)
    public List<com.ermsystem.erm.LIS_RIS.ImagingResultDTO> getImagingForOrder(Long labOrderId) {
        LabOrder order = labOrderRepository.findById(labOrderId)
                .orElseThrow(() -> new com.ermsystem.erm.exception.NotFoundException("LabOrder not found: " + labOrderId));
        return imagingResultService.findByLabOrderId(labOrderId);
    }




//
//    // method
//    @Transactional(readOnly = true)
//    public List<com.ermsystem.erm.LIS_RIS.ImagingResultDTO> getImagingForOrder(Long labOrderId) {
//        LabOrder order = labOrderRepository.findById(labOrderId)
//                .orElseThrow(() -> new com.ermsystem.erm.exception.NotFoundException("LabOrder not found: " + labOrderId));
//        return imagingResultRepository.findByMrn(order.getMrn())
//                .stream()
//                .map(r -> {
//                    com.ermsystem.erm.LIS_RIS.ImagingResultDTO dto = new com.ermsystem.erm.LIS_RIS.ImagingResultDTO();
//                    dto.setId(r.getId());
//                    dto.setMrn(r.getMrn());
//                    dto.setPatientName(r.getPatientName());
//                    dto.setModality(r.getModality());
//                    dto.setStudyDescription(r.getStudyDescription());
//                    dto.setPacsUrl(r.getPacsUrl());
//                    dto.setAttachmentId(r.getAttachmentId());
//                    dto.setStudyDate(r.getStudyDate());
//                    return dto;
//                })
//                .toList();
//    }

}
