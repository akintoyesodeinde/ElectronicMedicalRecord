package com.ermsystem.erm.LabOrder;


import com.ermsystem.erm.dto.AttachmentDto;
import com.ermsystem.erm.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;



@Service
@RequiredArgsConstructor
public class LabOrderAttachmentService {

    private final LabOrderRepository labOrderRepository;
    private final LabAttachmentRepository attachmentRepository;

    /**
     * Upload a file as BLOB
     */
    public LabOrderAttachment upload(Long labOrderId, MultipartFile file) {
        LabOrder labOrder = labOrderRepository.findById(labOrderId)
                .orElseThrow(() -> new NotFoundException("Test Result not found"));

        try {
            LabOrderAttachment attachment = LabOrderAttachment.builder()
                    .filename(file.getOriginalFilename())
                    .contentType(file.getContentType() == null ? MediaType.APPLICATION_OCTET_STREAM_VALUE : file.getContentType())
                    .fileSize(file.getSize())
                    .data(file.getBytes()) // ✅ byte[] goes here
                    .labOrder(labOrder)
                    .build();

            LabOrderAttachment saved = attachmentRepository.saveAndFlush(attachment);

            // ensure bidirectional relationship is updated
            if (labOrder.getAttachments() != null) {
                labOrder.getAttachments().add(saved);
            } else {
                labOrder.setAttachments(List.of(saved));
            }

            labOrderRepository.saveAndFlush(labOrder);
//
//            // audit log upload
//            logRepository.save(DocumentAccessLog.builder()
//                    .documentId(saved.getId())
//                    .mrn(saved.getMrn())
//                    .action("UPLOAD")
//                    .accessedAt(Instant.now())
//                    .accessedBy(createdBy)
//                    .ipAddress(null)
//                    .build()
//            );

            return saved;
        } catch (Exception e) {
            throw new RuntimeException("Failed to store attachment", e);
        }
    }

    /**
     * Replace an existing attachment
     */
    public LabOrderAttachment replace(Long labOrderId, Long attachmentId, MultipartFile file) {
        LabOrderAttachment existing = attachmentRepository.findById(attachmentId)
                .orElseThrow(() -> new NotFoundException("Attachment not found"));

        if (existing.getLabOrder() == null || !existing.getLabOrder().getId().equals(labOrderId)) {
            throw new NotFoundException("Attachment does not belong to test result: " + labOrderId);
        }

        // Remove old attachment safely
        attachmentRepository.delete(existing);

        // Upload new attachment
        return upload(labOrderId, file);
    }

    /**
     * List attachments metadata
     */
    public List<AttachmentDto> list(Long labOrderId) {
        return attachmentRepository.findByLabOrderId(labOrderId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    /**
     * Download file bytes
     */
    public byte[] download(Long attachmentId) {
        LabOrderAttachment attachment = attachmentRepository.findById(attachmentId)
                .orElseThrow(() -> new NotFoundException("Attachment not found"));
        return attachment.getData();
    }

    /**
     * Delete attachment
     */
    public void delete(Long attachmentId) {
        LabOrderAttachment attachment = attachmentRepository.findById(attachmentId)
                .orElseThrow(() -> new NotFoundException("Attachment not found"));

        LabOrder parent = attachment.getLabOrder();
        if (parent != null && parent.getAttachments() != null) {
            parent.getAttachments().removeIf(att -> att.getId().equals(attachmentId));
            labOrderRepository.saveAndFlush(parent);
        }

        attachmentRepository.delete(attachment);
    }

    /**
     * Get single attachment entity
     */
    public LabOrderAttachment getAttachment(Long attachmentId) {
        return attachmentRepository.findById(attachmentId)
                .orElseThrow(() -> new NotFoundException("Attachment not found"));
    }

    private AttachmentDto toDto(LabOrderAttachment a) {
        return AttachmentDto.builder()
                .id(a.getId())
                .fileName(a.getFilename())
                .contentType(a.getContentType())
                .size(a.getFileSize())
                .build();
    }
}















