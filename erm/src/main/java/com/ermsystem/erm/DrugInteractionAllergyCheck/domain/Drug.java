package com.ermsystem.erm.DrugInteractionAllergyCheck.domain;

import jakarta.persistence.*;
import lombok.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "drugs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Drug {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "drug_code", unique = true, nullable = false)
    private String drugCode;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "synonyms", length = 1024)
    private String synonyms;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "drug_interactions", joinColumns = @JoinColumn(name = "drug_id"))
    @Column(name = "interacting_drug_code")
    private Set<String> interactingDrugCodes = new HashSet<>();

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "drug_allergen_codes", joinColumns = @JoinColumn(name = "drug_id"))
    @Column(name = "allergen_code")
    private Set<String> allergenCodes = new HashSet<>();
}
