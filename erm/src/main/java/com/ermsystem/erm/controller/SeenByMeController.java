package com.ermsystem.erm.controller;

import com.ermsystem.erm.dto.SeenByMeDto;
import com.ermsystem.erm.service.SeenByMeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/seen-by-me")
@RequiredArgsConstructor
public class SeenByMeController {

    private final SeenByMeService seenByMeService;

    /**
     * Return all patients seen by the authenticated user.
     * No query parameters required.
     */
    @GetMapping
    public ResponseEntity<List<SeenByMeDto>> getSeenByMe(Authentication authentication) {
        List<SeenByMeDto> list = seenByMeService.getPatientsSeenByAuthenticatedUser(authentication);
        return ResponseEntity.ok(list);
    }
}

