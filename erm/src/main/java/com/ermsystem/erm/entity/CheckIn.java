package com.ermsystem.erm.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "checkins")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CheckIn {

    // you originally used Long + IDENTITY; keep it for MySQL
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Snapshot of patient's MRN for quick lookup and history
    @Column(nullable = false, length = 100)
    private String mrn;

    // relation to Patient (FK patient_id)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "patient_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_checkin_patient"))
    private Patient patient;

    @Column(length = 20)
    private String gender;

    @Column(length = 150)
    private String insurance;

    private Integer age;

    @Column(length = 255)
    private String visitReason;

    // admission ward snapshot (if any)
    @Column(length = 255)
    private String admissionWard;

    @Column(length = 255)
    private String patientName; // snapshot of name at time of scheduling

    @Column(length = 150)
    private String doctor;

    @Column(length = 150)
    private String clinic;

    // scheduled datetime for the check-in (patient appointment)
    @Column(name = "scheduled_at", nullable = false)
    private LocalDateTime scheduledAt;

    // actual check-in timestamp (when patient arrived)
    @Column(name = "checked_in_at")
    private LocalDateTime checkedInAt;

    // separate date/time columns for the "last" checkin values
    @Column(name = "last_date_checkin_at")
    private LocalDate lastDateCheckinAt;

    @Column(name = "last_time_checkin_at")
    private LocalTime lastTimeCheckinAt;

    // patient admission date snapshot (if fetched)
    @Column(name = "admission_date")
    private LocalDateTime admissionDate;

    // patient profile last updated snapshot
    @Column(name = "patient_last_updated_at")
    private LocalDateTime patientLastUpdatedAt;

    @Column(nullable = false)
    private boolean canceled = false;
}
