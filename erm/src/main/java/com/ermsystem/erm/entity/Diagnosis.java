package com.ermsystem.erm.entity;

import com.ermsystem.erm.enums.ConditionClinicalStatus;
import com.ermsystem.erm.enums.ConditionVerificationStatus;
import com.ermsystem.erm.enums.TreatmentStatus;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "diagnosis")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Diagnosis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // MySQL AUTO_INCREMENT
    private Long id;

    @Column(name = "icd10_code", length = 50)
    private String icd10Code;

    @Column(name = "diagnosis_name", length = 255)
    private String diagnosisName;

    @Enumerated(EnumType.STRING)
    @Column(name = "clinical_status", length = 50)
    private ConditionClinicalStatus clinicalStatus;

    @Enumerated(EnumType.STRING)
    @Column(name = "verification_status", length = 50)
    private ConditionVerificationStatus verificationStatus;

    @Column(name = "additional_detail", columnDefinition = "TEXT")
    private String additionalDetail;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @JsonIgnore
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    // patient_id is BINARY(16) and references patients.id
    @JoinColumn(name = "patient_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_diagnosis_patient"))
    private Patient patient;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "encounter_id", foreignKey = @ForeignKey(name = "fk_diagnosis_encounter"))
    private Encounter encounter;

    @Enumerated(EnumType.STRING)
    @Column(name = "treatment_status", length = 50)
    private TreatmentStatus treatmentStatus;

    @Column(name = "treatment_progress_notes", columnDefinition = "TEXT")
    private String treatmentProgressNotes;
}
