package com.ermsystem.erm.service;

import com.ermsystem.erm.dto.AdmissionDto;
import com.ermsystem.erm.entity.Admission;
import com.ermsystem.erm.entity.Patient;
import com.ermsystem.erm.entity.Visit;
import com.ermsystem.erm.enums.AdmissionStatus;
import com.ermsystem.erm.enums.PatientType;
import com.ermsystem.erm.enums.VisitStatus;
import com.ermsystem.erm.exception.ResourceNotFoundException;
import com.ermsystem.erm.repository.AdmissionRepository;
import com.ermsystem.erm.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;



@Service
@RequiredArgsConstructor
@Transactional
public class AdmissionService {

    private final AdmissionRepository admissionRepository;
    private final PatientRepository patientRepository;
    private final ActivityLogService logService;

    public AdmissionDto admitPatient(String mrn, AdmissionDto dto) {
        Patient patient = patientRepository.findByMrn(mrn)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with MRN: " + mrn));

        Admission admission = Admission.builder()
                .mrn(mrn)
                .patient(patient)
                .wardInfo(dto.getWardInfo())
                .admittedWard(dto.getAdmittedWard())
                .diagnosis(dto.getDiagnosis())
                .admittedBy(dto.getAdmittedBy())
                .reasonForAdmission(dto.getReasonForAdmission())
                .admissionSoapNote(dto.getAdmissionSoapNote())
                .admissionDate(dto.getAdmissionDate() == null ? LocalDateTime.now() : dto.getAdmissionDate())
                .status(AdmissionStatus.ADMITTED)
                .createdBy(dto.getCreatedBy())
                .build();

        Admission saved = admissionRepository.save(admission);

        Patient v = Patient.builder().patientType(PatientType.INPATIENT)
                .build();
        patientRepository.save(v);


        logService.log("ADMIT_PATIENT", mrn, "Admitted Patient : " + patient.getFirstName() + " " + patient.getLastName());


        return AdmissionDto.fromEntity(saved);
    }

    /**
     * Discharge: mark status DISCHARGED, set discharge summary and dischargeDate.
     * Do NOT delete the admission record (history kept).
     */
    public AdmissionDto dischargePatient(String mrn, Long admissionId, String dischargeSummary, String dischargedBy) {
        Admission admission = admissionRepository.findById(admissionId)
                .orElseThrow(() -> new ResourceNotFoundException("Admission not found: " + admissionId));

        admission.setStatus(AdmissionStatus.DISCHARGED);
        admission.setDischargeDate(LocalDateTime.now());
        admission.setDischargeSummary(dischargeSummary);
        admission.setModifiedBy(dischargedBy);

        Admission saved = admissionRepository.save(admission);

        logService.log("DISCHARGE_PATIENT", mrn, "Discharged Patient from the hospital ");


        return AdmissionDto.fromEntity(saved);
    }
}



