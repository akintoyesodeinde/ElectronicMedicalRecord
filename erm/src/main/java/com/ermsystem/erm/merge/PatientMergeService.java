package com.ermsystem.erm.merge;



import com.ermsystem.erm.entity.Patient;
import com.ermsystem.erm.merge.MergeRecord;
import com.ermsystem.erm.merge.MergeRecordRepository;
import com.ermsystem.erm.repository.PatientRepository;
import com.ermsystem.erm.exception.BadRequestException;
import com.ermsystem.erm.exception.ResourceNotFoundException;
import com.ermsystem.erm.service.ActivityLogService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;

import java.time.LocalDateTime;
import java.util.*;

/**
 * Merge / Split implementation.
 *
 * NOTE: Update CHILD_TABLES with the correct DB table names if they differ.
 */
@Service
@RequiredArgsConstructor
public class PatientMergeService {

    private final PatientRepository patientRepository;
    private final MergeRecordRepository mergeRecordRepository;
    private final ActivityLogService logService;
    private final EntityManager em;
    private final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * Child tables to reassign from source -> target.
     * Key = table name, value = id column name (usually "id").
     *
     * Update names to reflect your actual DB table names.
     */
    private static final Map<String, String> CHILD_TABLES = new LinkedHashMap<>();
    static {
        CHILD_TABLES.put("encounters", "id");
        CHILD_TABLES.put("admissions", "id");
        CHILD_TABLES.put("prescriptions", "id");
        CHILD_TABLES.put("vitals", "id");
//        CHILD_TABLES.put("allergies", "id");           // adjust if your allergy table is named "allergies"
        CHILD_TABLES.put("active_medications", "id"); // adjust naming if necessary
        CHILD_TABLES.put("past_medications", "id");
        CHILD_TABLES.put("nursing_sheets", "id");
        // Add any other child relation tables you want to move here...
    }

    /**
     * Merge one or many source MRNs into the target MRN.
     * Moves child records to the target patient, marks source patient action=Merged,
     * and records a MergeRecord with moved ids (JSON).
     */
    @Transactional
    public void mergePatients(String targetMrn, List<String> sourceMrns, String performedBy) {
        Patient target = patientRepository.findByMrn(targetMrn)
                .orElseThrow(() -> new ResourceNotFoundException("Target patient not found: " + targetMrn));

        if (sourceMrns == null || sourceMrns.isEmpty()) {
            throw new BadRequestException("At least one source MRN is required to merge");
        }

        for (String sourceMrn : sourceMrns) {
            if (targetMrn.equals(sourceMrn)) {
                throw new BadRequestException("Cannot merge patient into itself: " + sourceMrn);
            }

            Patient source = patientRepository.findByMrn(sourceMrn)
                    .orElseThrow(() -> new ResourceNotFoundException("Source patient not found: " + sourceMrn));

            // collect moved ids per entity table
            Map<String, List<Long>> moved = new LinkedHashMap<>();

            Long sourceId = source.getId();
            Long targetId = target.getId();

            for (Map.Entry<String, String> entry : CHILD_TABLES.entrySet()) {
                String table = entry.getKey();
                String idCol = entry.getValue();

                // fetch ids to move
                String selectSql = String.format("SELECT %s FROM %s WHERE patient_id = :sourceId", idCol, table);
                Query selectQuery = em.createNativeQuery(selectSql);
                selectQuery.setParameter("sourceId", sourceId);
                @SuppressWarnings("unchecked")
                List<Object> rows = selectQuery.getResultList();
                List<Long> ids = new ArrayList<>();
                for (Object r : rows) {
                    if (r == null) continue;
                    if (r instanceof Number) ids.add(((Number) r).longValue());
                    else ids.add(Long.valueOf(r.toString()));
                }

                if (!ids.isEmpty()) {
                    // update patient_id to targetId
                    String updateSql = String.format("UPDATE %s SET patient_id = :targetId WHERE patient_id = :sourceId", table);
                    Query updateQuery = em.createNativeQuery(updateSql);
                    updateQuery.setParameter("targetId", targetId);
                    updateQuery.setParameter("sourceId", sourceId);
                    updateQuery.executeUpdate();
                    moved.put(table, ids);
                } else {
                    moved.put(table, Collections.emptyList());
                }
            }

            // Optionally move one-to-one picture field / avatar logic is handled elsewhere, we won't transfer binary picture column in this script.
            // Mark source as merged (if your Action enum supports MERGED)
            try {
                source.setAction(com.ermsystem.erm.enums.Action.MERGED);
            } catch (Exception e) {
                // if the Action enum doesn't have MERGED, ignore silently — or change this behavior to set a note
            }
            patientRepository.save(source);

            // create merge record
            try {
                String json = objectMapper.writeValueAsString(moved);
                MergeRecord rec = MergeRecord.builder()
                        .targetMrn(targetMrn)
                        .sourceMrn(sourceMrn)
                        .movedEntityJson(json)
                        .mergedBy(performedBy)
                        .mergedAt(LocalDateTime.now())
                        .split(false)
                        .build();
                mergeRecordRepository.save(rec);
            } catch (Exception ex) {
                throw new RuntimeException("Failed to persist merge record", ex);
            }

            logService.log("PATIENT_MERGE", targetMrn,
                    String.format("Merged source MRN %s into target MRN %s by %s", sourceMrn, targetMrn, performedBy));
        }
    }

    /**
     * Splits a previously merged source from the target. Only splits using the latest matching MergeRecord
     * that has split=false. It will move back recorded entity ids from target -> source (based on recorded ids).
     */
    @Transactional
    public void splitPatient(String targetMrn, String sourceMrn, String performedBy) {
        MergeRecord rec = mergeRecordRepository.findTopByTargetMrnAndSourceMrnOrderByMergedAtDesc(targetMrn, sourceMrn)
                .orElseThrow(() -> new ResourceNotFoundException("No merge record found for target " + targetMrn + " and source " + sourceMrn));

        if (Boolean.TRUE.equals(rec.getSplit())) {
            throw new BadRequestException("This merge has already been split");
        }

        Patient target = patientRepository.findByMrn(targetMrn)
                .orElseThrow(() -> new ResourceNotFoundException("Target patient not found: " + targetMrn));

        Patient source = patientRepository.findByMrn(sourceMrn)
                .orElseThrow(() -> new ResourceNotFoundException("Source patient not found: " + sourceMrn));

        try {
            // parse moved_entity_json
            @SuppressWarnings("unchecked")
            Map<String, List<Integer>> moved = objectMapper.readValue(rec.getMovedEntityJson(), Map.class);

            for (Map.Entry<String, List<Integer>> entry : moved.entrySet()) {
                String table = entry.getKey();
                List<Integer> ids = entry.getValue();
                if (ids == null || ids.isEmpty()) continue;

                // update rows (only change rows whose id is in ids) — precaution: ensure they're currently assigned to target
                String idList = ids.toString().replace("[", "(").replace("]", ")");
                String updateSql = String.format(
                        "UPDATE %s SET patient_id = :sourceId WHERE %s IN %s AND patient_id = :targetId",
                        table, CHILD_TABLES.getOrDefault(table, "id"), idList
                );
                Query updateQuery = em.createNativeQuery(updateSql);
                updateQuery.setParameter("sourceId", source.getId());
                updateQuery.setParameter("targetId", target.getId());
                updateQuery.executeUpdate();
            }

            // mark merge record as split
            rec.setSplit(true);
            rec.setSplitBy(performedBy);
            rec.setSplitAt(LocalDateTime.now());
            mergeRecordRepository.save(rec);

            // restore action of source to ACTIVE if relevant
            try {
                source.setAction(com.ermsystem.erm.enums.Action.ACTIVE);
                patientRepository.save(source);
            } catch (Exception e) {
                // ignore if enum not present
            }

            logService.log("PATIENT_SPLIT", targetMrn,
                    String.format("Split source MRN %s from target MRN %s by %s", sourceMrn, targetMrn, performedBy));

        } catch (Exception ex) {
            throw new RuntimeException("Failed to perform split", ex);
        }
    }
}
