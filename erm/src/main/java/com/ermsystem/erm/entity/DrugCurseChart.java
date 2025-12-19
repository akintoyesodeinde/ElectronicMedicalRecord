package com.ermsystem.erm.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "drug_curse_chart")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DrugCurseChart {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // MySQL AUTO_INCREMENT
    private Integer id;

    @Column(nullable = false, length = 255)
    private String medication;

    @Column(length = 100)
    private String dose;

    @Column(length = 100)
    private String route;

    @Column(name = "administration_time")
    private LocalDateTime time;

    @Column(name = "administered_by", length = 150)
    private String administeredby;

    /**
     * patient_id is a FK to patients.id (BINARY(16))
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "patient_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_drugcurse_patient"))
    private Patient patient;
}
