package com.ermsystem.erm.Prescription.mapper;

import com.ermsystem.erm.Prescription.dto.PrescriptionBillingCreateRequest;
import com.ermsystem.erm.Prescription.dto.PrescriptionBillingResponse;
import com.ermsystem.erm.Prescription.entity.Prescription;
import com.ermsystem.erm.Prescription.entity.PrescriptionBilling;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-08T06:02:24+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.8 (Oracle Corporation)"
)
@Component
public class PrescriptionBillingMapperImpl implements PrescriptionBillingMapper {

    @Override
    public PrescriptionBilling toEntity(PrescriptionBillingCreateRequest request, Prescription prescription) {
        if ( request == null && prescription == null ) {
            return null;
        }

        PrescriptionBilling.PrescriptionBillingBuilder prescriptionBilling = PrescriptionBilling.builder();

        if ( request != null ) {
            prescriptionBilling.billedBy( request.getBilledBy() );
            prescriptionBilling.amount( request.getAmount() );
            prescriptionBilling.unitPrice( request.getUnitPrice() );
            prescriptionBilling.totalQty( request.getTotalQty() );
            prescriptionBilling.note( request.getNote() );
        }
        if ( prescription != null ) {
            prescriptionBilling.prescription( prescription );
            prescriptionBilling.duration( prescription.getDuration() );
            prescriptionBilling.drugName( prescription.getDrugName() );
            prescriptionBilling.dose( prescription.getDose() );
            prescriptionBilling.route( prescription.getRoute() );
            prescriptionBilling.patientName( prescription.getPatientName() );
            prescriptionBilling.strength( prescription.getStrength() );
            prescriptionBilling.refill( prescription.isRefill() );
            prescriptionBilling.frequency( prescription.getFrequency() );
            prescriptionBilling.status( prescription.getStatus() );
        }

        return prescriptionBilling.build();
    }

    @Override
    public PrescriptionBillingResponse toResponse(PrescriptionBilling entity) {
        if ( entity == null ) {
            return null;
        }

        PrescriptionBillingResponse.PrescriptionBillingResponseBuilder prescriptionBillingResponse = PrescriptionBillingResponse.builder();

        prescriptionBillingResponse.id( entity.getId() );
        prescriptionBillingResponse.billedBy( entity.getBilledBy() );
        prescriptionBillingResponse.billedAt( entity.getBilledAt() );
        prescriptionBillingResponse.amount( entity.getAmount() );
        prescriptionBillingResponse.unitPrice( entity.getUnitPrice() );
        prescriptionBillingResponse.totalQty( entity.getTotalQty() );
        prescriptionBillingResponse.note( entity.getNote() );

        prescriptionBillingResponse.prescriptionId( entity.getPrescription() != null ? entity.getPrescription().getId() : null );

        return prescriptionBillingResponse.build();
    }
}
