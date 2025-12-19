package com.ermsystem.erm.dto;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Getter
@Builder
public class SeenByMeDto {
    private final String name;
    private final String mrn;
    private final String gender;
    private final String insurance;
    private final Integer age;
    private final LocalTime lastTimeCheckinAt;
    private final String checkinText;

    private final LocalDateTime admissionDate;
    private final LocalDateTime patientLastUpdatedAt;
    private final String admissionWard;

    // encounter info
    private final LocalDateTime lastEncounterDate;
}
