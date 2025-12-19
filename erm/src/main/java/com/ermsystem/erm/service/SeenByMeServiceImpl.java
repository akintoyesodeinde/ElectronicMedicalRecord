package com.ermsystem.erm.service;

import com.ermsystem.erm.dto.SeenByMeDto;
import com.ermsystem.erm.entity.*;
import com.ermsystem.erm.repository.AdmissionRepository;
import com.ermsystem.erm.repository.CheckInRepository;
import com.ermsystem.erm.repository.EncounterRepository;
import com.ermsystem.erm.repository.PatientRepository;
import com.ermsystem.erm.service.AuthService;
import com.ermsystem.erm.service.SeenByMeService;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Implementation that returns ALL patients seen by the authenticated user.
 */
@Service
@Transactional(readOnly = true)
public class SeenByMeServiceImpl implements SeenByMeService {

    private final EncounterRepository encounterRepository;
    private final AdmissionRepository admissionRepository;
    private final CheckInRepository checkInRepository;
    private final PatientRepository patientRepository;
    private final AuthService authService;

    // use a very old threshold so provider-aware JPQL queries return "all" matches
    private static final LocalDateTime VERY_OLD = LocalDateTime.of(1970,1,1,0,0);

    public SeenByMeServiceImpl(EncounterRepository encounterRepository,
                               AdmissionRepository admissionRepository,
                               CheckInRepository checkInRepository,
                               PatientRepository patientRepository,
                               AuthService authService) {
        this.encounterRepository = encounterRepository;
        this.admissionRepository = admissionRepository;
        this.checkInRepository = checkInRepository;
        this.patientRepository = patientRepository;
        this.authService = authService;
    }

    @Override
    public List<SeenByMeDto> getPatientsSeenByAuthenticatedUser(Authentication authentication) {
        User user = authService.getCurrentUserFromAuthentication(authentication);
        if (user == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "No authenticated user");
        }

        List<Encounter> encounters = new ArrayList<>();


        // 4) final fallback: fetch all latest encounters and filter by providerName equals user.getName()
        if (encounters.isEmpty()) {
            List<Encounter> allLatest = encounterRepository.findLatestEncounterPerPatientSince(VERY_OLD);
            String uname = user.getName() != null ? user.getName().trim() : null;
            for (Encounter e : allLatest) {
                if (uname != null && uname.equals(e.getProviderName())) {
                    encounters.add(e);
                }
            }
        }

        // Build DTOs for all matched encounters (one-per-patient latest)
        List<SeenByMeDto> out = new ArrayList<>(encounters.size());
        for (Encounter enc : encounters) {
            Patient patient = enc.getPatient();
            if (patient == null) continue;

            String mrn = patient.getMrn();
            String first = patient.getFirstName() == null ? "" : patient.getFirstName();
            String last = patient.getLastName() == null ? "" : patient.getLastName();
            String fullName = (first + " " + last).trim();
            String gender = patient.getSex();
            Integer age = (patient.getDateOfBirth() == null) ? null : Period.between(patient.getDateOfBirth(), LocalDate.now()).getYears();

            String insurance = null;
            try {
                if (patient.getInsuranceProvider() != null) insurance = patient.getInsuranceProvider().name();
            } catch (Exception ignored) {}

            LocalDateTime lastEncounterDate = enc.getEncounterDate();

            // admission snapshot
            LocalDateTime admissionDate = null;
            Long admissionLengthOfStay = null;
            String admissionWard = null;
            if (mrn != null) {
                Optional<Admission> adm = admissionRepository.findTopByMrnOrderByAdmissionDateDesc(mrn);
                if (adm.isPresent()) {
                    admissionDate = adm.get().getAdmissionDate();
                    admissionLengthOfStay = adm.get().getLengthOfStayDays();
                    admissionWard = adm.get().getAdmittedWard();
                }
            }

            // checkin snapshot
            LocalDate lastDateCheckinAt = null;
            LocalTime lastTimeCheckinAt = null;
            String checkinText = null;
            if (mrn != null) {
                Optional<CheckIn> ciOpt = checkInRepository.findTopByMrnOrderByLastDateCheckinAtDesc(mrn);
                if (ciOpt.isPresent()) {
                    CheckIn ci = ciOpt.get();
                    lastDateCheckinAt = ci.getLastDateCheckinAt();
                    lastTimeCheckinAt = ci.getLastTimeCheckinAt();
                    checkinText = "Check in";
                }
            }

            SeenByMeDto dto = SeenByMeDto.builder()
                    .name(fullName)
                    .mrn(mrn)
                    .gender(gender)
                    .insurance(insurance)
                    .age(age)
                    .lastTimeCheckinAt(lastTimeCheckinAt)
                    .checkinText(checkinText)
                    .admissionDate(admissionDate)
                    .patientLastUpdatedAt(patient.getLastUpdateAt())
                    .admissionWard(admissionWard)
                    .lastEncounterDate(lastEncounterDate)
                    .build();

            out.add(dto);
        }

        return out;
    }
}
