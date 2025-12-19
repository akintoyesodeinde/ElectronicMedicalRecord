package com.ermsystem.erm.mapper;

import com.ermsystem.erm.dto.ProgressNoteRequest;
import com.ermsystem.erm.dto.ProgressNoteResponse;
import com.ermsystem.erm.entity.ProgressNote;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-08T06:02:31+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.8 (Oracle Corporation)"
)
@Component
public class ProgressNoteMapperImpl implements ProgressNoteMapper {

    @Override
    public ProgressNote toEntity(ProgressNoteRequest req) {
        if ( req == null ) {
            return null;
        }

        ProgressNote.ProgressNoteBuilder progressNote = ProgressNote.builder();

        progressNote.soapNote( req.getSoapNote() );
        progressNote.author( req.getAuthor() );

        return progressNote.build();
    }

    @Override
    public ProgressNoteResponse toDto(ProgressNote entity) {
        if ( entity == null ) {
            return null;
        }

        ProgressNoteResponse progressNoteResponse = new ProgressNoteResponse();

        progressNoteResponse.setId( entity.getId() );
        progressNoteResponse.setMrn( entity.getMrn() );
        progressNoteResponse.setSoapNote( entity.getSoapNote() );
        progressNoteResponse.setAuthor( entity.getAuthor() );
        progressNoteResponse.setCreatedAt( entity.getCreatedAt() );

        return progressNoteResponse;
    }
}
