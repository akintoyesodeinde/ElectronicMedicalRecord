package com.ermsystem.erm.service;

import com.ermsystem.erm.dto.SeenByMeDto;
import org.springframework.security.core.Authentication;

import java.util.List;

public interface SeenByMeService {
    /**
     * Return all patients seen by the authenticated user (no time filter).
     */
    List<SeenByMeDto> getPatientsSeenByAuthenticatedUser(Authentication authentication);
}


