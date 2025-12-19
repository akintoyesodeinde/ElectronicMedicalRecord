package com.ermsystem.erm.LIS_RIS;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ImagingResultRepository extends JpaRepository<ImagingResult, Long> {
    List<ImagingResult> findByMrn(String mrn);
    List<ImagingResult> findByLabOrderId(Long labOrderId);
}
