package com.ermsystem.erm.LIS_RIS;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "imaging_results", indexes = {
        @Index(name = "idx_imaging_mrn", columnList = "mrn"),
        @Index(name = "idx_imaging_studyuid", columnList = "studyUid")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ImagingResult {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String mrn;

    private Long patientId;
    private String patientName;
    private String studyUid;
    private String seriesUid;
    private String instanceUid;
    private String modality;
    private String studyDescription;
    private LocalDateTime studyDate;
    @Column(length = 2000)
    private String pacsUrl;
    @Column(columnDefinition = "TEXT")
    private String reportText;
    private String uploadedBy;
    private LocalDateTime uploadedAt;
    private String status;
    private Long attachmentId;
    private Long labOrderId;

    @Column(columnDefinition = "TEXT")
    private String viewerEmbedHtml;
}
