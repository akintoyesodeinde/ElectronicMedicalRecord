package com.ermsystem.erm.repository;

import com.ermsystem.erm.entity.Visit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface VisitRepository extends JpaRepository<Visit, Long> {
    List<Visit> findByPatientMrn(String mrn);
    Optional<Visit> findTopByPatientMrnAndEndTimeIsNullOrderByStartTimeDesc(String mrn);
}
