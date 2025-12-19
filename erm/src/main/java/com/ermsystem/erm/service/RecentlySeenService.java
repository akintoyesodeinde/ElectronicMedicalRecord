package com.ermsystem.erm.service;

import com.ermsystem.erm.dto.RecentlySeenPatientDto;

import java.util.List;

public interface RecentlySeenService {
    /**
     * Return recently seen patients (latest encounter within lastDays).
     * @param lastDays how many days back to consider (use 3 for your spec)
     */
    List<RecentlySeenPatientDto> getRecentlySeenPatients(int lastDays);
}
