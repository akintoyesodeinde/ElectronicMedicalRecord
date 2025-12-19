package com.ermsystem.erm.Prescription.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BillingRequest {
    private Long prescriptionId;
    private String billedBy;           // cashier user id or name
    private BigDecimal unitPrice;
    private Integer totalQty;
    private String currency;
    private String paymentReference;   // optional txn ref
    private boolean markPaymentCompleted; // if true, complete payment now
}
