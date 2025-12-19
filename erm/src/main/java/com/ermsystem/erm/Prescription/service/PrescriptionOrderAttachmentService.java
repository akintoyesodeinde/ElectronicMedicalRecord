package com.ermsystem.erm.Prescription.service;

import com.ermsystem.erm.Prescription.entity.Prescription;
import com.ermsystem.erm.Prescription.entity.PrescriptionOrderAttachment;
import com.ermsystem.erm.Prescription.repository.PrescriptionOrderAttachmentRepository;
import com.ermsystem.erm.Prescription.repository.PrescriptionRepository;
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
public class PrescriptionOrderAttachmentService {


    private final PrescriptionRepository prescriptionRepository;
    private final PrescriptionOrderAttachmentRepository attachmentRepository;

    /**
     * Upload a file as BLOB
     */
    public PrescriptionOrderAttachment upload(Long prescriptionsId, MultipartFile file) {
        Prescription prescriptions = prescriptionRepository.findById(prescriptionsId)
                .orElseThrow(() -> new NotFoundException("Prescription Order  not found"));

        try {
            PrescriptionOrderAttachment attachment = PrescriptionOrderAttachment.builder()
                    .filename(file.getOriginalFilename())
                    .contentType(file.getContentType() == null ? MediaType.APPLICATION_OCTET_STREAM_VALUE : file.getContentType())
                    .fileSize(file.getSize())
                    .data(file.getBytes()) // byte[] goes here
                    .prescriptions(prescriptions)
                    .build();

            PrescriptionOrderAttachment saved = attachmentRepository.saveAndFlush(attachment);

            // ensure bidirectional relationship is updated
            if (prescriptions.getAttachments() != null) {
                prescriptions.getAttachments().add(saved);
            } else {
                prescriptions.setAttachments(List.of(saved));
            }

            prescriptionRepository.saveAndFlush(prescriptions);
            return saved;
        } catch (Exception e) {
            throw new RuntimeException("Failed to store attachment", e);
        }
    }

    /**
     * Replace an existing attachment
     */
    public PrescriptionOrderAttachment replace(Long prescriptionsId, Long attachmentId, MultipartFile file) {
        PrescriptionOrderAttachment existing = attachmentRepository.findById(attachmentId)
                .orElseThrow(() -> new NotFoundException("Attachment not found"));

        if (existing.getPrescriptions() == null || !existing.getPrescriptions().getId().equals(prescriptionsId)) {
            throw new NotFoundException("Attachment does not belong to prescription order: " + prescriptionsId);
        }

        // Remove old attachment safely
        attachmentRepository.delete(existing);

        // Upload new attachment
        return upload(prescriptionsId, file);
    }

    /**
     * List attachments metadata
     */
    public List<AttachmentDto> list(Long prescriptionsId) {
        return attachmentRepository.findByPrescriptionsId(prescriptionsId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    /**
     * Download file bytes
     */
    public byte[] download(Long attachmentId) {
        PrescriptionOrderAttachment attachment = attachmentRepository.findById(attachmentId)
                .orElseThrow(() -> new NotFoundException("Attachment not found"));
        return attachment.getData();
    }

    /**
     * Delete attachment
     */
    public void delete(Long attachmentId) {
        PrescriptionOrderAttachment attachment = attachmentRepository.findById(attachmentId)
                .orElseThrow(() -> new NotFoundException("Attachment not found"));

        Prescription parent = attachment.getPrescriptions();
        if (parent != null && parent.getAttachments() != null) {
            parent.getAttachments().removeIf(att -> att.getId().equals(attachmentId));
            prescriptionRepository.saveAndFlush(parent);
        }

        attachmentRepository.delete(attachment);
    }

    /**
     * Get single attachment entity
     */
    public PrescriptionOrderAttachment getAttachment(Long attachmentId) {
        return attachmentRepository.findById(attachmentId)
                .orElseThrow(() -> new NotFoundException("Attachment not found"));
    }

    private AttachmentDto toDto(PrescriptionOrderAttachment a) {
        return AttachmentDto.builder()
                .id(a.getId())
                .fileName(a.getFilename())
                .contentType(a.getContentType())
                .size(a.getFileSize())
                .build();
    }
}

