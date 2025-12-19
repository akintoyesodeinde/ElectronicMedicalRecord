package com.ermsystem.erm.allergy;

import com.ermsystem.erm.allergy.dto.AllergenDTO;
import com.ermsystem.erm.allergy.dto.AllergyDTO;
import com.ermsystem.erm.allergy.dto.AllergyReactionDTO;
import com.ermsystem.erm.entity.Patient;
import com.ermsystem.erm.repository.PatientRepository;
import com.ermsystem.erm.service.ActivityLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AllergyServiceImpl implements AllergyService {

    private final PatientRepository patientRepository;
    private final AllergyRepository allergyRepository;
    private final ActivityLogService logService;


    @Override
    @Transactional
    public AllergyDTO createAllergy(AllergyDTO dto) {

        Patient patient = patientRepository.findByMrn(dto.getMrn())
                .orElseThrow(() -> new RuntimeException("Patient with MRN not found"));

        Allergen allergen = Allergen.builder()
                .allergenType(dto.getAllergen().getAllergenType())
                .codedAllergen(dto.getAllergen().getCodedAllergen())
                .nonCodedAllergen(dto.getAllergen().getNonCodedAllergen())
                .build();

        Allergy allergy = Allergy.builder()
                .patient(patient)
                .allergen(allergen)
                .severity(dto.getSeverity())
                .comments(dto.getComments())
                .reactions(new ArrayList<>())
                .build();

        // FIX: Add multiple reactions correctly
        List<AllergyReaction> reactionList = new ArrayList<>();

        for (AllergyReactionDTO r : dto.getReactions()) {
            AllergyReaction reaction = AllergyReaction.builder()
                    .reactionDescription(r.getReactionDescription())
                    .allergy(allergy)
                    .build();

            reactionList.add(reaction);
        }

        allergy.setReactions(reactionList);

        Allergy saved = allergyRepository.save(allergy);
        logService.log("CREATE_ALLERGY", dto.getMrn(),
                "Patient Allergy: " + patient.getFirstName() + " " + patient.getLastName());


        return convertToDTO(saved);
    }

    @Override
    public List<AllergyDTO> getAllergiesByMrn(String mrn) {
        List<Allergy> allergies = allergyRepository.findByPatientMrn(mrn);
        List<AllergyDTO> dtos = new ArrayList<>();

        for (Allergy a : allergies) {
            dtos.add(convertToDTO(a));
        }
        return dtos;
    }


    // ---------------------------- DTO Conversion ----------------------------

    private AllergyDTO convertToDTO(Allergy allergy) {

        AllergyDTO dto = new AllergyDTO();

        dto.setMrn(allergy.getPatient().getMrn());
        dto.setSeverity(allergy.getSeverity());
        dto.setComments(allergy.getComments());

        // Allergen
        AllergenDTO allergenDTO = new AllergenDTO();
        allergenDTO.setAllergenType(allergy.getAllergen().getAllergenType());
        allergenDTO.setCodedAllergen(allergy.getAllergen().getCodedAllergen());
        allergenDTO.setNonCodedAllergen(allergy.getAllergen().getNonCodedAllergen());
        dto.setAllergen(allergenDTO);

        // Reactions list
        List<AllergyReactionDTO> reactionDTOs = new ArrayList<>();
        allergy.getReactions().forEach(r -> {
            AllergyReactionDTO rd = new AllergyReactionDTO();
            rd.setReactionDescription(r.getReactionDescription());
            reactionDTOs.add(rd);
        });

        dto.setReactions(reactionDTOs);

        return dto;
    }
}









