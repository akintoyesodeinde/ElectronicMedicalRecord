package com.ermsystem.erm.allergy.dto;

import com.ermsystem.erm.enums.AllergySeverity;
import lombok.Data;

import java.util.List;

@Data
public class AllergyDTO {

    private String mrn;

    private AllergenDTO allergen;

    private AllergySeverity severity;

    private String comments;

    private List<AllergyReactionDTO> reactions;
}
