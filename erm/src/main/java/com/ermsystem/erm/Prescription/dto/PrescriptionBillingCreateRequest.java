package com.ermsystem.erm.Prescription.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class PrescriptionBillingCreateRequest {

    @NotNull
    private Long prescriptionId;

    @NotBlank
    private String billedBy;

    @NotNull
    private BigDecimal amount;

    private BigDecimal unitPrice;
    private Integer totalQty;

    private boolean paymentCompleted;
    private String paymentReference;
    private String note;
}
