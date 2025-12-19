package com.ermsystem.erm.entity;

import jakarta.persistence.Embeddable;
import lombok.*;

@Embeddable
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Address {
    private String addressLine;
    private String stateRegionMunicipal;
    private String cityTownDistrict;
    private String country = "Nigeria";
}
