package com.ermsystem.erm.DrugInteractionAllergyCheck.service;



import com.ermsystem.erm.DrugInteractionAllergyCheck.domain.Drug;
import com.ermsystem.erm.DrugInteractionAllergyCheck.domain.MedicationOrder;
import com.ermsystem.erm.DrugInteractionAllergyCheck.dto.CheckResultDto;
import com.ermsystem.erm.entity.Patient;
import com.ermsystem.erm.DrugInteractionAllergyCheck.exception.AllergyException;
import com.ermsystem.erm.DrugInteractionAllergyCheck.repository.DrugRepository;
import com.ermsystem.erm.DrugInteractionAllergyCheck.repository.MedicationOrderRepository;
import com.ermsystem.erm.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class MedicationOrderServiceImpl implements MedicationOrderService {

    private final PatientRepository patientRepository;
    private final DrugRepository drugRepository;
    private final MedicationOrderRepository medicationOrderRepository;
    private final InteractionService interactionService;

    @Override
    @Transactional
    public CheckResultDto placeOrder(String patientMrn, String drugCode, MedicationOrder orderRequest) {
        Patient patient = patientRepository.findByMrn(patientMrn)
                .orElseThrow(() -> new IllegalArgumentException("Patient not found: " + patientMrn));

        Drug drug = drugRepository.findByDrugCode(drugCode)
                .orElseThrow(() -> new IllegalArgumentException("Drug not found: " + drugCode));

        // run checks
        CheckResultDto check = interactionService.checkDrugForPatient(drug, patient);

        // Decide policy: treat any ALLERGY alerts as blocking; interactions as warnings.
        boolean hasAllergy = check.getAlerts().stream()
                .anyMatch(a -> "ALLERGY".equalsIgnoreCase(a.getType()));

        if (hasAllergy) {
            // In production return structured response; here we throw to stop order creation
            throw new AllergyException("Allergy detected for patient " + patientMrn + ". Order blocked.");
        }

        // If only interactions/warnings, still create order but preserve alerts in response.
        MedicationOrder order = MedicationOrder.builder()
                .patient(patient)
                .drug(drug)
                .dose(orderRequest.getDose())
                .frequency(orderRequest.getFrequency())
                .route(orderRequest.getRoute())
                .prescriber(orderRequest.getPrescriber())
                .status(orderRequest.getStatus() == null ? com.ermsystem.erm.DrugInteractionAllergyCheck.domain.MedicationStatus.ACTIVE : orderRequest.getStatus())
                .build();

        medicationOrderRepository.save(order);

        return check;
    }
}
