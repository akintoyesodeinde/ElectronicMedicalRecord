package com.ermsystem.erm.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "encounter_providers")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class EncounterProvider {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(name = "provider_name", nullable = false)
    private String providerName;

    // Optional external identifier (license number, uuid, etc.)
    @Column(name = "provider_identifier")
    private String providerIdentifier;

    @OneToMany
    @JoinColumn(name = "provider_id")
    private List<Encounter> encounter;
}
