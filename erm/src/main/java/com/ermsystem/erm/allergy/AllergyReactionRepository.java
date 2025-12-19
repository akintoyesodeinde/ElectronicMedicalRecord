package com.ermsystem.erm.allergy;


import com.ermsystem.erm.allergy.AllergyReaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface AllergyReactionRepository extends JpaRepository<AllergyReaction, Long> { }













