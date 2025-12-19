package com.ermsystem.erm.mapper;

import com.ermsystem.erm.dto.NursingSheetDTO;
import com.ermsystem.erm.entity.NursingSheet;
import org.mapstruct.*;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface NursingSheetsMapper {

    // Entity → DTO
    @Mapping(target = "patientId", expression = "java(entity.getPatient() != null ? entity.getPatient().getId() : null)")
    NursingSheetDTO toDto(NursingSheet entity);

    // DTO → Entity (ignore Patient, service will attach it)
    @InheritInverseConfiguration
    @Mapping(target = "patient", ignore = true)
    NursingSheet toEntity(NursingSheetDTO dto);
}




