package com.ermsystem.erm.repository;

import com.ermsystem.erm.entity.ActiveMedication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ActiveMedicationRepository extends JpaRepository<ActiveMedication, Long> {

    List<ActiveMedication> findByPatient_Mrn(String patientMrn);

    Optional<ActiveMedication> findByIdAndPatient_Mrn(Long id, String patientMrn);
}
