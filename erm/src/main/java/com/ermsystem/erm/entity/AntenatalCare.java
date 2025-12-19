package com.ermsystem.erm.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "antenatal_care")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class AntenatalCare {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // keep numeric for performance/history
    private Long id;

    private Integer age;

    private LocalDate lmp;

    @Column(length = 50)
    private String ega;

    private LocalDate edd;

    @Column(length = 150)
    private String insurance;

    // admission ward snapshot (if any)
    @Column(name = "admission_ward", length = 255)
    private String admissionWard;

    // patient admission date snapshot (if fetched)
    @Column(name = "admission_date")
    private LocalDateTime admissionDate;

    // Snapshot of patient's MRN for quick lookup and history
    @Column(nullable = false, length = 100)
    private String mrn;

    // relation to Patient (patient_id should be BINARY(16) if Patient uses UUID)
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "patient_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_antenatal_patient"))
    private Patient patient;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "maternity_id", foreignKey = @ForeignKey(name = "fk_antenatal_maternity"))
    private Maternity maternity;
}