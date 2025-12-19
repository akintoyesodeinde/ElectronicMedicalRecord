package com.ermsystem.erm.repository;

import com.ermsystem.erm.entity.PdfRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PdfRecordRepository extends JpaRepository<PdfRecord, UUID> {
//    List<PdfRecord> findByMrnOrderByCreatedAtDesc(String mrn);
}
