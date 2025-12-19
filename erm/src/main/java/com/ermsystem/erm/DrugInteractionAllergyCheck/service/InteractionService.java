package com.ermsystem.erm.DrugInteractionAllergyCheck.service;



import com.ermsystem.erm.DrugInteractionAllergyCheck.dto.CheckResultDto;
import com.ermsystem.erm.DrugInteractionAllergyCheck.domain.Drug;
import com.ermsystem.erm.entity.Patient;

public interface InteractionService {
    /**
     * Check whether giving `candidate` to `patient` is safe considering allergies and current meds.
     * Returns a CheckResultDto (list of alerts and safe flag).
     */
    CheckResultDto checkDrugForPatient(Drug candidate, Patient patient);
}
