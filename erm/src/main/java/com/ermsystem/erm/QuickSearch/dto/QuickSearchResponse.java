package com.ermsystem.erm.QuickSearch.dto;



import com.ermsystem.erm.LabOrder.LabOrderDto;
import com.ermsystem.erm.Prescription.dto.PrescriptionDTO;
import com.ermsystem.erm.TestResult.TestResultDTO;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class QuickSearchResponse {
    // patient
    private Object patient; // use your PatientDTO class if available

    // clinical records
    private List<Object> encounters;  // EncounterDTO
    private List<Object> visits;      // VisitDTO
    private List<com.ermsystem.erm.dto.VitalsDTO> vitals;
    private com.ermsystem.erm.dto.VitalsDTO latestVitals;

    private List<com.ermsystem.erm.dto.ActiveMedicationResponse> activeMedications;
    private List<Object> allergies;
    private List<Object> patientProblem;
    private List<Object> diagnosis;
    private List<com.ermsystem.erm.dto.PastMedicalHistoryDTO> pastMedicalConditions;
    private List<Object> drugCurseChart;
    private com.ermsystem.erm.dto.AntenatalCareDTO antenatalCare;
    // lab & results
    private List<LabOrderDto> labOrders;
    private List<TestResultDTO> testResults;

    // prescriptions
    private List<PrescriptionDTO> prescription;

    // PDF endpoints (URLs your frontend can open)
    private List<String> pdfUrls;

}
