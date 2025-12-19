package com.ermsystem.erm.dto;

import lombok.Builder;
import lombok.Value;

import java.time.LocalDateTime;

@Value
@Builder
public class SoapNoteResponse {
    Long id;
    String mrn;
    Long visitId;
    Long encounterId;
    String subjective;
    String objective;
    String assessment;
    String plan;
    boolean followUp;
    String noteType;
    String author;
    LocalDateTime createdAt;
    LocalDateTime modifiedAt;
}
