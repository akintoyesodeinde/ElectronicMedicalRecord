package com.ermsystem.erm.LIS_RIS;

import com.ermsystem.erm.LabOrder.LabOrderAttachment;
import com.ermsystem.erm.LabOrder.LabOrderAttachmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/imaging-results")
@RequiredArgsConstructor
public class ImagingAttachmentController {

    private final LabOrderAttachmentService attachmentService;

    /**
     * Simple endpoint to serve an attachment by id (used by viewer).
     * GET /api/imaging-results/attachment/{attachmentId}
     */
    @GetMapping("/attachment/{attachmentId}")
    public ResponseEntity<byte[]> serveAttachment(@PathVariable Long attachmentId,
                                                  @RequestParam(value = "download", required = false) Boolean download) {
        LabOrderAttachment att = attachmentService.getAttachment(attachmentId);
        byte[] bytes = attachmentService.download(attachmentId);

        MediaType mediaType = MediaType.APPLICATION_OCTET_STREAM;
        try {
            mediaType = MediaType.parseMediaType(att.getContentType());
        } catch (Exception ignored) {}

        HttpHeaders headers = new HttpHeaders();
        if (Boolean.TRUE.equals(download)) {
            headers.setContentDisposition(ContentDisposition.attachment().filename(att.getFilename()).build());
        } else {
            // set inline so browsers will render images
            headers.setContentDisposition(ContentDisposition.inline().filename(att.getFilename()).build());
        }

        return ResponseEntity.ok()
                .headers(headers)
                .contentType(mediaType)
                .body(bytes);
    }
}
