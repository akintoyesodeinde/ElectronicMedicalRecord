package com.ermsystem.erm.TestResult;

import com.ermsystem.erm.LabOrder.LabOrderRepository;
import com.ermsystem.erm.dto.CreateTestResultRequest;
import com.ermsystem.erm.entity.Diagnosis;
import com.ermsystem.erm.exception.NotFoundException;
import com.ermsystem.erm.service.ActivityLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;



@Service
@RequiredArgsConstructor
public class TestResultServiceImpl implements TestResultService {

    private final TestResultRepository repository;
    private final TestResultMapper mapper;
    private final LabOrderRepository labOrderRepository;
    private final ActivityLogService logService;

    @Override
    public TestResultDTO createTestResult(CreateTestResultRequest request) {
        TestResult entity = mapper.toEntity(request);
        entity.setAttachments(new ArrayList<>());

        TestResult saved = repository.save(entity);

        logService.log("CREATE_TEST_RESULT", request.getMrn(),
                "Create Test Result for Patient: " + request.getPatientName());


        return mapper.toDTO(saved);
    }

    @Override
    public TestResultDTO getTestResult(Long id) {
        return mapper.toDTO(
                repository.findById(id)
                        .orElseThrow(() -> new NotFoundException("Test result not found"))
        );
    }

    @Override
    public List<TestResultDTO> getByMrn(String mrn) {
        return repository.findByMrn(mrn)
                .stream().map(mapper::toDTO).toList();
    }

    @Override
    public List<TestResultDTO> getAll() {
        return repository.findAll()
                .stream().map(mapper::toDTO).toList();
    }



}
