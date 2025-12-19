package com.ermsystem.erm.controller;

import com.ermsystem.erm.dto.VitalsDTO;
import com.ermsystem.erm.service.VitalsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/vitals")
@RequiredArgsConstructor
public class VitalsController {

    private final VitalsService vitalsService;

    /**
     * Create vitals using MRN as request param.
     * POST /api/v1/vitals?mrn=12345
     */
    @PostMapping
    public ResponseEntity<VitalsDTO> create(
            @RequestParam("mrn") String mrn,
            @RequestBody VitalsDTO dto) {

        return ResponseEntity.ok(vitalsService.createVitals(dto, mrn));
    }

    /**
     * Get all vitals using MRN as request param.
     * GET /api/v1/vitals?mrn=12345
     */
    @GetMapping
    public ResponseEntity<List<VitalsDTO>> getAllVitals(
            @RequestParam("mrn") String mrn) {

        return ResponseEntity.ok(vitalsService.getAllVitals(mrn));
    }

    /**
     * Get latest vitals using MRN as request param.
     * GET /api/v1/vitals/latest?mrn=12345
     */
    @GetMapping("/latest")
    public ResponseEntity<VitalsDTO> getLatestVitals(
            @RequestParam("mrn") String mrn) {

        return ResponseEntity.ok(vitalsService.getLatestVitals(mrn));
    }

    /**
     * Update vitals by ID.
     */
    @PutMapping("/{id}")
    public ResponseEntity<VitalsDTO> update(
            @PathVariable Long id,
            @RequestBody VitalsDTO dto) {

        return ResponseEntity.ok(vitalsService.updateVitals(id, dto));
    }

    /**
     * Delete vitals by ID.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        vitalsService.deleteVitals(id);
        return ResponseEntity.noContent().build();
    }
}




