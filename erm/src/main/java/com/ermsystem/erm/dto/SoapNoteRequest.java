package com.ermsystem.erm.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SoapNoteRequest {
    @NotBlank
    private String mrn;

    private Long visitId;      // optional
    private Long encounterId;  // optional

    private String subjective;
    private String objective;
    private String assessment;
    private String plan;

    private Boolean followUp;  // optional
    private String noteType;   // e.g., INITIAL, FOLLOWUP, ADMISSION, PROGRESS, DISCHARGE

    private String author;
}
