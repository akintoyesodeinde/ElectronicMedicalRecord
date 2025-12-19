package com.ermsystem.erm.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class PatientSummaryResponse {
    private String mrn;
    private String fullName;
    private String phone;
    private LocalDate dateOfBirth;
}
