package com.ermsystem.erm.allergy.dto;



import com.ermsystem.erm.enums.AllergenType;
import lombok.Data;

@Data
public class AllergenDTO {

    private AllergenType allergenType;

    private String codedAllergen;

    private String nonCodedAllergen;
}
