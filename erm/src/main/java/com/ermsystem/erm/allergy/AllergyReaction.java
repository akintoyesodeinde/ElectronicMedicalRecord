package com.ermsystem.erm.allergy;

import com.ermsystem.erm.allergy.Allergy;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "allergy_reactions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AllergyReaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "allergy_reaction_id", nullable = false)
    private Long id;

    @Column(name = "reaction_description", length = 1000)
    private String reactionDescription;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "allergy_id", nullable = false, foreignKey = @ForeignKey(name = "fk_reaction_allergy"))
    private Allergy allergy;
}
