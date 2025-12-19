package com.ermsystem.erm.Prescription.mapper;

import com.ermsystem.erm.Prescription.dto.PrescriptionResponse;
import com.ermsystem.erm.Prescription.entity.Prescription;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-08T06:02:31+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.8 (Oracle Corporation)"
)
@Component
public class PrescriptionMapperImpl implements PrescriptionMapper {

    @Override
    public PrescriptionResponse toResponse(Prescription entity) {
        if ( entity == null ) {
            return null;
        }

        PrescriptionResponse.PrescriptionResponseBuilder prescriptionResponse = PrescriptionResponse.builder();

        prescriptionResponse.id( entity.getId() );
        prescriptionResponse.mrn( entity.getMrn() );
        prescriptionResponse.patientName( entity.getPatientName() );
        prescriptionResponse.patientGender( entity.getPatientGender() );
        prescriptionResponse.patientAge( entity.getPatientAge() );
        prescriptionResponse.weight( entity.getWeight() );
        prescriptionResponse.drugName( entity.getDrugName() );
        prescriptionResponse.dose( entity.getDose() );
        prescriptionResponse.strength( entity.getStrength() );
        prescriptionResponse.route( entity.getRoute() );
        prescriptionResponse.frequency( entity.getFrequency() );
        prescriptionResponse.quantity( entity.getQuantity() );
        prescriptionResponse.duration( entity.getDuration() );
        prescriptionResponse.refill( entity.isRefill() );
        prescriptionResponse.prescribedBy( entity.getPrescribedBy() );
        prescriptionResponse.prescribedAt( entity.getPrescribedAt() );
        prescriptionResponse.clinicName( entity.getClinicName() );
        prescriptionResponse.status( entity.getStatus() );
        prescriptionResponse.active( entity.isActive() );
        prescriptionResponse.disbursedBy( entity.getDisbursedBy() );
        prescriptionResponse.disbursedAt( entity.getDisbursedAt() );
        prescriptionResponse.createdAt( entity.getCreatedAt() );
        prescriptionResponse.updatedAt( entity.getUpdatedAt() );

        return prescriptionResponse.build();
    }
}
