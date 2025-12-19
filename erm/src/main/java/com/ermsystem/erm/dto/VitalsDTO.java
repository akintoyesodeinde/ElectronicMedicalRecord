package com.ermsystem.erm.dto;

import com.ermsystem.erm.entity.Patient;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VitalsDTO {
    private Long id;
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
    private LocalDateTime recordedAt;
    private UUID patientId;
    private String spO2;
    private Patient patient;
}














//package com.ermsystem.erm.dto;
//
//import lombok.*;
//import java.time.LocalDateTime;
//import java.util.UUID;
//
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
//public class VitalsDTO {
//    private Long id;
//    private String mrn;
//    private String weight;
//    private String height;
//    private String temperature;
//    private String pulse;
//    private String respiratoryRate;
//    private String bloodPressure;
//    private String BMI;
//    private String bodySurfaceArea;
//    private Integer systolicBloodPressure;
//    private Integer diastolicBloodPressure;
//    private String heartRate;
//    private LocalDateTime recordedAt;
//}
