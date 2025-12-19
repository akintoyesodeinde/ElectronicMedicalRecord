package com.ermsystem.erm.dto;

import com.ermsystem.erm.enums.ConditionClinicalStatus;
import com.ermsystem.erm.enums.ConditionVerificationStatus;
import com.ermsystem.erm.enums.TreatmentStatus;

import java.time.LocalDateTime;

public record DiagnosisDTO(
        Long id,
        String icd10Code,
        String diagnosisName,
        ConditionClinicalStatus clinicalStatus,
        ConditionVerificationStatus verificationStatus,
        String additionalDetail,
        LocalDateTime startDate,
        LocalDateTime endDate,
        String patientMrn,
        TreatmentStatus treatmentStatus,
        Long encounterId
) {}



