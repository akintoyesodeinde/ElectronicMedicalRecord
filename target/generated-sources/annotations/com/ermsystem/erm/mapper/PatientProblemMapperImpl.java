package com.ermsystem.erm.mapper;

import com.ermsystem.erm.dto.PatientProblemDTO;
import com.ermsystem.erm.entity.PatientProblem;
import com.ermsystem.erm.enums.ConditionClinicalStatus;
import com.ermsystem.erm.enums.ConditionVerificationStatus;
import com.ermsystem.erm.enums.TreatmentStatus;
import java.util.Date;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-08T06:02:08+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.8 (Oracle Corporation)"
)
@Component
public class PatientProblemMapperImpl implements PatientProblemMapper {

    @Override
    public PatientProblemDTO toDto(PatientProblem diagnosis) {
        if ( diagnosis == null ) {
            return null;
        }

        String patientProblemName = null;
        ConditionClinicalStatus clinicalStatus = null;
        ConditionVerificationStatus verificationStatus = null;
        String additionalDetail = null;
        Date startedDate = null;
        TreatmentStatus treatmentStatus = null;
        String treatmentProgressNotes = null;

        patientProblemName = diagnosis.getPatientProblemName();
        clinicalStatus = diagnosis.getClinicalStatus();
        verificationStatus = diagnosis.getVerificationStatus();
        additionalDetail = diagnosis.getAdditionalDetail();
        startedDate = diagnosis.getStartedDate();
        treatmentStatus = diagnosis.getTreatmentStatus();
        treatmentProgressNotes = diagnosis.getTreatmentProgressNotes();

        String patientMrn = null;
        Long encounterId = null;

        PatientProblemDTO patientProblemDTO = new PatientProblemDTO( patientProblemName, clinicalStatus, verificationStatus, additionalDetail, startedDate, patientMrn, encounterId, treatmentStatus, treatmentProgressNotes );

        return patientProblemDTO;
    }

    @Override
    public PatientProblem toEntity(PatientProblemDTO dto) {
        if ( dto == null ) {
            return null;
        }

        PatientProblem.PatientProblemBuilder patientProblem = PatientProblem.builder();

        patientProblem.patientProblemName( dto.getPatientProblemName() );
        patientProblem.clinicalStatus( dto.getClinicalStatus() );
        patientProblem.verificationStatus( dto.getVerificationStatus() );
        patientProblem.additionalDetail( dto.getAdditionalDetail() );
        patientProblem.startedDate( dto.getStartedDate() );
        patientProblem.treatmentStatus( dto.getTreatmentStatus() );
        patientProblem.treatmentProgressNotes( dto.getTreatmentProgressNotes() );

        return patientProblem.build();
    }
}
