package com.ermsystem.erm.Prescription.dto;

import com.ermsystem.erm.Prescription.enums.PrescriptionOrderStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PrescriptionSummaryDTO {
    private Long id;
    private String mrn;
    private String patientName;
    private String patientSex;
    private Integer patientAge;
    private String weight;
    private String drugName;
    private String dose;
    private String strength;
    private String route;
    private String frequency;
    private Integer quantity;
    private String duration;
    private String administrationInstruction;
    private boolean refill;
    private String prescribedBy;
    private OffsetDateTime prescribedAt;
    private String clinicName;
    private PrescriptionOrderStatus status;
    private boolean active;
    private String disbursedBy;
    private OffsetDateTime disbursedAt;
}
