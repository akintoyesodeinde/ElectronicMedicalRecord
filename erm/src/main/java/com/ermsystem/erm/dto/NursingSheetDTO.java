package com.ermsystem.erm.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * DTO used for controller input/output.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NursingSheetDTO {
    private Long id;
    private String mrn;
    private Long patientId;        // ✅ only store the patient UUID
    private String nurseName;
    private String shift;
    private String vitalSummary;
    private String notes;
    private String observations;
    private LocalDateTime recordedAt;
}

































/**
// * DTO used for controller input/output.
// */
//@Data
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
//public class NursingSheetDTO {
//    private UUID id;
//    private String mrn;
//    private Patient patientId;        // optional: mapped from patient.id
//    private String nurseName;
//    private String shift;
//    private String vitalSummary;
//    private String notes;
//    private String observations;
//    private LocalDateTime recordedAt;
//}









//package com.ermsystem.erm.dto;
//
//import lombok.*;
//import java.time.LocalDateTime;
//import java.util.UUID;
//
///**
// * DTO used for controller input/output.
// */
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
//public class NursingSheetDTO {
//    private UUID id;
//    private String mrn;
//    private Long patientId;        // optional: mapped from patient.id
//    private String nurseName;
//    private String shift;
//    private String vitalSummary;
//    private String notes;
//    private String observations;
//    private LocalDateTime recordedAt;
//}
