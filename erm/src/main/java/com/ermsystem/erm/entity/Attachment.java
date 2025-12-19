package com.ermsystem.erm.entity;


import com.ermsystem.erm.TestResult.TestResult;
import jakarta.persistence.*;
import lombok.Data;

import java.util.UUID;

@Entity
@Table(name = "attachments")
@Data
public class Attachment {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(columnDefinition = "CHAR(36)", nullable = false, updatable = false)
    private UUID id;
    private String fileName;
    private String fileType;
    private long fileSize;
    private String downloadUrl;

    @ManyToOne
    @JoinColumn(name = "test_result_id")
    private TestResult testResult;
}
