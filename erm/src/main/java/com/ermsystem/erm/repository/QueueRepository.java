package com.ermsystem.erm.repository;

import com.ermsystem.erm.entity.QueueItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;



@Repository
public interface QueueRepository extends JpaRepository<QueueItem, Long> {
    List<QueueItem> findByClinicOrderByCreatedAtAsc(String clinic);
    List<QueueItem> findByMrnOrderByCreatedAtAsc(String mrn);
    List<QueueItem> findByClinicAndStatusOrderByCreatedAtAsc(String clinic, String status);
    Optional<QueueItem> findFirstByClinicAndStatusOrderByCreatedAtAsc(String clinic, String status);
}
