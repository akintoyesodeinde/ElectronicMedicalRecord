package com.ermsystem.erm.Prescription.mapper;


import com.ermsystem.erm.Prescription.dto.PrescriptionBillingCreateRequest;
import com.ermsystem.erm.Prescription.dto.PrescriptionBillingDTO;
import com.ermsystem.erm.Prescription.dto.PrescriptionBillingResponse;
import com.ermsystem.erm.Prescription.entity.Prescription;
import com.ermsystem.erm.Prescription.entity.PrescriptionBilling;
import org.mapstruct.*;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface PrescriptionBillingMapper {
    PrescriptionBillingMapper INSTANCE = Mappers.getMapper(PrescriptionBillingMapper.class);

//    @Mapping(target = "id", ignore = true)
//    @Mapping(target = "prescription", source = "prescription")
//    @Mapping(target = "billedAt", expression = "java(OffsetDateTime.now())")
//    // Set paymentCompletedAt either now or null
//    @Mapping(target = "paymentCompletedAt", expression = "java(request.isPaymentCompleted() ? OffsetDateTime.now() : null)")
//    PrescriptionBilling toEntity(PrescriptionBillingCreateRequest request, Prescription prescription);
//
//
//    // response mapping
//    @Mapping(target = "prescriptionId", expression = "java(entity.getPrescription() != null ? entity.getPrescription().getId() : null)")
//    PrescriptionBillingResponse toResponse(PrescriptionBilling entity);


    @Mapping(target = "id", ignore = true)
    @Mapping(target = "prescription", source = "prescription")
    PrescriptionBilling toEntity(PrescriptionBillingCreateRequest request, Prescription prescription);


    // response mapping
    @Mapping(target = "prescriptionId", expression = "java(entity.getPrescription() != null ? entity.getPrescription().getId() : null)")
    PrescriptionBillingResponse toResponse(PrescriptionBilling entity);


    public static PrescriptionBillingDTO toDto(PrescriptionBilling b) {
        if (b == null) return null;
        return PrescriptionBillingDTO.builder()
                .id(b.getId())
                .prescriptionId(b.getPrescription() != null ? b.getPrescription().getId() : null)
                .billedBy(b.getBilledBy())
                .billedAt(b.getBilledAt())
                .unitPrice(b.getUnitPrice())
                .totalQty(b.getTotalQty())
                .amount(b.getAmount())
                .currency(b.getCurrency())
                .drugName(b.getDrugName())
                .patientName(b.getPatientName())
                .strength(b.getStrength())
                .refill(b.isRefill())
                .frequency(b.getFrequency())
                .duration(b.getDuration())
                .route(b.getRoute())
                .dose(b.getDose())
                .note(b.getNote())
                .build();
    }

    public static PrescriptionBilling toEntity(PrescriptionBillingDTO dto, Prescription prescription) {
        if (dto == null) return null;
        return PrescriptionBilling.builder()
                .id(dto.getId())
                .prescription(prescription)
                .billedBy(dto.getBilledBy())
                .billedAt(dto.getBilledAt())
                .unitPrice(dto.getUnitPrice())
                .totalQty(dto.getTotalQty())
                .amount(dto.getAmount())
                .currency(dto.getCurrency())
                .drugName(dto.getDrugName())
                .patientName(dto.getPatientName())
                .strength(dto.getStrength())
                .refill(dto.isRefill())
                .frequency(dto.getFrequency())
                .duration(dto.getDuration())
                .route(dto.getRoute())
                .dose(dto.getDose())
                .note(dto.getNote())
                .build();
    }


    public static void updateEntityFromDto(PrescriptionBillingDTO dto, PrescriptionBilling entity) {
        if (dto.getBilledBy() != null) entity.setBilledBy(dto.getBilledBy());
        if (dto.getBilledAt() != null) entity.setBilledAt(dto.getBilledAt());
        if (dto.getUnitPrice() != null) entity.setUnitPrice(dto.getUnitPrice());
        if (dto.getTotalQty() != null) entity.setTotalQty(dto.getTotalQty());
        if (dto.getAmount() != null) entity.setAmount(dto.getAmount());
        if (dto.getCurrency() != null) entity.setCurrency(dto.getCurrency());
        if (dto.getDrugName() != null) entity.setDrugName(dto.getDrugName());
        if (dto.getPatientName() != null) entity.setPatientName(dto.getDrugName());
        if (dto.getDose() != null) entity.setDose(dto.getDose());
        if (dto.getNote() != null) entity.setNote(dto.getNote());
        if (dto.getRoute() != null) entity.setRoute(dto.getRoute());
        if (dto.getDuration() != null) entity.setDuration(dto.getDuration());
        if (dto.getFrequency() != null) entity.setFrequency(dto.getFrequency());
        if (dto.getStrength() != null) entity.setStrength(dto.getStrength());
        if (dto.isRefill()) entity.setRefill(true);


    }
}