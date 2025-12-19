package com.ermsystem.erm.dto;



import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class DrugCurseChartRequest {

    @NotBlank(message = "Medication is required")
    @Size(max = 255)
    private String medication;

    @Size(max = 100)
    private String dose;

    @Size(max = 100)
    private String route;

    /**
     * administration timestamp in ISO-8601 format expected from client, example: 2025-11-10T14:30:00
     * optional: if absent, server may set current time on creation.
     */
    private LocalDateTime time;

    @Size(max = 200)
    private String administeredby;
}
