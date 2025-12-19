package com.ermsystem.erm.service;

import com.ermsystem.erm.dto.DiagnosisDTO;
import com.ermsystem.erm.entity.Diagnosis;
import com.ermsystem.erm.entity.Encounter;
import com.ermsystem.erm.entity.Patient;
import com.ermsystem.erm.enums.TreatmentStatus;
import com.ermsystem.erm.exception.NotFoundException;
import com.ermsystem.erm.exception.ResourceNotFoundException;
import com.ermsystem.erm.mapper.DiagnosisMapper;
import com.ermsystem.erm.repository.DiagnosisRepository;
import com.ermsystem.erm.repository.EncounterRepository;
import com.ermsystem.erm.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DiagnosisService {

    private final DiagnosisRepository diagnosisRepository;
    private final PatientRepository patientRepository;
    private final EncounterRepository encounterRepository;
    private final ActivityLogService logService;
    private final DiagnosisMapper mapper;

    /**
     * Create a new Diagnosis and log initial history
     */
    @Transactional
    public DiagnosisDTO createDiagnosis(DiagnosisDTO diagnosis, String mrn, String createdBy) {


        Patient patient = patientRepository.findByMrn(mrn)
                .orElseThrow(() -> new IllegalArgumentException("Patient not found: " + mrn));

        Encounter encounter = null;

        if (diagnosis.encounterId() != null) {
            encounter = encounterRepository.findById(diagnosis.encounterId())
                    .orElseThrow(() -> new NotFoundException("Encounter not found: " + diagnosis.encounterId()));
        }

        Diagnosis e = mapper.toEntity(diagnosis);
        //problem.setEncounter(encounter);
        e.setPatient(patient);
        e.setTreatmentStatus(TreatmentStatus.REGISTERED);
        e.setEncounter(encounter);


        Diagnosis savedDiagnosis = diagnosisRepository.save(e);

        logService.log("CREATE_DIAGNOSIS", mrn,
                "Diagnosed Patient: " + patient.getFirstName() + " " + patient.getLastName());

        return mapper.toDto(savedDiagnosis);

    }

    /**
     * Update an existing Diagnosis by ID and log changed fields
     */
    @Transactional
    public Diagnosis updateDiagnosis(Long id, Diagnosis updatedData, String updatedBy) {
        Diagnosis existing = diagnosisRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Diagnosis not found: " + id));

        Patient patient = patientRepository.findById(existing.getPatient().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found:"));

        existing.setDiagnosisName(updatedData.getDiagnosisName());
        existing.setIcd10Code(updatedData.getIcd10Code());
        existing.setClinicalStatus(updatedData.getClinicalStatus());
        existing.setVerificationStatus(updatedData.getVerificationStatus());
        existing.setTreatmentStatus(updatedData.getTreatmentStatus());
        existing.setTreatmentProgressNotes(updatedData.getTreatmentProgressNotes());

        logService.log("CREATE_DIAGNOSIS", patient.getMrn(),
                "Diagnosed Patient: ");
        // Save updated diagnosis along with histories
        return diagnosisRepository.save(existing);
    }


    /**
     * Fetch all diagnoses for a patient by MRN
     */
    @Transactional(readOnly = true)
    public List<Diagnosis> getPatientDiagnoses(String mrn) {
        return diagnosisRepository.findByPatientMrn(mrn);
    }

    /**
     * Delete a diagnosis
     */
    @Transactional
    public void deleteDiagnosis(Long id) {
        diagnosisRepository.deleteById(id);
    }

}







