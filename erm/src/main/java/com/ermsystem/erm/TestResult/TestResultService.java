package com.ermsystem.erm.TestResult;

import com.ermsystem.erm.dto.CreateTestResultRequest;

import java.util.List;
import java.util.UUID;

public interface TestResultService {

    TestResultDTO createTestResult(CreateTestResultRequest request);

    TestResultDTO getTestResult(Long id);

    List<TestResultDTO> getByMrn(String mrn);

    List<TestResultDTO> getAll();

    //void addAttachments(UUID id, List<MultipartFile> files);


}
