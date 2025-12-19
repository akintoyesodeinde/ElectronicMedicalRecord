package com.ermsystem.erm.TestResult;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "test_result_access_log",
        indexes = {@Index(name = "idx_doc_access_test_document", columnList = "test_result_id")})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TestResultAccessLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long testResultId;

    private String mrn;

    private String action;
    private String accessedBy;
    private Instant accessedAt;
    private String ipAddress;
}
