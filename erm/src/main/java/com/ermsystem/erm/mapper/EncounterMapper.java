package com.ermsystem.erm.mapper;

import com.ermsystem.erm.dto.EncounterDTO;
import com.ermsystem.erm.entity.Encounter;
import org.mapstruct.*;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface EncounterMapper {
    EncounterDTO toDto(Encounter e);
    Encounter toEntity(EncounterDTO dto);
}
