package com.ermsystem.erm.service;

import com.ermsystem.erm.dto.CheckInCreateRequest;
import com.ermsystem.erm.dto.CheckInDto;
import com.ermsystem.erm.entity.Admission;
import com.ermsystem.erm.entity.CheckIn;
import com.ermsystem.erm.entity.Patient;
import com.ermsystem.erm.mapper.CheckInMapper;
import com.ermsystem.erm.repository.*;
import com.ermsystem.erm.service.CheckInService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
@Transactional
public class CheckInServiceImpl implements CheckInService {

    private final CheckInRepository checkInRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final ClinicRepository clinicRepository;
    private final ActivityLogService logService;
    private final AdmissionRepository admissionRepository;
    private final CheckInMapper mapper;

    public CheckInServiceImpl(CheckInRepository checkInRepository,
                              PatientRepository patientRepository,
                              DoctorRepository doctorRepository,
                              ClinicRepository clinicRepository, ActivityLogService logService,
                              AdmissionRepository admissionRepository,
                              CheckInMapper mapper) {
        this.checkInRepository = checkInRepository;
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
        this.clinicRepository = clinicRepository;
        this.logService = logService;
        this.admissionRepository = admissionRepository;
        this.mapper = mapper;
    }

    @Override
    public CheckInDto createCheckIn(String mrn, CheckInCreateRequest req) {
        // find patient by MRN
        Patient patient = patientRepository.findByMrn(mrn)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient not found: " + mrn));

        CheckIn checkIn = CheckIn.builder()
                .mrn(mrn)
                .patient(patient)
                .patientName(patient.getFirstName() + " " + (patient.getLastName() == null ? "" : patient.getLastName()))
                .gender(patient.getSex())
                .insurance(patient.getInsuranceProvider() != null ? patient.getInsuranceProvider().name() : req.getInsurance())
                .age(calculateAge(patient.getDateOfBirth()))
                .visitReason(req.getVisitReason())
                .doctor(req.getDoctor())
                .clinic(req.getClinic())
                .scheduledAt(req.getScheduledAt())
                .canceled(false)
                // snapshot admission info if exists
                .admissionDate(admissionRepository.findTopByMrnOrderByAdmissionDateDesc(mrn)
                        .map(Admission::getAdmissionDate)
                        .orElse(null))
                .admissionWard(admissionRepository.findTopByMrnOrderByAdmissionDateDesc(mrn)
                        .map(Admission::getAdmittedWard)
                        .orElse(null))
                // set last date/time checkin to scheduledAt as required
                .lastDateCheckinAt(req.getScheduledAt() != null ? req.getScheduledAt().toLocalDate() : null)
                .lastTimeCheckinAt(req.getScheduledAt() != null ? req.getScheduledAt().toLocalTime().truncatedTo(ChronoUnit.SECONDS) : null)
                // snapshot patient last modified if available
                .patientLastUpdatedAt(patient.getLastUpdateAt())
                .checkedInAt(req.getScheduledAt())
                .build();

        CheckIn saved = checkInRepository.save(checkIn);

        CheckInDto dto = mapper.toDto(saved);

        logService.log("CREATE_CHECK-IN", mrn, "Created Check-in for Patient : " + patient.getFirstName() + " " + patient.getLastName());


        // attach admission length of stay if present
        admissionRepository.findTopByMrnOrderByAdmissionDateDesc(mrn).ifPresent(a -> {
            dto.setAdmissionDate(a.getAdmissionDate());
            dto.setAdmissionLengthOfStayDays(a.getLengthOfStayDays());
        });

        return dto;
    }

    @Override
    public List<CheckInDto> getCheckInsByMrn(String mrn) {
        List<CheckIn> list = checkInRepository.findByMrnOrderByScheduledAtDesc(mrn);
        List<CheckInDto> dtos = list.stream().map(mapper::toDto).collect(Collectors.toList());

        // attach admission info to each dto (latest)
        admissionRepository.findTopByMrnOrderByAdmissionDateDesc(mrn).ifPresent(a -> {
            dtos.forEach(d -> {
                d.setAdmissionDate(a.getAdmissionDate());
                d.setAdmissionLengthOfStayDays(a.getLengthOfStayDays());
            });
        });
        return dtos;
    }

    @Override
    public void cancelAndDeleteByMrn(String mrn) {
        // Optionally mark canceled on existing records - but per request we delete
        // mark canceled first for audit (optional)
        checkInRepository.findByMrnOrderByScheduledAtDesc(mrn)
                .forEach(ci -> {
                    ci.setCanceled(true);
                    checkInRepository.save(ci);
                });

        logService.log("CANCEL_CHECK-IN", mrn, "Cancelled Check-in for Patient");



        // Now delete (your requirement): delete rows by mrn
        checkInRepository.deleteByMrn(mrn);
    }

    private Integer calculateAge(java.time.LocalDate dob) {
        if (dob == null) return null;
        return (int) java.time.Duration.between(dob.atStartOfDay(ZoneId.systemDefault()), java.time.LocalDate.now().atStartOfDay(ZoneId.systemDefault())).toDays() / 365;
    }




    @Override
    @Transactional(readOnly = true)
    public List<CheckInDto> getAllCheckIns() {
        List<CheckIn> all = checkInRepository.findAll();
        List<CheckInDto> dtos = all.stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());

        // Optionally attach admission info per MRN (latest) if you want the admission fields present.
        // To avoid repeated DB calls for each DTO, we can fetch admissions per unique MRN in batch.
        // Example simple approach: attach latest admission info for each MRN we encounter.
        Map<String, Admission> latestByMrn = admissionRepository.findAll().stream()
                .collect(Collectors.groupingBy(Admission::getMrn,
                        Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparing(Admission::getAdmissionDate)), Optional::get)));

        dtos.forEach(d -> {
            Admission a = latestByMrn.get(d.getMrn());
            if (a != null) {
                d.setAdmissionDate(a.getAdmissionDate());
                d.setAdmissionLengthOfStayDays(a.getLengthOfStayDays());
            }
        });

        return dtos;
    }

}




