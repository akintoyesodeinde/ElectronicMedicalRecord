package com.ermsystem.erm.repository;

import com.ermsystem.erm.entity.Vitals;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface VitalsRepository extends JpaRepository<Vitals, Long> {

    // Find all vitals for a patient by MRN
    List<Vitals> findByMrn(String mrn);

    // Correct MySQL-compatible query using nativeQuery for LIMIT
    @Query(value = "SELECT * FROM vitals v WHERE v.mrn = :mrn ORDER BY v.recorded_at DESC LIMIT 1", nativeQuery = true)
    Optional<Vitals> findLatestByMrn(@Param("mrn") String mrn);

    // Spring Data alternative without native query
    Optional<Vitals> findFirstByMrnOrderByRecordedAtDesc(String mrn);
}
