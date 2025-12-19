package com.ermsystem.erm.service;

import com.ermsystem.erm.dto.RecentlySeenPatientDto;
import com.ermsystem.erm.entity.Admission;
import com.ermsystem.erm.entity.CheckIn;
import com.ermsystem.erm.entity.Encounter;
import com.ermsystem.erm.entity.Patient;
import com.ermsystem.erm.repository.AdmissionRepository;
import com.ermsystem.erm.repository.CheckInRepository;
import com.ermsystem.erm.repository.EncounterRepository;
import com.ermsystem.erm.repository.PatientRepository;
import com.ermsystem.erm.service.RecentlySeenService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class RecentlySeenServiceImpl implements RecentlySeenService {

    private final EncounterRepository encounterRepository;
    private final AdmissionRepository admissionRepository;
    private final CheckInRepository checkInRepository;
    private final PatientRepository patientRepository;

    public RecentlySeenServiceImpl(EncounterRepository encounterRepository,
                                   AdmissionRepository admissionRepository,
                                   CheckInRepository checkInRepository,
                                   PatientRepository patientRepository) {
        this.encounterRepository = encounterRepository;
        this.admissionRepository = admissionRepository;
        this.checkInRepository = checkInRepository;
        this.patientRepository = patientRepository;
    }

    @Override
    public List<RecentlySeenPatientDto> getRecentlySeenPatients(int lastDays) {
        int days = lastDays <= 0 ? 3 : lastDays;
        LocalDateTime threshold = LocalDateTime.now().minusDays(days);

        // 1) get latest encounter per patient whose latest encounter is >= threshold
        List<Encounter> latestEncounters = encounterRepository.findLatestEncounterPerPatientSince(threshold);

        List<RecentlySeenPatientDto> result = new ArrayList<>(latestEncounters.size());

        // 2) for each encounter build DTO (imperative loop)
        for (Encounter enc : latestEncounters) {
            Patient patient = enc.getPatient();
            String mrn = (patient != null) ? patient.getMrn() : null;
            String name = null;
            String gender = null;
            String insurance = null;
            Integer age = null;
            LocalDateTime patientLastUpdatedAt = null;

            if (patient != null) {
                String fn = patient.getFirstName() == null ? "" : patient.getFirstName();
                String ln = patient.getLastName() == null ? "" : patient.getLastName();
                name = (fn + " " + ln).trim();
                gender = patient.getSex();
                if (patient.getInsuranceProvider() != null) {
                    // adapt field name if your embedded Insurance has different getter
                    try {
                        insurance = patient.getInsuranceProvider().name();
                    } catch (Exception ex) {
                        insurance = null;
                    }
                }
                if (patient.getDateOfBirth() != null) {
                    age = Period.between(patient.getDateOfBirth(), LocalDate.now()).getYears();
                }
                patientLastUpdatedAt = patient.getLastUpdateAt();
            }

            // admission snapshot
            LocalDateTime admissionDate = null;
            Long admissionLengthOfStayDays = null;
            String admissionWard = null;
            if (mrn != null) {
                Optional<Admission> admOpt = admissionRepository.findTopByMrnOrderByAdmissionDateDesc(mrn);
                if (admOpt.isPresent()) {
                    Admission adm = admOpt.get();
                    admissionDate = adm.getAdmissionDate();
                    admissionLengthOfStayDays = adm.getLengthOfStayDays();
                    admissionWard = adm.getAdmittedWard();
                }
            }

            // check-in snapshot (latest by mrn)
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

            RecentlySeenPatientDto dto = RecentlySeenPatientDto.builder()
                    .mrn(mrn)
                    .name(name)
                    .gender(gender)
                    .insurance(insurance)
                    .age(age)
                    .lastEncounterDate(enc.getEncounterDate())
                    .admissionDate(admissionDate)
                    .admissionLengthOfStayDays(admissionLengthOfStayDays)
                    .admissionWard(admissionWard)
                    .patientLastUpdatedAt(patientLastUpdatedAt)
                    .lastDateCheckinAt(lastDateCheckinAt)
                    .lastTimeCheckinAt(lastTimeCheckinAt)
                    .checkinText(checkinText)
                    .build();

            result.add(dto);
        }

        return result;
    }
}
