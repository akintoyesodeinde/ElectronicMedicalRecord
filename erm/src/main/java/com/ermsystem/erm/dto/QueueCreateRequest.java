package com.ermsystem.erm.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record QueueCreateRequest(
        @NotBlank String mrn,
        @NotBlank String clinic
) {}
