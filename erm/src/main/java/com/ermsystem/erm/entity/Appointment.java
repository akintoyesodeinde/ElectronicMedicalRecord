package com.ermsystem.erm.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "appointments")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Appointment {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private LocalDateTime appointmentDate;
    private String calendarField; // free-form or link to calendar
    private String staffAvailability;
    private String status; // scheduled, cancelled, completed
    @Column(name = "patient_mrn")
    private String mrn;
    private LocalDateTime createdAt;

}