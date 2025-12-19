package com.ermsystem.erm.controller;


import com.ermsystem.erm.dto.PatientRegistrationRequest;
import com.ermsystem.erm.entity.Patient;
import com.ermsystem.erm.service.PatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/registration")
public class RegistrationController {


    private final PatientService patientService;

    @PostMapping("/patient")
    public ResponseEntity<Patient> registerPatient(@Valid @RequestBody PatientRegistrationRequest request) {
        Patient saved = patientService.registerPatient(request);
        return ResponseEntity.created(URI.create("/api/registration/patient/" + saved.getMrn())).body(saved);
    }

    @GetMapping("/patients")
    public ResponseEntity<List<Patient>> listAll() {
        return ResponseEntity.ok(patientService.findAll());
    }

    @GetMapping("/patient-register")
    public ResponseEntity<Patient> findByMrnFull(@RequestParam String mrn) {
        return ResponseEntity.ok(patientService.findByMrnFull(mrn));
    }




//    @GetMapping("/patient/{mrn}")
//    public ResponseEntity<Patient> getOne(@PathVariable String mrn) {
//        return ResponseEntity.ok(patientService.findByMrnFull(mrn));
//    }
}

