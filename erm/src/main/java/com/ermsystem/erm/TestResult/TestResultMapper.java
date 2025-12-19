package com.ermsystem.erm.TestResult;

import com.ermsystem.erm.TestResult.TestResult;
import com.ermsystem.erm.TestResult.TestResultAttachment;
import com.ermsystem.erm.TestResult.TestResultDTO;
import com.ermsystem.erm.dto.AttachmentDto;
import com.ermsystem.erm.dto.CreateTestResultRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TestResultMapper {

    // ================================
    //   ENTITY → DTO (Response)
    // ================================
    @Mapping(target = "attachments", source = "attachments", qualifiedByName = "attachmentsToDto")
    TestResultDTO toDTO(TestResult entity);

    // ===================================
    //   REQUEST → ENTITY (Create Request)
    // ===================================
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "attachments", ignore = true)   // attachments added separately
    TestResult toEntity(CreateTestResultRequest req);

    // ====================================
    //  ATTACHMENTS MAPPING (ENTITY → DTO)
    // ====================================
    @Named("attachmentsToDto")
    default List<AttachmentDto> mapAttachmentList(List<TestResultAttachment> attachments) {
        if (attachments == null) return null;

        return attachments.stream().map(a -> AttachmentDto.builder()
                .id(a.getId())
                .fileName(a.getFilename())
                .contentType(a.getContentType())
                .size(a.getFileSize())
                .build()
        ).toList();
    }
}








//package com.ermsystem.erm.mapper;
//
//import com.ermsystem.erm.dto.CreateTestResultRequest;
//import com.ermsystem.erm.TestResult.TestResultDTO;
//import com.ermsystem.erm.TestResult.TestResult;
//import org.springframework.stereotype.Component;
//
//@Component
//public class TestResultMapper {
//
//    public TestResult toEntity(CreateTestResultRequest request) {
//        return TestResult.builder()
//                .mrn(request.getMrn())
//                .patientName(request.getPatientName())
//                .patientAge(request.getPatientAge())
//                .testName(request.getTestName())
//                .testCategory(request.getTestCategory())
//                .result(request.getResult())
//                .flag(request.getFlag())
//                .units(request.getUnits())
//                .normalRange(request.getNormalRange())
//                .takenBy(request.getTakenBy())
//                .submittedBy(request.getSubmittedBy())
//                .approvedBy(request.getApprovedBy())
//                .requestedBy(request.getRequestedBy())
//                .clinicName(request.getClinicName())
//                .presentDate(request.getPresentDate())
//                .requestedAt(request.getRequestedAt())
//                .performedAt(request.getPerformedAt())
//                .submittedAt(request.getSubmittedAt())
//                .approvedAt(request.getApprovedAt())
//                .status(request.getStatus())
//                .labReference(request.getLabReference())
//                .build();
//    }
//
//    public TestResultDTO toDTO(TestResult result) {
//        TestResultDTO dto = new TestResultDTO();
//        dto.setId(result.getId());
//        dto.setMrn(result.getMrn());
//        dto.setPatientName(result.getPatientName());
//        dto.setPatientAge(result.getPatientAge());
//        dto.setTestName(result.getTestName());
//        dto.setTestCategory(result.getTestCategory());
//        dto.setResult(result.getResult());
//        dto.setFlag(result.getFlag());
//        dto.setUnits(result.getUnits());
//        dto.setNormalRange(result.getNormalRange());
//        dto.setTakenBy(result.getTakenBy());
//        dto.setSubmittedBy(result.getSubmittedBy());
//        dto.setApprovedBy(result.getApprovedBy());
//        dto.setRequestedBy(result.getRequestedBy());
//        dto.setClinicName(result.getClinicName());
//        dto.setPresentDate(result.getPresentDate());
//        dto.setRequestedAt(result.getRequestedAt());
//        dto.setPerformedAt(result.getPerformedAt());
//        dto.setSubmittedAt(result.getSubmittedAt());
//        dto.setApprovedAt(result.getApprovedAt());
//        dto.setStatus(result.getStatus());
//        dto.setLabReference(result.getLabReference());
//
//        dto.setAttachments(result.getAttachments()); // << important
//
//        return dto;
//    }
//}
