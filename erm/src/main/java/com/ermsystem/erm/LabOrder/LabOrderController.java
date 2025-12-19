package com.ermsystem.erm.LabOrder;

import com.ermsystem.erm.dto.ApproveResultRequest;
import com.ermsystem.erm.dto.ResultSubmissionRequest;
import com.ermsystem.erm.dto.SpecimenCollectionRequest;
import com.ermsystem.erm.enums.OrderStatus;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Validator;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/lab")
@RequiredArgsConstructor
public class LabOrderController {

    private static final Logger log = LoggerFactory.getLogger(LabOrderController.class);

    private final LabOrderService labOrderService;
    private final ObjectMapper objectMapper;
    private final Validator validator; // Jakarta Validator for DTO validation

    /**
     * Create lab order with optional files.
     */
    @PostMapping("/orders")
    public ResponseEntity<LabOrderDto> createOrder(@RequestBody LabOrderCreateRequest req) {
        LabOrderDto created = labOrderService.createOrder(req);
        return ResponseEntity.status(201).body(created);
    }

    // ---------------- Other endpoints ----------------

    @PostMapping("/orders/{id}/specimen")
    public ResponseEntity<LabOrderDto> takeSpecimen(@PathVariable Long id,
                                                    @RequestBody SpecimenCollectionRequest req) {
        return ResponseEntity.ok(labOrderService.takeSpecimen(id, req));
    }

    @PostMapping("/orders/{id}/submit-result")
    public ResponseEntity<LabOrderDto> submitResult(@PathVariable Long id,
                                                    @RequestBody ResultSubmissionRequest req) {
        return ResponseEntity.ok(labOrderService.submitResult(id, req));
    }

    @PostMapping("/orders/{id}/approve")
    public ResponseEntity<LabOrderDto> approveResult(@PathVariable Long id,
                                                     @RequestBody ApproveResultRequest req) {
        return ResponseEntity.ok(labOrderService.approveResult(id, req));
    }

    @PostMapping("/orders/{id}/reject")
    public ResponseEntity<LabOrderDto> rejectOrder(@PathVariable Long id,
                                                   @RequestParam String reason,
                                                   @RequestHeader(value = "X-User", required = false) String user) {
        return ResponseEntity.ok(labOrderService.rejectOrder(id, reason, user));
    }

    @GetMapping("/orders")
    public ResponseEntity<List<LabOrderDto>> allOrders() {
        return ResponseEntity.ok(labOrderService.getAllOrders());
    }

    @GetMapping("/orders/status/{status}")
    public ResponseEntity<List<LabOrderDto>> byStatus(@PathVariable OrderStatus status) {
        return ResponseEntity.ok(labOrderService.getOrdersByStatus(status));
    }

    @GetMapping("/orders/count/pending")
    public ResponseEntity<Long> countPending() {
        return ResponseEntity.ok(labOrderService.countPendingOrders());
    }

    @GetMapping("/orders/{id}/imaging")
    public ResponseEntity<List<com.ermsystem.erm.LIS_RIS.ImagingResultDTO>> getImagingForOrder(@PathVariable Long id) {
        return ResponseEntity.ok(labOrderService.getImagingForOrder(id));
    }

}








