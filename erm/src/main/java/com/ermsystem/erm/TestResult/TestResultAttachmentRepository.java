package com.ermsystem.erm.TestResult;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface TestResultAttachmentRepository extends JpaRepository<TestResultAttachment, Long> {

    List<TestResultAttachment> findByTestResultId(Long testResultId);
}






