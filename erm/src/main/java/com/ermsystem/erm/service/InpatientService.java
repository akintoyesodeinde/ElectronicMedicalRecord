package com.ermsystem.erm.service;

import com.ermsystem.erm.dto.InpatientDto;

import java.util.List;

public interface InpatientService {
    /**
     * Returns all patients currently admitted (Admission.status == ADMITTED)
     */
    List<InpatientDto> getAllInpatients();
}
