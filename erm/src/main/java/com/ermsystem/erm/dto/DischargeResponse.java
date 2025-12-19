package com.ermsystem.erm.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class DischargeResponse {
    private UUID id;
    private String mrn;
    private String diagnosis;
    private String dischargeSummary;
    private String dischargedBy;
    private LocalDateTime dischargeDate;
}
