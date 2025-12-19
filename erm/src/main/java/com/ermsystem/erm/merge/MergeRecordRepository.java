package com.ermsystem.erm.merge;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MergeRecordRepository extends JpaRepository<MergeRecord, Long> {
    List<MergeRecord> findByTargetMrnAndSourceMrn(String targetMrn, String sourceMrn);
    List<MergeRecord> findByTargetMrnAndSplitFalse(String targetMrn);
    Optional<MergeRecord> findTopByTargetMrnAndSourceMrnOrderByMergedAtDesc(String targetMrn, String sourceMrn);
}
