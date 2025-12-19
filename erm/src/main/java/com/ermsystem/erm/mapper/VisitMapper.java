package com.ermsystem.erm.mapper;

import com.ermsystem.erm.dto.VisitDTO;
import com.ermsystem.erm.entity.Visit;
import org.mapstruct.*;

@Mapper
public interface VisitMapper {

    @Mapping(source = "patient.mrn", target = "patientMrn")
    // use expressions to call helper methods to extract first encounter data
    @Mapping(target = "providerName", expression = "java(getProviderName(visit))")
    @Mapping(target = "soapNote", expression = "java(getEncounterSoapNote(visit) != null ? getEncounterSoapNote(visit) : visit.getSoapNote())")
    VisitDTO toDto(Visit visit);

    @InheritInverseConfiguration(name = "toDto")
    @Mapping(target = "patient", ignore = true) // set by service
    @Mapping(target = "encounters", ignore = true) // encounter creation is handled separately
    Visit toEntity(VisitDTO dto);

    // helper used by MapStruct expression - must be public static or default
    default String getProviderName(Visit v) {
        if (v == null || v.getEncounters() == null || v.getEncounters().isEmpty()) return null;
        // take the first encounter (you can change to pick latest)
        return v.getEncounters().get(0).getProviderName();
    }

    default String getEncounterSoapNote(Visit v) {
        if (v == null || v.getEncounters() == null || v.getEncounters().isEmpty()) return null;
        return v.getEncounters().get(0).getSoapNote();
    }
}








