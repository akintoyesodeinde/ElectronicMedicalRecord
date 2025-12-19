package com.ermsystem.erm.Prescription.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PrescriptionCreateRequest {
    @NotBlank
    private String mrn;

    @NotBlank
    private String drugName;

    private String dose;
    private String strength;
    private String route;

    @NotBlank
    private String frequency;

    private Integer quantity;
    private String duration;
    private String administrationInstruction;
    private boolean refill;
    private String clinicName;
    private OffsetDateTime createdAt;
    // Optional: provided by the authenticated user context or caller
    private String prescribedBy;
    private OffsetDateTime prescribedAt;
    private String weight;
}
