package com.ermsystem.erm.LIS_RIS;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ImagingResultDTO {
    private Long id;
    private String mrn;
    private Long patientId;
    private String patientName;
    private String studyUid;
    private String seriesUid;
    private String instanceUid;
    private String modality;
    private String studyDescription;
    private LocalDateTime studyDate;
    private String pacsUrl;
    private String reportText;
    private String uploadedBy;
    private LocalDateTime uploadedAt;
    private String status;
    private Long attachmentId;
    private Long labOrderId;
    private String viewerEmbedHtml;
}
