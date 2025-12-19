package com.ermsystem.erm.dto;

import com.ermsystem.erm.enums.PatientTag;
import lombok.Data;
import com.ermsystem.erm.enums.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class PatientRegistrationRequest {

    // Personal info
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
    private PatientTag patientTag;



    // Contact info
    private String addressLine;
    private String stateRegionMunicipal;
    private String cityTownDistrict;
    private String country = "Nigeria";
    private String referralSource;
    private String nokContactName;
    private String nokContactPhone;
    private String nokContactAddress;
    private RelationshipToNokContact relationshipToNokContact;

    // Social info
    private MaritalStatus maritalStatus;
    private Religion religion;
    private String race;
    private Integer numberOfChildren;
    private String highestQualification;
    private String schoolName;
    private SchoolType schoolType;

    private PreferredLanguage preferredLanguage;

    // Employment info
    private String occupation;
    private LocalDate employmentDate;


    // Billing info

    private InsuranceDependencyType insuranceDependencyType;
    private InsuranceProvider insuranceProvider;
    private String insuranceEnrolleeNumber;
    private String employerName;

    private BigDecimal addFeeItem;
    private BigDecimal amount;

    private String patientGroup;
    private PatientType patientType;
    private Action action;

}

