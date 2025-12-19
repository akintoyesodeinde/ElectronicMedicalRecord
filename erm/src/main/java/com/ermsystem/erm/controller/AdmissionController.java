package com.ermsystem.erm.controller;

import com.ermsystem.erm.dto.AdmissionDto;
import com.ermsystem.erm.service.AdmissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/admissions")
@RequiredArgsConstructor
public class AdmissionController {

    private final AdmissionService admissionService;

    /**
     * Create an admission for patient identified by mrn (passed as request param as requested).
     * POST /api/admissions?mrn=HOSP/25/000001
     */
    @PostMapping
    public ResponseEntity<AdmissionDto> admit(@RequestParam("mrn") String mrn, @RequestBody AdmissionDto dto) {
        AdmissionDto created = admissionService.admitPatient(mrn, dto);
        return ResponseEntity.status(201).body(created);
    }

    /**
     * Discharge an admission (mark discharged, keep record).
     * PUT /api/admissions/{admissionId}/discharge?mrn=...
     */
    @PutMapping("/{admissionId}/discharge")
    public ResponseEntity<AdmissionDto> discharge(
            @PathVariable Long admissionId,
            @RequestParam("mrn") String mrn,
            @RequestParam(name = "dischargedBy", required = false) String dischargedBy,
            @RequestBody(required = false) AdmissionDto dischargePayload) {

        String summary = dischargePayload != null ? dischargePayload.getDischargeSummary() : null;
        AdmissionDto updated = admissionService.dischargePatient(mrn, admissionId, summary, dischargedBy);
        return ResponseEntity.ok(updated);
    }
}





