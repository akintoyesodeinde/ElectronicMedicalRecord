package com.ermsystem.erm.entity;

import com.ermsystem.erm.entity.Patient;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "past_medications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class pastMedications {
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

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "patient_id", nullable = false, columnDefinition = "BINARY(16)",
            foreignKey = @ForeignKey(name = "fk_past_medication_patient"))
    private Patient patient;

}