package com.ermsystem.erm.Prescription.service;




import com.ermsystem.erm.Prescription.enums.PrescriptionOrderStatus;

import java.util.Map;

/**
 * Lightweight service meant for dashboards / counters.
 */
public interface PrescriptionReportingService {

    /**
     * Return a map of counts by status (including Pending count).
     * Example: { "AWAITING_BILLING": 10, "AWAITING_DISBURSEMENT": 5, "COMPLETED": 200, "PENDING": 15 }
     * Note: PENDING is a virtual group (AWAITING_BILLING + AWAITING_DISBURSEMENT).
     */
    Map<String, Long> getCountsByStatus();

    long countByStatus(PrescriptionOrderStatus status);
}
