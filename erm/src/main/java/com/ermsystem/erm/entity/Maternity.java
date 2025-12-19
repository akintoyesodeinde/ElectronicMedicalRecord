package com.ermsystem.erm.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "maternity")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Maternity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String mrn;
    private String pregnancyStatus;
    private LocalDateTime lastVisit;
    private String notes;

    // One maternity → many antenatal records
    @OneToMany(mappedBy = "maternity", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<AntenatalCare> antenatal;

    // One maternity → many labour management records
    @OneToMany(mappedBy = "maternity", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LabourManagement> labourManagement;
}
