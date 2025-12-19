package com.ermsystem.erm.controller;

import com.ermsystem.erm.dto.AntenatalCareDTO;
import com.ermsystem.erm.dto.CreateAntenatalCareRequest;
import com.ermsystem.erm.service.AntenatalCareService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/antenatal")
@RequiredArgsConstructor
public class AntenatalCareController {

    private final AntenatalCareService service;

    @PostMapping
    public ResponseEntity<AntenatalCareDTO> create(
            @RequestParam("mrn") String mrn,
            @RequestBody CreateAntenatalCareRequest req) {
        return ResponseEntity.ok(service.create(mrn, req));
    }

    @GetMapping
    public ResponseEntity<AntenatalCareDTO> getByMrn(@RequestParam("mrn") String mrn){
        return ResponseEntity.ok(service.getByMrn(mrn));
    }
}
