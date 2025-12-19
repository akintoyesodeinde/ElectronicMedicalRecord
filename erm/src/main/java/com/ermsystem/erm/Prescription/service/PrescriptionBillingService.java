package com.ermsystem.erm.Prescription.service;




import com.ermsystem.erm.Prescription.dto.BillingRequest;
import com.ermsystem.erm.Prescription.dto.PrescriptionSummaryDTO;

import java.util.UUID;

/**
 * Handles billing lifecycle for prescriptions (create/update payment info).
 */
public interface PrescriptionBillingService {

    /**
     * Create or update billing for the given prescription.
     * If markPaymentCompleted=true, marks payment complete and returns updated prescription summary.
     */
    PrescriptionSummaryDTO createOrUpdateBilling(BillingRequest request);

    /**
     * Mark payment as completed (set payment reference and completed_at).
     * This should be idempotent.
     */
    PrescriptionSummaryDTO completePayment(Long billingId, String paymentReference);

    /**
     * Fetch billing summary by prescriptionId (optional convenience).
     */
    // BillingSummaryDTO getBillingByPrescriptionId(UUID prescriptionId);
}
