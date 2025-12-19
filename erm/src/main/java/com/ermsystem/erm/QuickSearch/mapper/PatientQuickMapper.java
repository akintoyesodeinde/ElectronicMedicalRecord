package com.ermsystem.erm.QuickSearch.mapper;


import com.ermsystem.erm.QuickSearch.dto.PatientQuickDTO;
import com.ermsystem.erm.entity.Patient;
import org.mapstruct.Mapper;
import org.springframework.web.bind.annotation.Mapping;

@Mapper(componentModel = "spring")
public interface PatientQuickMapper {
//    @Mapping(target = "fullName",
//           expression = "java(p.getFirstName() + \" \" + p.getLastName())")
    PatientQuickDTO toDto(Patient patient);
}
