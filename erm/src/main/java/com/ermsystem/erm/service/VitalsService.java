package com.ermsystem.erm.service;

import com.ermsystem.erm.dto.VitalsDTO;
import com.ermsystem.erm.entity.Patient;
import com.ermsystem.erm.entity.Vitals;
import com.ermsystem.erm.exception.ResourceNotFoundException;
import com.ermsystem.erm.mapper.VitalsMapper;
import com.ermsystem.erm.repository.PatientRepository;
import com.ermsystem.erm.repository.VitalsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;




@Service
@RequiredArgsConstructor
public class VitalsService {
    private final VitalsRepository vitalsRepository;
    private final VitalsMapper vitalsMapper;
    private final ActivityLogService logService;
    private final PatientRepository patientRepository;

    public VitalsDTO createVitals(VitalsDTO dto,String mrn) {

        Patient patient = patientRepository.findByMrn(mrn)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with MRN: " + mrn));


        Vitals vitals = vitalsMapper.toEntity(dto);
        vitals.setMrn(mrn);
        vitals.setPatient(patient);
        vitals.setRecordedAt(java.time.LocalDateTime.now());

        Vitals saved = vitalsRepository.save(vitals);

        logService.log("CREATE_VITALS", mrn,
                "Created Vitals for Patient: " + patient.getFirstName() + " " + patient.getLastName());




































        return vitalsMapper.toDto(saved);
    }



    public List<VitalsDTO> getAllVitals(String mrn) {
        return vitalsRepository.findByMrn(mrn)
                .stream()
                .map(vitalsMapper::toDto)
                .collect(Collectors.toList());
    }

    public VitalsDTO getLatestVitals(String mrn) {
        return vitalsRepository.findLatestByMrn(mrn)
                .map(vitalsMapper::toDto)
                .orElse(null);
    }

    public void deleteVitals(Long id) {
        vitalsRepository.deleteById(id);
    }

    public VitalsDTO updateVitals(Long id, VitalsDTO dto) {
        return vitalsRepository.findById(id)
                .map(existing -> {
                    existing.setTemperature(dto.getTemperature());
                    existing.setPulse(dto.getPulse());
                    existing.setRespiratoryRate(dto.getRespiratoryRate());
                    existing.setBloodPressure(dto.getBloodPressure());
                    existing.setHeartRate(dto.getHeartRate());
                    existing.setBmi(dto.getBmi());
                    existing.setHeight(dto.getHeight());
                    existing.setWeight(dto.getWeight());
                    existing.setBodySurfaceArea(dto.getBodySurfaceArea());
                    existing.setRecordedAt(java.time.LocalDateTime.now());
                    return vitalsMapper.toDto(vitalsRepository.save(existing));
                }).orElseThrow(() -> new RuntimeException("Vitals not found"));
    }
}


