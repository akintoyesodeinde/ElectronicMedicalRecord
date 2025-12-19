package com.ermsystem.erm.controller;

import com.ermsystem.erm.dto.RecentlySeenPatientDto;
import com.ermsystem.erm.service.RecentlySeenService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/recently-seen")
@RequiredArgsConstructor
public class RecentlySeenController {

    private final RecentlySeenService recentlySeenService;

    /**
     * Return all patients whose latest encounter was within the last 3 days.
     * No parameters required.
     */
    @GetMapping
    public ResponseEntity<List<RecentlySeenPatientDto>> getRecentlySeen() {
        List<RecentlySeenPatientDto> list = recentlySeenService.getRecentlySeenPatients(3);
        return ResponseEntity.ok(list);
    }
}
