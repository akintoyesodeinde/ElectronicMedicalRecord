package com.ermsystem.erm.LabOrder;

import com.ermsystem.erm.enums.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface LabOrderRepository extends JpaRepository<LabOrder, Long> {
    List<LabOrder> findByMrn(String mrn);
    List<LabOrder> findByStatus(OrderStatus status);
    long countByStatus(OrderStatus status);

    // fetch all orders requested by a clinician (by name)
    List<LabOrder> findByRequestedBy(String requestedBy);

    // optional paging queries etc. can be added later
}
