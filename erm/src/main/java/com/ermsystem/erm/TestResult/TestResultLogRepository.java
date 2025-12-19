package com.ermsystem.erm.TestResult;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TestResultLogRepository extends JpaRepository<TestResultAccessLog, Long> {
}
