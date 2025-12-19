package com.ermsystem.erm.DrugInteractionAllergyCheck.service;


import com.ermsystem.erm.DrugInteractionAllergyCheck.dto.AlertDto;
import com.ermsystem.erm.DrugInteractionAllergyCheck.dto.CheckResultDto;
import com.ermsystem.erm.DrugInteractionAllergyCheck.domain.Drug;
import com.ermsystem.erm.DrugInteractionAllergyCheck.domain.MedicationStatus;
import com.ermsystem.erm.allergy.Allergen;
import com.ermsystem.erm.allergy.Allergy;
import com.ermsystem.erm.entity.Patient;
import com.ermsystem.erm.DrugInteractionAllergyCheck.repository.MedicationOrderRepository;
import com.ermsystem.erm.allergy.AllergyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
@RequiredArgsConstructor
public class InteractionServiceImpl implements InteractionService {

    private final AllergyRepository allergyRepository;
    private final MedicationOrderRepository medicationOrderRepository;

    /**
     * Minimal rule engine:
     *  - Allergy check: if patient has an allergy whose codedAllergen matches any of drug.allergenCodes OR
     *    if patient's nonCodedAllergen appears in drug.name
     *  - Interaction check: for each active medication of patient, check if drug.code is in activeDrug.interactingDrugCodes

     * This is intentionally simple; in production you'd use a curated knowledgebase (RxNorm + interaction tables).
     */
    @Override
    @Transactional(readOnly = true)
    public CheckResultDto checkDrugForPatient(Drug candidate, Patient patient) {
        CheckResultDto result = new CheckResultDto();
        result.setSafe(true);

        // 1) Allergy checks
        List<Allergy> allergies = allergyRepository.findByPatientMrn(patient.getMrn());
        for (Allergy allergy : allergies) {
            Allergen allerg = allergy.getAllergen();
            if (allerg == null) continue;

            // check coded allergen match
            String coded = allerg.getCodedAllergen();
            if (coded != null && !coded.isBlank()) {
                if (candidate.getAllergenCodes().contains(coded)) {
                    result.getAlerts().add(AlertDto.builder()
                            .type("ALLERGY")
                            .message("Patient has a recorded allergy to code: " + coded)
                            .detail("Allergy severity: " + allergy.getSeverity() + " — allergy id: " + allergy.getId())
                            .build());
                    result.setSafe(false);
                }
            }

            // check non-coded allergen (simple substring match)
            String nonCoded = allerg.getNonCodedAllergen();
            if (nonCoded != null && !nonCoded.isBlank()) {
                if (candidate.getName().toLowerCase().contains(nonCoded.toLowerCase())
                        || (candidate.getSynonyms() != null && candidate.getSynonyms().toLowerCase().contains(nonCoded.toLowerCase()))) {
                    result.getAlerts().add(AlertDto.builder()
                            .type("ALLERGY")
                            .message("Patient allergic to: " + nonCoded + " which matches drug name/synonym")
                            .detail("Allergy severity: " + allergy.getSeverity())
                            .build());
                    result.setSafe(false);
                }
            }
        }

        // 2) Drug-drug interaction checks against ACTIVE medications
        List<com.ermsystem.erm.DrugInteractionAllergyCheck.domain.MedicationOrder> activeOrders =
                medicationOrderRepository.findByPatientAndStatus(patient, MedicationStatus.ACTIVE);

        for (com.ermsystem.erm.DrugInteractionAllergyCheck.domain.MedicationOrder active : activeOrders) {
            Drug activeDrug = active.getDrug();
            if (activeDrug == null) continue;

            // If candidate interacts with active drug (either direction)
            boolean candidateListsActive = candidate.getInteractingDrugCodes().contains(activeDrug.getDrugCode());
            boolean activeListsCandidate = activeDrug.getInteractingDrugCodes().contains(candidate.getDrugCode());

            if (candidateListsActive || activeListsCandidate) {
                result.getAlerts().add(AlertDto.builder()
                        .type("INTERACTION")
                        .message("Potential interaction between " + candidate.getName() + " and active medication " + activeDrug.getName())
                        .detail("Active medication id=" + active.getId() + " code=" + activeDrug.getDrugCode())
                        .build());
                result.setSafe(false);
            }
        }

        // 3) If no alerts, add informational note
        if (result.getAlerts().isEmpty()) {
            result.getAlerts().add(AlertDto.builder()
                    .type("INFO")
                    .message("No known allergy or interaction detected for this drug and patient.")
                    .detail("This is a minimal rule-based check; consider clinical decision support for production.")
                    .build());
        }

        return result;
    }
}
