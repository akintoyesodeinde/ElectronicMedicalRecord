package com.ermsystem.erm.controller;

import com.ermsystem.erm.dto.QueueCreateRequest;
import com.ermsystem.erm.dto.QueueItemDto;
import com.ermsystem.erm.entity.QueueItem;
import com.ermsystem.erm.mapper.QueueMapper;
import com.ermsystem.erm.service.QueueService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/queue")
@RequiredArgsConstructor
public class QueueController {

    private final QueueService queueService;

    @PostMapping
    public ResponseEntity<QueueItemDto> enqueue(@Valid @RequestBody QueueCreateRequest request) {
        QueueItem created = queueService.enqueue(request.mrn(), request.clinic());
        QueueItemDto dto = QueueMapper.toDto(created);
        URI location = URI.create(String.format("/api/queue/%s", created.getId()));
        return ResponseEntity.created(location).body(dto);
    }

    @GetMapping
    public ResponseEntity<List<QueueItemDto>> getAll() {
        List<QueueItemDto> list = queueService.findAll().stream().map(QueueMapper::toDto).collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    @GetMapping("/clinic/{clinic}")
    public ResponseEntity<List<QueueItemDto>> getByClinic(@PathVariable String clinic) {
        List<QueueItemDto> list = queueService.findByClinic(clinic).stream().map(QueueMapper::toDto).collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    @GetMapping("/mrn")
    public ResponseEntity<List<QueueItemDto>> getByMrn(@RequestParam("mrn") String mrn){
        List<QueueItemDto> list = queueService.findByMrn(mrn).stream().map(QueueMapper::toDto).collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    @GetMapping("/next/{clinic}")
    public ResponseEntity<QueueItemDto> peekNext(@PathVariable String clinic) {
        QueueItem next = queueService.peekNextForClinic(clinic);
        return ResponseEntity.ok(QueueMapper.toDto(next));
    }

    @PostMapping("/dequeue/{clinic}")
    public ResponseEntity<QueueItemDto> dequeueNext(@PathVariable String clinic) {
        QueueItem q = queueService.dequeueNextForClinic(clinic);
        return ResponseEntity.ok(QueueMapper.toDto(q));
    }

    @PutMapping("/{id}/seen")
    public ResponseEntity<QueueItemDto> markSeen(@PathVariable Long id) {
        QueueItem q = queueService.markSeen(id);
        return ResponseEntity.ok(QueueMapper.toDto(q));
    }

    @PutMapping("/{id}/skip")
    public ResponseEntity<QueueItemDto> markSkipped(@PathVariable Long id, @RequestParam(required = false) String reason) {
        QueueItem q = queueService.markSkipped(id, reason == null ? "" : reason);
        return ResponseEntity.ok(QueueMapper.toDto(q));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        queueService.removeById(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/clinic/{clinic}/clear")
    public ResponseEntity<String> clearClinic(@PathVariable String clinic) {
        int deleted = queueService.clearClinicQueue(clinic);
        return ResponseEntity.ok("Cleared " + deleted + " waiting items for clinic: " + clinic);
    }
}
