package com.ermsystem.erm.repository;

import com.ermsystem.erm.entity.Diagnosis;
import com.ermsystem.erm.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DiagnosisRepository extends JpaRepository<Diagnosis, Long> {
    List<Diagnosis> findByPatientMrn(String mrn);
    List<Diagnosis> findByPatient(Patient patient);
}
