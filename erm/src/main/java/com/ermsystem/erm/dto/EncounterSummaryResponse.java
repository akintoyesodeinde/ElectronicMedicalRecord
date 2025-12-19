package com.ermsystem.erm.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class EncounterSummaryResponse {
    private String mrn;
    private String encounterType;
    private String visitType;
    private String status;
    private LocalDateTime encounterDate;
    private String clinician;
    private String reason;
}
