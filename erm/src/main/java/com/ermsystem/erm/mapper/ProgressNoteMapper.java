package com.ermsystem.erm.mapper;

import com.ermsystem.erm.dto.ProgressNoteRequest;
import com.ermsystem.erm.dto.ProgressNoteResponse;
import com.ermsystem.erm.entity.ProgressNote;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProgressNoteMapper {
    ProgressNote toEntity(ProgressNoteRequest req);
    ProgressNoteResponse toDto(ProgressNote entity);
}
