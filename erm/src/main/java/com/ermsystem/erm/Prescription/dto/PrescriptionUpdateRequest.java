package com.ermsystem.erm.Prescription.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PrescriptionUpdateRequest {
    private String drugName;
    private String dose;
    private String strength;
    private String route;
    private String frequency;
    private Integer quantity;
    private String duration;
    private String administrationInstruction;
    private Boolean refill;
    private String clinicName;
    private String prescribedBy;
    private OffsetDateTime prescribedAt;
    private Boolean active;
}
