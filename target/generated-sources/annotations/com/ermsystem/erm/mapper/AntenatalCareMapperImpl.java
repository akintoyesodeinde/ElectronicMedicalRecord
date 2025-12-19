package com.ermsystem.erm.mapper;

import com.ermsystem.erm.dto.AntenatalCareDTO;
import com.ermsystem.erm.entity.AntenatalCare;
import java.time.LocalDate;
import java.time.LocalDateTime;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-08T06:02:01+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.8 (Oracle Corporation)"
)
@Component
public class AntenatalCareMapperImpl implements AntenatalCareMapper {

    @Override
    public AntenatalCareDTO toDto(AntenatalCare entity) {
        if ( entity == null ) {
            return null;
        }

        Long id = null;
        String mrn = null;
        Integer age = null;
        LocalDate lmp = null;
        String ega = null;
        LocalDate edd = null;
        String insurance = null;
        String admissionWard = null;
        LocalDateTime admissionDate = null;

        id = entity.getId();
        mrn = entity.getMrn();
        age = entity.getAge();
        lmp = entity.getLmp();
        ega = entity.getEga();
        edd = entity.getEdd();
        insurance = entity.getInsurance();
        admissionWard = entity.getAdmissionWard();
        admissionDate = entity.getAdmissionDate();

        String fullName = entity.getPatient().getFirstName() + " " + entity.getPatient().getLastName();
        LocalDate dateOfBirth = null;
        Long daysOnAdmission = null;
        LocalDateTime lastCheckInAt = null;
        LocalDateTime lastUpdatedAt = null;
        LocalDateTime createdAt = null;

        AntenatalCareDTO antenatalCareDTO = new AntenatalCareDTO( id, mrn, fullName, age, dateOfBirth, lmp, ega, edd, insurance, admissionWard, admissionDate, daysOnAdmission, lastCheckInAt, lastUpdatedAt, createdAt );

        return antenatalCareDTO;
    }
}
