package com.ermsystem.erm.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record CreateAntenatalCareRequest(
        LocalDate lmp,
        String insurance,
        String admissionWard,
        LocalDateTime admissionDate
) {}
