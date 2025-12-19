package com.ermsystem.erm.dto;

import com.ermsystem.erm.entity.Admission;
import com.ermsystem.erm.enums.AdmissionStatus;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class AdmissionDto {
    private Long id;
    private String mrn;
    private String wardInfo;
    private String admittedWard;
    private String diagnosis;
    private String admittedBy;
    private String reasonForAdmission;
    private String admissionSoapNote;
    private LocalDateTime admissionDate;
    private LocalDateTime dischargeDate;
    private String dischargeSummary;
    private AdmissionStatus status;
    private long lengthOfStayDays;

    private String createdBy;
    private LocalDateTime createdAt;

    public static AdmissionDto fromEntity(Admission a) {
        if (a == null) return null;
        return AdmissionDto.builder()
                .id(a.getId())
                .mrn(a.getMrn())
                .wardInfo(a.getWardInfo())
                .admittedWard(a.getAdmittedWard())
                .diagnosis(a.getDiagnosis())
                .admittedBy(a.getAdmittedBy())
                .reasonForAdmission(a.getReasonForAdmission())
                .admissionSoapNote(a.getAdmissionSoapNote())
                .admissionDate(a.getAdmissionDate())
                .dischargeDate(a.getDischargeDate())
                .dischargeSummary(a.getDischargeSummary())
                .status(a.getStatus())
                .lengthOfStayDays(a.getLengthOfStayDays())
                .createdBy(a.getCreatedBy())
                .createdAt(a.getCreatedAt())
                .build();
    }
}





