package com.ermsystem.erm.service;

import com.ermsystem.erm.dto.VisitDTO;
import com.ermsystem.erm.entity.Encounter;
import com.ermsystem.erm.entity.Patient;
import com.ermsystem.erm.entity.Visit;
import com.ermsystem.erm.enums.EncounterStatus;
import com.ermsystem.erm.enums.EncounterType;
import com.ermsystem.erm.enums.VisitStatus;
import com.ermsystem.erm.exception.NotFoundException;
import com.ermsystem.erm.mapper.VisitMapper;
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
public class VisitService {

    private final EncounterRepository encounterRepository;
    private final VisitRepository visitRepository;
    private final PatientRepository patientRepository;
    private final ActivityLogService logService;
    private final VisitMapper mapper;

    public VisitDTO createVisit(String mrn, VisitDTO requestDto, String createdBy) {
        Patient patient = patientRepository.findByMrn(mrn)
                .orElseThrow(() -> new NotFoundException("Patient not found: " + mrn));

        // FOLLOW-UP path: client provided a visit id -> attach SOAP note to an encounter,
        // mark that visit as FOLLOWUP, and return updated visit.
        if (requestDto.id() != null) {
            // fetch visit
            Visit visit = visitRepository.findById(requestDto.id())
                    .orElseThrow(() -> new NotFoundException("Visit not found: " + requestDto.id()));

            // ensure visit belongs to same patient (safety)
            if (visit.getPatient() == null || !mrn.equals(visit.getPatient().getMrn())) {
                throw new NotFoundException("Visit " + requestDto.id() + " does not belong to patient: " + mrn);
            }

            // mark visit as FOLLOWUP if not already
            visit.setStatus(VisitStatus.FOLLOWUP);
            visit.setVisitType(patient.getPatientType().name());
            visit.setSoapNote(requestDto.soapNote());
            // optionally update endTime/startTime if client sent them (keep unchanged otherwise)
            if (requestDto.startTime() != null) visit.setStartTime(requestDto.startTime());
            if (requestDto.endTime() != null) visit.setEndTime(requestDto.endTime());

            // Persist visit status update
            visit = visitRepository.save(visit);

            // Build Encounter for this follow-up
            Encounter e = Encounter.builder()
                    .patient(patient)
                    .visit(visit)
                    .encounterDate(LocalDateTime.now())
                    .providerName(requestDto.providerName() != null ? requestDto.providerName() :createdBy) // fallback if ne
                    .soapNote(requestDto.soapNote())
                    .status(EncounterStatus.IN_PROGRESS)
                    .encounterType(EncounterType.fromPatientType(patient.getPatientType()))
                    .build();

            Encounter savedEncounter = encounterRepository.save(e);

            // return the updated visit DTO (mapper will include visit fields)
            return mapper.toDto(visitRepository.findById(visit.getId()).orElse(visit));
        }

        // INITIAL visit creation (unchanged behavior)
        Visit visit = mapper.toEntity(requestDto);
        visit.setPatient(patient);
        visit.setStartTime(LocalDateTime.now());
        visit.setStatus(VisitStatus.INITIAL);

        if (visit.getVisitType() == null) {
            visit.setVisitType(
                    patient.getPatientType() != null ?
                            patient.getPatientType().name():
                            EncounterType.OTHER.name());
        }

        Visit saved = visitRepository.save(visit);

        // Build Encounter for this follow-up
        Encounter e = Encounter.builder()
                .patient(patient)
                .visit(visit)
                .encounterDate(LocalDateTime.now())
                .providerName(requestDto.providerName() != null ? requestDto.providerName() :createdBy) // fallback if ne
                .soapNote(requestDto.soapNote())
                .status(EncounterStatus.REGISTERED)
                .encounterType(EncounterType.fromPatientType(patient.getPatientType()))
                .build();

        Encounter savedEncounter = encounterRepository.save(e);

        logService.log("CREATE_ENCOUNTER", mrn,
                "Encounter created: Patient seen by " + requestDto.providerName());


        logService.log("CREATE_VISIT", mrn,
                "Created Visit for Patient: " + patient.getFirstName() + " " + patient.getLastName());



        return mapper.toDto(saved);
    }




    public List<VisitDTO> getVisitsByPatient(String mrn) {
        patientRepository.findByMrn(mrn)
                .orElseThrow(() -> new NotFoundException("Patient not found: " + mrn));
        return visitRepository.findByPatientMrn(mrn).stream().map(mapper::toDto).toList();
    }

    public VisitDTO closeVisit(Long visitId) {
        Visit visit = visitRepository.findById(visitId)
                .orElseThrow(() -> new NotFoundException("Visit not found: " + visitId));

        visit.setEndTime(LocalDateTime.now());
        visit.setStatus(VisitStatus.CLOSED);

        Visit saved = visitRepository.save(visit);
        return mapper.toDto(saved);
    }

    public void deleteVisit(Long id) {
        Visit visit = visitRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Visit not found: " + id));
        visitRepository.delete(visit);
    }
}
