package com.ermsystem.erm.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "vitals", indexes = {
        @Index(name = "idx_vitals_mrn", columnList = "mrn")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vitals {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // keep numeric for performance/history
    private Long id;

    @Column(nullable = false)
    private String mrn;


    private String weight;
    private String height;
    private String temperature;
    private String pulse;
    private String respiratoryRate;
    private String bloodPressure;
    private String bmi;
    private String bodySurfaceArea;

    private Integer systolicBloodPressure;
    private Integer diastolicBloodPressure;

    private String heartRate;
    private String spO2;

    private LocalDateTime recordedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id")
    private Patient patient;
}