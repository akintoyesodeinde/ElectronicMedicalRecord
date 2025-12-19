package com.ermsystem.erm.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ActiveMedicationRequest {

    @NotBlank(message = "Medication is required")
    @Size(max = 255)
    private String medication;

    @Size(max = 100)
    private String dose;

    @Size(max = 100)
    private String frequency;

    @Size(max = 255)
    private String action;
}

