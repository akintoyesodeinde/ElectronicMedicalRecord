package com.ermsystem.erm.TestResult;

import com.ermsystem.erm.dto.CreateTestResultRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;



@RestController
@RequestMapping("/api/test-results")
@RequiredArgsConstructor
public class TestResultController {

    private final TestResultService service;

    @PostMapping
    public TestResultDTO create(@RequestBody CreateTestResultRequest request) {
        return service.createTestResult(request);
    }

    @GetMapping("/{id}")
    public TestResultDTO getById(@PathVariable Long id) {
        return service.getTestResult(id);
    }


    @GetMapping("/mrn")
    public List<TestResultDTO> getByMrn(@RequestParam("mrn") String mrn) {
        return service.getByMrn(mrn);
    }



    @GetMapping
    public List<TestResultDTO> getAll() {
        return service.getAll();
    }
}


















