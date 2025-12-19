package com.ermsystem.erm.merge;


import com.ermsystem.erm.merge.PatientMergeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patient")
@RequiredArgsConstructor
public class PatientMergeController {

    private final PatientMergeService mergeService;

    /**
     * Merge one or more source MRNs into a target MRN.
     *
     * Example payload:
     * POST /api/patient/merge
     * {
     *   "targetMrn": "MRN-0001",
     *   "sourceMrns": ["MRN-0002", "MRN-0003"],
     *   "performedBy": "user@example.com"
     * }
     */
    @PostMapping("/merge")
    public ResponseEntity<?> merge(@RequestBody MergeRequest req) {
        mergeService.mergePatients(req.getTargetMrn(), req.getSourceMrns(), req.getPerformedBy());
        return ResponseEntity.ok().body("Merge completed");
    }

    /**
     * Split a previously merged source from the target (revert the merge for one source).
     * POST /api/patient/split
     * {
     *   "targetMrn": "MRN-0001",
     *   "sourceMrn": "MRN-0002",
     *   "performedBy": "user@example.com"
     * }
     */
    @PostMapping("/split")
    public ResponseEntity<?> split(@RequestBody SplitRequest req) {
        mergeService.splitPatient(req.getTargetMrn(), req.getSourceMrn(), req.getPerformedBy());
        return ResponseEntity.ok().body("Split completed");
    }

    // DTOs
    public static class MergeRequest {
        private String targetMrn;
        private List<String> sourceMrns;
        private String performedBy;
        // getters/setters
        public String getTargetMrn() { return targetMrn; }
        public void setTargetMrn(String targetMrn) { this.targetMrn = targetMrn; }
        public List<String> getSourceMrns() { return sourceMrns; }
        public void setSourceMrns(List<String> sourceMrns) { this.sourceMrns = sourceMrns; }
        public String getPerformedBy() { return performedBy; }
        public void setPerformedBy(String performedBy) { this.performedBy = performedBy; }
    }

    public static class SplitRequest {
        private String targetMrn;
        private String sourceMrn;
        private String performedBy;
        // getters/setters
        public String getTargetMrn() { return targetMrn; }
        public void setTargetMrn(String targetMrn) { this.targetMrn = targetMrn; }
        public String getSourceMrn() { return sourceMrn; }
        public void setSourceMrn(String sourceMrn) { this.sourceMrn = sourceMrn; }
        public String getPerformedBy() { return performedBy; }
        public void setPerformedBy(String performedBy) { this.performedBy = performedBy; }
    }
}
