package com.ermsystem.erm.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AntenatalCareResponse {
    private Integer age;
    private LocalDateTime lmp;
    private LocalDateTime ega;
    private LocalDateTime eoo;
    private String insurance;
}
