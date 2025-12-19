package com.ermsystem.erm.service;

import com.ermsystem.erm.dto.InpatientDto;
import com.ermsystem.erm.entity.Admission;
import com.ermsystem.erm.entity.CheckIn;
import com.ermsystem.erm.entity.Patient;
import com.ermsystem.erm.enums.AdmissionStatus;
import com.ermsystem.erm.repository.AdmissionRepository;
import com.ermsystem.erm.repository.CheckInRepository;
import com.ermsystem.erm.repository.PatientRepository;
import com.ermsystem.erm.service.InpatientService;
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
@Transactional(readOnly = true)
public class InpatientServiceImpl implements InpatientService {

    private final AdmissionRepository admissionRepository;
    private final PatientRepository patientRepository;
    private final CheckInRepository checkInRepository;

    public InpatientServiceImpl(AdmissionRepository admissionRepository,
                                PatientRepository patientRepository,
                                CheckInRepository checkInRepository) {
        this.admissionRepository = admissionRepository;
        this.patientRepository = patientRepository;
        this.checkInRepository = checkInRepository;
    }

    @Override
    public List<InpatientDto> getAllInpatients() {
        // 1) fetch admissions with status ADMITTED
        List<Admission> admissions = admissionRepository.findByStatus(AdmissionStatus.ADMITTED);

        List<InpatientDto> out = new ArrayList<>(admissions.size());

        // 2) imperative mapping loop
        for (Admission adm : admissions) {
            // get patient (prefer the linked patient entity)
            Patient patient = adm.getPatient();
            if (patient == null) {
                // try fallback: find by mrn if provided on admission
                String mrnFromAdm = adm.getMrn();
                if (StringUtils.hasText(mrnFromAdm)) {
                    patient = patientRepository.findByMrn(mrnFromAdm).orElse(null);
                }
            }

            String mrn = patient != null ? patient.getMrn() : adm.getMrn();
            String name = null;
            String gender = null;
            Integer age = null;
            String insurance = null;
            LocalDateTime patientLastUpdatedAt = null;

            if (patient != null) {
                String first = patient.getFirstName() == null ? "" : patient.getFirstName();
                String last = patient.getLastName() == null ? "" : patient.getLastName();
                name = (first + " " + last).trim();

                gender = patient.getSex();

                if (patient.getDateOfBirth() != null) {
                    age = Period.between(patient.getDateOfBirth(), LocalDate.now()).getYears();
                }

                // embedded Insurance may be null — defensively attempt to read provider
                try {
                    if (patient.getInsuranceProvider() != null) {
                        insurance = patient.getInsuranceProvider().name();
                    }
                } catch (Exception ignored) {}

                patientLastUpdatedAt = patient.getLastUpdateAt();
            }

            // admission snapshot
            LocalDateTime admissionDate = adm.getAdmissionDate();
            Long lengthOfStay = adm.getLengthOfStayDays();
            String admissionWard = adm.getAdmittedWard();

            // checkin snapshot (latest checkin row for this MRN)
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

            InpatientDto dto = InpatientDto.builder()
                    .mrn(mrn)
                    .name(name)
                    .gender(gender)
                    .insurance(insurance)
                    .age(age)
                    .admissionDate(admissionDate)
                    .lengthOfStayDays(lengthOfStay)
                    .admissionWard(admissionWard)
                    .patientLastUpdatedAt(patientLastUpdatedAt)
                    .lastDateCheckinAt(lastDateCheckinAt)
                    .lastTimeCheckinAt(lastTimeCheckinAt)
                    .checkinText(checkinText)
                    .build();

            out.add(dto);
        }

        return out;
    }
}
