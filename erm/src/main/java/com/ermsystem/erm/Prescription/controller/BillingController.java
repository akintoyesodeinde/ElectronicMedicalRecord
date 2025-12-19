package com.ermsystem.erm.Prescription.controller;


import com.ermsystem.erm.Prescription.service.PrescriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/billing")
@RequiredArgsConstructor
public class BillingController {

    private final PrescriptionService prescriptionService;

//    // Create billing record for a prescription -- cashier enters amount etc.
//    @PostMapping("/prescription/{prescriptionId}")
//    public ResponseEntity<PrescriptionBillingDTO> createBilling(@PathVariable UUID prescriptionId,
//                                                                @RequestBody PrescriptionBillingDTO billingDTO) {
//        PrescriptionBillingDTO created = prescriptionService.createBilling(prescriptionId, billingDTO);
//        return ResponseEntity.ok(created);
//    }
//
//    @GetMapping("/prescription/{prescriptionId}")
//    public ResponseEntity<PrescriptionBillingDTO> getBilling(@PathVariable UUID prescriptionId) {
//        return ResponseEntity.ok(prescriptionService.getBillingForPrescription(prescriptionId));
//    }

//    // Mark payment as completed (this should update prescription status to AWAITING_DISBURSEMENT)
//    @PostMapping("/payment/{billingId}/complete")
//    public ResponseEntity<PrescriptionBillingDTO> completePayment(@PathVariable UUID billingId,
//                                                                  @RequestParam String paymentRef) {
//        return ResponseEntity.ok(prescriptionService.markPaymentCompleted(billingId, paymentRef));
//    }
}
