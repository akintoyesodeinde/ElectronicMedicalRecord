package com.ermsystem.erm.repository;

import com.ermsystem.erm.entity.Maternity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface MaternityRepository extends JpaRepository<Maternity, UUID> {
    Optional<Maternity> findByMrn(String mrn);
}
