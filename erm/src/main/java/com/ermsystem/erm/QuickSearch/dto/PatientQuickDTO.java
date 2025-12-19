package com.ermsystem.erm.QuickSearch.dto;



import java.util.UUID;

public record PatientQuickDTO(
        Long id,
        String mrn,
        String firstName,
        String lastName,
        String sex,
        String phoneNumber,
        String email,
        String fullName
) {}
