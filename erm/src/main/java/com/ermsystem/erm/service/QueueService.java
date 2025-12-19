package com.ermsystem.erm.service;

import com.ermsystem.erm.entity.QueueItem;
import com.ermsystem.erm.exception.BadRequestException;
import com.ermsystem.erm.exception.ResourceNotFoundException;
import com.ermsystem.erm.repository.PatientRepository;
import com.ermsystem.erm.repository.QueueRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class QueueService {

    private final QueueRepository repo;
    private final PatientRepository patientRepo;
    private final ActivityLogService logService;

    /**
     * Enqueue a patient (create a queue item).
     */
    @Transactional
    public QueueItem enqueue(String mrn, String clinic) {
        if (mrn == null || mrn.isBlank() || clinic == null || clinic.isBlank())
            throw new BadRequestException("MRN and clinic are required");

        if (patientRepo.findByMrn(mrn).isEmpty())
            throw new ResourceNotFoundException("Patient not found for MRN: " + mrn);

        QueueItem q = QueueItem.builder()
                .mrn(mrn)
                .clinic(clinic)
                .status("waiting")
                .createdAt(LocalDateTime.now())
                .build();

        QueueItem saved = repo.save(q);
        logService.log("QUEUE_ADD", mrn, "Patient added to clinic queue: " + clinic);
        return saved;
    }

    /**
     * Return all queue items sorted by creation time (oldest first).
     */
    @Transactional(readOnly = true)
    public List<QueueItem> findAll() {
        return repo.findAll(Sort.by(Sort.Direction.ASC, "createdAt"));
    }

    /**
     * Return queue items for a clinic in FIFO order (waiting first).
     */
    @Transactional(readOnly = true)
    public List<QueueItem> findByClinic(String clinic) {
        if (clinic == null || clinic.isBlank()) throw new BadRequestException("clinic is required");
        return repo.findByClinicOrderByCreatedAtAsc(clinic);
    }

    /**
     * Return queue items for a patient MRN.
     */
    @Transactional(readOnly = true)
    public List<QueueItem> findByMrn(String mrn) {
        if (mrn == null || mrn.isBlank()) throw new BadRequestException("mrn is required");
        return repo.findByMrnOrderByCreatedAtAsc(mrn);
    }

    /**
     * Peek next waiting patient for a clinic (does not change state).
     */
    @Transactional(readOnly = true)
    public QueueItem peekNextForClinic(String clinic) {
        if (clinic == null || clinic.isBlank()) throw new BadRequestException("clinic is required");
        return repo.findFirstByClinicAndStatusOrderByCreatedAtAsc(clinic, "waiting")
                .orElseThrow(() -> new ResourceNotFoundException("No waiting patients for clinic: " + clinic));
    }

    /**
     * Dequeue next waiting patient for a clinic — mark it as seen and return it.
     */
    @Transactional
    public QueueItem dequeueNextForClinic(String clinic) {
        QueueItem next = repo.findFirstByClinicAndStatusOrderByCreatedAtAsc(clinic, "waiting")
                .orElseThrow(() -> new ResourceNotFoundException("No waiting patients for clinic: " + clinic));

        next.setStatus("seen");
        next = repo.save(next);
        logService.log("QUEUE_DEQUEUE", next.getMrn(), "Patient dequeued and marked seen for clinic: " + clinic);
        return next;
    }

    /**
     * Mark a specific queue item as seen.
     */
    @Transactional
    public QueueItem markSeen(Long id) {
        QueueItem q = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Queue item not found: " + id));
        q.setStatus("seen");
        QueueItem saved = repo.save(q);
        logService.log("QUEUE_SEEN", q.getMrn(), "Patient seen (id=" + id + ")");
        return saved;
    }

    /**
     * Mark a queue item as skipped.
     */
    @Transactional
    public QueueItem markSkipped(Long id, String reason) {
        QueueItem q = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Queue item not found: " + id));
        q.setStatus("skipped");
        QueueItem saved = repo.save(q);
        logService.log("QUEUE_SKIPPED", q.getMrn(), "Patient skipped (id=" + id + "). Reason: " + reason);
        return saved;
    }

    /**
     * Remove a queue item entirely (hard delete).
     */
    @Transactional
    public void removeById(Long id) {
        QueueItem q = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Queue item not found: " + id));
        repo.delete(q);
        logService.log("QUEUE_DELETE", q.getMrn(), "Queue item deleted (id=" + id + ")");
    }

    /**
     * Clear all waiting items for a clinic (admin operation).
     */
    @Transactional
    public int clearClinicQueue(String clinic) {
        List<QueueItem> items = repo.findByClinicAndStatusOrderByCreatedAtAsc(clinic, "waiting");
        int count = items.size();
        repo.deleteAll(items);
        logService.log("QUEUE_CLEAR", clinic, "Cleared " + count + " waiting queue items for clinic: " + clinic);
        return count;
    }
}
