package com.ermsystem.erm.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "activity_logs")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ActivityLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // keep numeric for performance/history
    private Long id;

    @Column(length = 100)
    private String category; // see_all, encounter_notes, lab, drugs, vitals, receipts, others

    @Column(length = 150)
    private String reference; // MRN or receipt ID or encounter ID etc.

    @Column(length = 255)
    private String title; // e.g. "Encounter recorded", "Vitals updated"

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(length = 100)
    private String type;         // e.g. PATIENT_REGISTRATION

    @Column(length = 100)
    private String mrn;          // patient MRN optional

    @PrePersist
    public void prePersist() {
        if (this.createdAt == null) this.createdAt = LocalDateTime.now();
    }
}