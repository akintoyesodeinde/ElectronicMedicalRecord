package com.ermsystem.erm.repository;

import com.ermsystem.erm.entity.Patient;
import com.ermsystem.erm.entity.PatientProblem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PatientProblemRepository extends JpaRepository<PatientProblem, Integer> {
    List<PatientProblem> findByPatient(Patient patient);
}
