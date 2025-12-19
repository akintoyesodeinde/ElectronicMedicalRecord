package com.ermsystem.erm.controller;

import com.ermsystem.erm.dto.AppointmentRequest;
import com.ermsystem.erm.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService service;

    @PostMapping
    public ResponseEntity<?> create(@RequestBody AppointmentRequest req){
        return ResponseEntity.ok(service.create(req));
    }

    @GetMapping("/{mrn}")
    public ResponseEntity<?> list(@PathVariable String mrn){
        return ResponseEntity.ok(service.list(mrn));
    }

    @PutMapping("/{id}/complete")
    public ResponseEntity<?> complete(@PathVariable UUID id){
        return ResponseEntity.ok(service.markCompleted(id));
    }
}
