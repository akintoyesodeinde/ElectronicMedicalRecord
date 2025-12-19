package com.ermsystem.erm.QuickSearch;


import com.ermsystem.erm.QuickSearch.QuickSearchService;
import com.ermsystem.erm.QuickSearch.dto.PatientQuickDTO;
import com.ermsystem.erm.QuickSearch.dto.QuickSearchResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/quick-search")
@RequiredArgsConstructor
public class QuickSearchController {

    private final QuickSearchService quickSearchService;

    // 1 - patient summary by mrn
    @GetMapping("/patient")
    public ResponseEntity<QuickSearchResponse> patient(@RequestParam("mrn") String mrn) {
        return ResponseEntity.ok(quickSearchService.searchPatient(mrn));
    }

    // 2 - encounters for a patient
    @GetMapping("/encounters")
    public ResponseEntity<Object> encounters(@RequestParam("mrn") String mrn) {
        return ResponseEntity.ok(quickSearchService.searchEncounters(mrn));
    }

    // 3 - vitals for a patient
    @GetMapping("/vitals")
    public ResponseEntity<Object> vitals(@RequestParam("mrn") String mrn) {
        return ResponseEntity.ok(quickSearchService.searchVitals(mrn));
    }


    // 4 - visits for a patient
    @GetMapping("/visits")
    public ResponseEntity<Object> visits(@RequestParam("mrn") String mrn) {
        return ResponseEntity.ok(quickSearchService.searchVisits(mrn));
    }


    // 5 - diagnosis for a patient
    @GetMapping("/diagnosis")
    public ResponseEntity<Object> diagnosis(@RequestParam("mrn") String mrn) {
        return ResponseEntity.ok(quickSearchService.searchDiagnosis(mrn));
    }


    // 5 - latest Vitals for a patient
    @GetMapping("/latestVitals")
    public ResponseEntity<Object> latestVitals(@RequestParam("mrn") String mrn) {
        return ResponseEntity.ok(quickSearchService.searchLatestVitals(mrn));
    }


    // 6 - active Medications for a patient
    @GetMapping("/activeMedications")
    public ResponseEntity<Object> activeMedications(@RequestParam("mrn") String mrn) {
        return ResponseEntity.ok(quickSearchService.searchActiveMedications(mrn));
    }


    // 7 - allergy for a patient
    @GetMapping("/allergies")
    public ResponseEntity<Object> allergies(@RequestParam("mrn") String mrn) {
        return ResponseEntity.ok(quickSearchService.searchAllergy(mrn));
    }


    // 8 - Problems for a patient
    @GetMapping("/patientProblems")
    public ResponseEntity<Object> patientProblems(@RequestParam("mrn") String mrn) {
        return ResponseEntity.ok(quickSearchService.searchProblems(mrn));
    }


    // 9 - antenatal Care of a patient
    @GetMapping("/antenatalCare")
    public ResponseEntity<Object> antenatalCare(@RequestParam("mrn") String mrn) {
        return ResponseEntity.ok(quickSearchService.searchAntenatalCare(mrn));
    }


    // 10 - Past Medical History of a patient
    @GetMapping("/pastMedicalHistory")
    public ResponseEntity<Object> pastMedicalConditions(@RequestParam("mrn") String mrn) {
        return ResponseEntity.ok(quickSearchService.searchPastMedicalHistory(mrn));
    }



    // 11 - drug Curse Chart of a patient
    @GetMapping("/drugCurseChart")
    public ResponseEntity<Object> drugCurseChart(@RequestParam("mrn") String mrn) {
        return ResponseEntity.ok(quickSearchService.searchDrugCurseChart(mrn));
    }

    // 4 - lab orders and test results (with pdf urls)
    @GetMapping("/lab")
    public ResponseEntity<QuickSearchResponse> lab(@RequestParam("mrn") String mrn) {
        return ResponseEntity.ok(quickSearchService.searchLab(mrn));
    }

    // 5 - prescriptions (with pdf urls)
    @GetMapping("/prescriptions")
    public ResponseEntity<QuickSearchResponse> prescriptions(@RequestParam("mrn") String mrn) {
        return ResponseEntity.ok(quickSearchService.searchPrescription(mrn));
    }

    // 6 - aggregated PDFs for a patient
    @GetMapping("/pdfs")
    public ResponseEntity<Object> pdfs(@RequestParam("mrn") String mrn) {
        return ResponseEntity.ok(quickSearchService.getPdfUrls(mrn));
    }

    // 7 - search by other identifier (module-specific id)
    @GetMapping("/by-identifier")
    public ResponseEntity<Object> byIdentifier(@RequestParam("module") String module,
                                               @RequestParam("id") Long id) {
        return ResponseEntity.ok(quickSearchService.searchByModuleIdentifier(module, id));



    }







    // --------------------------------------------------------
    // NEW GLOBAL LIST ENDPOINTS (YOU CHOSE OPTION A)
    // --------------------------------------------------------
//    @GetMapping("/all-patients")
//    public ResponseEntity<?> allPatients() {
//        return ResponseEntity.ok(quickSearchService.getAllPatients());
//    }
//
//    @GetMapping("/all-patients")
//    public ResponseEntity<?> allPatients() {
//        return ResponseEntity.ok(quickSearchService.searchAllPatients());
//    }


    @GetMapping("/all-lab-orders")
    public ResponseEntity<?> allLabOrders() {
       return ResponseEntity.ok(quickSearchService.searchAllLabOrders());
    }



    @GetMapping("/all-prescriptions-orders")
    public ResponseEntity<?> allPOrders() {
        return ResponseEntity.ok(quickSearchService.searchAllPOrders());
    }


    @GetMapping("/all-test-results")
    public ResponseEntity<?> allTestResults() {
        return ResponseEntity.ok(quickSearchService.searchAllTestResults());
    }


    @GetMapping("/all-encounters")
    public ResponseEntity<?> allEncounters() {
        return ResponseEntity.ok(quickSearchService.getAllEncounters());
    }

    @GetMapping("/all-diagnosis")
    public ResponseEntity<?> allDiagnosis() {
        return ResponseEntity.ok(quickSearchService.getAllDiagnosis());
    }

    @GetMapping("/all-patient-problems")
    public ResponseEntity<?> allPatientProblems() {
        return ResponseEntity.ok(quickSearchService.getAllProblems());
    }

    @GetMapping("/all-past-medical-history")
    public ResponseEntity<?> allPastMedicalHistory() {
        return ResponseEntity.ok(quickSearchService.getAllPastMedicalHistory());
    }

    @GetMapping("/all-antenatal")
    public ResponseEntity<?> allAntenatal() {
        return ResponseEntity.ok(quickSearchService.getAllAntenatal());
    }

    @GetMapping("/all-lab-results")
    public ResponseEntity<?> allLabResults() {
        return ResponseEntity.ok(quickSearchService.getAllLabResults());
    }

    @GetMapping("/all-prescriptions")
    public ResponseEntity<?> allPrescriptions() {
        return ResponseEntity.ok(quickSearchService.getAllPrescriptions());
    }

    @GetMapping("/all-visits")
    public ResponseEntity<?> allVisits() {
        return ResponseEntity.ok(quickSearchService.getAllVisits());
    }

    @GetMapping("/all-users")
    public ResponseEntity<?> allUsers() {
        return ResponseEntity.ok(quickSearchService.getAllUsers());
    }



    @GetMapping("/all-patients")
    public ResponseEntity<List<PatientQuickDTO>> getAllPatients(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return ResponseEntity.ok(quickSearchService.getAllPatients(page, size));
    }
}
