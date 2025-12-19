package com.ermsystem.erm.Prescription.repository.projection;

import com.ermsystem.erm.Prescription.enums.PrescriptionOrderStatus;

import java.time.OffsetDateTime;
import java.util.UUID;

public interface PrescriptionView {
    Long getId();
    String getMrn();
    String getPatientName();
    String getPatientGender();
    Integer getPatientAge();
    String getDrugName();
    String getDose();
    String getRoute();
    String getFrequency();
    Integer getQuantity();
    String getDuration();
    String getAdministrationInstruction();
    OffsetDateTime getPrescribedAt();
    String getPrescribedBy();
    Boolean getActive();
    String getClinicName();
    String getWeight();
    PrescriptionOrderStatus getStatus();
    Boolean getRefill();
}
