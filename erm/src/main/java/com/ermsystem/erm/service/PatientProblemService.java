package com.ermsystem.erm.service;

import com.ermsystem.erm.dto.PatientProblemDTO;
import com.ermsystem.erm.entity.Encounter;
import com.ermsystem.erm.entity.Patient;
import com.ermsystem.erm.entity.PatientProblem;
import com.ermsystem.erm.enums.TreatmentStatus;
import com.ermsystem.erm.exception.NotFoundException;
import com.ermsystem.erm.mapper.PatientProblemMapper;
import com.ermsystem.erm.repository.EncounterRepository;
import com.ermsystem.erm.repository.PatientProblemHistoryRepository;
import com.ermsystem.erm.repository.PatientProblemRepository;
import com.ermsystem.erm.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;




@Service
@RequiredArgsConstructor
@Transactional
public class PatientProblemService {
    private final PatientProblemRepository patientProblemRepository;
    private final PatientRepository patientRepository;
    private final PatientProblemHistoryRepository historyRepository;
    private final EncounterRepository encounterRepository;
    private final ActivityLogService logService;
    private final PatientProblemMapper mapper;

    // Create new problem + log creation
    public PatientProblemDTO createPatientProblem(PatientProblemDTO problem, String mrn) {

        Patient patient = patientRepository.findByMrn(mrn).orElseThrow(() -> new RuntimeException("Patient not found"));


        Encounter encounter = null;

        if (problem.getEncounterId()!= null) {
            encounter = encounterRepository.findById(problem.getEncounterId())
                    .orElseThrow(() -> new NotFoundException("Encounter not found: " + problem.getEncounterId()));
        }

        PatientProblem e = mapper.toEntity(problem);

        e.setEncounter(encounter);
        e.setPatient(patient);
        e.setTreatmentStatus(TreatmentStatus.REGISTERED);
        //problem.setEncounter(encounter);

        PatientProblem saved = patientProblemRepository.save(e);

        logService.log("CREATE_PATIENT_PATIENT",
                mrn, "Created Patient Problem for Patient: " + patient.getFirstName() + " " + patient.getLastName());

        return mapper.toDto(saved);
    }

    // Update problem + log each field change
    public PatientProblem updatePatientProblem(Integer id, PatientProblem updated) {
        PatientProblem existing = patientProblemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient Problem not found"));


        existing.setPatientProblemName(updated.getPatientProblemName());
        existing.setClinicalStatus(updated.getClinicalStatus());
        existing.setVerificationStatus(updated.getVerificationStatus());
        existing.setAdditionalDetail(updated.getAdditionalDetail());
        existing.setStartedDate(updated.getStartedDate());
        //existing.setEncounter(updated.getEncounter());
        existing.setTreatmentStatus(updated.getTreatmentStatus());
        existing.setTreatmentProgressNotes(updated.getTreatmentProgressNotes());


//        if (!existing.getEncounter().getId().equals(updated.getEncounter().getId())) {
//            Encounter enc = encounterRepository.findById(updated.getEncounter().getId())
//                    .orElseThrow(() -> new NotFoundException("Encounter not found: " + updated.getEncounter().getId()));
//            existing.setEncounter(enc);
//        }

        return patientProblemRepository.save(existing);
    }

    public List<PatientProblem> getAllProblemsByPatientMrn(String mrn) {
        Patient patient = patientRepository.findByMrn(mrn)
                .orElseThrow(() -> new RuntimeException("Patient with MRN " + mrn + " not found"));
        return patientProblemRepository.findByPatient(patient);
    }

}






