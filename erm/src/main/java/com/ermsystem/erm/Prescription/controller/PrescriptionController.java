package com.ermsystem.erm.Prescription.controller;

import com.ermsystem.erm.Prescription.dto.PrescriptionBillingDTO;
import com.ermsystem.erm.Prescription.dto.PrescriptionDTO;
import com.ermsystem.erm.Prescription.service.PrescriptionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;





@RestController
@RequestMapping("/api/prescriptions")
@RequiredArgsConstructor
public class PrescriptionController {

    private final PrescriptionService prescriptionService;

    // Create
    @PostMapping
    public ResponseEntity<PrescriptionDTO> create(@Valid @RequestBody PrescriptionDTO dto) {
        PrescriptionDTO created = prescriptionService.createPrescription(dto);
        return ResponseEntity.ok(created);
    }

    // Read single
    @GetMapping("/{id}")
    public ResponseEntity<PrescriptionDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(prescriptionService.getPrescriptionById(id));
    }

    // Read by MRN
    @GetMapping("/patient/{mrn}")
    public ResponseEntity<List<PrescriptionDTO>> getByMrn(@PathVariable String mrn) {
        return ResponseEntity.ok(prescriptionService.getPrescriptionsByMrn(mrn));
    }

    // Read all
    @GetMapping
    public ResponseEntity<List<PrescriptionDTO>> getAll() {
        return ResponseEntity.ok(prescriptionService.getAllPrescriptions());
    }

    // Update
    @PutMapping("/{id}")
    public ResponseEntity<PrescriptionDTO> update(@PathVariable Long id, @Valid @RequestBody PrescriptionDTO dto) {
        return ResponseEntity.ok(prescriptionService.updatePrescription(id, dto));
    }

    // Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        prescriptionService.deletePrescription(id);
        return ResponseEntity.noContent().build();
    }

    // FILTERS
    @GetMapping("/status/{status}")
    public ResponseEntity<List<PrescriptionDTO>> byStatus(@PathVariable String status) {
        return ResponseEntity.ok(prescriptionService.findByStatus(status));
    }

    @GetMapping("/pending")
    public ResponseEntity<List<PrescriptionDTO>> pending() {
        return ResponseEntity.ok(prescriptionService.findPending());
    }

    @GetMapping("/awaiting-billing")
    public ResponseEntity<List<PrescriptionDTO>> awaitingBilling() {
        return ResponseEntity.ok(prescriptionService.findAwaitingBilling());
    }

    @GetMapping("/awaiting-disbursement")
    public ResponseEntity<List<PrescriptionDTO>> awaitingDisbursement() {
        return ResponseEntity.ok(prescriptionService.findAwaitingDisbursement());
    }

    @GetMapping("/completed")
    public ResponseEntity<List<PrescriptionDTO>> completed() {
        return ResponseEntity.ok(prescriptionService.findCompleted());
    }

    @GetMapping("/discarded")
    public ResponseEntity<List<PrescriptionDTO>> discarded() {
        return ResponseEntity.ok(prescriptionService.findDiscarded());
    }

    @GetMapping("/refills")
    public ResponseEntity<List<PrescriptionDTO>> refills() {
        return ResponseEntity.ok(prescriptionService.findRefills());
    }

    // COUNTS
    @GetMapping("/count/status/{status}")
    public ResponseEntity<Long> countByStatus(@PathVariable String status) {
        return ResponseEntity.ok(prescriptionService.countByStatus(status));
    }

    @GetMapping("/count/pending")
    public ResponseEntity<Long> countPending() {
        return ResponseEntity.ok(prescriptionService.countPending());
    }

    // BILLING endpoints
    @PostMapping("/{id}/billing")
    public ResponseEntity<PrescriptionBillingDTO> createOrUpdateBilling(@PathVariable Long id,
                                                                        @RequestBody PrescriptionBillingDTO dto) {
        PrescriptionBillingDTO created = prescriptionService.createOrUpdateBilling(id, dto);
        return ResponseEntity.ok(created);
    }





    // DISBURSEMENT

    // DISBURSEMENT
    @PostMapping("/{id}/")
    public ResponseEntity<Void> disburse(@PathVariable Long id, @RequestParam String disbursedBy) {
        prescriptionService.disbursePrescription(id, disbursedBy);
        return ResponseEntity.ok().build();
    }

    // PDF
    @GetMapping("/{id}/pdf")
    public ResponseEntity<byte[]> printPdf(@PathVariable Long id) {
        byte[] pdf = prescriptionService.generatePrescriptionPdf(id);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("inline", "prescription-" + id + ".pdf");
        return ResponseEntity.ok().headers(headers).body(pdf);
    }
}













