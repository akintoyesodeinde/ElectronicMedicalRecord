package com.ermsystem.erm.dto;

import com.ermsystem.erm.enums.OrderStatus;
import com.ermsystem.erm.enums.TestCategory;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class CreateTestResultRequest {

    private String mrn;
    private String patientName;
    private Integer patientAge;
    private String testName;
    private TestCategory testCategory;

    private String result;
    private String flag;
    private String units;
    private String normalRange;

    private String takenBy;
    private String submittedBy;
    private String approvedBy;
    private String requestedBy;

    private String clinicName;
    private LocalDate presentDate;
    private LocalDateTime requestedAt;
    private LocalDateTime performedAt;
    private LocalDateTime submittedAt;
    private LocalDateTime approvedAt;

    private OrderStatus status;
    private String labReference;
}
