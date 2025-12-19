package com.ermsystem.erm.repository;

import com.ermsystem.erm.entity.DrugCurseChart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DrugCurseChartRepository extends JpaRepository<DrugCurseChart, Integer> {

    List<DrugCurseChart> findByPatient_Mrn(String patientMrn);

    Optional<DrugCurseChart> findByIdAndPatient_Mrn(Integer id, String patientMrn);
}
