package com.ermsystem.erm.service;

import com.ermsystem.erm.dto.PastMedicalHistoryDTO;
import com.ermsystem.erm.entity.PastMedicalHistory;
import com.ermsystem.erm.entity.Patient;
import com.ermsystem.erm.exception.NotFoundException;
import com.ermsystem.erm.mapper.PastMedicalHistoryMapper;
import com.ermsystem.erm.repository.PastMedicalHistoryRepository;
import com.ermsystem.erm.repository.PatientRepository;
import com.ermsystem.erm.repository.VisitRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;



@Service
@RequiredArgsConstructor
@Transactional
public class PastMedicalHistoryService {

    private final PastMedicalHistoryRepository repo;
    private final PatientRepository patientRepository;
    private final VisitRepository visitRepository;
    private final ActivityLogService logService;
    private final PastMedicalHistoryMapper mapper;

    /**
     * Create a new past medical history record for a patient referenced by MRN.
     * clinicalStatus is forced to HISTORY_OF.
     */
    public PastMedicalHistoryDTO create(String patientMrn, PastMedicalHistoryDTO dto, String recordedBy) {
        Patient patient = patientRepository.findByMrn(patientMrn)
                .orElseThrow(() -> new NotFoundException("Patient not found: " + patientMrn));

        PastMedicalHistory entity = mapper.toEntity(dto);
        entity.setPatient(patient);
        entity.setClinicalStatus(entity.getClinicalStatus() == null ?
                com.ermsystem.erm.enums.ConditionClinicalStatus.HISTORY_OF : entity.getClinicalStatus());

        if (dto.visitId() != null) {
            // Fetch visit safely; if not found, just leave it null
            visitRepository.findById(dto.visitId()).ifPresent(entity::setVisit);
        }

        entity.setRecordedBy(recordedBy);
        entity.setRecordedAt(LocalDateTime.now());

        PastMedicalHistory saved = repo.save(entity);

        logService.log("CREATE_PAST_MEDICAL_HISTORY",
                patientMrn, "Created Past Medical History Sheet for Patient: " + patient.getFirstName() + " " + patient.getLastName());


        return mapper.toDto(saved);
    }

    /**
     * Fetch all PMH records for patient MRN
     */
    @Transactional(readOnly = true)
    public List<PastMedicalHistoryDTO> getByPatientMrn(String patientMrn) {
        Patient patient = patientRepository.findByMrn(patientMrn)
                .orElseThrow(() -> new NotFoundException("Patient not found: " + patientMrn));
        return repo.findByPatient(patient).stream().map(mapper::toDto).toList();
    }

    /**
     * Update a PMH record. Keeps clinicalStatus as HISTORY_OF (you asked that PMH -> HISTORY_OF)
     */
    public PastMedicalHistoryDTO update(Long id, PastMedicalHistoryDTO dto, String updatedBy) {
        PastMedicalHistory existing = repo.findById(id)
                .orElseThrow(() -> new NotFoundException("PastMedicalHistory not found: " + id));

        if (dto.conditionName() != null) existing.setConditionName(dto.conditionName());
        if (dto.additionalDetail() != null) existing.setAdditionalDetail(dto.additionalDetail());
        if (dto.onsetDate() != null) existing.setOnsetDate(dto.onsetDate());
        if (dto.endDate() != null) existing.setEndDate(dto.endDate());

        // always keep clinicalStatus as HISTORY_OF
        existing.setClinicalStatus(com.ermsystem.erm.enums.ConditionClinicalStatus.HISTORY_OF);

        // Safe visit update: set only if exists, otherwise leave null
        if (dto.visitId() != null) {
            visitRepository.findById(dto.visitId()).ifPresent(existing::setVisit);
        } else {
            existing.setVisit(null); // explicitly allow nulling the visit
        }

        existing.setRecordedBy(updatedBy);
        existing.setRecordedAt(LocalDateTime.now());

        PastMedicalHistory saved = repo.save(existing);

        return mapper.toDto(saved);
    }
}
