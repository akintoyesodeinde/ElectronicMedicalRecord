package com.ermsystem.erm.controller;

import com.ermsystem.erm.dto.ActiveMedicationRequest;
import com.ermsystem.erm.dto.ActiveMedicationResponse;
import com.ermsystem.erm.service.ActiveMedicationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
public class ActiveMedicationController {

    private final ActiveMedicationService medicationService;

    // CREATE
    @PostMapping("/active-medications")
    public ResponseEntity<ActiveMedicationResponse> create(
            @RequestParam("mrn") String patientMrn,
            @Valid @RequestBody ActiveMedicationRequest request) {

        return ResponseEntity.ok(
                medicationService.createForPatient(patientMrn, request)
        );
    }

    // UPDATE
    @PutMapping("/active-medications/{id}")
    public ResponseEntity<ActiveMedicationResponse> update(
            @RequestParam("mrn") String patientMrn,
            @PathVariable("id") Long medicationId,
            @Valid @RequestBody ActiveMedicationRequest request) {

        return ResponseEntity.ok(
                medicationService.updateForPatient(patientMrn, medicationId, request)
        );
    }

    // LIST
    @GetMapping("/active-medications")
    public ResponseEntity<List<ActiveMedicationResponse>> listForPatient(
            @RequestParam("mrn") String patientMrn) {

        return ResponseEntity.ok(
                medicationService.listForPatient(patientMrn)
        );
    }
}





