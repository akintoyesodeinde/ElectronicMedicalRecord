package com.ermsystem.erm.LabOrder;

import com.ermsystem.erm.dto.AttachmentDto;
import com.ermsystem.erm.enums.OrderType;
import com.ermsystem.erm.enums.Priority;
import com.ermsystem.erm.enums.Specimen;
import com.ermsystem.erm.enums.TestCategory;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LabOrderCreateRequest {

    @NotBlank
    private String mrn;

    @NotBlank
    private String patientName;

    private String patientGender;
    private Integer patientAge;

    @NotBlank
    private String requestedBy;

    private TestCategory testCategory;

    @NotBlank
    private String testName;

    private Priority priority;
    private OrderType orderType;

    private String clinicName;
    private LocalDateTime requestedAt;

    private String additionalNotes;
    private Specimen specimen;
    private String specimenNotes;

    private List<AttachmentDto> attachments;
}












//package com.ermsystem.erm.dto;
//
//import com.ermsystem.erm.enums.*;
//import lombok.*;
//import java.time.LocalDateTime;
//import java.util.List;
//
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
//public class LabOrderCreateRequest {
//    private String mrn;
//    private String patientName;
//    private String patientGender;
//    private Integer patientAge;
//    private String requestedBy;
//    private TestCategory testCategory;
//    private String testName;
//    private Priority priority;
//    private OrderType orderType;
//    private String clinicName;
//    private LocalDateTime requestedAt;
//    private String additionalNotes;
//
//    private Specimen specimen;
//    private String specimenNotes;
//
//    // attachments to be created by the controller converting MultipartFile -> AttachmentDto (with base64)
//    private List<AttachmentDto> attachments;
//}
