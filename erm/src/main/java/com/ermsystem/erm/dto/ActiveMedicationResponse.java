package com.ermsystem.erm.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@Data
@AllArgsConstructor
public class ActiveMedicationResponse {
    private Long id;
    private String medication;
    private String dose;
    private String frequency;
    private String action;
    private String patientMrn; // the patient identity number this medication belongs to
}
