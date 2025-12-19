package com.ermsystem.erm.service;

import com.ermsystem.erm.dto.DeactivatedPatientDto;
import com.ermsystem.erm.entity.Admission;
import com.ermsystem.erm.entity.CheckIn;
import com.ermsystem.erm.entity.Patient;
import com.ermsystem.erm.enums.Action;
import com.ermsystem.erm.repository.AdmissionRepository;
import com.ermsystem.erm.repository.CheckInRepository;
import com.ermsystem.erm.repository.PatientRepository;
import com.ermsystem.erm.service.DeactivatedPatientService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class DeactivatedPatientServiceImpl implements DeactivatedPatientService {

    private final PatientRepository patientRepository;
    private final AdmissionRepository admissionRepository;
    private final CheckInRepository checkInRepository;
    private final ActivityLogService logService;

    public DeactivatedPatientServiceImpl(PatientRepository patientRepository,
                                         AdmissionRepository admissionRepository,
                                         CheckInRepository checkInRepository, ActivityLogService logService) {
        this.patientRepository = patientRepository;
        this.admissionRepository = admissionRepository;
        this.checkInRepository = checkInRepository;
        this.logService = logService;
    }

    @Override
    @Transactional(readOnly = true)
    public List<DeactivatedPatientDto> getAllDeactivatedPatients() {
        List<Patient> deactivated = patientRepository.findByAction(Action.DEACTIVATED);

        List<DeactivatedPatientDto> result = new ArrayList<>(deactivated.size());

        for (Patient p : deactivated) {
            String mrn = p.getMrn();
            String first = p.getFirstName() == null ? "" : p.getFirstName();
            String last = p.getLastName() == null ? "" : p.getLastName();
            String name = (first + " " + last).trim();
            String gender = p.getSex();
            Integer age = p.getDateOfBirth() != null ? Period.between(p.getDateOfBirth(), LocalDate.now()).getYears() : null;

            String insurance = null;
            try {
                if (p.getInsuranceProvider() != null) insurance = p.getInsuranceProvider().name();
            } catch (Exception ignored) {}

            LocalDateTime patientLastUpdatedAt = p.getLastUpdateAt();

            // Admission snapshot: fetch latest admission for this MRN if exists
            LocalDateTime admissionDate = null;
            Long lengthOfStay = null;
            String admissionWard = null;
            if (StringUtils.hasText(mrn)) {
                Optional<Admission> admOpt = admissionRepository.findTopByMrnOrderByAdmissionDateDesc(mrn);
                if (admOpt.isPresent()) {
                    Admission adm = admOpt.get();
                    admissionDate = adm.getAdmissionDate();
                    lengthOfStay = adm.getLengthOfStayDays();
                    admissionWard = adm.getAdmittedWard();
                }
            }

            // CheckIn snapshot: latest checkin by MRN
            LocalDate lastDateCheckinAt = null;
            LocalTime lastTimeCheckinAt = null;
            String checkinText = null;
            if (StringUtils.hasText(mrn)) {
                Optional<CheckIn> ciOpt = checkInRepository.findTopByMrnOrderByLastDateCheckinAtDesc(mrn);
                if (ciOpt.isPresent()) {
                    CheckIn ci = ciOpt.get();
                    lastDateCheckinAt = ci.getLastDateCheckinAt();
                    lastTimeCheckinAt = ci.getLastTimeCheckinAt();
                    checkinText = "Check in";
                }
            }

            DeactivatedPatientDto dto = DeactivatedPatientDto.builder()
                    .mrn(mrn)
                    .name(name)
                    .gender(gender)
                    .insurance(insurance)
                    .age(age)
                    .admissionDate(admissionDate)
                    .admissionLengthOfStayDays(lengthOfStay)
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

    @Override
    public boolean reactivatePatientByMrn(String mrn, String performedBy) {
        if (!StringUtils.hasText(mrn)) return false;

        Optional<Patient> opt = patientRepository.findByMrn(mrn);
        if (opt.isEmpty()) return false;

        Patient p = opt.get();
        // change action to ACTIVE and update audit field if present
        p.setAction(Action.ACTIVE);
        // update lastUpdateAt if you want to record
        p.setLastUpdateAt(LocalDateTime.now());

        // optional: set modifiedBy field if your Patient has it (not shown in pasted code)
        // e.g. p.setModifiedBy(performedBy);

        patientRepository.save(p);

        logService.log("REACTIVATE_PATIENT", mrn,
                "Reactivate Patient: " + p.getFirstName() + " " + p.getLastName());

        return true;
    }
}
