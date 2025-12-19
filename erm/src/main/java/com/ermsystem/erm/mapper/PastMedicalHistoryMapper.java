// src/main/java/com/ermsystem/erm/mapper/PastMedicalHistoryMapper.java
package com.ermsystem.erm.mapper;

import com.ermsystem.erm.dto.PastMedicalHistoryDTO;
import com.ermsystem.erm.entity.PastMedicalHistory;
import com.ermsystem.erm.entity.*;
import com.ermsystem.erm.entity.Patient;
import com.ermsystem.erm.dto.*;
import org.mapstruct.*;
import org.springframework.web.bind.annotation.Mapping;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PastMedicalHistoryMapper {

//    @Mapping(target = "mrn", expression = "java(entity.getPatient() != null ? entity.getPatient().getMrn() : null)")
//    @Mapping(target = "patientMrn", expression = "java(entity.getPatient() != null ? entity.getPatient().getMrn() : null)")
//    @Mapping(source = "visit.id", target = "visitId")
    PastMedicalHistoryDTO toDto(PastMedicalHistory entity);

//    @Mapping(target = "visit", ignore = true)   // service sets visit if provided
//    @Mapping(target = "patient", ignore = true) // set patient in service based on patientMrn or mrn
//    @Mapping(target = "clinicalStatus", defaultValue = "HISTORY_OF")
    PastMedicalHistory toEntity(PastMedicalHistoryDTO dto);
}










