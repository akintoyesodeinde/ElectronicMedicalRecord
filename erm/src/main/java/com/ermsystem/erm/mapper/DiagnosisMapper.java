package com.ermsystem.erm.mapper;

import com.ermsystem.erm.dto.DiagnosisDTO;
import com.ermsystem.erm.entity.Diagnosis;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface DiagnosisMapper {
    DiagnosisDTO toDto(Diagnosis diagnosis);
    Diagnosis toEntity(DiagnosisDTO dto);
}
