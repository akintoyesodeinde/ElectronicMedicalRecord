package com.ermsystem.erm.entity;

import com.ermsystem.erm.enums.ConditionClinicalStatus;
import com.ermsystem.erm.enums.ConditionVerificationStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "past_medical_history")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PastMedicalHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "condition_name", nullable = false, length = 255)
    private String conditionName;

    @Enumerated(EnumType.STRING)
    @Column(name = "clinical_status", nullable = false, length = 50)
    private ConditionClinicalStatus clinicalStatus = ConditionClinicalStatus.HISTORY_OF;

    @Enumerated(EnumType.STRING)
    @Column(name = "verification_status", length = 50)
    private ConditionVerificationStatus verificationStatus;

    @Column(name = "additional_detail", columnDefinition = "TEXT")
    private String additionalDetail;

    @Column(name = "onset_date")
    private LocalDateTime onsetDate;

    @Column(name = "end_date")
    private LocalDateTime endDate;

    @Column(name = "recorded_by", length = 150)
    private String recordedBy;

    @Column(name = "recorded_at")
    private LocalDateTime recordedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "visit_id")
    private Visit visit;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_pmh_patient"))
    private Patient patient;
}
