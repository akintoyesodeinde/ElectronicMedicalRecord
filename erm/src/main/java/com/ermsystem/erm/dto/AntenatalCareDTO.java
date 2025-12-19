package com.ermsystem.erm.dto;



import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public record AntenatalCareDTO(
        Long id,
        String mrn,
        String fullName,
        Integer age,
        LocalDate dateOfBirth,
        LocalDate lmp,
        String ega,              // 29 weeks 4 days
        LocalDate edd,
        String insurance,
        String admissionWard,
        LocalDateTime admissionDate,
        Long daysOnAdmission,
        LocalDateTime lastCheckInAt,
        LocalDateTime lastUpdatedAt,
        LocalDateTime createdAt
) {}
