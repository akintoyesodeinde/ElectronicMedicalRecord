package com.ermsystem.erm.service;

import com.ermsystem.erm.dto.ProgressNoteRequest;
import com.ermsystem.erm.dto.ProgressNoteResponse;
import com.ermsystem.erm.entity.ProgressNote;
import com.ermsystem.erm.exception.ResourceNotFoundException;
import com.ermsystem.erm.mapper.ProgressNoteMapper;
import com.ermsystem.erm.repository.AdmissionRepository;
import com.ermsystem.erm.repository.PatientRepository;
import com.ermsystem.erm.repository.ProgressNoteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;




@Service
@RequiredArgsConstructor
public class ProgressNoteService {

    private final ProgressNoteRepository repo;
    private final PatientRepository patientRepository;
    private final AdmissionRepository admissionRepository;
    private final ActivityLogService logService;
    private final ProgressNoteMapper mapper;

    @Transactional
    public ProgressNoteResponse addProgressNote(String mrn, ProgressNoteRequest req) {
        var patient = patientRepository.findByMrn(mrn)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found " + mrn));

        var adm = admissionRepository.findByMrn(mrn).orElse(null);

        ProgressNote note = mapper.toEntity(req);
        note.setMrn(mrn);
        note.setPatient(patient);
        note.setAdmission(adm);
        note.setCreatedAt(LocalDateTime.now());

        var saved = repo.save(note);

        logService.log("ADD_PROGRESS_NOTE",
                mrn, "Added Progress Note for Patient: " + patient.getFirstName() + " " + patient.getLastName());


        return mapper.toDto(saved);
    }

    @Transactional(readOnly = true)
    public List<ProgressNoteResponse> listProgressNotes(String mrn) {
        return repo.findByMrnOrderByCreatedAtDesc(mrn)
                .stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }
}
