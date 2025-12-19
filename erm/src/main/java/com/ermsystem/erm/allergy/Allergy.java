package com.ermsystem.erm.allergy;

import com.ermsystem.erm.entity.Patient;
import com.ermsystem.erm.enums.AllergySeverity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.LazyCollection;
import org.hibernate.annotations.LazyCollectionOption;

import java.util.ArrayList;
import java.util.List;

/**
 * Notes:
 * - For numeric PK on Patient (Long AUTO_INCREMENT) the mapping below (default) works.
 * - If Patient.id is UUID stored as BINARY(16), ensure Patient entity declares its id column
 *   with columnDefinition = "BINARY(16)" and uses UUIDToBytesConverter (autoApply = true).
 */
@Entity
@Table(name = "allergies")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Allergy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "allergy_id", nullable = false)
    private Long id;

    // --- Patient relationship ---
    // If your Patient.id is Long (AUTO_INCREMENT):
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    /*
    // If your Patient.id is UUID stored as BINARY(16), use:
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false, columnDefinition = "BINARY(16)")
    private Patient patient;
    // Note: Patient entity must declare: @Column(name = "id", columnDefinition = "BINARY(16)")
    // and use UUIDToBytesConverter (or @Convert on the id field).
    */

    // Allergen mapping (Allergy owns the foreign key allergen_id)
    @OneToOne(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "allergen_id", foreignKey = @ForeignKey(name = "fk_allergy_allergen"))
    private Allergen allergen;

    @Enumerated(EnumType.STRING)
    @Column(name = "severity", length = 50)
    private AllergySeverity severity;

    @Column(name = "comments", length = 1024)
    private String comments;

    @OneToMany(mappedBy = "allergy", cascade = CascadeType.ALL, orphanRemoval = true)
    @LazyCollection(LazyCollectionOption.FALSE)
    private List<AllergyReaction> reactions = new ArrayList<>();
}
