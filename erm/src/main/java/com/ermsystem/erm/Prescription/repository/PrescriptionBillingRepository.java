package com.ermsystem.erm.Prescription.repository;


import com.ermsystem.erm.Prescription.entity.PrescriptionBilling;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface PrescriptionBillingRepository extends JpaRepository<PrescriptionBilling, Long> {
    Optional<PrescriptionBilling> findByPrescriptionId(Long prescriptionId);

}
