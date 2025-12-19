package com.ermsystem.erm.dto;

import com.ermsystem.erm.enums.ConditionClinicalStatus;
import com.ermsystem.erm.enums.ConditionVerificationStatus;
import com.ermsystem.erm.enums.TreatmentStatus;
import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Date;


@Data
@AllArgsConstructor
public class PatientProblemDTO {
    private String patientProblemName;
    private ConditionClinicalStatus clinicalStatus;

    @Column(name = "verification_status", nullable = false)
    private ConditionVerificationStatus verificationStatus;

    private String additionalDetail;

    private Date startedDate;

    private String patientMrn;

    private Long encounterId ;

    private TreatmentStatus treatmentStatus;

    private String treatmentProgressNotes;

}
