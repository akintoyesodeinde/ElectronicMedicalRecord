package com.ermsystem.erm.allergy;

import com.ermsystem.erm.allergy.Allergy;
import com.ermsystem.erm.enums.AllergenType;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "allergen")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Allergen {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "allergen_id", nullable = false)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "allergen_type", length = 50)
    private AllergenType allergenType;

    @Column(name = "coded_allergen", length = 255)
    private String codedAllergen;

    @Column(name = "non_coded_allergen", length = 255)
    private String nonCodedAllergen;

    // bi-directional OneToOne: mappedBy indicates Allergy owns the FK column allergen_id
    @OneToOne(mappedBy = "allergen", fetch = FetchType.LAZY)
    private Allergy allergy;


}
