package com.ermsystem.erm.allergy;

import com.ermsystem.erm.allergy.dto.AllergyDTO;

import java.util.List;

public interface AllergyService {

    AllergyDTO createAllergy(AllergyDTO dto);

    List<AllergyDTO> getAllergiesByMrn(String mrn);
}

