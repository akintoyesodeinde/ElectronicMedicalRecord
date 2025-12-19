package com.ermsystem.erm.mapper;

import com.ermsystem.erm.dto.PastMedicalHistoryDTO;
import com.ermsystem.erm.entity.PastMedicalHistory;
import com.ermsystem.erm.enums.ConditionClinicalStatus;
import com.ermsystem.erm.enums.ConditionVerificationStatus;
import java.time.LocalDateTime;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-08T06:02:29+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.8 (Oracle Corporation)"
)
@Component
public class PastMedicalHistoryMapperImpl implements PastMedicalHistoryMapper {

    @Override
    public PastMedicalHistoryDTO toDto(PastMedicalHistory entity) {
        if ( entity == null ) {
            return null;
        }

        Long id = null;
        String conditionName = null;
        ConditionClinicalStatus clinicalStatus = null;
        ConditionVerificationStatus verificationStatus = null;
        String additionalDetail = null;
        LocalDateTime onsetDate = null;
        LocalDateTime endDate = null;
        String recordedBy = null;
        LocalDateTime recordedAt = null;

        id = entity.getId();
        conditionName = entity.getConditionName();
        clinicalStatus = entity.getClinicalStatus();
        verificationStatus = entity.getVerificationStatus();
        additionalDetail = entity.getAdditionalDetail();
        onsetDate = entity.getOnsetDate();
        endDate = entity.getEndDate();
        recordedBy = entity.getRecordedBy();
        recordedAt = entity.getRecordedAt();

        Long visitId = null;
        String mrn = null;
        String patientMrn = null;

        PastMedicalHistoryDTO pastMedicalHistoryDTO = new PastMedicalHistoryDTO( id, conditionName, clinicalStatus, verificationStatus, additionalDetail, onsetDate, endDate, recordedBy, recordedAt, visitId, mrn, patientMrn );

        return pastMedicalHistoryDTO;
    }

    @Override
    public PastMedicalHistory toEntity(PastMedicalHistoryDTO dto) {
        if ( dto == null ) {
            return null;
        }

        PastMedicalHistory.PastMedicalHistoryBuilder pastMedicalHistory = PastMedicalHistory.builder();

        pastMedicalHistory.id( dto.id() );
        pastMedicalHistory.conditionName( dto.conditionName() );
        pastMedicalHistory.clinicalStatus( dto.clinicalStatus() );
        pastMedicalHistory.verificationStatus( dto.verificationStatus() );
        pastMedicalHistory.additionalDetail( dto.additionalDetail() );
        pastMedicalHistory.onsetDate( dto.onsetDate() );
        pastMedicalHistory.endDate( dto.endDate() );
        pastMedicalHistory.recordedBy( dto.recordedBy() );
        pastMedicalHistory.recordedAt( dto.recordedAt() );

        return pastMedicalHistory.build();
    }
}
