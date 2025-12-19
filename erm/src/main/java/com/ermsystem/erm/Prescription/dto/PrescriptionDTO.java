package com.ermsystem.erm.Prescription.dto;


import com.ermsystem.erm.Prescription.enums.PrescriptionOrderStatus;
import com.ermsystem.erm.entity.Patient;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.OffsetDateTime;


@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class PrescriptionDTO {
    private Long id;

    @NotBlank
    private String mrn;

    @NotBlank
    private String drugName;

    private String dose;
    private String route;
    private Integer quantity;

    @NotBlank
    private String frequency;

    private String duration;
    private OffsetDateTime prescribedAt;
    private String prescribedBy;
    private String administrationInstructionUsage;
    private String disbursedBy;
    private OffsetDateTime disbursedAt;
    private boolean Active;
    private boolean refill;
    private PrescriptionOrderStatus status;
    private String clinicName;
    // optional: include patientId for explicit linkage
    private Long patientId;
    private String patientName;
    private String patientGender;
    private Integer patientAge;
    private Patient patient;
    private OffsetDateTime createdAt;
    private String strength;


}



