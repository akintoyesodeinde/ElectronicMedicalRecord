package com.ermsystem.erm.dto;

import lombok.Data;

@Data
public class NewEncounterRequest {

    private String mrn;

    private String encounterType; // outpatient, inpatient, emergency
    private String status;        // registered, in_progress, discharged, closed
    private String visitType;     // Consultation, Follow-up, Emergency

    private String clinician;
    private String reason;
    private String notes;

    // vitals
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
