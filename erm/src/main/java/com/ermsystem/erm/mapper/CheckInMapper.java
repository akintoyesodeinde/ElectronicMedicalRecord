package com.ermsystem.erm.mapper;

import com.ermsystem.erm.dto.CheckInDto;
import com.ermsystem.erm.entity.CheckIn;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface CheckInMapper {
    CheckInMapper INSTANCE = Mappers.getMapper(CheckInMapper.class);

    @Mapping(source = "patientName", target = "patientFullName")
    @Mapping(source = "lastDateCheckinAt", target = "lastDateCheckinAt")
    @Mapping(source = "lastTimeCheckinAt", target = "lastTimeCheckinAt")
    CheckInDto toDto(CheckIn checkIn);
}
