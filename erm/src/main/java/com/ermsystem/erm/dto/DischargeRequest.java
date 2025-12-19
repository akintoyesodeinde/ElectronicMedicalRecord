package com.ermsystem.erm.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class DischargeRequest {
    @NotBlank
    private String reasonForDischarge;
    private String soapNote;
    private String dischargeSummary;
    private String dischargedBy;
    private LocalDateTime dischargeDate;
}
