package com.ermsystem.erm.QuickSearch;

import com.ermsystem.erm.Prescription.repository.PrescriptionRepository;
import com.ermsystem.erm.QuickSearch.dto.PatientQuickDTO;
import com.ermsystem.erm.QuickSearch.dto.QuickSearchResponse;
import com.ermsystem.erm.QuickSearch.mapper.PatientQuickMapper;
import com.ermsystem.erm.TestResult.TestResult;
import com.ermsystem.erm.TestResult.TestResultRepository;
import com.ermsystem.erm.TestResult.TestResultService;
import com.ermsystem.erm.entity.Patient;
import com.ermsystem.erm.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class QuickSearchService {
    private final PatientRepository patientRepository;
    private final EncounterRepository encounterRepository;
    private final DiagnosisRepository diagnosisRepository;
    private final PatientProblemRepository patientProblemRepository;
    private final PastMedicalHistoryRepository pastMedicalHistoryRepository;
    private final AntenatalCareRepository antenatalCareRepository;
    private final TestResultRepository testResultRepository;
    private final PrescriptionRepository prescriptionRepository;
    private final VisitRepository visitRepository;
    private final UserRepository userRepository;
    private final PatientQuickMapper PatientQuickMapper;






    private final com.ermsystem.erm.service.PatientService patientService;
    private final com.ermsystem.erm.service.EncounterService encounterService;
    private final com.ermsystem.erm.service.VisitService visitService;
    private final com.ermsystem.erm.service.VitalsService vitalsService;
    private final com.ermsystem.erm.service.ActiveMedicationService activeMedicationService;
    private final com.ermsystem.erm.allergy.AllergyService allergyService;
    private final com.ermsystem.erm.service.PatientProblemService problemService;
    private final com.ermsystem.erm.service.PastMedicalHistoryService pmhService;
    private final com.ermsystem.erm.LabOrder.LabOrderService labOrderService;
    private final TestResultService testResultService;
    private final com.ermsystem.erm.service.DiagnosisService diagnosisService;
    private final com.ermsystem.erm.service.AntenatalCareService antenatalCareService;
    private final com.ermsystem.erm.Prescription.service.PrescriptionService prescriptionService;
    private final com.ermsystem.erm.service.DrugCurseChartService drugCurseChartService;


    // 1 - patient full aggregated response
    public QuickSearchResponse searchPatient(String mrn) {
        var patient = patientService.findByMrn(mrn); // object/dto from your service
        var encounters = encounterService.listForPatient(mrn);
        var visits = visitService.getVisitsByPatient(mrn);
        var vitals = vitalsService.getAllVitals(mrn);
        var latestVitals = vitalsService.getLatestVitals(mrn);
        var activeMedications = activeMedicationService.listForPatient(mrn);
        var allergies = allergyService.getAllergiesByMrn(mrn);
        var patientProblem = problemService.getAllProblemsByPatientMrn(mrn);
        var pastMedicalConditions = pmhService.getByPatientMrn(mrn);
        var labOrders = labOrderService.getOrdersByMrn(mrn);
        var testResults = testResultService.getByMrn(mrn);
        var prescription = prescriptionService.getPrescriptionsByMrn(mrn);
        var diagnosis = diagnosisService.getPatientDiagnoses(mrn);
        var antenatalCare = antenatalCareService.getByMrn(mrn);
        var drugCurseChart = drugCurseChartService.listForPatient(mrn);


        List<String> pdfUrls = new ArrayList<>();

        // build PDF URLs from returned records
        if (testResults != null) {
            testResults.forEach(r -> pdfUrls.add("/api/print/test-result/" + r.getId()));
        }
        if (labOrders != null) {
            labOrders.forEach(o -> pdfUrls.add("/api/print/lab-orders/" + o.getId() + "/pdf"));
        }
        if (prescription != null) {
            prescription.forEach(p -> pdfUrls.add("/api/prescriptions/" + p.getId() + "/pdf"));
        }

        return QuickSearchResponse.builder()
                .patient(patient)
                .encounters((List)encounters)
                .visits((List)visits)
                .vitals(vitals)
                .latestVitals(latestVitals)
                .activeMedications(activeMedications)
                .allergies((List)allergies)
                .patientProblem((List)patientProblem)
                .pastMedicalConditions(pastMedicalConditions)
                .labOrders((List)labOrders)
                .testResults(testResults)
                .diagnosis((List)diagnosis)
                .antenatalCare(antenatalCare)
                .drugCurseChart((List)drugCurseChart)
                .prescription((List)prescription)
                .pdfUrls(pdfUrls)
                .build();
    }

    public Object searchEncounters(String mrn) {
        return encounterService.listForPatient(mrn);
    }

    public Object searchVitals(String mrn) {
        return vitalsService.getAllVitals(mrn);
    }

    public Object searchVisits(String mrn) {
        return visitService.getVisitsByPatient(mrn);
    }

    public Object searchLatestVitals(String mrn) {
        return vitalsService.getLatestVitals(mrn);
    }

    public Object searchActiveMedications(String mrn) {
        return activeMedicationService.listForPatient(mrn);
    }

    public Object searchAllergy(String mrn) {
        return allergyService.getAllergiesByMrn(mrn);
    }

    public Object searchProblems(String mrn) {
        return problemService.getAllProblemsByPatientMrn(mrn);
    }

    public Object searchPastMedicalHistory(String mrn) {
        return pmhService.getByPatientMrn(mrn);
    }

    public Object searchDiagnosis(String mrn) {
        return diagnosisService.getPatientDiagnoses(mrn);
    }

    public Object searchAntenatalCare(String mrn) {
        return antenatalCareService.getByMrn(mrn);
    }

    public Object searchDrugCurseChart(String mrn) {
        return drugCurseChartService.listForPatient(mrn);
    }


    public QuickSearchResponse searchLab(String mrn) {
        var labOrders = labOrderService.getOrdersByMrn(mrn);
        var testResults = testResultService.getByMrn(mrn);
        List<String> pdfUrls = new ArrayList<>();
        if (testResults != null) testResults.forEach(r -> pdfUrls.add("/api/print/test-result/" + r.getId()));
        if (labOrders != null) labOrders.forEach(o -> pdfUrls.add("/api/print/lab-orders/" + o.getId() + "/pdf"));

        return QuickSearchResponse.builder()
                .labOrders(labOrders)
                .testResults(testResults)
                .pdfUrls(pdfUrls)
                .build();
    }

    public QuickSearchResponse searchPrescription(String mrn) {
        var prescription = prescriptionService.getPrescriptionsByMrn(mrn);
        List<String> pdfUrls = new ArrayList<>();
        if (prescription != null) prescription.forEach(p -> pdfUrls.add("/api/prescriptions/" + p.getId() + "/pdf"));
        return QuickSearchResponse.builder()
                .prescription(prescription)
                .pdfUrls(pdfUrls)
                .build();
    }

    public List<String> getPdfUrls(String mrn) {
        var responses = new ArrayList<String>();
        var testResults = testResultService.getByMrn(mrn);
        if (testResults != null) testResults.forEach(r -> responses.add("/api/print/test-result/" + r.getId()));
        var orders = labOrderService.getOrdersByMrn(mrn);
        if (orders != null) orders.forEach(o -> responses.add("/api/print/lab-orders/" + o.getId() + "/pdf"));
        var prescriptions = prescriptionService.getPrescriptionsByMrn(mrn);
        if (prescriptions != null) prescriptions.forEach(p -> responses.add("/api/prescriptions/" + p.getId() + "/pdf"));
        return responses;
    }

    /**
     * module: "lab-order", "test-result", "prescription", "patient" etc
     * id: id string (uuid or long) for that module
     */
    public Object searchByModuleIdentifier(String module, Long id) {
        switch (module.toLowerCase()) {
            case "lab-order": return labOrderService.getOrderById(id);
            case "test-result": return testResultService.getTestResult(id);
            case "prescription": return prescriptionService.getPrescriptionById(id);
            case "patient": return patientService.findById(id);
            default: throw new IllegalArgumentException("Unknown module: " + module);
        }


    }


    public QuickSearchResponse searchAllLabOrders() {
        var labOrders = labOrderService.getAllOrders();

        List<String> pdfUrls = new ArrayList<>();
        if (labOrders != null) {
            labOrders.forEach(o -> pdfUrls.add("/api/print/lab-orders/" + o.getId() + "/pdf"));
        }

        return QuickSearchResponse.builder()
                .labOrders(labOrders)
                .pdfUrls(pdfUrls)
                .build();
    }




    public QuickSearchResponse searchAllPOrders() {
        var prescription = prescriptionService.getAllPrescriptions();

        List<String> pdfUrls = new ArrayList<>();
        if (prescription != null) {
            prescription.forEach(p -> pdfUrls.add("/api/prescriptions/" + p.getId() + "/pdf"));
        }

        return QuickSearchResponse.builder()
                .prescription(prescription)
                .pdfUrls(pdfUrls)
                .build();
    }




    public QuickSearchResponse searchAllTestResults() {
        var testResults = testResultService.getAll();

        List<String> pdfUrls = new ArrayList<>();
        if (testResults != null) {
            testResults.forEach(r -> pdfUrls.add("/api/print/test-result/" + r.getId()));
        }

        return QuickSearchResponse.builder()
                .testResults(testResults)
                .pdfUrls(pdfUrls)
                .build();
    }



//    public List<QuickSearchResponse> searchAllPatients() {
//
//        var allPatients = patientService.getAllPatients();  // ⭐ You MUST have this method
//
//        List<QuickSearchResponse> responses = new ArrayList<>();
//
//        for (var p : allPatients) {
//
//            String mrn = p.getMrn(); // extract MRN
//
//            // reuse your full aggregator
//            QuickSearchResponse result = searchPatient(mrn);
//
//            responses.add(result);
//        }
//
//        return responses;
//    }



    // ------------------------------
    // NEW: Aggregated search for ALL PATIENTS
    // ------------------------------
//    @Transactional(readOnly = true)
//    public List<QuickSearchResponse> searchAllPatients() {
//        List<Patient> allPatients = getAllPatients(); // re-use method below
//        List<QuickSearchResponse> responses = new ArrayList<>(allPatients.size());
//
//        for (Patient p : allPatients) {
//            if (p.getMrn() == null) continue; // safety
//            QuickSearchResponse res = searchPatient(p.getMrn());
//            responses.add(res);
//        }
//        return responses;
//    }

    // ------------------------------
    // SIMPLE global "get all" methods for each module
    // ------------------------------
    @Transactional(readOnly = true)
    public List<Patient> getAllPatients() {
        // use service-level method (preferred) or repository
        return patientService.getAllPatients();
    }

    @Transactional(readOnly = true)
    public List<com.ermsystem.erm.entity.Encounter> getAllEncounters() {
        return encounterRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<com.ermsystem.erm.entity.Diagnosis> getAllDiagnosis() {
        return diagnosisRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<com.ermsystem.erm.entity.PatientProblem> getAllProblems() {
        return patientProblemRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<com.ermsystem.erm.entity.PastMedicalHistory> getAllPastMedicalHistory() {
        return pastMedicalHistoryRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<com.ermsystem.erm.entity.AntenatalCare> getAllAntenatal() {
        return antenatalCareRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<TestResult> getAllLabResults() {
        return testResultRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<com.ermsystem.erm.Prescription.entity.Prescription> getAllPrescriptions() {
        return prescriptionRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<com.ermsystem.erm.entity.Visit> getAllVisits() {
        return visitRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<com.ermsystem.erm.entity.User> getAllUsers() {
        return userRepository.findAll();
    }

    public List<PatientQuickDTO> getAllPatients(int page, int keyword) {
        return patientRepository.findAll()
                .stream()
                .map(PatientQuickMapper::toDto)
                .toList();
    }


}
