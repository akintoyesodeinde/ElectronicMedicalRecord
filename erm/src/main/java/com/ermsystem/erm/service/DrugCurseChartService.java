package com.ermsystem.erm.service;



import com.ermsystem.erm.dto.DrugCurseChartRequest;
import com.ermsystem.erm.dto.DrugCurseChartResponse;
import com.ermsystem.erm.entity.DrugCurseChart;
import com.ermsystem.erm.entity.Patient;
import com.ermsystem.erm.exception.BadRequestException;
import com.ermsystem.erm.exception.ResourceNotFoundException;
import com.ermsystem.erm.repository.DrugCurseChartRepository;
import com.ermsystem.erm.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DrugCurseChartService {

    private final DrugCurseChartRepository chartRepository;
    private final PatientRepository patientRepository;
    private final ActivityLogService logService;

    /**
     * Create a drug course chart entry for a patient identified by mrn.
     */
    @Transactional
    public DrugCurseChartResponse createForPatient(String patientMrn, DrugCurseChartRequest request) {
        Patient patient = patientRepository.findByMrn(patientMrn)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with MRN: " + patientMrn));

        if (request.getMedication() == null || request.getMedication().isBlank()) {
            throw new BadRequestException("Medication name must be provided");
        }

        DrugCurseChart entity = DrugCurseChart.builder()
                .medication(request.getMedication().trim())
                .dose(request.getDose() != null ? request.getDose().trim() : null)
                .route(request.getRoute() != null ? request.getRoute().trim() : null)
                .time(request.getTime() != null ? request.getTime() : LocalDateTime.now())
                .administeredby(request.getAdministeredby() != null ? request.getAdministeredby().trim() : null)
                .patient(patient)
                .build();

        DrugCurseChart saved = chartRepository.save(entity);

        logService.log("DRUG_CHAT", patientMrn,
                "Created Drug Course Chat for Patient: " + patient.getFirstName() + " " + patient.getLastName());
        return toResponse(saved);
    }

    /**
     * Update an existing drug course chart entry for a patient (enforces ownership).
     */
    @Transactional
    public DrugCurseChartResponse updateForPatient(String patientMrn, Integer chartId, DrugCurseChartRequest request) {
        DrugCurseChart entity = chartRepository.findByIdAndPatient_Mrn(chartId, patientMrn)
                .orElseThrow(() -> new ResourceNotFoundException("DrugCurseChart not found for id and patient MRN"));

        if (request.getMedication() != null) {
            if (request.getMedication().isBlank()) {
                throw new BadRequestException("Medication name cannot be blank");
            }
            entity.setMedication(request.getMedication().trim());
        }

        if (request.getDose() != null) entity.setDose(request.getDose().trim());
        if (request.getRoute() != null) entity.setRoute(request.getRoute().trim());
        if (request.getTime() != null) entity.setTime(request.getTime());
        if (request.getAdministeredby() != null) entity.setAdministeredby(request.getAdministeredby().trim());

        DrugCurseChart updated = chartRepository.save(entity);

        logService.log("UPDATE_DRUG_CHAT", patientMrn,
                "Updated Drug Course Chat for Patient");

        return toResponse(updated);
    }

    /**
     * List all drug course chart entries for a patient MRN.
     */
    @Transactional(readOnly = true)
    public List<DrugCurseChartResponse> listForPatient(String patientMrn) {
        // ensure patient exists
        patientRepository.findByMrn(patientMrn)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with MRN: " + patientMrn));

        return chartRepository.findByPatient_Mrn(patientMrn)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    /**
     * Delete a chart entry for a given patient MRN and entry id (ownership enforced).
     */
    @Transactional
    public void deleteForPatient(String patientMrn, Integer chartId) {
        DrugCurseChart entry = chartRepository.findByIdAndPatient_Mrn(chartId, patientMrn)
                .orElseThrow(() -> new ResourceNotFoundException("DrugCurseChart not found for id and patient MRN"));

        chartRepository.delete(entry);
    }

    private DrugCurseChartResponse toResponse(DrugCurseChart e) {
        return new DrugCurseChartResponse(
                e.getId(),
                e.getMedication(),
                e.getDose(),
                e.getRoute(),
                e.getTime(),
                e.getAdministeredby(),
                e.getPatient() != null ? e.getPatient().getMrn() : null
        );
    }
}
