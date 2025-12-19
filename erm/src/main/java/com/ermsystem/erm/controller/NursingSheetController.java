package com.ermsystem.erm.controller;

import com.ermsystem.erm.dto.NursingSheetDTO;
import com.ermsystem.erm.service.NursingSheetService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/nursing-sheets")
@RequiredArgsConstructor
public class NursingSheetController {

    private final NursingSheetService service;

    /**
     * Create a new nursing sheet for patient MRN (as request param)
     * POST /api/nursing-sheets?mrn=12345
     */
    @PostMapping
    public ResponseEntity<NursingSheetDTO> create(
            @RequestParam("mrn") String mrn,
            @Valid @RequestBody NursingSheetDTO dto,
            @RequestHeader(value = "X-User", required = false) String user) {

        NursingSheetDTO created = service.create(mrn, dto, user);
        return ResponseEntity.ok(created);
    }

    /**
     * Get all nursing sheets for a patient by MRN (as request param)
     * GET /api/nursing-sheets?mrn=12345
     */
    @GetMapping
    public ResponseEntity<List<NursingSheetDTO>> getAllByMrn(
            @RequestParam("mrn") String mrn) {

        return ResponseEntity.ok(service.getAllByMrn(mrn));
    }

    /**
     * Get latest nursing sheet for a patient by MRN (as request param)
     * GET /api/nursing-sheets/latest?mrn=12345
     */
    @GetMapping("/latest")
    public ResponseEntity<NursingSheetDTO> getLatest(
            @RequestParam("mrn") String mrn) {

        NursingSheetDTO dto = service.getLatestByMrn(mrn);
        if (dto == null) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(dto);
    }

    /**
     * Update a specific nursing sheet by UUID
     * PUT /api/nursing-sheets/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<NursingSheetDTO> update(
            @PathVariable Long id,
            @Valid @RequestBody NursingSheetDTO dto,
            @RequestHeader(value = "X-User", required = false) String user) {

        NursingSheetDTO updated = service.update(id, dto, user);
        return ResponseEntity.ok(updated);
    }

    /**
     * Delete a nursing sheet by UUID
     * DELETE /api/nursing-sheets/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}









//package com.ermsystem.erm.controller;
//
//import com.ermsystem.erm.dto.NursingSheetDTO;
//import com.ermsystem.erm.service.NursingSheetService;
//import jakarta.validation.Valid;
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//import java.util.UUID;
//
//@RestController
//@RequestMapping("/api/nursing-sheets")
//@RequiredArgsConstructor
//public class NursingSheetController {
//
//    private final NursingSheetService service;
//
//    /**
//     * Create a new nursing sheet for patient MRN.
//     * Example roles: nurse, clinician, admin.
//     */
//    @PostMapping("/{mrn}")
//    @PreAuthorize("hasAnyRole('ROLE_NURSE','ROLE_CLINICIAN','ROLE_ADMIN')")
//    public ResponseEntity<NursingSheetDTO> create(
//            @PathVariable String mrn,
//            @Valid @RequestBody NursingSheetDTO dto,
//            @RequestHeader(value = "X-User", required = false) String user) {
//
//        var created = service.create(mrn, dto, user);
//        return ResponseEntity.ok(created);
//    }
//
//    /**
//     * Get all nursing sheets for a patient MRN ordered by recordedAt desc.
//     */
//    @GetMapping("/patient/{mrn}")
//    @PreAuthorize("hasAnyRole('ROLE_NURSE','ROLE_DOCTOR','ROLE_CLINICIAN')")
//    public ResponseEntity<List<NursingSheetDTO>> getAllByMrn(@PathVariable String mrn) {
//        return ResponseEntity.ok(service.getAllByMrn(mrn));
//    }
//
//    /**
//     * Get latest nursing sheet for patient MRN.
//     */
//    @GetMapping("/patient/{mrn}/latest")
//    @PreAuthorize("hasAnyRole('ROLE_NURSE','ROLE_DOCTOR','ROLE_CLINICIAN')")
//    public ResponseEntity<NursingSheetDTO> getLatest(@PathVariable String mrn) {
//        var dto = service.getLatestByMrn(mrn);
//        if (dto == null) return ResponseEntity.noContent().build();
//        return ResponseEntity.ok(dto);
//    }
//
//    /**
//     * Update a specific nursing sheet (by UUID).
//     */
//    @PutMapping("/{id}")
//    @PreAuthorize("hasAnyRole('ROLE_NURSE','ROLE_CLINICIAN')")
//    public ResponseEntity<NursingSheetDTO> update(
//            @PathVariable UUID id,
//            @Valid @RequestBody NursingSheetDTO dto,
//            @RequestHeader(value = "X-User", required = false) String user) {
//
//        var updated = service.update(id, dto, user);
//        return ResponseEntity.ok(updated);
//    }
//
//    /**
//     * Delete a nursing sheet
//     */
//    @DeleteMapping("/{id}")
//    @PreAuthorize("hasRole('ROLE_ADMIN')")
//    public ResponseEntity<Void> delete(@PathVariable UUID id) {
//        service.delete(id);
//        return ResponseEntity.noContent().build();
//    }
//}
