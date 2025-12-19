package com.ermsystem.erm.mapper;

import com.ermsystem.erm.dto.PatientProblemDTO;
import com.ermsystem.erm.entity.PatientProblem;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface PatientProblemMapper {
    PatientProblemDTO toDto(PatientProblem diagnosis);
    PatientProblem toEntity(PatientProblemDTO dto);
}
