package com.ermsystem.erm.mapper;

import com.ermsystem.erm.dto.SoapNoteRequest;
import com.ermsystem.erm.dto.SoapNoteResponse;
import com.ermsystem.erm.entity.SoapNote;
import java.time.LocalDateTime;

public class SoapNoteMapper {

    public static SoapNote toEntity(SoapNoteRequest req) {
        return SoapNote.builder()
                .mrn(req.getMrn())
                .subjective(req.getSubjective())
                .objective(req.getObjective())
                .assessment(req.getAssessment())
                .plan(req.getPlan())
                .followUp(Boolean.TRUE.equals(req.getFollowUp()))
                .noteType(req.getNoteType())
                .author(req.getAuthor())
                .createdAt(LocalDateTime.now())
                .build();
    }

    public static SoapNoteResponse toDto(SoapNote e) {
        return SoapNoteResponse.builder()
                .id(e.getId())
                .mrn(e.getMrn())
                .visitId(e.getVisit() != null ? e.getVisit().getId() : null)
                .encounterId(e.getEncounter() != null ? e.getEncounter().getId() : null)
                .subjective(e.getSubjective())
                .objective(e.getObjective())
                .assessment(e.getAssessment())
                .plan(e.getPlan())
                .followUp(e.isFollowUp())
                .noteType(e.getNoteType())
                .author(e.getAuthor())
                .createdAt(e.getCreatedAt())
                .modifiedAt(e.getModifiedAt())
                .build();
    }
}
