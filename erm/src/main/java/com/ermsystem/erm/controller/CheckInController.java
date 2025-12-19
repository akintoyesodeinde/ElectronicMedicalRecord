package com.ermsystem.erm.controller;

import com.ermsystem.erm.dto.CheckInCreateRequest;
import com.ermsystem.erm.dto.CheckInDto;
import com.ermsystem.erm.service.CheckInService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/checkins")
@RequiredArgsConstructor
public class CheckInController {

    private final CheckInService checkInService;

    /**
     * Schedule (create) a check-in for a patient identified by MRN (request param).
     * POST /api/checkins?mrn=HOSP/25/000001
     */
    @PostMapping
    public ResponseEntity<CheckInDto> createCheckIn(
            @RequestParam("mrn") String mrn,
            @Valid @RequestBody CheckInCreateRequest request) {

        CheckInDto created = checkInService.createCheckIn(mrn, request);
        return ResponseEntity.status(201).body(created);
    }

    /**
     * Get all checkins for patient MRN (review).
     * GET /api/checkins?mrn=...
     */
    @GetMapping
    public ResponseEntity<List<CheckInDto>> getByMrn(@RequestParam("mrn") String mrn) {
        List<CheckInDto> list = checkInService.getCheckInsByMrn(mrn);
        return ResponseEntity.ok(list);
    }

    /**
     * Cancel and delete all checkins for a MRN (as requested).
     * DELETE /api/checkins?mrn=...
     */
    @DeleteMapping
    public ResponseEntity<Void> deleteByMrn(@RequestParam("mrn") String mrn) {
        checkInService.cancelAndDeleteByMrn(mrn);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/all")
    public ResponseEntity<List<CheckInDto>> getAllCheckIns() {
        List<CheckInDto> list = checkInService.getAllCheckIns();
            return ResponseEntity.ok(list);
        }


}
