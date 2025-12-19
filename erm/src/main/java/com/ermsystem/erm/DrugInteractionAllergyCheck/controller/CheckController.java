package com.ermsystem.erm.DrugInteractionAllergyCheck.controller;



import com.ermsystem.erm.DrugInteractionAllergyCheck.domain.Drug;
import com.ermsystem.erm.DrugInteractionAllergyCheck.dto.CheckResultDto;
import com.ermsystem.erm.DrugInteractionAllergyCheck.repository.DrugRepository;
import com.ermsystem.erm.repository.PatientRepository;
import com.ermsystem.erm.DrugInteractionAllergyCheck.service.InteractionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/check")
@RequiredArgsConstructor
public class CheckController {

    private final DrugRepository drugRepository;
    private final PatientRepository patientRepository;
    private final InteractionService interactionService;

    /**
     * GET /api/check/drug?mrn=...&drugCode=...
     */
    @GetMapping("/drug")
    public ResponseEntity<CheckResultDto> checkDrugForPatient(
            @RequestParam("mrn") String mrn,
            @RequestParam("drugCode") String drugCode
    ) {
        var patient = patientRepository.findByMrn(mrn)
                .orElseThrow(() -> new IllegalArgumentException("Patient not found: " + mrn));
        Drug drug = drugRepository.findByDrugCode(drugCode)
                .orElseThrow(() -> new IllegalArgumentException("Drug not found: " + drugCode));
        CheckResultDto res = interactionService.checkDrugForPatient(drug, patient);
        return ResponseEntity.ok(res);
    }
}
