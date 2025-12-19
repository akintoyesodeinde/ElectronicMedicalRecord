package com.ermsystem.erm.QuickSearch.mapper;

import com.ermsystem.erm.QuickSearch.dto.PatientQuickDTO;
import com.ermsystem.erm.entity.Patient;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-08T06:02:28+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.8 (Oracle Corporation)"
)
@Component
public class PatientQuickMapperImpl implements PatientQuickMapper {

    @Override
    public PatientQuickDTO toDto(Patient patient) {
        if ( patient == null ) {
            return null;
        }

        Long id = null;
        String mrn = null;
        String firstName = null;
        String lastName = null;
        String sex = null;
        String phoneNumber = null;
        String email = null;

        id = patient.getId();
        mrn = patient.getMrn();
        firstName = patient.getFirstName();
        lastName = patient.getLastName();
        sex = patient.getSex();
        phoneNumber = patient.getPhoneNumber();
        email = patient.getEmail();

        String fullName = null;

        PatientQuickDTO patientQuickDTO = new PatientQuickDTO( id, mrn, firstName, lastName, sex, phoneNumber, email, fullName );

        return patientQuickDTO;
    }
}
