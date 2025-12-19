package com.ermsystem.erm.repository;

import com.ermsystem.erm.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {}
