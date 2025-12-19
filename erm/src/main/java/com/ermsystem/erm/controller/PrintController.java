package com.ermsystem.erm.controller;

import com.ermsystem.erm.LabOrder.LabOrderService;
import com.ermsystem.erm.TestResult.*;
import com.ermsystem.erm.exception.NotFoundException;
import com.ermsystem.erm.util.PdfWatermarkUtil;
import lombok.RequiredArgsConstructor;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.ByteArrayOutputStream;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/print")
@RequiredArgsConstructor
public class PrintController {

    private final TestResultAttachmentRepository attachmentRepository;
    private final TestResultRepository repository;
    private final TestResultService testResultService;
    private final LabOrderService labOrderService;
    private final TestResultLogRepository testResultLogRepository;

    /**
     * PRINT TEST RESULT PDF (Does NOT save to documents table)
     */
    @GetMapping("/test-result/{id}")
    public ResponseEntity<byte[]> printTestResult(@PathVariable Long id , String createdBy) {

        TestResult result = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Test result not found"));

        try (PDDocument doc = new PDDocument()) {

            PDPage page = new PDPage();
            doc.addPage(page);

            PDFont fontHeader = PDType1Font.HELVETICA_BOLD;
            PDFont font = PDType1Font.HELVETICA;

            PDPageContentStream cs = new PDPageContentStream(doc, page);

            // HEADER
            cs.beginText();
            cs.setFont(fontHeader, 20);
            cs.newLineAtOffset(50, 750);
            cs.showText("LAB TEST RESULT");
            cs.endText();

            // BODY
            cs.beginText();
            cs.setFont(font, 12);
            cs.newLineAtOffset(50, 720);
            cs.showText("MRN: " + result.getMrn());
            cs.newLineAtOffset(0, -18);
            cs.showText("Patient: " + result.getPatientName());
            cs.newLineAtOffset(0, -18);
            cs.showText("Test: " + result.getTestName());
            cs.newLineAtOffset(0, -18);
            cs.showText("Result: " + result.getResult());
            cs.endText();

            cs.close();

            ByteArrayOutputStream out = new ByteArrayOutputStream();
            doc.save(out);

            // 🔥 SAVE INTO DOCUMENTS TABLE (new unified DocumentService)
            byte[] finalPdf = out.toByteArray();

            // Create watermark text with username + timestamp for auditability
            String watermarkText = "CONFIDENTIAL - " + (createdBy == null ? "system" : createdBy)
                    + " - " + Instant.now().toString();

            // Apply watermark + pagination
            byte[] watermarkedPdf = PdfWatermarkUtil.addWatermarkAndPagination(finalPdf, watermarkText);



            try {
                TestResultAttachment attachment = TestResultAttachment.builder()
                        .filename(result.getTestName() + "Test Result")
                        .contentType("application/pdf")
                        .fileSize(1000000000L)
                        .data(finalPdf) //  byte[] goes here
                        .testResult(result)
                        .build();

                TestResultAttachment saved = attachmentRepository.saveAndFlush(attachment);

                // ensure bidirectional relationship is updated
                if (result.getAttachments() != null) {
                    result.getAttachments().add(saved);
                } else {
                    result.setAttachments(List.of(saved));
                }

                repository.saveAndFlush(result);


            } catch (Exception e) {
                throw new RuntimeException("Failed to store attachment", e);
            }



            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=test-result-" + id + ".pdf")
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(out.toByteArray());

        } catch (Exception e) {
            throw new RuntimeException("Failed to generate PDF", e);
        }
    }


    /**
     * PRINT LAB ORDER PDF (This one SAVES INTO DOCUMENT DATABASE)
     */
    @GetMapping("/lab-orders/{id}/pdf")
    public ResponseEntity<byte[]> printLabOrder(@PathVariable Long id) {

        // This calls your PDF generator + stores PDF inside documents table
        byte[] pdf = labOrderService.generateLabOrderPdf(id);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);

        // inline → open in browser
        headers.setContentDispositionFormData("inline", "lab-order-" + id + ".pdf");

        return ResponseEntity.ok()
                .headers(headers)
                .body(pdf);
    }

}

















