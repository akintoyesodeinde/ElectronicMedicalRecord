package com.ermsystem.erm.dto;

import com.ermsystem.erm.entity.Vitals;
import com.ermsystem.erm.enums.EncounterStatus;

import java.time.LocalDateTime;

public record EncounterDTO(
        Long id,
        String encounterType,
        LocalDateTime encounterDate,
        String providerName,
        String location,
        String soapNote,
        Long visitId,
        EncounterStatus status,
        Vitals vital
) {}
