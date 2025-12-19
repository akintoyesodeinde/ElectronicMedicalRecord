package com.ermsystem.erm.controller;

import com.ermsystem.erm.dto.AntenatalCareDTO;
import com.ermsystem.erm.service.AntenatalCareService;
import com.ermsystem.erm.service.MaternityService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/maternity")
@RequiredArgsConstructor
public class MaternityController {

    private final MaternityService service;
    private final AntenatalCareService antenatalCareService;

    @GetMapping
    public ResponseEntity<?> allMaternity() {
        return ResponseEntity.ok(service.listAll());
    }


    @GetMapping("/antenatal")
    public ResponseEntity<AntenatalCareDTO> getByMrn(@RequestParam("mrn") String mrn) {
        return ResponseEntity.ok(antenatalCareService.getByMrn(mrn));
    }

    @GetMapping("/labour")
    public ResponseEntity<?> labour(@RequestParam("mrn") String mrn) {
        return ResponseEntity.ok(service.labourList(mrn));
    }
}

















