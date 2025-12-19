package com.ermsystem.erm.controller;

import com.ermsystem.erm.dto.ProgressNoteRequest;
import com.ermsystem.erm.dto.ProgressNoteResponse;
import com.ermsystem.erm.service.ProgressNoteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/progress-notes")
@RequiredArgsConstructor
public class ProgressNoteController {

    private final ProgressNoteService service;

    @PostMapping
    public ResponseEntity<ProgressNoteResponse> add(
            @RequestParam("mrn") String mrn,
            @Valid @RequestBody ProgressNoteRequest req) {

        var r = service.addProgressNote(mrn, req);
        return ResponseEntity.status(201).body(r);
    }

    @GetMapping
    public ResponseEntity<List<ProgressNoteResponse>> list(@RequestParam("mrn") String mrn) {
        return ResponseEntity.ok(service.listProgressNotes(mrn));
    }
}
