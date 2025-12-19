package com.ermsystem.erm.service;

import com.ermsystem.erm.dto.AntenatalCareDTO;
import com.ermsystem.erm.dto.CreateAntenatalCareRequest;
import com.ermsystem.erm.entity.AntenatalCare;
import com.ermsystem.erm.entity.Patient;
import com.ermsystem.erm.exception.NotFoundException;
import com.ermsystem.erm.mapper.AntenatalCareMapper;
import com.ermsystem.erm.repository.AntenatalCareRepository;
import com.ermsystem.erm.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;



@Service
@RequiredArgsConstructor
public class AntenatalCareService {

    private final AntenatalCareRepository acRepository;
    private final PatientRepository patientRepository;
    private final ActivityLogService logService;
    private final AntenatalCareMapper mapper;

    // ------------------------------
    // CALCULATE AGE
    // ------------------------------
    private int calculateAge(LocalDate dob) {
        if (dob == null) {
            throw new IllegalArgumentException("Patient Date of Birth (DOB) is missing. Please update patient record.");
        }
        return Period.between(dob, LocalDate.now()).getYears();
    }

    // ------------------------------
    // CALCULATE GESTATIONAL AGE
    // ------------------------------
    private String calculateEGA(LocalDate lmp) {
        if (lmp == null) return null;

        Period p = Period.between(lmp, LocalDate.now());
        int totalDays = p.getDays() + p.getMonths() * 30 + p.getYears() * 365;

        int weeks = totalDays / 7;
        int days = totalDays % 7;

        return weeks + " weeks " + days + " days";
    }

    // ------------------------------
    // CALCULATE EXPECTED DATE OF DELIVERY
    // ------------------------------
    private LocalDate calculateEDD(LocalDate lmp) {
        if (lmp == null) return null;
        return lmp.plusMonths(9);
    }

    // ------------------------------
    // CALCULATE ADMISSION DAYS
    // ------------------------------
    private Long calculateAdmissionDays(LocalDateTime admissionDate) {
        if (admissionDate == null) return null;
        return java.time.Duration.between(admissionDate, LocalDateTime.now()).toDays();
    }

    // ------------------------------
    // CREATE RECORD
    // ------------------------------
    public AntenatalCareDTO create(String mrn, CreateAntenatalCareRequest req) {

        Patient patient = patientRepository.findByMrn(mrn)
                .orElseThrow(() -> new NotFoundException("Patient not found: " + mrn));

        // Prevent NullPointerException for missing DOB
        if (patient.getDateOfBirth() == null) {
            throw new IllegalArgumentException(
                    "Patient DOB is missing. Please update patient demographic details before recording antenatal care."
            );
        }

        int age = calculateAge(patient.getDateOfBirth());
        String ega = calculateEGA(req.lmp());
        LocalDate edd = calculateEDD(req.lmp());
        String insurance = (patient.getInsuranceProvider() != null)
                ? patient.getInsuranceProvider().name()
                : null;

        AntenatalCare ac = AntenatalCare.builder()
                .mrn(mrn)
                .patient(patient)
                .age(age)
                .lmp(req.lmp())
                .edd(edd)
                .ega(ega)
                .insurance(insurance)
                .admissionWard(req.admissionWard())
                .admissionDate(req.admissionDate())
                .build();

        AntenatalCare saved = acRepository.save(ac);

        logService.log("ANTENATAL_PATIENT", mrn, "Registered Antenatal Patient : " + patient.getFirstName() + " " + patient.getLastName());

        return mapper.toDto(saved);
    }

    // ------------------------------
    // GET BY MRN
    // ------------------------------
    public AntenatalCareDTO getByMrn(String mrn) {
        AntenatalCare ac = acRepository.findByMrn(mrn)
                .orElseThrow(() -> new NotFoundException("Antenatal Care record not found: " + mrn));

        Patient p = ac.getPatient();
        Long daysOnAdmission = calculateAdmissionDays(ac.getAdmissionDate());

        return new AntenatalCareDTO(
                ac.getId(),
                mrn,
                p.getFirstName() + " " + p.getLastName(),
                ac.getAge(),
                p.getDateOfBirth(),
                ac.getLmp(),
                ac.getEga(),
                ac.getEdd(),
                ac.getInsurance(),
                ac.getAdmissionWard(),
                ac.getAdmissionDate(),
                daysOnAdmission,
                p.getLastUpdateAt(),
                p.getLastUpdateAt(),
                p.getCreatedAt()
        );
    }
}
