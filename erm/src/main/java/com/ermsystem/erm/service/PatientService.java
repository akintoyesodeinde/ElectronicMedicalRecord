package com.ermsystem.erm.service;

import com.ermsystem.erm.dto.PatientRegistrationRequest;
import com.ermsystem.erm.dto.PatientSummaryResponse;
import com.ermsystem.erm.entity.Patient;
import com.ermsystem.erm.entity.PatientAvatar;
import com.ermsystem.erm.enums.Action;
import com.ermsystem.erm.exception.BadRequestException;
import com.ermsystem.erm.exception.ResourceNotFoundException;
import com.ermsystem.erm.repository.PatientAvatarRepository;
import com.ermsystem.erm.repository.PatientRepository;
import com.ermsystem.erm.service.ActivityLogService;
import com.ermsystem.erm.util.MrnGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;




@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository repo;
    private final ActivityLogService logService;
    private final MrnGenerator mrnGenerator; // MUST EXIST
    private final PatientAvatarRepository avatarRepo;

    public PatientSummaryResponse register(PatientRegistrationRequest req) {
        String mrn = mrnGenerator.generate();   // Instance method

        Patient p = buildPatient(mrn, req);
        repo.save(p);


        logService.log("PATIENT_REGISTER", mrn,
                "Patient registered: " + p.getFirstName() + " " + p.getLastName());

        return new PatientSummaryResponse(
                mrn,
                p.getFirstName() + " " + p.getLastName(),
                p.getPhoneNumber(),
                p.getDateOfBirth()
        );
    }

    public Patient registerPatient(PatientRegistrationRequest req) {
        String mrn = mrnGenerator.generate();  // FIXED

        Patient p = buildPatient(mrn, req);
        repo.save(p);

        logService.log("PATIENT_REGISTER", mrn,
                "Patient registered: " + p.getFirstName() + " " + p.getLastName());

        return p;
    }

    private Patient buildPatient(String mrn, PatientRegistrationRequest req) {
        return Patient.builder()
                .mrn(mrn)
                .firstName(req.getFirstName())
                .lastName(req.getLastName())
                .middleName(req.getMiddleName())
                .title(req.getTitle())
                .sex(req.getSex())
                .dateOfBirth(req.getDateOfBirth())
                .phoneNumber(req.getPhoneNumber())
                .email(req.getEmail())
                .passportNumber(req.getPassportNumber())
                .folioNumber(req.getFolioNumber())
                .patientTag(req.getPatientTag())
                .addressLine(req.getAddressLine())
                .stateRegionMunicipal(req.getStateRegionMunicipal())
                .cityTownDistrict(req.getCityTownDistrict())
                .country("NIGERIA")
                .nokContactName(req.getNokContactName())
                .nokContactAddress(req.getNokContactAddress())
                .nokContactPhone(req.getNokContactPhone())
                .relationshipToNokContact(req.getRelationshipToNokContact())
                .patientGroup(req.getPatientGroup())
                .referralSource(req.getReferralSource())
                .maritalStatus(req.getMaritalStatus())
                .religion(req.getReligion())
                .preferredLanguage(req.getPreferredLanguage())
                .race(req.getRace())
                .numberOfChildren(req.getNumberOfChildren())
                .highestQualification(req.getHighestQualification())
                .schoolName(req.getSchoolName())
                .schoolType(req.getSchoolType())
                .occupation(req.getOccupation())
                .employmentDate(req.getEmploymentDate())
                .insuranceDependencyType(req.getInsuranceDependencyType())
                .insuranceProvider(req.getInsuranceProvider())
                .insuranceEnrolleeNumber(req.getInsuranceEnrolleeNumber())
                .employerName(req.getEmployerName())
                .action(Action.ACTIVE)
                .patientType(req.getPatientType())
                .addFeeItem(req.getAddFeeItem())
                .amount(req.getAmount())
                .createdAt(LocalDateTime.now())
                .build();
    }

    public PatientSummaryResponse findByMrn(String mrn) {
        Patient p = repo.findByMrn(mrn)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        return new PatientSummaryResponse(
                p.getMrn(),
                p.getFirstName() + " " + p.getLastName(),
                p.getPhoneNumber(),
                p.getDateOfBirth()
        );
    }

    public Patient findByMrnFull(String mrn) {
        return repo.findByMrn(mrn)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
    }



    public Patient findById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
    }




    public List<PatientSummaryResponse> searchByLastName(String lastName) {
        return repo.findByLastNameContainingIgnoreCase(lastName)
                .stream()
                .map(p -> new PatientSummaryResponse(
                        p.getMrn(),
                        p.getFirstName() + " " + p.getLastName(),
                        p.getPhoneNumber(),
                        p.getDateOfBirth()
                )).toList();
    }

    public List<Patient> findAll() {
        return repo.findAll();
    }



    @Transactional(readOnly = true)
    public List<Patient> getAllPatients() {
        return repo.findAll();
    }



    /**
     * Register patient using form data and an optional avatar file.
     * This is a new entrypoint that accepts multipart/form-data (via @ModelAttribute in controller).
     */
    @Transactional
    public PatientSummaryResponse registerWithAvatar(PatientRegistrationRequest req, MultipartFile avatar) {
        String mrn = mrnGenerator.generate();
        Patient p = buildPatient(mrn, req);
        Patient saved = repo.save(p);

        // store avatar (if present)
        if (avatar != null && !avatar.isEmpty()) {
            storeAvatarForPatient(saved, avatar);
        }

        logService.log("PATIENT_REGISTER", saved.getMrn(),
                "Patient registered: " + saved.getFirstName() + " " + saved.getLastName());

        return new PatientSummaryResponse(
                saved.getMrn(),
                saved.getFirstName() + " " + saved.getLastName(),
                saved.getPhoneNumber(),
                saved.getDateOfBirth()
        );
    }

    /**
     * Upload/replace avatar for an existing patient identified by MRN.
     */
    @Transactional
    public void uploadAvatarByMrn(String mrn, MultipartFile avatar) {
        if (avatar == null || avatar.isEmpty()) throw new BadRequestException("Avatar file is required");
        //if (avatar.getSize() > MAX_AVATAR_BYTES) throw new BadRequestException("Avatar exceeds allowed size (5MB)");

        Patient patient = repo.findByMrn(mrn).orElseThrow(() -> new ResourceNotFoundException("Patient not found: " + mrn));
        storeAvatarForPatient(patient, avatar);

        logService.log("PATIENT_PICTURE_UPLOAD", mrn, "Uploaded patient profile picture");
    }

    /**
     * Return the latest avatar for a patient by MRN (useful to serve image bytes).
     */
    @Transactional(readOnly = true)
    public PatientAvatar getAvatarByMrn(String mrn) {
        Patient patient = repo.findByMrn(mrn).orElseThrow(() -> new ResourceNotFoundException("Patient not found: " + mrn));
        return avatarRepo.findTopByPatientOrderByCreatedAtDesc(patient)
                .orElseThrow(() -> new ResourceNotFoundException("Avatar not found for patient: " + mrn));
    }

    /**
     * Internal helper to store avatar (delete previous avatars for single-avatar policy).
     */
    private void storeAvatarForPatient(Patient patient, MultipartFile file) {
        try {
            // Optionally delete previous avatars (keep only latest)
            avatarRepo.deleteByPatient(patient);

            PatientAvatar av = PatientAvatar.builder()
                    .patient(patient)
                    .fileName(file.getOriginalFilename())
                    .contentType(file.getContentType())
                    .size(file.getSize())
                    .data(file.getBytes())
                    .createdAt(Instant.now())
                    .build();
            avatarRepo.save(av);
        } catch (IOException e) {
            throw new RuntimeException("Failed to read avatar file", e);
        }
    }
}



