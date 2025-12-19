package com.ermsystem.erm.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "diagnosis_history")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PatientProblemHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "diagnosis_id", nullable = false)
//    private Diagnosis diagnosis;


    private String changedField;
    private String oldValue;

    @Column(columnDefinition = "TEXT")
    private String newValue;

    private String actionType;      // CREATE, UPDATE, DELETE, STATUS_CHANGE
    private String changedBy;        // user performing action
    private LocalDateTime changedAt; // timestamp


//    @ManyToOne(optional = false, fetch = FetchType.LAZY)
//    @JoinColumn(name = "patient_problem_id")
//    private PatientProblem patientProblem;
}














//package com.ermsystem.erm.entity;
//
//import jakarta.persistence.*;
//import lombok.*;
//
//import java.time.LocalDateTime;
//
//@Entity
//@Table(name = "patient_problem_history")
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
//public class PatientProblemHistory {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    // owning side -> references PatientProblem PK (patient_problem.patient_problem_id)
//    @ManyToOne(optional = false, fetch = FetchType.LAZY)
//    @JoinColumn(name = "patient_problem_id", nullable = false)
//    private PatientProblem patientProblem;
//
//
//    // THIS MUST MATCH the mappedBy value in Diagnosis.patientProblemHistories
////    @ManyToOne(fetch = FetchType.LAZY)
////    @JoinColumn(name = "diagnosis_id")   // DB column name (optional, but recommended)
////    private Diagnosis diagnosisProblem;
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "diagnosis_id")
//    private Diagnosis diagnosis;
//
//
//
//    @Column(name = "changed_field")
//    private String changedField;
//
//    @Column(name = "old_value", columnDefinition = "TEXT")
//    private String oldValue;
//
//    @Column(name = "new_value", columnDefinition = "TEXT")
//    private String newValue;
//
//    @Column(name = "action_type")
//    private String actionType;  // CREATE, UPDATE, STATUS_CHANGE, etc.
//
//    @Column(name = "changed_by")
//    private String changedBy;   // Optional — can integrate with a logged-in user
//
//    @Column(name = "changed_at")
//    private LocalDateTime changedAt;
//}
//

