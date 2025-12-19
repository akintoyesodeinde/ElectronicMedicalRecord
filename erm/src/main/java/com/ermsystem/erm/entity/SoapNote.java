package com.ermsystem.erm.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "soap_note")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class SoapNote {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // MRN copied for quick lookup and audit
    @Column(nullable = false, length = 100)
    private String mrn;

    // com.ermsystem.erm.entity.SoapNote (only the visit field shown)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "visit_id", nullable = true)
    private Visit visit;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="encounter_id", nullable = true)
    private Encounter encounter;

    @Column(columnDefinition = "LONGTEXT")
    private String subjective;

    @Column(columnDefinition = "LONGTEXT")
    private String objective;

    @Column(columnDefinition = "LONGTEXT")
    private String assessment;

    @Column(columnDefinition = "LONGTEXT")
    private String plan;

    private boolean followUp; // true if it's a follow-up note

    private String noteType; // "INITIAL", "FOLLOWUP", "ADMISSION", "PROGRESS", "DISCHARGE"

    private String author; // provider name or user id

    private LocalDateTime createdAt;
    private LocalDateTime modifiedAt;

    @PrePersist
    public void prePersist() {
        if (createdAt == null) createdAt = LocalDateTime.now();
        modifiedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate() {
        modifiedAt = LocalDateTime.now();
    }
}
