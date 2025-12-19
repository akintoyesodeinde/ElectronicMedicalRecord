package com.ermsystem.erm.enums;

public enum EncounterStatus {
    REGISTERED,
    IN_PROGRESS,
    DISCHARGED,
    CLOSED;

    public boolean isTerminal() {
        return this == DISCHARGED || this == CLOSED;
    }
}
