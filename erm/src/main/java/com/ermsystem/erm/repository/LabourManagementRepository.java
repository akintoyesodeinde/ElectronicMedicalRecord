package com.ermsystem.erm.repository;

import com.ermsystem.erm.entity.LabourManagement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface LabourManagementRepository extends JpaRepository<LabourManagement, UUID> {
    List<LabourManagement> findByMaternity_Mrn(String mrn);
}
