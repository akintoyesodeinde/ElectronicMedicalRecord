package com.ermsystem.erm.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record QueueItemDto(
        Long id,
        String mrn,
        String clinic,
        String status,
        LocalDateTime createdAt
) {}