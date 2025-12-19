package com.ermsystem.erm.service;

import com.ermsystem.erm.entity.AntenatalCare;
import com.ermsystem.erm.entity.LabourManagement;
import com.ermsystem.erm.entity.Maternity;
import com.ermsystem.erm.repository.AntenatalCareRepository;
import com.ermsystem.erm.repository.LabourManagementRepository;
import com.ermsystem.erm.repository.MaternityRepository;
import com.ermsystem.erm.repository.PatientRepository;
import com.ermsystem.erm.service.ActivityLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MaternityService {

    private final MaternityRepository repo;
    private final PatientRepository patientRepo;
    private final AntenatalCareRepository antenatalRepo;
    private final LabourManagementRepository labourRepo;
    private final ActivityLogService logService;

    /**
     * Get all maternity records
     */
    public List<Maternity> listAll() {
        return repo.findAll();
    }

    /**
     * Create maternity record if missing
     */
    public Maternity findOrCreate(String mrn) {

        if (patientRepo.findByMrn(mrn).isEmpty())
            throw new RuntimeException("Invalid MRN");

        return repo.findByMrn(mrn)
                .orElseGet(() -> {
                    Maternity m = Maternity.builder()
                            .mrn(mrn)
                            .pregnancyStatus("unknown")
                            .lastVisit(LocalDateTime.now())
                            .build();

                    repo.save(m);
                    logService.log("MATERNITY_RECORD_CREATED", mrn, "Maternity record created");
                    return m;
                });
    }

    public List<AntenatalCare> antenatalList(String mrn) {
        return antenatalRepo.findByMaternity_Mrn(mrn);
    }

    public List<LabourManagement> labourList(String mrn) {
        return labourRepo.findByMaternity_Mrn(mrn);
    }
}
