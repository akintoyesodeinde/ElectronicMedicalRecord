package com.ermsystem.erm.Prescription.dto;


import lombok.*;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class PrescriptionBillingResponse {

    private Long id;
    private Long prescriptionId;

    private String billedBy;
    private OffsetDateTime billedAt;

    private BigDecimal amount;
    private BigDecimal unitPrice;
    private Integer totalQty;

    private boolean paymentCompleted;
    private OffsetDateTime paymentCompletedAt;
    private String paymentReference;

    private String note;
}
