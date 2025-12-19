package com.ermsystem.erm.service;

import com.ermsystem.erm.dto.EncounterDTO;
import com.ermsystem.erm.entity.Encounter;
import com.ermsystem.erm.entity.Patient;
import com.ermsystem.erm.entity.Visit;
import com.ermsystem.erm.enums.EncounterStatus;
import com.ermsystem.erm.enums.EncounterType;
import com.ermsystem.erm.enums.VisitStatus;
import com.ermsystem.erm.exception.BadRequestException;
import com.ermsystem.erm.exception.ResourceNotFoundException;
import com.ermsystem.erm.mapper.EncounterMapper;
import com.ermsystem.erm.repository.EncounterRepository;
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
public class EncounterService {

    private final EncounterRepository encounterRepository;
    private final PatientRepository patientRepository;
    private final VisitRepository visitRepository;
    private final ActivityLogService logService;
    private final EncounterMapper mapper;

    /**
     * Create an encounter for patient (mrn). Uses patient.patientStatus to set encounterType.
     * If there is an open visit (visit.endTime == null), attaches to it; otherwise creates a Visit.
     */
    public EncounterDTO createForPatient(String mrn, EncounterDTO requestDto, String createdBy) {
        Patient patient = patientRepository.findByMrn(mrn)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found: " + mrn));

        // determine encounter type from patientStatus
        EncounterType type = EncounterType.fromPatientType(patient.getPatientType());

        // create or attach visit
        Visit visit = visitRepository.findTopByPatientMrnAndEndTimeIsNullOrderByStartTimeDesc(mrn)
                .orElseGet(() -> {
                    Visit v = Visit.builder()
                            .patient(patient)
                            .soapNote(requestDto.soapNote())
                            .visitType(type.name())
                            .startTime(LocalDateTime.now())
                            .status(VisitStatus.INITIAL)
                            .build();
                    return visitRepository.save(v);
                });

        Encounter e = mapper.toEntity(requestDto);
        e.setPatient(patient);
        e.setVisit(visit);
        e.setEncounterType(type);
        e.setEncounterDate(requestDto.encounterDate() == null ? LocalDateTime.now() : requestDto.encounterDate());
        e.setStatus(EncounterStatus.REGISTERED);

        // optional: annotate provider createdBy into notes or providerName
        if (e.getProviderName() == null && createdBy != null) {
            e.setProviderName(createdBy);
        }

        Encounter saved = encounterRepository.save(e);

        logService.log("CREATE_ENCOUNTER", mrn,
                "Encounter created: Patient seen by " + requestDto.providerName());


        logService.log("CREATE_VITALS", mrn,
                "Vitals recorded, Vitals recorded at encounter");


        return mapper.toDto(saved);
    }

    public List<EncounterDTO> listForPatient(String mrn) {
        patientRepository.findByMrn(mrn).orElseThrow(() -> new ResourceNotFoundException("Patient not found: " + mrn));
        return encounterRepository.findByPatientMrn(mrn).stream().map(mapper::toDto).toList();
    }

    /**
     * Transition status with validation of allowed transitions.
     */
    public EncounterDTO transitionStatus(Long encounterId, EncounterStatus targetStatus, String performedBy) {
        Encounter e = encounterRepository.findById(encounterId)
                .orElseThrow(() -> new ResourceNotFoundException("Encounter not found: " + encounterId));

        EncounterStatus current = e.getStatus();
        if (current == null) current = EncounterStatus.REGISTERED;

        // validate allowed transitions: REGISTERED -> IN_PROGRESS -> DISCHARGED -> CLOSED
        boolean ok = switch (current) {
            case REGISTERED -> targetStatus == EncounterStatus.IN_PROGRESS || targetStatus == EncounterStatus.CLOSED;
            case IN_PROGRESS -> targetStatus == EncounterStatus.DISCHARGED || targetStatus == EncounterStatus.CLOSED;
            case DISCHARGED -> targetStatus == EncounterStatus.CLOSED || targetStatus == EncounterStatus.IN_PROGRESS;
            case CLOSED -> false; // terminal
        };

        if (!ok) {
            throw new BadRequestException("Invalid transition from " + current + " to " + targetStatus);
        }

        e.setStatus(targetStatus);

        // if marking DISCHARGED or CLOSED, optionally set visit.stopTime when last encounter discharged
        if (targetStatus == EncounterStatus.DISCHARGED || targetStatus == EncounterStatus.CLOSED) {
            Visit visit = e.getVisit();
            if (visit != null) {
                // if all encounters in this visit are terminal, close visit
                var allEncounters = encounterRepository.findByVisitId(visit.getId());
                boolean anyActive = allEncounters.stream().anyMatch(enc ->
                        enc.getStatus() == null || enc.getStatus() == EncounterStatus.REGISTERED || enc.getStatus() == EncounterStatus.IN_PROGRESS
                );
                if (!anyActive) {
                    visit.setEndTime(LocalDateTime.now());
                    visit.setStatus(VisitStatus.CLOSED);
                    visitRepository.save(visit);
                }
            }
        }

        // optional: record performedBy in providerName or audit table (not shown here)
        if (performedBy != null) e.setProviderName(performedBy);

        Encounter saved = encounterRepository.save(e);
        return mapper.toDto(saved);
    }

    public void deleteEncounter(Long id) {
        Encounter e = encounterRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Encounter not found"));
        encounterRepository.delete(e);
    }
}
