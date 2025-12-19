package com.ermsystem.erm.LabOrder;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface LabAttachmentRepository extends JpaRepository<LabOrderAttachment, Long>{
    List<LabOrderAttachment> findByLabOrderId(Long labOrderId);
}
