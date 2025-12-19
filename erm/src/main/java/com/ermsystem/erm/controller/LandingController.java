package com.ermsystem.erm.controller;

import com.ermsystem.erm.repository.AppointmentRepository;
import com.ermsystem.erm.repository.EncounterRepository;
import com.ermsystem.erm.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
public class LandingController {

    private final PatientRepository patientRepo;
    private final AppointmentRepository appointmentRepo;
    private final EncounterRepository encounterRepo;

    @GetMapping("/api/landing")
    public Map<String, Object> landing() {

        long patientCount = patientRepo.count();
        long appointmentsToday = appointmentRepo.count();
        long encounterCount = encounterRepo.count();

        return Map.of(
                "menus", List.of("Compliance","Search","Patients","Queues","Maternity","Appointment","Registration","Reports"),
                "stats", Map.of(
                        "patients", patientCount,
                        "appointments", appointmentsToday,
                        "encounters", encounterCount
                ),
                "user", Map.of(
                        "name","Dr. Ethel Ethel",
                        "team","Administrator Team",
                        "hospital","Demo Hospital",
                        "location","Lagos, Lagos"
                )
        );
    }
}
