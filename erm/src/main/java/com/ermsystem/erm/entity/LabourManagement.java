package com.ermsystem.erm.entity;

import com.ermsystem.erm.entity.Maternity;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "labour_management")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class LabourManagement {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String fullName;
    private String labourStatus;
    private String membraneStatus;
    private String mothersBloodGroup;
    private String hematocrit;

    @ManyToOne
    @JoinColumn(name = "maternity_id")
    private Maternity maternity;
}
