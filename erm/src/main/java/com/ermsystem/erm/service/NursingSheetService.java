package com.ermsystem.erm.service;

import com.ermsystem.erm.dto.NursingSheetDTO;
import com.ermsystem.erm.entity.NursingSheet;
import com.ermsystem.erm.entity.Patient;
import com.ermsystem.erm.exception.ResourceNotFoundException;
import com.ermsystem.erm.mapper.NursingSheetsMapper;
import com.ermsystem.erm.repository.NursingSheetRepository;
import com.ermsystem.erm.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;



@Service
@RequiredArgsConstructor
@Transactional
public class NursingSheetService {

    private final NursingSheetRepository nursingSheetRepository;
    private final PatientRepository patientRepository;
    private final ActivityLogService logService;
    private final NursingSheetsMapper mapper;

    public NursingSheetDTO create(String mrn, NursingSheetDTO dto, String recordedBy) {

        NursingSheet sheet = mapper.toEntity(dto);
        sheet.setMrn(mrn);

        Patient p = patientRepository.findByMrn(mrn)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with MRN: " + mrn));


        // Attach patient by ID or MRN
        if (dto.getPatientId() != null) {
            Patient patient = patientRepository.findById(dto.getPatientId())
                    .orElseThrow(() -> new IllegalArgumentException("Patient not found with id: " + dto.getPatientId()));
            sheet.setPatient(patient);
            sheet.setMrn(patient.getMrn()); // ensure MRN is consistent
        } else {
            // optional: find patient by MRN
            patientRepository.findByMrn(mrn).ifPresent(sheet::setPatient);
        }

        sheet.setRecordedAt(dto.getRecordedAt() == null ? LocalDateTime.now() : dto.getRecordedAt());
        if (sheet.getNurseName() == null && recordedBy != null) {
            sheet.setNurseName(recordedBy);
        }

        NursingSheet saved = nursingSheetRepository.save(sheet);

        logService.log("CREATE_NURSING_SHEET",
                mrn, "Created Nursing Sheet for Patient: " + p.getFirstName() + " " + p.getLastName());

        return mapper.toDto(saved);
    }

    public List<NursingSheetDTO> getAllByMrn(String mrn) {
        return nursingSheetRepository.findByMrnOrderByRecordedAtDesc(mrn)
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    public NursingSheetDTO getLatestByMrn(String mrn) {
        return nursingSheetRepository.findTopByMrnOrderByRecordedAtDesc(mrn)
                .map(mapper::toDto)
                .orElse(null);
    }

    public NursingSheetDTO update(Long id, NursingSheetDTO dto, String updatedBy) {

        NursingSheet existing = nursingSheetRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("NursingSheet not found: " + id));

        Patient p = patientRepository.findById(existing.getPatient().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found:"));


        if (dto.getNurseName() != null) existing.setNurseName(dto.getNurseName());
        if (dto.getShift() != null) existing.setShift(dto.getShift());
        if (dto.getVitalSummary() != null) existing.setVitalSummary(dto.getVitalSummary());
        if (dto.getNotes() != null) existing.setNotes(dto.getNotes());
        if (dto.getObservations() != null) existing.setObservations(dto.getObservations());
        existing.setRecordedAt(dto.getRecordedAt() == null ? LocalDateTime.now() : dto.getRecordedAt());

        if (dto.getPatientId() != null) {
            Patient patient = patientRepository.findById(dto.getPatientId())
                    .orElseThrow(() -> new IllegalArgumentException("Patient not found with id: " + dto.getPatientId()));
            existing.setPatient(patient);
            existing.setMrn(patient.getMrn());
        }

        NursingSheet saved = nursingSheetRepository.save(existing);

        logService.log("UPDATE_NURSING_SHEET",
                p.getMrn(), "Updated Nursing Sheet for Patient");

        return mapper.toDto(saved);
    }

    public void delete(Long id) {
        nursingSheetRepository.deleteById(id);
    }


}
