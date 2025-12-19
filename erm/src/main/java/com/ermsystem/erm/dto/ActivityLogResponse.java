package com.ermsystem.erm.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class ActivityLogResponse {
    private String category;
    private String reference;
    private String title;
    private String description;
    private LocalDateTime createdAt;
    private String type;         // e.g. PATIENT_REGISTRATION
    private String mrn;          // patient MRN optional
}
