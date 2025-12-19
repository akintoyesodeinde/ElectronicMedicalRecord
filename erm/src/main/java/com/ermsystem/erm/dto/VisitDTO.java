package com.ermsystem.erm.dto;

import com.ermsystem.erm.enums.VisitStatus;

import java.time.LocalDateTime;

public record VisitDTO(
        Long id,
        String visitType,
        LocalDateTime startTime,
        LocalDateTime endTime,
        VisitStatus status,
        String soapNote,
        String patientMrn,
        String providerName

) {}