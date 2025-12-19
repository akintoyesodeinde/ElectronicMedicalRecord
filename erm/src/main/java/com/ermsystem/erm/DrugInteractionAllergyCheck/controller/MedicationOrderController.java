package com.ermsystem.erm.DrugInteractionAllergyCheck.controller;



import com.ermsystem.erm.DrugInteractionAllergyCheck.domain.MedicationOrder;
import com.ermsystem.erm.DrugInteractionAllergyCheck.dto.CheckResultDto;
import com.ermsystem.erm.DrugInteractionAllergyCheck.service.MedicationOrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/medications")
@RequiredArgsConstructor
public class MedicationOrderController {

    private final MedicationOrderService medicationOrderService;

    /**
     * Place order (runs checks before creating)
     * Example:
     * POST /api/medications/place?mrn=HOSP/25/000001&drugCode=DRG-123
     */
    @PostMapping("/place")
    public ResponseEntity<CheckResultDto> placeOrder(
            @RequestParam("mrn") String mrn,
            @RequestParam("drugCode") String drugCode,
            @RequestBody MedicationOrder orderRequest
    ) {
        CheckResultDto result = medicationOrderService.placeOrder(mrn, drugCode, orderRequest);
        return ResponseEntity.ok(result);
    }
}
