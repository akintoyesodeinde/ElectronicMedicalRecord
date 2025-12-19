package com.ermsystem.erm.repository;

import com.ermsystem.erm.entity.AntenatalCare;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface AntenatalCareRepository extends JpaRepository<AntenatalCare, Long> {

    List<AntenatalCare> findByMaternity_Mrn(String mrn);

    Optional<AntenatalCare> findByMrn(String mrn);
}


