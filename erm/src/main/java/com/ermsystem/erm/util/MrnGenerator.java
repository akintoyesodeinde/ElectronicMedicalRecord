package com.ermsystem.erm.util;

import com.ermsystem.erm.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
@RequiredArgsConstructor
public class MrnGenerator {

    private final PatientRepository patientRepository;

    public synchronized String generate() {

        String lastMrn = patientRepository.findLastMrn();

        //  Handles new empty database
        if (lastMrn == null || lastMrn.isEmpty()) {
            String year = String.valueOf(LocalDate.now().getYear()).substring(2);
            return "HOSP/" + year + "/000001";
        }

        // Extract only numeric part
        String[] parts = lastMrn.split("/");
        String numberPart = parts[parts.length - 1];
        int number = Integer.parseInt(numberPart);
        number++;

        return "HOSP/" + year + "/" + String.format("%06d", number);
    }
        String year = String.valueOf(LocalDate.now().getYear()).substring(2);

}
