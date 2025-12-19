package com.ermsystem.erm.TestResult;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;



@Entity
@Table(name = "test_results")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class TestResult {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // keep numeric for performance/history
    private Long id;

    @Column(nullable = false, length = 100)
    private String mrn;

    private String patientName;
    private Integer patientAge;
    private String testName;

    @Enumerated(EnumType.STRING)
    @Column(length = 50)
    private com.ermsystem.erm.enums.TestCategory testCategory;

    @Column(columnDefinition = "TEXT")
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

    @Enumerated(EnumType.STRING)
    @Column(length = 50)
    private com.ermsystem.erm.enums.OrderStatus status;

    private String labReference;

    @OneToMany(mappedBy = "testResult", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<TestResultAttachment> attachments;
}