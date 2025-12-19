package com.ermsystem.erm.service;

import com.ermsystem.erm.dto.DeactivatedPatientDto;

import java.util.List;

public interface DeactivatedPatientService {
    List<DeactivatedPatientDto> getAllDeactivatedPatients();
    /**
     * Reactivate patient by MRN (change Action from DEACTIVATED -> ACTIVE).
     * Returns true if patient found and reactivated, false if not found.
     */
    boolean reactivatePatientByMrn(String mrn, String performedBy);
}
