package com.ermsystem.erm.Prescription.dto;

import lombok.*;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class PrescriptionBillingDTO {
    private Long id;
    private Long prescriptionId;
    private String billedBy;
    private OffsetDateTime billedAt;
    private BigDecimal unitPrice;
    private Integer totalQty;
    private BigDecimal amount;
    private String currency;
    private String frequency;
    private String duration;
    private String drugName;
    private String dose;
    private String route;
    private String patientName;
    private String strength;
    private boolean refill = false;
    private String note;
}










//package com.ermsystem.erm.Prescription.dto;
//
//
//
//
//import lombok.*;
//import java.math.BigDecimal;
//import java.time.OffsetDateTime;
//import java.util.UUID;
//
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
//public class PrescriptionBillingDTO {
//    private UUID id;
//    private UUID prescriptionId;
//    private String billedBy;
//    private OffsetDateTime billedAt;
//    private BigDecimal amount;
//    private String currency;
//    private BigDecimal unitPrice;
//    private Integer totalQty;
//    private boolean paymentCompleted;
//    private OffsetDateTime paymentCompletedAt;
//    private String paymentReference;
//    private String note;
//}
