package com.ermsystem.erm.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "pdf_records", indexes = {
        @Index(name = "idx_pdf_record_mrn", columnList = "mrn")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PdfRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String mrn;

    /**
     * Type e.g., VITALS_SNAPSHOT, NURSING_SHEET, CHART_SNAPSHOT
     */
    @Column(nullable = false)
    private String type;

    /**
     * Absolute path to produced file on disk (or S3 URL if you switch to remote storage).
     */
    private String filePath;

    /**
     * Thumbnail image path (optional)
     */
    private String thumbnailPath;

    @Enumerated(EnumType.STRING)
    private Status status;

    private LocalDateTime createdAt;
    private LocalDateTime completedAt;

    public enum Status {
        PENDING,
        IN_PROGRESS,
        COMPLETED,
        FAILED
    }
}
