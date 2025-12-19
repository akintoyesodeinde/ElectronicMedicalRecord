package com.ermsystem.erm.TestResult;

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
public class TestResultAttachmentService {

    private final TestResultRepository testResultRepository;
    private final TestResultAttachmentRepository attachmentRepository;

    /**
     * Upload a file as BLOB
     */
    public TestResultAttachment upload(Long testResultId, MultipartFile file) {
        TestResult testResult = testResultRepository.findById(testResultId)
                .orElseThrow(() -> new NotFoundException("Test Result not found"));

        try {
            TestResultAttachment attachment = TestResultAttachment.builder()
                    .filename(file.getOriginalFilename())
                    .contentType(file.getContentType() == null ? MediaType.APPLICATION_OCTET_STREAM_VALUE : file.getContentType())
                    .fileSize(file.getSize())
                    .data(file.getBytes()) //  byte[] goes here
                    .testResult(testResult)
                    .build();

            TestResultAttachment saved = attachmentRepository.saveAndFlush(attachment);

            // ensure bidirectional relationship is updated
            if (testResult.getAttachments() != null) {
                testResult.getAttachments().add(saved);
            } else {
                testResult.setAttachments(List.of(saved));
            }

            testResultRepository.saveAndFlush(testResult);
            return saved;
        } catch (Exception e) {
            throw new RuntimeException("Failed to store attachment", e);
        }
    }

    /**
     * Replace an existing attachment
     */
    public TestResultAttachment replace(Long testResultId, Long attachmentId, MultipartFile file) {
        TestResultAttachment existing = attachmentRepository.findById(attachmentId)
                .orElseThrow(() -> new NotFoundException("Attachment not found"));

        if (existing.getTestResult() == null || !existing.getTestResult().getId().equals(testResultId)) {
            throw new NotFoundException("Attachment does not belong to test result: " + testResultId);
        }

        // Remove old attachment safely
        attachmentRepository.delete(existing);

        // Upload new attachment
        return upload(testResultId, file);
    }

    /**
     * List attachments metadata
     */
    public List<AttachmentDto> list(Long testResultId) {
        return attachmentRepository.findByTestResultId(testResultId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    /**
     * Download file bytes
     */
    public byte[] download(Long attachmentId) {
        TestResultAttachment attachment = attachmentRepository.findById(attachmentId)
                .orElseThrow(() -> new NotFoundException("Attachment not found"));
        return attachment.getData();
    }

    /**
     * Delete attachment
     */
    public void delete(Long attachmentId) {
        TestResultAttachment attachment = attachmentRepository.findById(attachmentId)
                .orElseThrow(() -> new NotFoundException("Attachment not found"));

        TestResult parent = attachment.getTestResult();
        if (parent != null && parent.getAttachments() != null) {
            parent.getAttachments().removeIf(att -> att.getId().equals(attachmentId));
            testResultRepository.saveAndFlush(parent);
        }

        attachmentRepository.delete(attachment);
    }

    /**
     * Get single attachment entity
     */
    public TestResultAttachment getAttachment(Long attachmentId) {
        return attachmentRepository.findById(attachmentId)
                .orElseThrow(() -> new NotFoundException("Attachment not found"));
    }

    private AttachmentDto toDto(TestResultAttachment a) {
        return AttachmentDto.builder()
                .id(a.getId())
                .fileName(a.getFilename())
                .contentType(a.getContentType())
                .size(a.getFileSize())
                .build();
    }
}













