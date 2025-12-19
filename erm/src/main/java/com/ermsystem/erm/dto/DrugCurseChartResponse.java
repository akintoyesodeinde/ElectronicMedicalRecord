package com.ermsystem.erm.dto;



import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class DrugCurseChartResponse {
    private Integer id;
    private String medication;
    private String dose;
    private String route;
    private LocalDateTime time;
    private String administeredBy;
    private String patientMrn;
}
