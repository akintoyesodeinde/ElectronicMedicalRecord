package com.ermsystem.erm.repository;

import com.ermsystem.erm.entity.MedicalDocument;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;


@Repository
public interface MedicalDocumentRepository extends JpaRepository<MedicalDocument, UUID> {
}
