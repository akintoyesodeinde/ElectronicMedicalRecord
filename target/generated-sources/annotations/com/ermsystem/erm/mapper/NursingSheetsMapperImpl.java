package com.ermsystem.erm.mapper;

import com.ermsystem.erm.dto.NursingSheetDTO;
import com.ermsystem.erm.entity.NursingSheet;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-08T06:02:28+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.8 (Oracle Corporation)"
)
@Component
public class NursingSheetsMapperImpl implements NursingSheetsMapper {

    @Override
    public NursingSheetDTO toDto(NursingSheet entity) {
        if ( entity == null ) {
            return null;
        }

        NursingSheetDTO.NursingSheetDTOBuilder nursingSheetDTO = NursingSheetDTO.builder();

        nursingSheetDTO.id( entity.getId() );
        nursingSheetDTO.mrn( entity.getMrn() );
        nursingSheetDTO.nurseName( entity.getNurseName() );
        nursingSheetDTO.shift( entity.getShift() );
        nursingSheetDTO.vitalSummary( entity.getVitalSummary() );
        nursingSheetDTO.notes( entity.getNotes() );
        nursingSheetDTO.observations( entity.getObservations() );
        nursingSheetDTO.recordedAt( entity.getRecordedAt() );

        nursingSheetDTO.patientId( entity.getPatient() != null ? entity.getPatient().getId() : null );

        return nursingSheetDTO.build();
    }

    @Override
    public NursingSheet toEntity(NursingSheetDTO dto) {
        if ( dto == null ) {
            return null;
        }

        NursingSheet.NursingSheetBuilder nursingSheet = NursingSheet.builder();

        nursingSheet.id( dto.getId() );
        nursingSheet.mrn( dto.getMrn() );
        nursingSheet.nurseName( dto.getNurseName() );
        nursingSheet.shift( dto.getShift() );
        nursingSheet.vitalSummary( dto.getVitalSummary() );
        nursingSheet.notes( dto.getNotes() );
        nursingSheet.observations( dto.getObservations() );
        nursingSheet.recordedAt( dto.getRecordedAt() );

        return nursingSheet.build();
    }
}
