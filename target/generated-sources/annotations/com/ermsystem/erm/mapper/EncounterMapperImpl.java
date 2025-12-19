package com.ermsystem.erm.mapper;

import com.ermsystem.erm.dto.EncounterDTO;
import com.ermsystem.erm.entity.Encounter;
import com.ermsystem.erm.entity.Vitals;
import com.ermsystem.erm.enums.EncounterStatus;
import com.ermsystem.erm.enums.EncounterType;
import java.time.LocalDateTime;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-08T06:02:31+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.8 (Oracle Corporation)"
)
@Component
public class EncounterMapperImpl implements EncounterMapper {

    @Override
    public EncounterDTO toDto(Encounter e) {
        if ( e == null ) {
            return null;
        }

        Long id = null;
        String encounterType = null;
        LocalDateTime encounterDate = null;
        String providerName = null;
        String location = null;
        String soapNote = null;
        EncounterStatus status = null;

        id = e.getId();
        if ( e.getEncounterType() != null ) {
            encounterType = e.getEncounterType().name();
        }
        encounterDate = e.getEncounterDate();
        providerName = e.getProviderName();
        location = e.getLocation();
        soapNote = e.getSoapNote();
        status = e.getStatus();

        Long visitId = null;
        Vitals vital = null;

        EncounterDTO encounterDTO = new EncounterDTO( id, encounterType, encounterDate, providerName, location, soapNote, visitId, status, vital );

        return encounterDTO;
    }

    @Override
    public Encounter toEntity(EncounterDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Encounter.EncounterBuilder encounter = Encounter.builder();

        encounter.id( dto.id() );
        if ( dto.encounterType() != null ) {
            encounter.encounterType( Enum.valueOf( EncounterType.class, dto.encounterType() ) );
        }
        encounter.encounterDate( dto.encounterDate() );
        encounter.providerName( dto.providerName() );
        encounter.location( dto.location() );
        encounter.soapNote( dto.soapNote() );
        encounter.status( dto.status() );

        return encounter.build();
    }
}
