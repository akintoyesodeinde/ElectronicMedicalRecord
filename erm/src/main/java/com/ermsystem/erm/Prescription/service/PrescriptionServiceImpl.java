package com.ermsystem.erm.Prescription.service;


import com.ermsystem.erm.Prescription.dto.PrescriptionBillingDTO;
import com.ermsystem.erm.Prescription.dto.PrescriptionDTO;
import com.ermsystem.erm.Prescription.entity.Prescription;
import com.ermsystem.erm.Prescription.entity.PrescriptionBilling;
import com.ermsystem.erm.Prescription.entity.PrescriptionOrderAttachment;
import com.ermsystem.erm.Prescription.enums.PrescriptionOrderStatus;
import com.ermsystem.erm.Prescription.mapper.PrescriptionBillingMapper;
import com.ermsystem.erm.Prescription.mapper.PrescriptionMapper;
import com.ermsystem.erm.Prescription.repository.PrescriptionBillingRepository;
import com.ermsystem.erm.Prescription.repository.PrescriptionOrderAttachmentRepository;
import com.ermsystem.erm.Prescription.repository.PrescriptionRepository;
import com.ermsystem.erm.allergy.AllergyRepository;
import com.ermsystem.erm.entity.Patient;
import com.ermsystem.erm.exception.ConflictException;
import com.ermsystem.erm.exception.NotFoundException;
import com.ermsystem.erm.repository.PatientRepository;
import com.ermsystem.erm.service.ActivityLogService;
import jakarta.transaction.Transactional;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.Period;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.stream.Collectors;




@Service
@Transactional
public class PrescriptionServiceImpl implements PrescriptionService {

    private final PrescriptionOrderAttachmentRepository attachmentRepository;
    private final PrescriptionRepository prescriptionRepository;
    private final PatientRepository patientRepository;
    private final AllergyRepository allergyRepository;
    private final PrescriptionBillingRepository billingRepository;
    private final ActivityLogService logService;
    private PrescriptionServiceImpl service;


    public PrescriptionServiceImpl(PrescriptionRepository prescriptionRepository,
                                   PatientRepository patientRepository,
                                   AllergyRepository allergyRepository,
                                   PrescriptionBillingRepository billingRepository,
                                   PrescriptionOrderAttachmentRepository attachmentRepository, ActivityLogService logService) {
        this.attachmentRepository = attachmentRepository;
        this.prescriptionRepository = prescriptionRepository;
        this.patientRepository = patientRepository;
        this.allergyRepository = allergyRepository;
        this.billingRepository = billingRepository;
        this.logService = logService;
    }

    // ----- CREATE with allergy enforcement & snapshot patient info -----
    @Override
    public PrescriptionDTO createPrescription(PrescriptionDTO dto) {
        // Resolve patient by id or MRN
        Patient patient = null;
        if (dto.getPatientId() != null) {
            patient = patientRepository.findById(dto.getPatientId())
                    .orElseThrow(() -> new NotFoundException("Patient not found with id: " + dto.getPatientId()));
        } else if (dto.getMrn() != null) {
            patient = patientRepository.findByMrn(dto.getMrn())
                    .orElseThrow(() -> new NotFoundException("Patient not found with MRN: " + dto.getMrn()));
        } else {
            throw new IllegalArgumentException("Either patientId or mrn must be provided");
        }



        // snapshot patient info
        Prescription entity = PrescriptionMapper.toEntity(dto, patient);
        // ensure snapshot values: patientName, age, gender, mrn
        entity.setMrn(patient.getMrn());
        entity.setPatientName(patient.getFirstName() + (patient.getLastName() == null ? "" : " " + patient.getLastName()));
        entity.setPatientGender(patient.getSex());
        entity.setPatient(patient);
        entity.setPatientAge(calculateAge(patient.getDateOfBirth()));
        // initial status default already AWAITING_BILLING (pending)
        if (entity.getStatus() == null) {
            entity.setStatus(PrescriptionOrderStatus.AWAITING_BILLING);
        }
        Prescription saved = prescriptionRepository.save(entity);

        logService.log("CREATE_PRESCRIPTION_ORDER", patient.getMrn(),
                "Create Prescription Order for Patient: " + patient.getFirstName() + " " + patient.getLastName());


        return PrescriptionMapper.toDto(saved);
    }

    @Override
    public PrescriptionDTO getPrescriptionById(Long id) {
        Prescription p = prescriptionRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Prescription not found: " + id));
        return PrescriptionMapper.toDto(p);
    }

    @Override
    public List<PrescriptionDTO> getPrescriptionsByMrn(String mrn) {
        return prescriptionRepository.findByMrn(mrn).stream()
                .map(PrescriptionMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<PrescriptionDTO> getAllPrescriptions() {
        return prescriptionRepository.findAll().stream()
                .map(PrescriptionMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public PrescriptionDTO updatePrescription(Long id, PrescriptionDTO dto) {
        Prescription existing = prescriptionRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Prescription not found: " + id));
        Patient patient = patientRepository.findByMrn(dto.getMrn())
                .orElseThrow(() -> new NotFoundException("Patient not found: " + dto.getMrn()));

        PrescriptionMapper.updateEntityFromDto(dto, existing, patient);
        // maintain snapshots
        existing.setPatientName(patient.getFirstName() + (patient.getLastName() == null ? "" : " " + patient.getLastName()));
        existing.setPatientGender(patient.getSex());
        existing.setPatientAge(calculateAge(patient.getDateOfBirth()));
        Prescription updated = prescriptionRepository.save(existing);

        logService.log("UPDATE_PRESCRIPTION_ORDER", patient.getMrn(),
                "Update Prescription Order for Patient: " + patient.getFirstName() + " " + patient.getLastName());



        return PrescriptionMapper.toDto(updated);
    }

    @Override
    public void deletePrescription(Long id) {
        if (!prescriptionRepository.existsById(id)) throw new NotFoundException("Prescription not found: " + id);
        prescriptionRepository.deleteById(id);
    }

    // ----- Billing: create or update billing record for a prescription -----
    @Override
    public PrescriptionBillingDTO createOrUpdateBilling(Long prescriptionId, PrescriptionBillingDTO billingDto) {
        Prescription prescription = prescriptionRepository.findById(prescriptionId)
                .orElseThrow(() -> new NotFoundException("Prescription not found: " + prescriptionId));
        PrescriptionBilling billing = billingRepository.findByPrescriptionId(prescriptionId)
                .orElse(null);

        if (billing == null) {
            billing = PrescriptionBillingMapper.toEntity(billingDto, prescription);
        } else {
            PrescriptionBillingMapper.updateEntityFromDto(billingDto, billing);
        }

        // compute amount if missing
        if (billing.getAmount() == null && billing.getUnitPrice() != null && billing.getTotalQty() != null) {
            billing.setAmount(billing.getUnitPrice().multiply(BigDecimal.valueOf(billing.getTotalQty())));
        }

        billing.setStatus(PrescriptionOrderStatus.AWAITING_DISBURSEMENT);


        PrescriptionBilling saved = billingRepository.save(billing);
        // update prescription status to awaiting disbursement
        prescription.setStatus(PrescriptionOrderStatus.AWAITING_DISBURSEMENT);
        prescriptionRepository.save(prescription);


        return PrescriptionBillingMapper.toDto(saved);
    }

    @Override
    public PrescriptionDTO disbursePrescription(Long prescriptionId, String disbursedBy) {

        Prescription prescription = prescriptionRepository.findById(prescriptionId)
                .orElseThrow(() -> new NotFoundException("Prescription not found: " + prescriptionId));

        // Ensure the prescription is ONLY disbursed when its status is AWAITING_DISBURSEMENT
        if (prescription.getStatus() != PrescriptionOrderStatus.AWAITING_DISBURSEMENT) {
            throw new ConflictException(
                    "Prescription cannot be disbursed because current status is: " + prescription.getStatus()
            );
        }

        // Set final status & disbursement data
        prescription.setStatus(PrescriptionOrderStatus.COMPLETED);
        prescription.setDisbursedAt(OffsetDateTime.now());
        prescription.setDisbursedBy(disbursedBy);

        prescriptionRepository.save(prescription);
        return PrescriptionMapper.toDto(prescription);
    }

    // ----- Filtering & counts -----
    @Override
    public List<PrescriptionDTO> findByStatus(String status) {
        PrescriptionOrderStatus st = parseStatus(status);
        return prescriptionRepository.findByStatus(st).stream()
                .map(PrescriptionMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public List<PrescriptionDTO> findPending() {
        List<PrescriptionOrderStatus> pending = List.of(PrescriptionOrderStatus.AWAITING_BILLING, PrescriptionOrderStatus.AWAITING_DISBURSEMENT);
        return prescriptionRepository.findByStatusIn(pending).stream()
                .map(PrescriptionMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public List<PrescriptionDTO> findAwaitingBilling() {
        return prescriptionRepository.findByStatus(PrescriptionOrderStatus.AWAITING_BILLING).stream()
                .map(PrescriptionMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public List<PrescriptionDTO> findAwaitingDisbursement() {
        return prescriptionRepository.findByStatus(PrescriptionOrderStatus.AWAITING_DISBURSEMENT).stream()
                .map(PrescriptionMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public List<PrescriptionDTO> findCompleted() {
        return prescriptionRepository.findByStatus(PrescriptionOrderStatus.COMPLETED).stream()
                .map(PrescriptionMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public List<PrescriptionDTO> findDiscarded() {
        return prescriptionRepository.findByStatus(PrescriptionOrderStatus.DISCARDED).stream()
                .map(PrescriptionMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public List<PrescriptionDTO> findRefills() {
        return prescriptionRepository.findByRefillTrue().stream()
                .map(PrescriptionMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public long countByStatus(String status) {
        PrescriptionOrderStatus st = parseStatus(status);
        return prescriptionRepository.countByStatus(st);
    }

    @Override
    public long countPending() {
        long billing = prescriptionRepository.countByStatus(PrescriptionOrderStatus.AWAITING_BILLING);
        long disbursement = prescriptionRepository.countByStatus(PrescriptionOrderStatus.AWAITING_DISBURSEMENT);
        return billing + disbursement;
    }

    // ----- PDF generation for prescription adapted from lab code -----
    @Override
    public byte[] generatePrescriptionPdf(Long prescriptionId) {
        Prescription p = prescriptionRepository.findById(prescriptionId)
                .orElseThrow(() -> new NotFoundException("Prescription not found: " + prescriptionId));

        try (PDDocument doc = new PDDocument()) {
            PDPage page = new PDPage();
            doc.addPage(page);

            PDPageContentStream cs = new PDPageContentStream(doc, page);
            // HEADER
            cs.beginText();
            cs.setFont(PDType1Font.HELVETICA_BOLD, 20);
            cs.newLineAtOffset(50, 750);
            cs.showText("PRESCRIPTION ORDER");
            cs.endText();

            cs.beginText();
            cs.setFont(PDType1Font.HELVETICA, 12);
            cs.newLineAtOffset(50, 720);
            cs.showText("MRN: " + p.getMrn());
            cs.newLineAtOffset(0, -16);
            cs.showText("Patient: " + p.getPatientName());
            cs.newLineAtOffset(0, -16);
            cs.showText("Age: " + (p.getPatientAge() == null ? "" : p.getPatientAge()));
            cs.newLineAtOffset(0, -16);
            cs.showText("Gender: " + p.getPatientGender());
            cs.endText();

            cs.beginText();
            cs.setFont(PDType1Font.HELVETICA_BOLD, 14);
            cs.newLineAtOffset(50, 640);
            cs.showText("Medication");
            cs.endText();

            cs.beginText();
            cs.setFont(PDType1Font.HELVETICA, 12);
            cs.newLineAtOffset(50, 620);
            cs.showText("Drug: " + p.getDrugName());
            cs.newLineAtOffset(0, -16);
            cs.showText("Dose: " + (p.getDose() == null ? "" : p.getDose()));
            cs.newLineAtOffset(0, -16);
            cs.showText("Strength: " + (p.getStrength() == null ? "" : p.getStrength()));
            cs.newLineAtOffset(0, -16);
            cs.showText("Route: " + (p.getRoute() == null ? "" : p.getRoute()));
            cs.newLineAtOffset(0, -16);
            cs.showText("Frequency: " + (p.getFrequency() == null ? "" : p.getFrequency()));
            cs.newLineAtOffset(0, -16);
            cs.showText("Quantity: " + (p.getQuantity() == null ? "" : p.getQuantity()));
            cs.newLineAtOffset(0, -16);
            cs.showText("Duration: " + (p.getDuration() == null ? "" : p.getDuration()));
            cs.endText();

            cs.beginText();
            cs.setFont(PDType1Font.HELVETICA, 12);
            cs.newLineAtOffset(50, 520);
            cs.showText("Prescribed By: " + p.getPrescribedBy());
            cs.newLineAtOffset(0, -16);
            cs.showText("Prescribed At: " + (p.getPrescribedAt() == null ? "" : p.getPrescribedAt().toString()));
            cs.newLineAtOffset(0, -16);
            cs.showText("Clinic: " + (p.getClinicName() == null ? "" : p.getClinicName()));
            cs.endText();

            cs.beginText();
            cs.setFont(PDType1Font.HELVETICA_BOLD, 12);
            cs.newLineAtOffset(50, 460);
            cs.showText("Notes / Instructions");
            cs.endText();

            cs.beginText();
            cs.setFont(PDType1Font.HELVETICA, 11);
            cs.newLineAtOffset(50, 440);
            cs.showText(p.getAdministrationInstructionUsage() == null ? "" : p.getAdministrationInstructionUsage());
            cs.endText();

            cs.close();

            ByteArrayOutputStream out = new ByteArrayOutputStream();
            doc.save(out);


            // 🔥 SAVE INTO DOCUMENTS TABLE (new unified DocumentService)
            byte[] finalPdf = out.toByteArray();

            try {
                PrescriptionOrderAttachment attachment = PrescriptionOrderAttachment.builder()
                        .filename(p.getPatientName() + "Prescription Order")
                        .contentType("application/pdf")
                        .fileSize(1000000000L)
                        .data(finalPdf) // byte[] goes here
                        .prescriptions(p)
                        .build();

                PrescriptionOrderAttachment saved = attachmentRepository.saveAndFlush(attachment);

                // ensure bidirectional relationship is updated
                if (p.getAttachments() != null) {
                    p.getAttachments().add(saved);
                } else {
                    p.setAttachments(List.of(saved));
                }

                prescriptionRepository.saveAndFlush(p);

                logService.log("GENERATE_PDF_PRESCRIPTION_ORDER", p.getMrn(),
                        "Generate Pdf Prescription Order for Patient: " + p.getPatientName());



            } catch (Exception e) {
                throw new RuntimeException("Failed to store attachment", e);
            }



            return out.toByteArray();
        } catch (Exception e) {
            throw new RuntimeException("Failed to generate prescription PDF", e);
        }
    }

    // helpers
    private PrescriptionOrderStatus parseStatus(String status) {
        try {
            return PrescriptionOrderStatus.valueOf(status.toUpperCase(Locale.ROOT));
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid status: " + status);
        }
    }

    private Integer calculateAge(LocalDate dob) {
        if (dob == null) return null;
        return Period.between(dob, LocalDate.now()).getYears();
    }
}




























