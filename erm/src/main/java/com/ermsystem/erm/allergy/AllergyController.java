package com.ermsystem.erm.allergy;

import com.ermsystem.erm.allergy.AllergyService;
import com.ermsystem.erm.allergy.dto.AllergyDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/allergies")
@RequiredArgsConstructor
public class AllergyController {

    private final AllergyService allergyService;

    @PostMapping("/create")
    public ResponseEntity<AllergyDTO> createAllergy(@RequestBody AllergyDTO dto) {
        return ResponseEntity.ok(allergyService.createAllergy(dto));
    }

    @GetMapping("/list")
    public ResponseEntity<List<AllergyDTO>> getAllergies(@RequestParam String mrn) {
        return ResponseEntity.ok(allergyService.getAllergiesByMrn(mrn));
    }
}




