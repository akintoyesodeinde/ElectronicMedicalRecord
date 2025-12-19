package com.ermsystem.erm.dto;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Getter
@Builder
public class DeactivatedPatientDto {
    private final String mrn;
    private final String name;
    private final String gender;
    private final String insurance;
    private final Integer age;

    // Admission snapshot
    private final LocalDateTime admissionDate;
    private final Long admissionLengthOfStayDays;
    private final String admissionWard;

    // Patient metadata
    private final LocalDateTime patientLastUpdatedAt;

    // Check-in snapshot
    private final LocalDate lastDateCheckinAt;
    private final LocalTime lastTimeCheckinAt;
    private final String checkinText;
}
