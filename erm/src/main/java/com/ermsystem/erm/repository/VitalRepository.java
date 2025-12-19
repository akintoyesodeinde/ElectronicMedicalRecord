package com.ermsystem.erm.repository;

import com.ermsystem.erm.entity.Vitals;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface VitalRepository extends JpaRepository<Vitals, UUID> {

    List<Vitals> findByMrnOrderByRecordedAtDesc(String mrn);

    List<Vitals> findByRecordedAtBetween(LocalDateTime start, LocalDateTime end);
}

