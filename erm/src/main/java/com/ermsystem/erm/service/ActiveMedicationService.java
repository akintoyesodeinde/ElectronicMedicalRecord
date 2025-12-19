package com.ermsystem.erm.service;



import com.ermsystem.erm.dto.ActiveMedicationRequest;
import com.ermsystem.erm.dto.ActiveMedicationResponse;
import com.ermsystem.erm.entity.ActiveMedication;
import com.ermsystem.erm.entity.Patient;
import com.ermsystem.erm.exception.BadRequestException;
import com.ermsystem.erm.exception.ResourceNotFoundException;
import com.ermsystem.erm.repository.ActiveMedicationRepository;
import com.ermsystem.erm.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;



@Service
@RequiredArgsConstructor
public class ActiveMedicationService {

    private final ActiveMedicationRepository medicationRepository;
    private final PatientRepository patientRepository;
    private final ActivityLogService logService;

    /**
     * Create an active medication for the patient identified by mrn.
     */
    @Transactional
    public ActiveMedicationResponse createForPatient(String patientMrn, ActiveMedicationRequest request) {

        Patient patient = patientRepository.findByMrn(patientMrn)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with MRN: " + patientMrn));

        ActiveMedication med = ActiveMedication.builder()
                .medication(request.getMedication().trim())
                .dose(request.getDose() != null ? request.getDose().trim() : null)
                .frequency(request.getFrequency() != null ? request.getFrequency().trim() : null)
                .action(request.getAction() != null ? request.getAction().trim() : null)
                .patient(patient)
                .build();

        ActiveMedication saved = medicationRepository.save(med);

        logService.log("CREATE_ACTIVE_MEDICATION", patientMrn, "Created Patient Active Medication");

        return toResponse(saved);
    }

    /**
     * Update an existing active medication for the provided patient MRN.
     * Ensures the medication belongs to that patient.
     */
    @Transactional
    public ActiveMedicationResponse updateForPatient(String patientMrn,Long medicationId, ActiveMedicationRequest request) {

        // find med and ensure ownership
        ActiveMedication med = medicationRepository.findByIdAndPatient_Mrn(medicationId, patientMrn)
                .orElseThrow(() -> new ResourceNotFoundException("ActiveMedication not found for id and patient MRN"));

        if (request.getMedication() != null && !request.getMedication().isBlank()) {
            med.setMedication(request.getMedication().trim());
        } else {
            throw new BadRequestException("Medication name must not be empty");
        }

        med.setDose(request.getDose() != null ? request.getDose().trim() : null);
        med.setFrequency(request.getFrequency() != null ? request.getFrequency().trim() : null);
        med.setAction(request.getAction() != null ? request.getAction().trim() : null);

        ActiveMedication updated = medicationRepository.save(med);


        logService.log("UPDATE_ACTIVE_MEDICATION", patientMrn, "Updated Patient Active Medication");


        return toResponse(updated);
    }

    /**
     * List active medications for a patient MRN.
     */
    @Transactional(readOnly = true)
    public List<ActiveMedicationResponse> listForPatient(String patientMrn) {
        // Validate patient exists first (optional)
        patientRepository.findByMrn(patientMrn)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with MRN: " + patientMrn));

        return medicationRepository.findByPatient_Mrn(patientMrn)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    private ActiveMedicationResponse toResponse(ActiveMedication m) {
        return new ActiveMedicationResponse(
                m.getId(),
                m.getMedication(),
                m.getDose(),
                m.getFrequency(),
                m.getAction(),
                m.getPatient() != null ? m.getPatient().getMrn() : null
        );
    }
}
