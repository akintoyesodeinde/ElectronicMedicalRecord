package com.ermsystem.erm.TestResult;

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
@RequestMapping("/api/test-results/{testResultId}/attachments")
@RequiredArgsConstructor
public class TestResultAttachmentController {

    private final TestResultAttachmentService service;

    /**
     * Upload new attachment for a test result
     * POST /api/test-results/{testResultId}/attachments
     * form-data: file => <file>
     */
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<AttachmentDto> upload(
            @PathVariable("testResultId") Long testResultId,
            @RequestParam("file") MultipartFile file
    ) {
        TestResultAttachment created = service.upload(testResultId, file);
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
     * POST /api/test-results/{testResultId}/attachments/{attachmentId}
     * form-data: file => <new file>
     */
    @PostMapping(value = "/{attachmentId}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<AttachmentDto> replace(
            @PathVariable("testResultId") Long testResultId,
            @PathVariable("attachmentId") Long attachmentId,
            @RequestParam("file") MultipartFile file
    ) {
        TestResultAttachment created = service.replace(testResultId, attachmentId, file);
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
     * GET /api/test-results/{testResultId}/attachments
     */
    @GetMapping
    public ResponseEntity<List<AttachmentDto>> list(
            @PathVariable("testResultId") Long testResultId
    ) {
        return ResponseEntity.ok(service.list(testResultId));
    }

    /**
     * Download an attachment by attachmentId
     * GET /api/test-results/{testResultId}/attachments/{attachmentId}/download
     */
    @GetMapping("/{attachmentId}/download")
    public ResponseEntity<byte[]> download(
            @PathVariable("testResultId") Long testResultId,
            @PathVariable("attachmentId") Long attachmentId
    ) {
        TestResultAttachment att = service.getAttachment(attachmentId);
        byte[] file = service.download(attachmentId);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + (att != null && att.getFilename() != null ? att.getFilename() : "file") + "\"")
                .contentType(MediaType.parseMediaType(att != null && att.getContentType() != null ? att.getContentType() : MediaType.APPLICATION_OCTET_STREAM_VALUE))
                .body(file);
    }

    /**
     * Delete an attachment
     * DELETE /api/test-results/{testResultId}/attachments/{attachmentId}
     */
    @DeleteMapping("/{attachmentId}")
    public ResponseEntity<Void> delete(
            @PathVariable("testResultId") Long testResultId,
            @PathVariable("attachmentId") Long attachmentId
    ) {
        service.delete(attachmentId);
        return ResponseEntity.noContent().build();
    }
}
