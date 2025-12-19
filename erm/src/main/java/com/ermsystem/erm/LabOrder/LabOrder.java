package com.ermsystem.erm.LabOrder;

import com.ermsystem.erm.enums.*;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "lab_orders", indexes = {
        @Index(name = "idx_lab_order_mrn", columnList = "mrn"),
        @Index(name = "idx_lab_order_status", columnList = "status")
})



@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LabOrder {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // keep numeric for performance/history
    private Long id;

    @Column(nullable = false)
    private String mrn;

    @Column(nullable = false)
    private String patientName;

    private String patientGender;
    private Integer patientAge;

    private String requestedBy;

    @Enumerated(EnumType.STRING)
    private TestCategory testCategory;

    private String testName;

    @Enumerated(EnumType.STRING)
    private Priority priority;

    @Enumerated(EnumType.STRING)
    private OrderType orderType;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    @Enumerated(EnumType.STRING)
    private Specimen specimen;

    private String specimenNotes;

    private String clinicName;
    private LocalDateTime requestedAt;

    private String takenBy;
    private LocalDateTime specimenTakenAt;

    private String submittedBy;
    private LocalDateTime submittedAt;

    private String approvedBy;
    private LocalDateTime approvedAt;

    private boolean rejected;
    private String rejectionReason;

    @Column(columnDefinition = "TEXT")
    private String additionalNotes;

    private boolean archived;

    @OneToMany(mappedBy = "labOrder", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<LabOrderAttachment> attachments;
}
