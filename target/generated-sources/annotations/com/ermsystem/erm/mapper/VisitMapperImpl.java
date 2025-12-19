package com.ermsystem.erm.mapper;

import com.ermsystem.erm.dto.VisitDTO;
import com.ermsystem.erm.entity.Patient;
import com.ermsystem.erm.entity.Visit;
import com.ermsystem.erm.enums.VisitStatus;
import java.time.LocalDateTime;
import javax.annotation.processing.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-08T06:02:24+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.8 (Oracle Corporation)"
)
public class VisitMapperImpl implements VisitMapper {

    @Override
    public VisitDTO toDto(Visit visit) {
        if ( visit == null ) {
            return null;
        }

        String patientMrn = null;
        Long id = null;
        String visitType = null;
        LocalDateTime startTime = null;
        LocalDateTime endTime = null;
        VisitStatus status = null;

        patientMrn = visitPatientMrn( visit );
        id = visit.getId();
        visitType = visit.getVisitType();
        startTime = visit.getStartTime();
        endTime = visit.getEndTime();
        status = visit.getStatus();

        String providerName = getProviderName(visit);
        String soapNote = getEncounterSoapNote(visit) != null ? getEncounterSoapNote(visit) : visit.getSoapNote();

        VisitDTO visitDTO = new VisitDTO( id, visitType, startTime, endTime, status, soapNote, patientMrn, providerName );

        return visitDTO;
    }

    @Override
    public Visit toEntity(VisitDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Visit.VisitBuilder visit = Visit.builder();

        visit.id( dto.id() );
        visit.soapNote( dto.soapNote() );
        visit.visitType( dto.visitType() );
        visit.startTime( dto.startTime() );
        visit.endTime( dto.endTime() );
        visit.status( dto.status() );

        return visit.build();
    }

    private String visitPatientMrn(Visit visit) {
        if ( visit == null ) {
            return null;
        }
        Patient patient = visit.getPatient();
        if ( patient == null ) {
            return null;
        }
        String mrn = patient.getMrn();
        if ( mrn == null ) {
            return null;
        }
        return mrn;
    }
}
