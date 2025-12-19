package com.ermsystem.erm.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AppointmentRequest {
    private String mrn;
    private LocalDateTime appointmentDate;
    private String calendarField;
    private String staffAvailability;
}
