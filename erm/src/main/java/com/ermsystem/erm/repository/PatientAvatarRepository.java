package com.ermsystem.erm.repository;

import com.ermsystem.erm.entity.Patient;
import com.ermsystem.erm.entity.PatientAvatar;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PatientAvatarRepository extends JpaRepository<PatientAvatar, Long> {
    Optional<PatientAvatar> findTopByPatientOrderByCreatedAtDesc(Patient patient);
    void deleteByPatient(Patient patient);
}
