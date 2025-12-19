package com.ermsystem.erm.entity;

import com.ermsystem.erm.enums.AdmissionStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "admissions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Admission {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // keep numeric for performance/history
    private Long id;

    // Relation to Patient (patient.id expected to be BINARY(16) if using UUID)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", foreignKey = @ForeignKey(name = "fk_admission_patient"))
    private Patient patient;

    // MRN copied for quick lookup
    @Column(nullable = false, length = 100)
    private String mrn;

    @Column(name = "ward_info", length = 255)
    private String wardInfo;

    @Column(name = "admitted_ward", length = 255)
    private String admittedWard;

    @Column(length = 500)
    private String diagnosis;

    @Column(name = "admitted_by", length = 150)
    private String admittedBy;

    @Column(name = "reason_for_admission", columnDefinition = "TEXT")
    private String reasonForAdmission;

    @Column(name = "admission_soap_note", columnDefinition = "TEXT")
    private String admissionSoapNote;

    @Column(name = "admission_date")
    private LocalDateTime admissionDate;

    @Column(name = "discharge_date")
    private LocalDateTime dischargeDate;

    @Column(name = "discharge_summary", columnDefinition = "TEXT")
    private String dischargeSummary;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private AdmissionStatus status;

    // audit
    @Column(name = "created_by", length = 150)
    private String createdBy;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "modified_by", length = 150)
    private String modifiedBy;

    @Column(name = "modified_at")
    private LocalDateTime modifiedAt;

    @PrePersist
    public void prePersist() {
        if (createdAt == null) createdAt = LocalDateTime.now();
        modifiedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate() {
        modifiedAt = LocalDateTime.now();
    }

    public long getLengthOfStayDays() {
        LocalDateTime end = (status != null && status.name().equals("DISCHARGED") && dischargeDate != null)
                ? dischargeDate : LocalDateTime.now();
        if (admissionDate == null) return 0;
        return Duration.between(admissionDate, end).toDays();
    }
}