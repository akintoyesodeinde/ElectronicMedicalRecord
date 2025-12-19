package com.ermsystem.erm.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class CheckInCreateRequest {
    private String doctor;
    private String clinic;

    // scheduled appointment date-time
    private LocalDateTime scheduledAt;

    // optional fields (can be taken from patient snapshot)
    private String visitReason;
    private String insurance;
}
