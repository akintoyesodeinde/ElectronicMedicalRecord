package com.ermsystem.erm.Prescription.repository;

import com.ermsystem.erm.Prescription.entity.PrescriptionOrderAttachment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;



public interface PrescriptionOrderAttachmentRepository extends JpaRepository<PrescriptionOrderAttachment, Long> {
    List<PrescriptionOrderAttachment> findByPrescriptionsId(Long prescriptionsId);
}
