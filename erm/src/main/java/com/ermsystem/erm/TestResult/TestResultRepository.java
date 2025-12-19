package com.ermsystem.erm.TestResult;

import com.ermsystem.erm.TestResult.TestResult;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface TestResultRepository extends JpaRepository<TestResult, Long> {
    List<TestResult> findByMrn(String mrn);
}
