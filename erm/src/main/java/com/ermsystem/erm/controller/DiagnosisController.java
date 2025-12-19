package com.ermsystem.erm.controller;

import com.ermsystem.erm.dto.DiagnosisDTO;
import com.ermsystem.erm.entity.Diagnosis;
import com.ermsystem.erm.service.DiagnosisService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for managing patient diagnoses.
 * Automatically logs histories on create and update.
 */
@RestController
@RequestMapping("/api/v1/diagnosis")
@RequiredArgsConstructor
public class DiagnosisController {

    private final DiagnosisService diagnosisService;

    /**
     * Create a new diagnosis for a patient
     * @param mrn patient MRN
     * @param dto Diagnosis object from request body
     * @param user performing the action (from header, optional)
     */
    @PostMapping("/create")
    public ResponseEntity<DiagnosisDTO> createDiagnosis(
            @RequestParam("mrn") String mrn,
            @RequestBody DiagnosisDTO dto,
            @RequestHeader(value = "X-User", required = false) String user) {

        // Create diagnosis and automatically log history
        DiagnosisDTO saved = diagnosisService.createDiagnosis(dto,mrn, user);
        return ResponseEntity.ok(saved);
    }



    /**
     * Update an existing diagnosis
     * Automatically logs the updated fields as history
     */
    @PutMapping("/{id}")
    public ResponseEntity<Diagnosis> updateDiagnosis(
            @PathVariable Long id,
            @RequestBody Diagnosis update,
            @RequestHeader(value = "X-User", required = false) String user) {

        // Fetch existing diagnosis and compare fields to log history
        Diagnosis updated = diagnosisService.updateDiagnosis(id, update, user);

        return ResponseEntity.ok(updated);
    }

    /**
     * Get all diagnoses for a patient by MRN
     */
    @GetMapping("/by-patient")
    public ResponseEntity<List<Diagnosis>> getDiagnosesByPatient(
            @RequestParam("mrn") String mrn) {

        List<Diagnosis> diagnoses = diagnosisService.getPatientDiagnoses(mrn);
        return ResponseEntity.ok(diagnoses);
    }

    /**
     * Delete a diagnosis by ID
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDiagnosis(@PathVariable Long id) {
        diagnosisService.deleteDiagnosis(id);
        return ResponseEntity.noContent().build();
    }
//
//    /**
//     * Get history for a specific diagnosis
//     */
//    @GetMapping("/{diagnosisId}/history")
//    public List<PatientProblemHistory> getDiagnosisHistory(@PathVariable Long diagnosisId) {
//        return diagnosisService.getProblemHistory(diagnosisId);
//    }
}













