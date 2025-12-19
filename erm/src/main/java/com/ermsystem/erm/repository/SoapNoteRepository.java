package com.ermsystem.erm.repository;

import com.ermsystem.erm.entity.SoapNote;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface SoapNoteRepository extends JpaRepository<SoapNote, Long> {
    List<SoapNote> findByMrnOrderByCreatedAtDesc(String mrn);
    List<SoapNote> findByVisitId(Long visitId);
    List<SoapNote> findByEncounterId(Long encounterId);
}
