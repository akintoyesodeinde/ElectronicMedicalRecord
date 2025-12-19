package com.ermsystem.erm.mapper;

import com.ermsystem.erm.dto.VitalsDTO;
import com.ermsystem.erm.entity.Vitals;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-08T06:02:30+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.8 (Oracle Corporation)"
)
@Component
public class VitalsMapperImpl implements VitalsMapper {

    @Override
    public VitalsDTO toDto(Vitals vitals) {
        if ( vitals == null ) {
            return null;
        }

        VitalsDTO.VitalsDTOBuilder vitalsDTO = VitalsDTO.builder();

        vitalsDTO.id( vitals.getId() );
        vitalsDTO.mrn( vitals.getMrn() );
        vitalsDTO.weight( vitals.getWeight() );
        vitalsDTO.height( vitals.getHeight() );
        vitalsDTO.temperature( vitals.getTemperature() );
        vitalsDTO.pulse( vitals.getPulse() );
        vitalsDTO.respiratoryRate( vitals.getRespiratoryRate() );
        vitalsDTO.bloodPressure( vitals.getBloodPressure() );
        vitalsDTO.bmi( vitals.getBmi() );
        vitalsDTO.bodySurfaceArea( vitals.getBodySurfaceArea() );
        vitalsDTO.systolicBloodPressure( vitals.getSystolicBloodPressure() );
        vitalsDTO.diastolicBloodPressure( vitals.getDiastolicBloodPressure() );
        vitalsDTO.heartRate( vitals.getHeartRate() );
        vitalsDTO.recordedAt( vitals.getRecordedAt() );
        vitalsDTO.spO2( vitals.getSpO2() );
        vitalsDTO.patient( vitals.getPatient() );

        return vitalsDTO.build();
    }

    @Override
    public Vitals toEntity(VitalsDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Vitals.VitalsBuilder vitals = Vitals.builder();

        vitals.id( dto.getId() );
        vitals.mrn( dto.getMrn() );
        vitals.weight( dto.getWeight() );
        vitals.height( dto.getHeight() );
        vitals.temperature( dto.getTemperature() );
        vitals.pulse( dto.getPulse() );
        vitals.respiratoryRate( dto.getRespiratoryRate() );
        vitals.bloodPressure( dto.getBloodPressure() );
        vitals.bmi( dto.getBmi() );
        vitals.bodySurfaceArea( dto.getBodySurfaceArea() );
        vitals.systolicBloodPressure( dto.getSystolicBloodPressure() );
        vitals.diastolicBloodPressure( dto.getDiastolicBloodPressure() );
        vitals.heartRate( dto.getHeartRate() );
        vitals.spO2( dto.getSpO2() );
        vitals.recordedAt( dto.getRecordedAt() );
        vitals.patient( dto.getPatient() );

        return vitals.build();
    }
}
