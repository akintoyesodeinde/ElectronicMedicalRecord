package com.ermsystem.erm.entity;

import com.ermsystem.erm.entity.Patient;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "nursing_sheets", indexes = {
        @Index(name = "idx_nursing_sheet_mrn", columnList = "mrn")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
//@Audited
public class NursingSheet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // keep numeric for performance/history
    private Long id;

    @Column(name = "mrn", nullable = false, length = 100)
    private String mrn;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id",
            foreignKey = @ForeignKey(name = "fk_nursing_patient"))
    private Patient patient;

    @Column(name = "nurse_name", length = 150)
    private String nurseName;

    @Column(name = "shift", length = 50)
    private String shift;

    @Column(name = "vital_summary", columnDefinition = "TEXT")
    private String vitalSummary;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;

    @Column(name = "observations", columnDefinition = "TEXT")
    private String observations;

    @Column(name = "recorded_at")
    private LocalDateTime recordedAt;
}