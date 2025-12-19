package com.ermsystem.erm.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "discharges")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class DischargeRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(columnDefinition = "CHAR(36)", nullable = false, updatable = false)
    private UUID id;

    @Column(nullable = false, length = 100)
    private String mrn;

    // patient_identity is a FK referencing patients.id (BINARY(16))
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_identity", columnDefinition = "BINARY(16)",
            foreignKey = @ForeignKey(name = "fk_discharge_patient"))
    private Patient patient;

    @Column(name = "ward_info", length = 255)
    private String wardInfo;

    @Column(name = "admitted_ward", length = 255)
    private String admittedWard;

    @Column(length = 500)
    private String diagnosis;

    @Column(name = "admitted_by", length = 150)
    private String admittedBy;

    @Column(name = "reason_for_discharge", columnDefinition = "TEXT")
    private String reasonForDischarge;

    @Column(columnDefinition = "TEXT")
    private String soapNote;

    @Column(columnDefinition = "TEXT")
    private String dischargeSummary;

    @Column(name = "discharged_by", length = 150)
    private String dischargedBy;

    @Column(name = "discharge_date")
    private LocalDateTime dischargeDate;

    // audit
    @Column(name = "created_by", length = 150)
    private String createdBy;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        if (createdAt == null) createdAt = LocalDateTime.now();
    }
}