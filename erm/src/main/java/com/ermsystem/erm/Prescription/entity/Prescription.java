package com.ermsystem.erm.Prescription.entity;

import com.ermsystem.erm.Prescription.enums.PrescriptionOrderStatus;
import com.ermsystem.erm.entity.Patient;
import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;



@Entity
@Table(name = "prescriptions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Prescription {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // keep numeric for performance/history
    private Long id;

    @Column(nullable = false, length = 100)
    private String mrn;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id")
    private Patient patient;

    @Column(name = "patient_name", nullable = false, length = 400)
    private String patientName;

    @Column(name = "patient_gender", length = 50)
    private String patientGender;

    @Column(name = "patient_age")
    private Integer patientAge;

    @Column(name = "drug_name", nullable = false, length = 500)
    private String drugName;

    @Column(length = 200)
    private String dose;

    @Column(length = 100)
    private String strength;

    @Column(length = 200)
    private String route;

    @Column(length = 200)
    private String frequency;

    @Column
    private Integer quantity;

    @Column(length = 100)
    private String duration;

    @Column(name ="administration_instruction_usage")
    private String administrationInstructionUsage;

    @Column(nullable = false)
    private boolean refill = false;

    @Column(name = "prescribed_by", length = 200)
    private String prescribedBy;

    @Column(name = "prescribed_at")
    private OffsetDateTime prescribedAt;

    @Column(name = "clinic_name", length = 200)
    private String clinicName;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 50)
    private PrescriptionOrderStatus status = PrescriptionOrderStatus.AWAITING_BILLING;

    @Column(name = "active")
    private boolean active = true;

    @Column(name = "disbursed_by", length = 200)
    private String disbursedBy;

    private String weight;

    @Column(name = "disbursed_at")
    private OffsetDateTime disbursedAt;

    @Column(name = "created_at")
    private OffsetDateTime createdAt;

    @Column(name = "updated_at")
    private OffsetDateTime updatedAt;

    @OneToMany(mappedBy = "prescriptions", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<PrescriptionOrderAttachment> attachments;

    @PrePersist
    public void prePersist() {
        createdAt = OffsetDateTime.now();
        updatedAt = createdAt;
        if (prescribedAt == null) prescribedAt = createdAt;
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = OffsetDateTime.now();
    }
}