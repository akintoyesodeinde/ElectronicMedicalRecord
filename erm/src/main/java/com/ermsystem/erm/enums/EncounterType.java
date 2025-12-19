package com.ermsystem.erm.enums;

public enum EncounterType {
    OUTPATIENT,
    INPATIENT,
    EMERGENCY,
    OTHER;

    public static EncounterType fromPatientType(PatientType patientType) {
        if (patientType == null) {
            return OTHER;
        }

        return switch (patientType) {
            case INPATIENT -> INPATIENT;
            case OUTPATIENT -> OUTPATIENT;
            case EMERGENCY -> EMERGENCY;
            default -> OTHER;
        };
    }
}

