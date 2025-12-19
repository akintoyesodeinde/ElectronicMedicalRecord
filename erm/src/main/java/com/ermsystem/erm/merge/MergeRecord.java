package com.ermsystem.erm.merge;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "merge_records")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class MergeRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "target_mrn", nullable = false, length = 100)
    private String targetMrn;

    @Column(name = "source_mrn", nullable = false, length = 100)
    private String sourceMrn;

    @Lob
    @Column(name = "moved_entity_json", columnDefinition = "LONGTEXT")
    private String movedEntityJson; // JSON string: {"encounters":[1,2], "prescription":[3], ...}

    @Column(name = "merged_by")
    private String mergedBy;

    private LocalDateTime mergedAt;

    private Boolean split = false;

    @Column(name = "split_by")
    private String splitBy;

    @Column(name = "split_at")
    private LocalDateTime splitAt;
}
