package com.ermsystem.erm.entity;

import com.ermsystem.erm.entity.Diagnosis;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "problem_history_log")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ProblemHistoryLog {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String action; // CREATED, UPDATED, CLOSED
    private String performedBy;
    private LocalDateTime timestamp;
    private String description;

    @ManyToOne(optional = false)
    @JoinColumn(name = "diagnosis_id")
    private Diagnosis diagnosis;
}
