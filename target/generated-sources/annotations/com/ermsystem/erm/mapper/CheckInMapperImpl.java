package com.ermsystem.erm.mapper;

import com.ermsystem.erm.dto.CheckInDto;
import com.ermsystem.erm.entity.CheckIn;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-08T06:02:05+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.8 (Oracle Corporation)"
)
@Component
public class CheckInMapperImpl implements CheckInMapper {

    @Override
    public CheckInDto toDto(CheckIn checkIn) {
        if ( checkIn == null ) {
            return null;
        }

        CheckInDto.CheckInDtoBuilder checkInDto = CheckInDto.builder();

        checkInDto.patientFullName( checkIn.getPatientName() );
        checkInDto.lastDateCheckinAt( checkIn.getLastDateCheckinAt() );
        checkInDto.lastTimeCheckinAt( checkIn.getLastTimeCheckinAt() );
        checkInDto.id( checkIn.getId() );
        checkInDto.mrn( checkIn.getMrn() );
        checkInDto.gender( checkIn.getGender() );
        checkInDto.insurance( checkIn.getInsurance() );
        checkInDto.age( checkIn.getAge() );
        checkInDto.visitReason( checkIn.getVisitReason() );
        checkInDto.admissionWard( checkIn.getAdmissionWard() );
        checkInDto.scheduledAt( checkIn.getScheduledAt() );
        checkInDto.checkedInAt( checkIn.getCheckedInAt() );
        checkInDto.canceled( checkIn.isCanceled() );
        checkInDto.admissionDate( checkIn.getAdmissionDate() );

        return checkInDto.build();
    }
}
