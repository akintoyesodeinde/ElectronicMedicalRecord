package com.ermsystem.erm.dto;

import com.ermsystem.erm.enums.Specimen;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class SpecimenCollectionRequest {
    private String mrn;
    private Specimen specimen;
    private String takenBy;
    private String specimenNotes;
}
