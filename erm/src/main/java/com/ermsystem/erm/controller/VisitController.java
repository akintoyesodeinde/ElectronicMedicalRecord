package com.ermsystem.erm.controller;

import com.ermsystem.erm.dto.VisitDTO;
import com.ermsystem.erm.service.VisitService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/visits")
@RequiredArgsConstructor
public class VisitController {

    private final VisitService visitService;

    /**
     * Create a new visit for a patient using MRN as request param.
     * POST /api/visits?mrn=12345
     */
    // add import:
    @PostMapping
    public ResponseEntity<VisitDTO> createVisit(
            @RequestParam("mrn") String mrn,
            @Valid @RequestBody VisitDTO dto,
            @RequestHeader(value = "X-User", required = false) String user) {

        VisitDTO result = visitService.createVisit(mrn, dto, user);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }


    /**
     * Get all visits for a patient using MRN as request param.
     * GET /api/visits?mrn=12345
     */
    @GetMapping
    //@PreAuthorize("hasAnyRole('ROLE_DOCTOR','ROLE_NURSE')")
    public ResponseEntity<List<VisitDTO>> getVisits(@RequestParam("mrn") String mrn) {
        return ResponseEntity.ok(visitService.getVisitsByPatient(mrn));
    }

    /**
     * Close an existing visit by ID (remains the same)
     */
    @PutMapping("/{id}/close")
    //@PreAuthorize("hasAnyRole('ROLE_DOCTOR','ROLE_NURSE')")
    public ResponseEntity<VisitDTO> closeVisit(@PathVariable Long id) {
        return ResponseEntity.ok(visitService.closeVisit(id));
    }

    /**
     * Delete visit by ID (remains the same)
     */
    @DeleteMapping("/{id}")
    //@PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        visitService.deleteVisit(id);
        return ResponseEntity.noContent().build();
    }
}








