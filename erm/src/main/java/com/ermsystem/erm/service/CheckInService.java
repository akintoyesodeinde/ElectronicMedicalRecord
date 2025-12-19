package com.ermsystem.erm.service;

import com.ermsystem.erm.dto.CheckInCreateRequest;
import com.ermsystem.erm.dto.CheckInDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;



public interface CheckInService {
    CheckInDto createCheckIn(String mrn, CheckInCreateRequest req);
    List<CheckInDto> getCheckInsByMrn(String mrn);
    void cancelAndDeleteByMrn(String mrn); // delete all checkins by MRN
    List<CheckInDto> getAllCheckIns();
    //Page<CheckInDto> getAllCheckIns(Pageable pageable);
}
