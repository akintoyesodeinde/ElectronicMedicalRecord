package com.ermsystem.erm.dto;

import com.ermsystem.erm.enums.ConditionClinicalStatus;
import com.ermsystem.erm.enums.ConditionVerificationStatus;

import java.time.LocalDateTime;

public record PastMedicalHistoryDTO(
        Long id,
        String conditionName,
        ConditionClinicalStatus clinicalStatus,
        ConditionVerificationStatus verificationStatus,
        String additionalDetail,
        LocalDateTime onsetDate,
        LocalDateTime endDate,
        String recordedBy,
        LocalDateTime recordedAt,
        Long visitId,
        String mrn,
        String patientMrn
              // if you expect to map master MRN into DTO
) {}
