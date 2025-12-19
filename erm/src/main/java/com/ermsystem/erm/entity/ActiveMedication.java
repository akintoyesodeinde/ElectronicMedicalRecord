package com.ermsystem.erm.entity;

import com.ermsystem.erm.entity.Patient;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "active_medications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ActiveMedication {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // keep numeric for performance/history
    private Long id;


    @Column(nullable = false, length = 255)
    private String medication;

    @Column(length = 100)
    private String dose;

    @Column(length = 100)
    private String action;

    @Column(length = 100)
    private String frequency;

    /**
     * Many active medications belong to one patient.
     * patient_id is a FK to patients.id (BINARY(16) if Patient uses UUID storage).
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "patient_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_active_medication_patient"))
    private Patient patient;


}
