package com.ermsystem.erm.dto;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Getter
@Builder
public class RecentlySeenPatientDto {
    private final String mrn;
    private final String name;
    private final String gender;
    private final String insurance;
    private final Integer age;

    private final LocalDateTime lastEncounterDate;

    // admission snapshot
    private final LocalDateTime admissionDate;
    private final Long admissionLengthOfStayDays;
    private final String admissionWard;

    // patient profile last updated
    private final LocalDateTime patientLastUpdatedAt;

    // checkin snapshot
    private final LocalDate lastDateCheckinAt;
    private final LocalTime lastTimeCheckinAt;
    private final String checkinText; // "Check in" if present, otherwise null
}
