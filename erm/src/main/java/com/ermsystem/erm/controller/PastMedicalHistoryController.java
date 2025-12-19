package com.ermsystem.erm.controller;

import com.ermsystem.erm.dto.PastMedicalHistoryDTO;
import com.ermsystem.erm.service.PastMedicalHistoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/past-medical-history")
@RequiredArgsConstructor
public class PastMedicalHistoryController {

    private final PastMedicalHistoryService service;

    /**
     * Create PMH for a patient (patient MRN as request param)
     * POST /api/past-medical-history?mrn=12345
     */
    @PostMapping
    public ResponseEntity<PastMedicalHistoryDTO> create(
            @RequestParam("mrn") String mrn,
            @Valid @RequestBody PastMedicalHistoryDTO dto,
            @RequestHeader(value = "X-User", required = false) String user) {

        PastMedicalHistoryDTO created = service.create(mrn, dto, user);
        return ResponseEntity.ok(created);
    }

    /**
     * Get all PMH records for a patient by MRN (as request param)
     * GET /api/past-medical-history?mrn=12345
     */
    @GetMapping
    public ResponseEntity<List<PastMedicalHistoryDTO>> getByPatient(
            @RequestParam("mrn") String mrn) {

        List<PastMedicalHistoryDTO> list = service.getByPatientMrn(mrn);
        return ResponseEntity.ok(list);
    }

    /**
     * Update PMH record
     * PUT /api/past-medical-history/{id}?mrn=12345
     */
    @PutMapping("/{id}")
    public ResponseEntity<PastMedicalHistoryDTO> update(
            @PathVariable("id") Long id,
            @Valid @RequestBody PastMedicalHistoryDTO dto,
            @RequestHeader(value = "X-User", required = false) String user) {

        PastMedicalHistoryDTO updated = service.update(id, dto, user);
        return ResponseEntity.ok(updated);
    }
}
