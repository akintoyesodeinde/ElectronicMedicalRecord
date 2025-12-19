package com.ermsystem.erm.DrugInteractionAllergyCheck.repository;



import com.ermsystem.erm.DrugInteractionAllergyCheck.domain.MedicationOrder;
import com.ermsystem.erm.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MedicationOrderRepository extends JpaRepository<MedicationOrder, Long> {
    List<MedicationOrder> findByPatientAndStatus(Patient patient, com.ermsystem.erm.DrugInteractionAllergyCheck.domain.MedicationStatus status);
    List<MedicationOrder> findByPatient(Patient patient);
}

