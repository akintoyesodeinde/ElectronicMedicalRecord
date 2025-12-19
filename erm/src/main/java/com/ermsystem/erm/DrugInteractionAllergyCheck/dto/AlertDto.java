package com.ermsystem.erm.DrugInteractionAllergyCheck.dto;



import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor @Builder
public class AlertDto {
    private String type; // "ALLERGY", "INTERACTION", "INFO"
    private String message;
    private String detail;
}
