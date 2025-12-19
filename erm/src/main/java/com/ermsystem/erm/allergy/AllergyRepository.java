package com.ermsystem.erm.allergy;

import com.ermsystem.erm.allergy.Allergy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface AllergyRepository extends JpaRepository<Allergy, Long> {

    // Search by patient MRN (works regardless of PK type)
    @Query("SELECT a FROM Allergy a WHERE a.patient.mrn = :mrn")
    List<Allergy> findByPatientMrn(String mrn);

    // If Patient.id is UUID (java.util.UUID) use this:
    @Query("SELECT a FROM Allergy a WHERE a.patient.id = :patientId")
    List<Allergy> findByPatientId(UUID patientId);

    // If Patient.id is Long (auto-increment) use this:
    @Query("SELECT a FROM Allergy a WHERE a.patient.id = :patientId")
    List<Allergy> findByPatientId(Long patientId);
}
