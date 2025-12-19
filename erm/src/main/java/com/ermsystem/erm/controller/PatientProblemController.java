package com.ermsystem.erm.controller;

import com.ermsystem.erm.dto.PatientProblemDTO;
import com.ermsystem.erm.entity.PatientProblem;
import com.ermsystem.erm.service.PatientProblemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patient-problems")
@RequiredArgsConstructor
public class PatientProblemController {

    private final PatientProblemService patientProblemService;

    /**
     * Create a new problem for a patient by MRN (request param).
     * POST /api/patient-problems?mrn=12345
     */
    @PostMapping
    public ResponseEntity<PatientProblemDTO> createPatientProblem(
            @RequestParam("mrn") String mrn,
            @RequestBody PatientProblemDTO problem) {
        PatientProblemDTO saved = patientProblemService.createPatientProblem(problem, mrn);
        return ResponseEntity.ok(saved);
    }

    /**
     * Update an existing patient problem by ID.
     * PUT /api/patient-problems/{id}
     */
    @PutMapping("/{id}")
    public PatientProblem updatePatientProblem(
            @PathVariable Integer id,
            @RequestBody PatientProblem updated) {
        return patientProblemService.updatePatientProblem(id, updated);
    }

    /**
     * Get all patient problems by MRN (request param)
     * GET /api/patient-problems?mrn=12345
     */
    @GetMapping
    public List<PatientProblem> getProblemsByPatient(@RequestParam("mrn") String mrn) {
        return patientProblemService.getAllProblemsByPatientMrn(mrn);
    }
}
















//package com.ermsystem.erm.controller;
//
//import com.ermsystem.erm.entity.PatientProblem;
//import com.ermsystem.erm.service.PatientProblemService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/patient-problems")
//@RequiredArgsConstructor
//public class PatientProblemController {
//
//    private final PatientProblemService patientProblemService;
//
//    @PostMapping("/{mrn}")
//    public PatientProblem createPatientProblem(@PathVariable String mrn,
//                                               @RequestBody PatientProblem problem) {
//        return patientProblemService.createPatientProblem(problem, mrn);
//    }
//
//    @PutMapping("/{id}")
//    public PatientProblem updatePatientProblem(@PathVariable Integer id,
//                                               @RequestBody PatientProblem updated) {
//        return patientProblemService.updatePatientProblem(id, updated);
//    }
//
//    @GetMapping("/patient/{mrn}")
//    public List<PatientProblem> getProblemsByPatient(@PathVariable String mrn) {
//        return patientProblemService.getAllProblemsByPatientMrn(mrn);
//    }
//}
//
