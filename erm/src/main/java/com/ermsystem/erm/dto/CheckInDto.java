package com.ermsystem.erm.dto;

import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class CheckInDto {
    private Long id;
    private String mrn;
    private String patientFullName;
    private String gender;
    private String insurance;
    private Integer age;
    private String visitReason;
    private String admissionWard;
    private LocalDateTime scheduledAt;
    private LocalDateTime checkedInAt;
    private LocalDate lastDateCheckinAt;
    private LocalTime lastTimeCheckinAt;
    private boolean canceled;

    // admission snapshots
    private LocalDateTime admissionDate;
    private Long admissionLengthOfStayDays;
}
