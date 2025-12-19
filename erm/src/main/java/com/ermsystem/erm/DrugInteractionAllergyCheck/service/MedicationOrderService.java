package com.ermsystem.erm.DrugInteractionAllergyCheck.service;



import com.ermsystem.erm.DrugInteractionAllergyCheck.domain.MedicationOrder;
import com.ermsystem.erm.DrugInteractionAllergyCheck.dto.CheckResultDto;

public interface MedicationOrderService {
    /**
     * Attempts to create a medication order after running checks.
     * If there are blocking allergy alerts or critical interactions you can choose to throw
     * an exception or return the check result along with the created order.
     */
    CheckResultDto placeOrder(String patientMrn, String drugCode, MedicationOrder orderRequest);
}
