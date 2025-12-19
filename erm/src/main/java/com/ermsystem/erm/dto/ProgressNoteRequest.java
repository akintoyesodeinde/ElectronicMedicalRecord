package com.ermsystem.erm.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ProgressNoteRequest {
    @NotBlank
    private String soapNote;
    private String author;
}
