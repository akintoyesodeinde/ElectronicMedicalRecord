package com.ermsystem.erm.Prescription.repository;

import com.ermsystem.erm.Prescription.entity.Prescription;
import com.ermsystem.erm.Prescription.enums.PrescriptionOrderStatus;
import com.ermsystem.erm.Prescription.repository.projection.PrescriptionView;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;


public interface PrescriptionRepository extends JpaRepository<Prescription, Long> {

    // Basic finds
    List<Prescription> findByMrn(String mrn);

    List<Prescription> findByStatus(PrescriptionOrderStatus status);

    List<Prescription> findByStatusIn(List<PrescriptionOrderStatus> statuses);

    long countByStatus(PrescriptionOrderStatus status);

    long countByStatusIn(List<PrescriptionOrderStatus> statuses);

    List<Prescription> findByRefillTrue();


    Optional<Prescription> findFirstByMrnAndDrugName(String mrn, String drugName);

    // All prescriptions (default JpaRepository#findAll)

    // -- PROJECTIONS: return only the fields the client wants (no extra mapping)
    // fetches prescriptions joined with patient for fields like patientName/gender/age
    @Query("""
        SELECT p.id as id,
               p.mrn as mrn,
               p.patientName as patientName,
               p.patientGender as patientGender,
               p.patientAge as patientAge,
               p.drugName as drugName,
               p.dose as dose,
               p.route as route,
               p.frequency as frequency,
               p.quantity as quantity,
               p.duration as duration,
               p.administrationInstructionUsage as administrationInstructionUsage,
               p.prescribedAt as prescribedAt,
               p.prescribedBy as prescribedBy,
               p.active as active,
               p.clinicName as clinicName,
               p.weight as weight,
               p.status as status,
               p.refill as refill
        FROM Prescription p
        WHERE p.mrn = :mrn
        ORDER BY p.createdAt DESC
    """)
    List<PrescriptionView> findPrescriptionViewsByMrn(@Param("mrn") String mrn);

    // Fetch all prescriptions (projected)
    @Query("""
        SELECT p.id as id,
               p.mrn as mrn,
               p.patientName as patientName,
               p.patientGender as patientGender,
               p.patientAge as patientAge,
               p.drugName as drugName,
               p.dose as dose,
               p.route as route,
               p.frequency as frequency,
               p.quantity as quantity,
               p.duration as duration,
               p.administrationInstructionUsage as administrationInstructionUsage,
               p.prescribedAt as prescribedAt,
               p.prescribedBy as prescribedBy,
               p.active as active,
               p.clinicName as clinicName,
               p.weight as weight,
               p.status as status,
               p.refill as refill
        FROM Prescription p
        ORDER BY p.createdAt DESC
    """)
    List<PrescriptionView> findAllProjected();

    // Fetch by status (projected)
    @Query("""
        SELECT p.id as id,
               p.mrn as mrn,
               p.patientName as patientName,
               p.patientGender as patientGender,
               p.patientAge as patientAge,
               p.drugName as drugName,
               p.dose as dose,
               p.route as route,
               p.frequency as frequency,
               p.quantity as quantity,
               p.duration as duration,
               p.administrationInstructionUsage as administrationInstructionUsage,
               p.prescribedAt as prescribedAt,
               p.prescribedBy as prescribedBy,
               p.active as active,
               p.clinicName as clinicName,
               p.weight as weight,
               p.status as status,
               p.refill as refill
        FROM Prescription p
        WHERE p.status = :status
        ORDER BY p.createdAt DESC
    """)
    List<PrescriptionView> findProjectedByStatus(@Param("status") PrescriptionOrderStatus status);

    // Fetch by statuses array (for "pending" meaning AWAITING_BILLING or AWAITING_DISBURSEMENT)
    @Query("""
        SELECT p.id as id,
               p.mrn as mrn,
               p.patientName as patientName,
               p.patientGender as patientGender,
               p.patientAge as patientAge,
               p.drugName as drugName,
               p.dose as dose,
               p.route as route,
               p.frequency as frequency,
               p.quantity as quantity,
               p.duration as duration,
               p.administrationInstructionUsage as administrationInstructionUsage,
               p.prescribedAt as prescribedAt,
               p.prescribedBy as prescribedBy,
               p.active as active,
               p.clinicName as clinicName,
               p.weight as weight,
               p.status as status,
               p.refill as refill
        FROM Prescription p
        WHERE p.status IN :statuses
        ORDER BY p.createdAt DESC
    """)
    List<PrescriptionView> findProjectedByStatusIn(@Param("statuses") List<PrescriptionOrderStatus> statuses);

    // Count pending (two statuses)
    @Query("SELECT count(p) FROM Prescription p WHERE p.status IN :statuses")
    long countByStatuses(@Param("statuses") List<PrescriptionOrderStatus> statuses);
}
