package com.ermsystem.erm.repository;

import com.ermsystem.erm.entity.Encounter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface EncounterRepository extends JpaRepository<Encounter, Long> {
    List<Encounter> findByPatientMrn(String mrn);

    List<Encounter> findByVisitId(Long visitId);

    Optional<Encounter> findById(Long id);

    @Query("""
            SELECT e FROM Encounter e
            WHERE e.encounterDate = (
                SELECT MAX(e2.encounterDate) FROM Encounter e2 WHERE e2.patient.mrn = e.patient.mrn
            )
            AND e.encounterDate >= :threshold
            """)
    List<Encounter> findLatestEncounterPerPatientSince(@Param("threshold") LocalDateTime threshold);
}