package com.ermsystem.erm.controller;

import com.ermsystem.erm.dto.DeactivatedPatientDto;
import com.ermsystem.erm.service.DeactivatedPatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients/deactivated")
@RequiredArgsConstructor
public class DeactivatedPatientController {

    private final DeactivatedPatientService service;

    /**
     * GET /api/patients/deactivated
     * Returns all patients whose Action == DEACTIVATED
     */
    @GetMapping
    public ResponseEntity<List<DeactivatedPatientDto>> list() {
        return ResponseEntity.ok(service.getAllDeactivatedPatients());
    }

    /**
     * POST /api/patients/deactivated/{mrn}/reactivate
     * Reactivate a deactivated patient (change Action -> ACTIVE).
     * Returns 204 No Content if successful, 404 if MRN not found.
     */
    @PostMapping("/{mrn}/reactivate")
    public ResponseEntity<Void> reactivate(@PathVariable("mrn") String mrn,
                                           @RequestHeader(value = "X-Performed-By", required = false) String performedBy) {
        boolean ok = service.reactivatePatientByMrn(mrn, performedBy);
        if (!ok) return ResponseEntity.notFound().build();
        return ResponseEntity.noContent().build();
    }
}
