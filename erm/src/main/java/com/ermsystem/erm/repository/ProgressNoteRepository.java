package com.ermsystem.erm.repository;

import com.ermsystem.erm.entity.ProgressNote;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ProgressNoteRepository extends JpaRepository<ProgressNote, Long> {
    List<ProgressNote> findByMrnOrderByCreatedAtDesc(String mrn);
}
