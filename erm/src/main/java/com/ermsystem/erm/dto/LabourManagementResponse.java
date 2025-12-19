package com.ermsystem.erm.dto;

import lombok.Data;

@Data
public class LabourManagementResponse {
    private String fullName;
    private String labourStatus;
    private String membraneStatus;
    private String mothersBloodGroup;
    private String hematocrit;
}
