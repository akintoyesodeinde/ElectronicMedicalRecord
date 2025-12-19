package com.ermsystem.erm.repository;

import com.ermsystem.erm.entity.PastMedicalHistory;
import com.ermsystem.erm.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PastMedicalHistoryRepository extends JpaRepository<PastMedicalHistory, Long> {
    List<PastMedicalHistory> findByPatient(Patient patient);
}
