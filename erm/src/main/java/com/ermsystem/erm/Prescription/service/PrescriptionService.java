package com.ermsystem.erm.Prescription.service;

import com.ermsystem.erm.Prescription.dto.PrescriptionBillingDTO;
import com.ermsystem.erm.Prescription.dto.PrescriptionDTO;

import java.util.List;
import java.util.UUID;

public interface PrescriptionService {
    PrescriptionDTO createPrescription(PrescriptionDTO dto);
    PrescriptionDTO getPrescriptionById(Long id);
    List<PrescriptionDTO> getPrescriptionsByMrn(String mrn);
    List<PrescriptionDTO> getAllPrescriptions();
    PrescriptionDTO updatePrescription(Long id, PrescriptionDTO dto);
    void deletePrescription(Long id);

    // lifecycle operations
    PrescriptionBillingDTO createOrUpdateBilling(Long prescriptionId, PrescriptionBillingDTO billingDto);
    //PrescriptionDTO markPaymentCompleted(UUID prescriptionId, String paymentReference, String billedBy);
    PrescriptionDTO disbursePrescription(Long prescriptionId, String disbursedBy);

    // filters & counts
    List<PrescriptionDTO> findByStatus(String status); // status name string
    List<PrescriptionDTO> findPending(); // awaiting billing + awaiting disbursement
    List<PrescriptionDTO> findAwaitingBilling();
    List<PrescriptionDTO> findAwaitingDisbursement();
    List<PrescriptionDTO> findCompleted();
    List<PrescriptionDTO> findDiscarded();
    List<PrescriptionDTO> findRefills();

    long countByStatus(String status);
    long countPending();

    // PDF
    byte[] generatePrescriptionPdf(Long prescriptionId);
}
