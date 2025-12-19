package com.ermsystem.erm.mapper;

import com.ermsystem.erm.dto.AntenatalCareDTO;
import com.ermsystem.erm.entity.AntenatalCare;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AntenatalCareMapper {

    @Mapping(target = "fullName",
            expression = "java(entity.getPatient().getFirstName() + \" \" + entity.getPatient().getLastName())")
    AntenatalCareDTO toDto(AntenatalCare entity);
}
