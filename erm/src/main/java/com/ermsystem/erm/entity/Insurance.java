package com.ermsystem.erm.entity;


import jakarta.persistence.Embeddable;
import lombok.*;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Insurance {
    private String provider;
    private String enrolleeNumber;
    private String dependencyType;
    private String employerName;
}

