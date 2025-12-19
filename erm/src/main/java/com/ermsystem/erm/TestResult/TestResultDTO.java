package com.ermsystem.erm.TestResult;

import com.ermsystem.erm.dto.AttachmentDto;
import com.ermsystem.erm.enums.OrderStatus;
import com.ermsystem.erm.enums.TestCategory;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
public class TestResultDTO {

    private Long id;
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


    private List<AttachmentDto> attachments; // attachment metadata included automatically
}





