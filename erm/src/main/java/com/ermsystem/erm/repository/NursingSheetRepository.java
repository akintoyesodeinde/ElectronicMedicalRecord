package com.ermsystem.erm.repository;

import com.ermsystem.erm.entity.NursingSheet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface NursingSheetRepository extends JpaRepository<NursingSheet, Long> {

    List<NursingSheet> findByMrnOrderByRecordedAtDesc(String mrn);

    @Query("SELECT n FROM NursingSheet n WHERE n.mrn = :mrn ORDER BY n.recordedAt DESC")
    List<NursingSheet> findAllByMrnOrdered(String mrn);

    @Query("SELECT n FROM NursingSheet n WHERE n.mrn = :mrn ORDER BY n.recordedAt DESC")
    Optional<NursingSheet> findTopByMrnOrderByRecordedAtDesc(String mrn);
}
