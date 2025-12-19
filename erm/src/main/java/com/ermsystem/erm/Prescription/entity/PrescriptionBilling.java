package com.ermsystem.erm.Prescription.entity;



import com.ermsystem.erm.Prescription.enums.PrescriptionOrderStatus;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "prescription_billing")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class PrescriptionBilling {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // keep numeric for performance/history
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "prescription_id", nullable = false, unique = true)
    private Prescription prescription;

    @Column(name = "billed_by", length = 200)
    private String billedBy;

    @Column(name = "billed_at")
    private OffsetDateTime billedAt;

    @Column(name = "amount", precision = 15, scale = 2)
    private BigDecimal amount;

    @Column(name = "currency", length = 10)
    private String currency;

    @Column(name = "unit_price", precision = 15, scale = 2)
    private BigDecimal unitPrice;

    @Column(name = "total_qty")
    private Integer totalQty;

    @Column(name = "duration")
    private String duration;

    @Column(name = "drug_name")
    private String drugName;

    @Column(name = "dose")
    private String dose;

    @Column(name = "route")
    private String route;

    @Column(name = "patient_name")
    private String patientName;

    @Column(length = 100)
    private String strength;

    @Column(nullable = false)
    private boolean refill = false;

    @Column(name = "frequency")
    private String frequency;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 50)
    private PrescriptionOrderStatus status = PrescriptionOrderStatus.AWAITING_DISBURSEMENT;

    @Column(columnDefinition = "TEXT")
    private String note;

    @PrePersist
    public void prePersist() {
        if (billedAt == null) billedAt = OffsetDateTime.now();
    }
}