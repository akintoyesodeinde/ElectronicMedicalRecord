package com.ermsystem.erm.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class ProgressNoteResponse {
    private Long id;
    private String mrn;
    private String soapNote;
    private String author;
    private LocalDateTime createdAt;
}
