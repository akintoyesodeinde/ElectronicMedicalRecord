package com.ermsystem.erm.repository;

import com.ermsystem.erm.entity.CheckIn;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CheckInRepository extends JpaRepository<CheckIn, Long> {

    List<CheckIn> findByMrnOrderByScheduledAtDesc(String mrn);

    void deleteByMrn(String mrn);

    List<CheckIn> findByMrnAndCanceledFalseOrderByScheduledAtDesc(String mrn);

    Optional<CheckIn> findTopByMrnOrderByLastDateCheckinAtDesc(String mrn);
}
