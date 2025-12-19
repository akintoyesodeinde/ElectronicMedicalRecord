package com.ermsystem.erm.controller;

import com.ermsystem.erm.dto.InpatientDto;
import com.ermsystem.erm.service.InpatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/inpatients")
@RequiredArgsConstructor
public class InpatientController {

    private final InpatientService inpatientService;

    /**
     * GET /api/inpatients
     * Returns all currently admitted patients (Admission.status = ADMITTED).
     */
    @GetMapping
    public ResponseEntity<List<InpatientDto>> getAllInpatients() {
        List<InpatientDto> list = inpatientService.getAllInpatients();
        return ResponseEntity.ok(list);
    }
}
