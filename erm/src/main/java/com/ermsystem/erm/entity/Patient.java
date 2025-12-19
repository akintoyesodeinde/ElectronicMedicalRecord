package com.ermsystem.erm.entity;

import com.ermsystem.erm.Prescription.entity.Prescription;
import com.ermsystem.erm.allergy.Allergy;
import com.ermsystem.erm.enums.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;




@Entity
@Table(name = "patients")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // keep numeric for performance/history
    private Long id;

    @Column(unique = true, nullable = false, length = 100)
    private String mrn;

    // PERSONAL INFO ------------------------------
    @JsonIgnore
    @Lob
    @Column(columnDefinition = "LONGBLOB")
    private byte[] picture;

    private String title;
    private String lastName;
    private String firstName;
    private String middleName;
    private String sex;

    private LocalDate dateOfBirth;

    private String phoneNumber;
    private String email;
    private String passportNumber;
    private String folioNumber;

    @Enumerated(EnumType.STRING)
    private PatientTag patientTag;


    // CONTACT INFO ------------------------------
    private String addressLine;
    private String stateRegionMunicipal;
    private String cityTownDistrict;

    @Column(nullable = false)
    private String country = "Nigeria";

    private String referralSource;

    private String nokContactName;
    private String nokContactPhone;
    private String nokContactAddress;

    @Enumerated(EnumType.STRING)
    private RelationshipToNokContact relationshipToNokContact;


    // SOCIAL INFO ------------------------------
    @Enumerated(EnumType.STRING)
    private MaritalStatus maritalStatus;

    @Enumerated(EnumType.STRING)
    private Religion religion;

    @Enumerated(EnumType.STRING)
    private PreferredLanguage preferredLanguage;

    private String race;
    private Integer numberOfChildren;
    private String highestQualification;

    private String occupation;
    private LocalDate employmentDate;

    private String schoolName;

    @Enumerated(EnumType.STRING)
    private SchoolType schoolType;


    // BILLING / INSURANCE ------------------------------
    @Enumerated(EnumType.STRING)
    private InsuranceDependencyType insuranceDependencyType;

    @Enumerated(EnumType.STRING)
    private InsuranceProvider insuranceProvider;

    private String insuranceEnrolleeNumber;
    private String employerName;

    private BigDecimal amount;
    private BigDecimal addFeeItem;

    private String patientGroup;

    @Enumerated(EnumType.STRING)
    private PatientType patientType;

    @Enumerated(EnumType.STRING)
    private Action action;

    private LocalDateTime lastUpdateAt;
    private LocalDateTime createdAt;


    // RELATIONSHIPS ------------------------------

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "patient_id")
    private List<Admission> admission = new ArrayList<>();

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "patient_identity")
    private List<DischargeRecord> discharged = new ArrayList<>();

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "patient_id")
    private List<ActiveMedication> activeMedications = new ArrayList<>();

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "patient_id")
    private List<pastMedications> pastMedications = new ArrayList<>();

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "patient_id")
    private List<Encounter> encounters = new ArrayList<>();

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "patient_id")
    private List<Prescription> prescription = new ArrayList<>();

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "patient_id")
    private List<PastMedicalHistory> pastMedicalConditions = new ArrayList<>();

    private String notes;

    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Vitals> vitals = new ArrayList<>();

    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<NursingSheet> nursingSheet = new ArrayList<>();

    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Allergy> allergies = new ArrayList<>();

    @OneToOne(mappedBy = "patient", cascade = CascadeType.ALL, orphanRemoval = true)
    private AntenatalCare antenatalCare;

    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Diagnosis> diagnosis = new ArrayList<>();

    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PatientProblem> patientProblem = new ArrayList<>();
}



