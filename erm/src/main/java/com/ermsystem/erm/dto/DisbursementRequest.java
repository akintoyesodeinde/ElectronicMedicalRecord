package com.ermsystem.erm.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DisbursementRequest {
    private UUID prescriptionId;
    private String disbursedBy;         // pharmacy user
    private OffsetDateTime disbursedAt; // optional; will default to now() if null
}
