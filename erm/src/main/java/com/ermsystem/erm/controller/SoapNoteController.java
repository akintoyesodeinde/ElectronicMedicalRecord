package com.ermsystem.erm.controller;

import com.ermsystem.erm.dto.SoapNoteRequest;
import com.ermsystem.erm.dto.SoapNoteResponse;
import com.ermsystem.erm.service.SoapNoteService;
import com.ermsystem.erm.service.SoapTemplateService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/soap-notes")
@RequiredArgsConstructor
public class SoapNoteController {

    private final SoapNoteService svc;
    private final SoapTemplateService templateService;

    @PostMapping
    public ResponseEntity<SoapNoteResponse> create(@Valid @RequestBody SoapNoteRequest req) {
        SoapNoteResponse r = svc.create(req);
        return ResponseEntity.status(HttpStatus.CREATED).body(r);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SoapNoteResponse> update(@PathVariable Long id, @Valid @RequestBody SoapNoteRequest req) {
        SoapNoteResponse r = svc.update(id, req);
        return ResponseEntity.ok(r);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SoapNoteResponse> get(@PathVariable Long id) {
        return ResponseEntity.ok(svc.get(id));
    }

    @GetMapping
    public ResponseEntity<List<SoapNoteResponse>> listByMrn(@RequestParam("mrn") String mrn) {
        return ResponseEntity.ok(svc.listByMrn(mrn));
    }

    /**
     * Download PDF for a SOAP note
     */
    @GetMapping("/{id}/pdf")
    public ResponseEntity<byte[]> downloadPdf(@PathVariable Long id) {
        byte[] pdf = svc.exportPdf(id);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDisposition(ContentDisposition.attachment().filename("soap-note-" + id + ".pdf").build());
        headers.setContentLength(pdf.length);
        return new ResponseEntity<>(pdf, headers, HttpStatus.OK);
    }

    // Optional: fetch templates
    @GetMapping("/templates")
    public ResponseEntity<?> templates() {
        return ResponseEntity.ok(templateService.getTemplates());
    }
}
