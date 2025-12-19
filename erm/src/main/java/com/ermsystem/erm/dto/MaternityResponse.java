package com.ermsystem.erm.dto;

import lombok.Data;

@Data
public class MaternityResponse {
    private String mrn;
    private String pregnancyStatus;
    private String lastVisit;
    private int totalAntenatal;
    private int totalLabourManagement;
}
