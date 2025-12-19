package com.ermsystem.erm.entity;

import com.ermsystem.erm.entity.Admission;
import com.ermsystem.erm.entity.Patient;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "progress_notes")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ProgressNote {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // keep numeric for performance/history
    private Long id;

    @Column(nullable = false)
    private String mrn;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "admission_id")
    private Admission admission;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id")
    private Patient patient;

    // MySQL-safe large text
    @Column(columnDefinition = "LONGTEXT")
    private String soapNote;

    private String author;

    private LocalDateTime createdAt;
}