package com.ermsystem.erm.repository;


import com.ermsystem.erm.entity.PatientProblemHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientProblemHistoryRepository extends JpaRepository<PatientProblemHistory, Long> {
    //List<PatientProblemHistory> findByPatientProblem(PatientProblem problem);
    //List<PatientProblemHistory>  findByDiagnosis(Diagnosis diagnosisProblem);
    //List<PatientProblemHistory>  findByDiagnosis(Diagnosis diagnosisProblem);
}


