package com.ermsystem.erm.service;

import com.ermsystem.erm.dto.ActivityLogResponse;
import com.ermsystem.erm.entity.ActivityLog;
import com.ermsystem.erm.repository.ActivityLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ActivityLogService {

    private final ActivityLogRepository repo;

    /**
     * NEW OVERLOADED METHOD: (category, reference, title)
     * Used anywhere a description is not passed
     */
    public void log(String category, String reference, String title) {
        ActivityLog log = ActivityLog.builder()
                .category(category)
                .reference(reference)
                .title(title)
                .description(null)
                .createdAt(LocalDateTime.now())
                .type("SYSTEM")
                .mrn(reference)
                .build();

        repo.save(log);
    }

    /**
     * 4-parameter version
     */
    public void log(String category, String reference, String title, String description) {
        ActivityLog log = ActivityLog.builder()
                .category(category)
                .reference(reference)
                .title(title)
                .description(description)
                .createdAt(LocalDateTime.now())
                .type("SYSTEM")
                .mrn(reference)
                .build();

        repo.save(log);
    }

    /**
     * Full 6-parameter version
     */
    public void log(String category, String reference, String title, String description, String mrn, String type) {
        ActivityLog log = ActivityLog.builder()
                .category(category)
                .reference(reference)
                .title(title)
                .description(description)
                .createdAt(LocalDateTime.now())
                .type(type)
                .mrn(mrn)
                .build();

        repo.save(log);
    }

    public List<ActivityLogResponse> getAll() {
        return repo.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(a -> new ActivityLogResponse(
                        a.getCategory(),
                        a.getReference(),
                        a.getTitle(),
                        a.getDescription(),
                        a.getCreatedAt(),
                        a.getType(),
                        a.getMrn()
                )).toList();
    }

    public List<ActivityLogResponse> getByCategory(String category) {
        return repo.findByCategoryOrderByCreatedAtDesc(category)
                .stream()
                .map(a -> new ActivityLogResponse(
                        a.getCategory(),
                        a.getReference(),
                        a.getTitle(),
                        a.getDescription(),
                        a.getCreatedAt(),
                        a.getType(),
                        a.getMrn()
                )).toList();
    }

    public List<ActivityLogResponse> getLogs(String mrn){
        return repo.findByMrnOrderByCreatedAtDesc(mrn);
    }
}
