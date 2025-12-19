package com.ermsystem.erm.dto;

import lombok.Data;

@Data
public class VitalRequest {
    private String mrn;
    private Double weight;
    private Double height;
    private Double temperature;
    private Integer pulse;
    private Integer respiratoryRate;
    private String bloodPressure;
    private Integer systolic;
    private Integer diastolic;
    private Integer heartRate;
    private Integer spo2;
}
