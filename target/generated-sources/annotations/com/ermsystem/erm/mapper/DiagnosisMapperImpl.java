package com.ermsystem.erm.mapper;

import com.ermsystem.erm.dto.DiagnosisDTO;
import com.ermsystem.erm.entity.Diagnosis;
import com.ermsystem.erm.enums.ConditionClinicalStatus;
import com.ermsystem.erm.enums.ConditionVerificationStatus;
import com.ermsystem.erm.enums.TreatmentStatus;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoField;
import javax.annotation.processing.Generated;
import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeConstants;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-08T06:02:07+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.8 (Oracle Corporation)"
)
@Component
public class DiagnosisMapperImpl implements DiagnosisMapper {

    private final DatatypeFactory datatypeFactory;

    public DiagnosisMapperImpl() {
        try {
            datatypeFactory = DatatypeFactory.newInstance();
        }
        catch ( DatatypeConfigurationException ex ) {
            throw new RuntimeException( ex );
        }
    }

    @Override
    public DiagnosisDTO toDto(Diagnosis diagnosis) {
        if ( diagnosis == null ) {
            return null;
        }

        Long id = null;
        String icd10Code = null;
        String diagnosisName = null;
        ConditionClinicalStatus clinicalStatus = null;
        ConditionVerificationStatus verificationStatus = null;
        String additionalDetail = null;
        LocalDateTime startDate = null;
        LocalDateTime endDate = null;
        TreatmentStatus treatmentStatus = null;

        id = diagnosis.getId();
        icd10Code = diagnosis.getIcd10Code();
        diagnosisName = diagnosis.getDiagnosisName();
        clinicalStatus = diagnosis.getClinicalStatus();
        verificationStatus = diagnosis.getVerificationStatus();
        additionalDetail = diagnosis.getAdditionalDetail();
        startDate = xmlGregorianCalendarToLocalDateTime( localDateToXmlGregorianCalendar( diagnosis.getStartDate() ) );
        endDate = xmlGregorianCalendarToLocalDateTime( localDateToXmlGregorianCalendar( diagnosis.getEndDate() ) );
        treatmentStatus = diagnosis.getTreatmentStatus();

        String patientMrn = null;
        Long encounterId = null;

        DiagnosisDTO diagnosisDTO = new DiagnosisDTO( id, icd10Code, diagnosisName, clinicalStatus, verificationStatus, additionalDetail, startDate, endDate, patientMrn, treatmentStatus, encounterId );

        return diagnosisDTO;
    }

    @Override
    public Diagnosis toEntity(DiagnosisDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Diagnosis.DiagnosisBuilder diagnosis = Diagnosis.builder();

        diagnosis.id( dto.id() );
        diagnosis.icd10Code( dto.icd10Code() );
        diagnosis.diagnosisName( dto.diagnosisName() );
        diagnosis.clinicalStatus( dto.clinicalStatus() );
        diagnosis.verificationStatus( dto.verificationStatus() );
        diagnosis.additionalDetail( dto.additionalDetail() );
        diagnosis.startDate( xmlGregorianCalendarToLocalDate( localDateTimeToXmlGregorianCalendar( dto.startDate() ) ) );
        diagnosis.endDate( xmlGregorianCalendarToLocalDate( localDateTimeToXmlGregorianCalendar( dto.endDate() ) ) );
        diagnosis.treatmentStatus( dto.treatmentStatus() );

        return diagnosis.build();
    }

    private XMLGregorianCalendar localDateToXmlGregorianCalendar( LocalDate localDate ) {
        if ( localDate == null ) {
            return null;
        }

        return datatypeFactory.newXMLGregorianCalendarDate(
            localDate.getYear(),
            localDate.getMonthValue(),
            localDate.getDayOfMonth(),
            DatatypeConstants.FIELD_UNDEFINED );
    }

    private XMLGregorianCalendar localDateTimeToXmlGregorianCalendar( LocalDateTime localDateTime ) {
        if ( localDateTime == null ) {
            return null;
        }

        return datatypeFactory.newXMLGregorianCalendar(
            localDateTime.getYear(),
            localDateTime.getMonthValue(),
            localDateTime.getDayOfMonth(),
            localDateTime.getHour(),
            localDateTime.getMinute(),
            localDateTime.getSecond(),
            localDateTime.get( ChronoField.MILLI_OF_SECOND ),
            DatatypeConstants.FIELD_UNDEFINED );
    }

    private static LocalDate xmlGregorianCalendarToLocalDate( XMLGregorianCalendar xcal ) {
        if ( xcal == null ) {
            return null;
        }

        return LocalDate.of( xcal.getYear(), xcal.getMonth(), xcal.getDay() );
    }

    private static LocalDateTime xmlGregorianCalendarToLocalDateTime( XMLGregorianCalendar xcal ) {
        if ( xcal == null ) {
            return null;
        }

        if ( xcal.getYear() != DatatypeConstants.FIELD_UNDEFINED
            && xcal.getMonth() != DatatypeConstants.FIELD_UNDEFINED
            && xcal.getDay() != DatatypeConstants.FIELD_UNDEFINED
            && xcal.getHour() != DatatypeConstants.FIELD_UNDEFINED
            && xcal.getMinute() != DatatypeConstants.FIELD_UNDEFINED
        ) {
            if ( xcal.getSecond() != DatatypeConstants.FIELD_UNDEFINED
                && xcal.getMillisecond() != DatatypeConstants.FIELD_UNDEFINED ) {
                return LocalDateTime.of(
                    xcal.getYear(),
                    xcal.getMonth(),
                    xcal.getDay(),
                    xcal.getHour(),
                    xcal.getMinute(),
                    xcal.getSecond(),
                    Duration.ofMillis( xcal.getMillisecond() ).getNano()
                );
            }
            else if ( xcal.getSecond() != DatatypeConstants.FIELD_UNDEFINED ) {
                return LocalDateTime.of(
                    xcal.getYear(),
                    xcal.getMonth(),
                    xcal.getDay(),
                    xcal.getHour(),
                    xcal.getMinute(),
                    xcal.getSecond()
                );
            }
            else {
                return LocalDateTime.of(
                    xcal.getYear(),
                    xcal.getMonth(),
                    xcal.getDay(),
                    xcal.getHour(),
                    xcal.getMinute()
                );
            }
        }
        return null;
    }
}
