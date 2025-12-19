package com.ermsystem.erm.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ApproveResultRequest {
    private String mrn;
    private String testResultId;
    private String approvedBy;
}
