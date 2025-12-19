package com.ermsystem.erm.service;

import com.ermsystem.erm.dto.AppointmentRequest;
import com.ermsystem.erm.entity.Appointment;
import com.ermsystem.erm.repository.AppointmentRepository;
import com.ermsystem.erm.repository.PatientRepository;
import com.ermsystem.erm.service.ActivityLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository repo;
    private final ActivityLogService logService;
    private final PatientRepository patientRepo;

    public Appointment create(AppointmentRequest req){

        if(patientRepo.findByMrn(req.getMrn()).isEmpty())
            throw new RuntimeException("Invalid MRN");

        Appointment appt = Appointment.builder()
                .mrn(req.getMrn())
                .appointmentDate(req.getAppointmentDate())
                .calendarField(req.getCalendarField())
                .status("scheduled")
                .staffAvailability(req.getStaffAvailability())
                .createdAt(LocalDateTime.now())
                .build();

        repo.save(appt);

        logService.log("APPOINTMENT_CREATED", req.getMrn(), "Appointment scheduled");

        return appt;
    }

    public List<Appointment> list(String mrn){
        if(patientRepo.findByMrn(mrn).isEmpty())
            throw new RuntimeException("Invalid MRN");

        return repo.findByMrnOrderByAppointmentDateDesc(mrn);
    }

    public Appointment markCompleted(UUID id){
        Appointment appt = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        appt.setStatus("completed");
        repo.save(appt);

        logService.log("APPOINTMENT_COMPLETED", appt.getMrn(), "Appointment completed");

        return appt;
    }
}


