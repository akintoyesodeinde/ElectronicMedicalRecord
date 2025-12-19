package com.ermsystem.erm.repository;


import com.ermsystem.erm.entity.Patient;
import com.ermsystem.erm.enums.Action;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    Optional<Patient> findByMrn(String mrn);

    List<Patient> findByLastNameContainingIgnoreCase(String lastName);

    @Query(value = "SELECT p.mrn FROM patients p ORDER BY p.created_at DESC LIMIT 1", nativeQuery = true)
    String findLastMrn();

    List<Patient> findByAction(Action action);
}

































