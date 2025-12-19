package com.ermsystem.erm.LabOrder;

import com.ermsystem.erm.dto.AttachmentDto;
import com.ermsystem.erm.enums.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class LabOrderDto {
    private Long id;
    private String mrn;
    private String patientName;
    private String patientGender;
    private Integer patientAge;
    private String requestedBy;
    private TestCategory testCategory;
    private String testName;
    private Priority priority;
    private OrderType orderType;
    private OrderStatus status;
    private Specimen specimen;
    private String specimenNotes;
    private List<AttachmentDto> attachments;
    private String clinicName;
    private LocalDateTime requestedAt;
    private String takenBy;
    private LocalDateTime specimenTakenAt;
    private String submittedBy;
    private LocalDateTime submittedAt;
    private String approvedBy;
    private LocalDateTime approvedAt;
    private boolean rejected;
    private String rejectionReason;
    private String additionalNotes;
}
