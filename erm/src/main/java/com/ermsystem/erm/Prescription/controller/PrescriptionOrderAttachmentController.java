package com.ermsystem.erm.Prescription.controller;


import com.ermsystem.erm.Prescription.entity.PrescriptionOrderAttachment;
import com.ermsystem.erm.Prescription.service.PrescriptionOrderAttachmentService;
import com.ermsystem.erm.dto.AttachmentDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;




@RestController
@RequestMapping("/api/prescriptions/{prescriptionsId}/attachments")
@RequiredArgsConstructor
public class PrescriptionOrderAttachmentController {
    private final PrescriptionOrderAttachmentService service;

    /**
     * Upload new attachment for a Prescription order
     * POST /api/prescriptions/{prescriptionsId}/attachments
     * form-data: file => <file>
     */
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<AttachmentDto> upload(
            @PathVariable("prescriptionsId") Long prescriptionsId,
            @RequestParam("file") MultipartFile file
    ) {
        PrescriptionOrderAttachment created = service.upload(prescriptionsId, file);
        AttachmentDto dto = AttachmentDto.builder()
                .id(created.getId())
                .fileName(created.getFilename())
                .contentType(created.getContentType())
                .size(created.getFileSize())
                .build();
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    /**
     * Replace an existing attachment
     * POST /api/prescriptions/{prescriptionsId}/attachments/{attachmentId}
     * form-data: file => <new file>
     */
    @PostMapping(value = "/{attachmentId}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<AttachmentDto> replace(
            @PathVariable("prescriptionsId") Long prescriptionsId,
            @PathVariable("attachmentId") Long attachmentId,
            @RequestParam("file") MultipartFile file
    ) {
        PrescriptionOrderAttachment created = service.replace(prescriptionsId, attachmentId, file);
        AttachmentDto dto = AttachmentDto.builder()
                .id(created.getId())
                .fileName(created.getFilename())
                .contentType(created.getContentType())
                .size(created.getFileSize())
                .build();
        return ResponseEntity.ok(dto);
    }

    /**
     * List attachments metadata
     * GET /api/prescriptions/{prescriptionsId}/attachments
     */
    @GetMapping
    public ResponseEntity<List<AttachmentDto>> list(
            @PathVariable("prescriptionsId") Long prescriptionsId
    ) {
        return ResponseEntity.ok(service.list(prescriptionsId));
    }

    /**
     * Download an attachment by attachmentId
     * GET /api/prescriptions/{prescriptionsId}/attachments/{attachmentId}/download
     */
    @GetMapping("/{attachmentId}/download")
    public ResponseEntity<byte[]> download(
            @PathVariable("prescriptionsId") Long prescriptionsId,
            @PathVariable("attachmentId") Long attachmentId
    ) {
        PrescriptionOrderAttachment att = service.getAttachment(attachmentId);
        byte[] file = service.download(attachmentId);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + (att != null && att.getFilename() != null ? att.getFilename() : "file") + "\"")
                .contentType(MediaType.parseMediaType(att != null && att.getContentType() != null ? att.getContentType() : MediaType.APPLICATION_OCTET_STREAM_VALUE))
                .body(file);
    }

    /**
     * Delete an attachment
     * DELETE /api/prescriptions/{prescriptionsId}/attachments/{attachmentId}
     */
    @DeleteMapping("/{attachmentId}")
    public ResponseEntity<Void> delete(
            @PathVariable("prescriptionsId") Long prescriptionsId,
            @PathVariable("attachmentId") Long attachmentId
    ) {
        service.delete(attachmentId);
        return ResponseEntity.noContent().build();
    }
}
