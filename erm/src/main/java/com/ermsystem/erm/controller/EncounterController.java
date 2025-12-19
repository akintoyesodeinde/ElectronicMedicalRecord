package com.ermsystem.erm.controller;

import com.ermsystem.erm.dto.EncounterDTO;
import com.ermsystem.erm.enums.EncounterStatus;
import com.ermsystem.erm.service.EncounterService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/encounters")
@RequiredArgsConstructor
public class EncounterController {

    private final EncounterService encounterService;

    /**
     * Create an encounter for a patient by MRN as a request param
     * POST /api/encounters?mrn=12345
     */
    @PostMapping
    public ResponseEntity<EncounterDTO> createForPatient(
            @RequestParam("mrn") String mrn,
            @Valid @RequestBody EncounterDTO dto,
            @RequestHeader(value = "X-User", required = false) String user) {

        EncounterDTO created = encounterService.createForPatient(mrn, dto, user);
        return ResponseEntity.ok(created);
    }

    /**
     * List all encounters for a patient by MRN as a request param
     * GET /api/encounters?mrn=12345
     */
    @GetMapping
    public ResponseEntity<List<EncounterDTO>> listForPatient(
            @RequestParam("mrn") String mrn) {

        return ResponseEntity.ok(encounterService.listForPatient(mrn));
    }

    /**
     * Transition status of an encounter
     * PUT /api/encounters/{id}/status?to=COMPLETED
     */
    @PutMapping("/{id}/status")
    public ResponseEntity<EncounterDTO> transitionStatus(
            @PathVariable Long id,
            @RequestParam("to") EncounterStatus target,
            @RequestHeader(value = "X-User", required = false) String user) {

        EncounterDTO updated = encounterService.transitionStatus(id, target, user);
        return ResponseEntity.ok(updated);
    }

    /**
     * Delete an encounter
     * DELETE /api/encounters/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        encounterService.deleteEncounter(id);
        return ResponseEntity.noContent().build();
    }
}


















//package com.ermsystem.erm.controller;
//
//import com.ermsystem.erm.dto.EncounterDTO;
//import com.ermsystem.erm.enums.EncounterStatus;
//import com.ermsystem.erm.service.EncounterService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.web.bind.annotation.*;
//
//import jakarta.validation.Valid;
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/encounters")
//@RequiredArgsConstructor
//public class EncounterController {
//
//    private final EncounterService encounterService;
//
//    @PostMapping("/{mrn}")
//    //@PreAuthorize("hasAnyRole('ROLE_NURSE','ROLE_CLERK','ROLE_DOCTOR')")
//    public ResponseEntity<EncounterDTO> createForPatient(
//            @PathVariable String mrn,
//            @Valid @RequestBody EncounterDTO dto,
//            @RequestHeader(value = "X-User", required = false) String user) {
//
//        var created = encounterService.createForPatient(mrn, dto, user);
//        return ResponseEntity.ok(created);
//    }
//
//    @GetMapping("/patient/{mrn}")
//    //@PreAuthorize("hasAnyRole('ROLE_NURSE','ROLE_DOCTOR')")
//    public ResponseEntity<List<EncounterDTO>> listForPatient(@PathVariable String mrn) {
//        return ResponseEntity.ok(encounterService.listForPatient(mrn));
//    }
//
//    @PutMapping("/{id}/status")
//    //@PreAuthorize("hasAnyRole('ROLE_DOCTOR','ROLE_NURSE')")
//    public ResponseEntity<EncounterDTO> transitionStatus(
//            @PathVariable Long id,
//            @RequestParam("to") EncounterStatus target,
//            @RequestHeader(value = "X-User", required = false) String user) {
//        var updated = encounterService.transitionStatus(id, target, user);
//        return ResponseEntity.ok(updated);
//    }
//
//    @DeleteMapping("/{id}")
//    //@PreAuthorize("hasRole('ROLE_ADMIN')")
//    public ResponseEntity<Void> delete(@PathVariable Long id) {
//        encounterService.deleteEncounter(id);
//        return ResponseEntity.noContent().build();
//    }
//}
