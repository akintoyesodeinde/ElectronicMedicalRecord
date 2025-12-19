package com.ermsystem.erm.mapper;

import com.ermsystem.erm.dto.DischargeRequest;
import com.ermsystem.erm.dto.DischargeResponse;
import com.ermsystem.erm.entity.DischargeRecord;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-08T06:02:28+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.8 (Oracle Corporation)"
)
@Component
public class DischargeMapperImpl implements DischargeMapper {

    @Override
    public DischargeRecord toEntity(DischargeRequest req) {
        if ( req == null ) {
            return null;
        }

        DischargeRecord.DischargeRecordBuilder dischargeRecord = DischargeRecord.builder();

        dischargeRecord.reasonForDischarge( req.getReasonForDischarge() );
        dischargeRecord.soapNote( req.getSoapNote() );
        dischargeRecord.dischargeSummary( req.getDischargeSummary() );
        dischargeRecord.dischargedBy( req.getDischargedBy() );
        dischargeRecord.dischargeDate( req.getDischargeDate() );

        return dischargeRecord.build();
    }

    @Override
    public DischargeResponse toDto(DischargeRecord entity) {
        if ( entity == null ) {
            return null;
        }

        DischargeResponse dischargeResponse = new DischargeResponse();

        dischargeResponse.setId( entity.getId() );
        dischargeResponse.setMrn( entity.getMrn() );
        dischargeResponse.setDiagnosis( entity.getDiagnosis() );
        dischargeResponse.setDischargeSummary( entity.getDischargeSummary() );
        dischargeResponse.setDischargedBy( entity.getDischargedBy() );
        dischargeResponse.setDischargeDate( entity.getDischargeDate() );

        return dischargeResponse;
    }
}
