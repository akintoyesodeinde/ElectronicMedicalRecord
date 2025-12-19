package com.ermsystem.erm.controller;

import com.ermsystem.erm.dto.DrugCurseChartRequest;
import com.ermsystem.erm.dto.DrugCurseChartResponse;
import com.ermsystem.erm.service.DrugCurseChartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/drug-curse-chart")
@RequiredArgsConstructor
public class DrugCurseChartController {

    private final DrugCurseChartService service;

    /**
     * Create a drug curse chart row for a patient by MRN as a request param
     * POST /api/drug-curse-chart?mrn=12345
     */
    @PostMapping
    public ResponseEntity<DrugCurseChartResponse> create(
            @RequestParam("mrn") String mrn,
            @Valid @RequestBody DrugCurseChartRequest request) {

        DrugCurseChartResponse created = service.createForPatient(mrn, request);
        URI location = URI.create(String.format("/api/drug-curse-chart/%d?mrn=%s", created.getId(), mrn));
        return ResponseEntity.created(location).body(created);
    }

    /**
     * Update a drug curse chart row for a patient by MRN as a request param
     * PUT /api/drug-curse-chart/{id}?mrn=12345
     */
    @PutMapping("/{id}")
    public ResponseEntity<DrugCurseChartResponse> update(
            @RequestParam("mrn") String mrn,
            @PathVariable("id") Integer id,
            @Valid @RequestBody DrugCurseChartRequest request) {

        DrugCurseChartResponse updated = service.updateForPatient(mrn, id, request);
        return ResponseEntity.ok(updated);
    }

    /**
     * List all drug curse chart rows for a patient by MRN as a request param
     * GET /api/drug-curse-chart?mrn=12345
     */
    @GetMapping
    public ResponseEntity<List<DrugCurseChartResponse>> listForPatient(
            @RequestParam("mrn") String mrn) {

        return ResponseEntity.ok(service.listForPatient(mrn));
    }

    /**
     * Delete a specific drug curse chart row by MRN as a request param
     * DELETE /api/drug-curse-chart/{id}?mrn=12345
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @RequestParam("mrn") String mrn,
            @PathVariable("id") Integer id) {

        service.deleteForPatient(mrn, id);
        return ResponseEntity.noContent().build();
    }
}



