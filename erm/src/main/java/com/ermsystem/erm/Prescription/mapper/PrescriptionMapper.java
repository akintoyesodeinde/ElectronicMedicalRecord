package com.ermsystem.erm.Prescription.mapper;

import com.ermsystem.erm.Prescription.dto.PrescriptionDTO;
import com.ermsystem.erm.Prescription.dto.PrescriptionResponse;
import com.ermsystem.erm.Prescription.entity.Prescription;
import com.ermsystem.erm.Prescription.entity.PrescriptionOrderAttachment;
import com.ermsystem.erm.dto.AttachmentDto;
import com.ermsystem.erm.entity.Patient;
import org.mapstruct.*;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;

@Mapper(componentModel = "spring")
public interface PrescriptionMapper {

//    @Mapping(target = "id", ignore = true)
//    @Mapping(target = "mrn", source = "patient.mrn")
//    @Mapping(target = "patient", source = "patient")
//    @Mapping(target = "patientName", expression = "java(buildPatientFullName(patient))")
//    @Mapping(target = "patientGender", source = "patient.sex")
//    @Mapping(target = "patientAge", expression = "java(calculateAge(patient.getDateOfBirth()))")
//    @Mapping(target = "weight", ignore = true) // if weight is stored elsewhere
//    @Mapping(target = "status", constant = "AWAITING_BILLING")
//    @Mapping(target = "prescribedAt", expression = "java(java.time.OffsetDateTime.now())")
//    @Mapping(target = "createdAt", expression = "java(java.time.OffsetDateTime.now())")
//    Prescription toEntity(PrescriptionCreateRequest request, Patient patient);


    PrescriptionResponse toResponse(Prescription entity);


    // Helpers injected into MapStruct

    default Integer calculateAge(LocalDate dob) {
        if (dob == null) return null;
        return Period.between(dob, LocalDate.now()).getYears();
    }

    default String buildPatientFullName(Patient p) {
        StringBuilder sb = new StringBuilder();
        if (p.getFirstName() != null) sb.append(p.getFirstName()).append(" ");
        if (p.getMiddleName() != null) sb.append(p.getMiddleName()).append(" ");
        if (p.getLastName() != null) sb.append(p.getLastName());
        return sb.toString().trim();
    }



    public static PrescriptionDTO toDto(Prescription entity) {
        if (entity == null) return null;
        return PrescriptionDTO.builder()
                .id(entity.getId())
                .mrn(entity.getMrn())
                .drugName(entity.getDrugName())
                .dose(entity.getDose())
                .route(entity.getRoute())
                .quantity(entity.getQuantity())
                .frequency(entity.getFrequency())
                .duration(entity.getDuration())
                .clinicName(entity.getClinicName())
                .disbursedBy(entity.getDisbursedBy())
                .prescribedBy(entity.getPrescribedBy())
                .patientId(entity.getPatient() != null ? entity.getPatient().getId() : null)
                .disbursedAt(entity.getDisbursedAt())
                .prescribedAt(entity.getPrescribedAt())
                .Active(entity.isActive())
                .administrationInstructionUsage(entity.getAdministrationInstructionUsage())
                .patientGender(entity.getPatientGender())
                .patientName(entity.getPatientName())
                .patientAge(entity.getPatientAge()).status(entity.getStatus())
                .refill(entity.isRefill())
                .createdAt(entity.getCreatedAt())
                .build();
    }

    public static Prescription toEntity(PrescriptionDTO dto, Patient patient) {
        if (dto == null) return null;
        return Prescription.builder()
                .id(dto.getId())
                .mrn(dto.getMrn())
                .drugName(dto.getDrugName())
                .dose(dto.getDose())
                .route(dto.getRoute())
                .quantity(dto.getQuantity())
                .frequency(dto.getFrequency())
                .duration(dto.getDuration())
                .prescribedAt(dto.getPrescribedAt())
                .prescribedBy(dto.getPrescribedBy())
                .patientAge(dto.getPatientAge())
                .patient(patient)
                .clinicName(dto.getClinicName())
                .patientName(dto.getPatientName())
                .disbursedBy(dto.getDisbursedBy())
                .refill(dto.isRefill())
                .active(dto.isActive())
                .administrationInstructionUsage(dto.getAdministrationInstructionUsage())
                .patientGender(dto.getPatientGender())
                .disbursedAt(dto.getDisbursedAt()).createdAt(dto.getCreatedAt())
                .strength(dto.getStrength())
                .status(dto.getStatus())
                .build();


    }
     //.administrationInstructionUsage(dto.getAdministrationInstructionUsage())
//.administrationInstruction(dto.getAdministrationInstructionUsage())
    public static void updateEntityFromDto(PrescriptionDTO dto, Prescription entity, Patient patient) {
        if (dto.getMrn() != null) entity.setMrn(dto.getMrn());
        if (dto.getDrugName() != null) entity.setDrugName(dto.getDrugName());
        if (dto.getDose() != null) entity.setDose(dto.getDose());
        if (dto.getRoute() != null) entity.setRoute(dto.getRoute());
        if (dto.getQuantity() != null) entity.setQuantity(dto.getQuantity());
        if (dto.getFrequency() != null) entity.setFrequency(dto.getFrequency());
        if (dto.getDuration() != null) entity.setDuration(dto.getDuration());
        if (dto.getPrescribedAt() != null) entity.setPrescribedAt(dto.getPrescribedAt());
        if (dto.getPrescribedBy() != null) entity.setPrescribedBy(dto.getPrescribedBy());
        if (dto.getPatientAge() != null) entity.setPatientAge(dto.getPatientAge());
        if (patient != null) entity.setPatient(patient);
    }



    // ====================================
    //  ATTACHMENTS MAPPING (ENTITY → DTO)
    // ====================================
    @Named("attachmentsToDto")
    default List<AttachmentDto> mapAttachmentList(List<PrescriptionOrderAttachment> attachments) {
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






