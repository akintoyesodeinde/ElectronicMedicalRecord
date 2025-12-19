package com.ermsystem.erm.entity;

import com.ermsystem.erm.enums.ConditionClinicalStatus;
import com.ermsystem.erm.enums.ConditionVerificationStatus;
import com.ermsystem.erm.enums.TreatmentStatus;
import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@Table(name = "patient_problem")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PatientProblem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "patient_problem_id")
    private Integer patientProblemId;

    @Column(name = "patient_problem_name", length = 255)
    private String patientProblemName;

    @Enumerated(EnumType.STRING)
    @Column(name = "clinical_status", nullable = false, length = 50)
    private ConditionClinicalStatus clinicalStatus;

    @Enumerated(EnumType.STRING)
    @Column(name = "verification_status", nullable = false, length = 50)
    private ConditionVerificationStatus verificationStatus;

    @Column(name = "additional_detail", columnDefinition = "TEXT")
    private String additionalDetail;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "started_date")
    private Date startedDate;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", referencedColumnName = "id",
            foreignKey = @ForeignKey(name = "fk_patientproblem_patient"))
    private Patient patient;

    @ManyToOne
    @JoinColumn(name = "encounter_id")
    private Encounter encounter;

    @Enumerated(EnumType.STRING)
    @Column(name = "treatment_status", length = 50)
    private TreatmentStatus treatmentStatus;

    @Column(name = "treatment_progress_notes", columnDefinition = "TEXT")
    private String treatmentProgressNotes;
}
