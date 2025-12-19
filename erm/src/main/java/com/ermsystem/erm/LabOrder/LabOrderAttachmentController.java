package com.ermsystem.erm.LabOrder;


import com.ermsystem.erm.LabOrder.LabOrderAttachment;
import com.ermsystem.erm.LabOrder.LabOrderAttachmentService;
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
@RequestMapping("/api/lab/{labOrderId}/attachments")
@RequiredArgsConstructor
public class LabOrderAttachmentController {


    private final LabOrderAttachmentService service;

    /**
     * Upload new attachment for a lab orders
     * POST /api/lab/{labOrderId}/attachments
     * form-data: file => <file>
     */
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<AttachmentDto> upload(
            @PathVariable("labOrderId") Long labOrderId,
            @RequestParam("file") MultipartFile file
    ) {
        LabOrderAttachment created = service.upload(labOrderId, file);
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
     * POST /api/lab/{labOrderId}/attachments/{attachmentId}
     * form-data: file => <new file>
     */
    @PostMapping(value = "/{attachmentId}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<AttachmentDto> replace(
            @PathVariable("labOrderId") Long labOrderId,
            @PathVariable("attachmentId") Long attachmentId,
            @RequestParam("file") MultipartFile file
    ) {
        LabOrderAttachment created = service.replace(labOrderId, attachmentId, file);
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
     * GET /api/lab/{labOrderId}/attachments
     */
    @GetMapping
    public ResponseEntity<List<AttachmentDto>> list(
            @PathVariable("labOrderId") Long labOrderId
    ) {
        return ResponseEntity.ok(service.list(labOrderId));
    }

    /**
     * Download an attachment by attachmentId
     * GET /api/lab/{labOrderId}/attachments/{attachmentId}/download
     */
    @GetMapping("/{attachmentId}/download")
    public ResponseEntity<byte[]> download(
            @PathVariable("labOrderId") Long labOrderId,
            @PathVariable("attachmentId") Long attachmentId
    ) {
        LabOrderAttachment att = service.getAttachment(attachmentId);
        byte[] file = service.download(attachmentId);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + (att != null && att.getFilename() != null ? att.getFilename() : "file") + "\"")
                .contentType(MediaType.parseMediaType(att != null && att.getContentType() != null ? att.getContentType() : MediaType.APPLICATION_OCTET_STREAM_VALUE))
                .body(file);
    }

    /**
     * Delete an attachment
     * DELETE /api/lab/{labOrderId}/attachments/{attachmentId}
     */
    @DeleteMapping("/{attachmentId}")
    public ResponseEntity<Void> delete(
            @PathVariable("labOrderId") Long labOrderId,
            @PathVariable("attachmentId") Long attachmentId
    ) {
        service.delete(attachmentId);
        return ResponseEntity.noContent().build();
    }
}
