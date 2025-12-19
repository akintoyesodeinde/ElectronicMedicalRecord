package com.ermsystem.erm.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ResultSubmissionRequest {
    private String mrn;
    private String labOrderId; // optional
    private String submittedBy;
    private LocalDateTime performedAt;
    private String result; // JSON/text
    private String labReference;
    private String flag;
    private String units;
    private String normalRange;

}
