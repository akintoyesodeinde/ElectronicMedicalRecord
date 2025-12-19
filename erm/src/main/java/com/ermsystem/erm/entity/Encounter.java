package com.ermsystem.erm.entity;

import com.ermsystem.erm.enums.EncounterStatus;
import com.ermsystem.erm.enums.EncounterType;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "encounters")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Encounter {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // keep numeric for performance/history
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "encounter_type", length = 50)
    private EncounterType encounterType;

    @Column(name = "encounter_date")
    private LocalDateTime encounterDate;

    @Column(name = "provider_name", length = 255)
    private String providerName;

    @ManyToOne
    @JoinColumn(name = "provider_id")
    private EncounterProvider provider;

    @Column(length = 255)
    private String location;

    @Column(name = "soap_note", columnDefinition = "TEXT")
    private String soapNote; // JSON string for SOAP template

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 50)
    private EncounterStatus status;

    @JsonIgnore
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_encounter_patient"))
    private Patient patient;

    @ManyToOne
    @JoinColumn(name = "visit_id")
    private Visit visit;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "encounter_id")
    private List<Diagnosis> diagnosis;
}
