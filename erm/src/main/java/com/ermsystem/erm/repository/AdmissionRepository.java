package com.ermsystem.erm.repository;

import com.ermsystem.erm.entity.Admission;
import com.ermsystem.erm.entity.Patient;
import com.ermsystem.erm.enums.AdmissionStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface AdmissionRepository extends JpaRepository<Admission, Long> {

    List<Admission> findByMrnOrderByAdmissionDateDesc(String mrn);

    Optional<Admission> findTopByPatientOrderByAdmissionDateDesc(Patient patient);

    List<Admission> findByStatus(AdmissionStatus status);

    Optional<Admission> findByMrn(String mrn);

    void deleteByMrn(String mrn);

    @Query("""
        SELECT a FROM Admission a
        WHERE a.mrn IN :mrns
          AND a.admissionDate = (
              SELECT MAX(a2.admissionDate)
              FROM Admission a2
              WHERE a2.mrn = a.mrn
          )
    """)
    List<Admission> findLatestAdmissionsForMrns(@Param("mrns") List<String> mrns);

    Optional<Admission> findTopByMrnOrderByAdmissionDateDesc(String mrn);
}
