package com.ermsystem.erm.controller;

import com.ermsystem.erm.dto.PatientRegistrationRequest;
import com.ermsystem.erm.dto.PatientSummaryResponse;
import com.ermsystem.erm.entity.Patient;
import com.ermsystem.erm.entity.PatientAvatar;
import com.ermsystem.erm.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/patient")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService service;

    @PostMapping
    public ResponseEntity<?> register(@RequestBody PatientRegistrationRequest req){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.register(req));
    }
//
//    @GetMapping("/patient-details")
//    public ResponseEntity<PatientSummaryResponse> find(@RequestParam String mrn) {
//        return ResponseEntity.ok(patientService.findByMrnFull(mrn));
//    }


    @GetMapping("/patient-details")
    public ResponseEntity<?> findByMrn(@RequestParam String mrn) {
        return ResponseEntity.ok(service.findByMrn(mrn));
    }


    @GetMapping("/search")
    public ResponseEntity<?> search(@RequestParam String lastName){
        return ResponseEntity.ok(service.searchByLastName(lastName));

    }


    @GetMapping("/all-patients")
    public ResponseEntity<List<Patient>> listAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/patient-full-details")
    public ResponseEntity<?> findByMrnFull(@RequestParam String mrn) {
        return ResponseEntity.ok(service.findByMrnFull(mrn));

    }

    /**
     * New endpoint: Register patient with an optional avatar file using multipart/form-data.
     * POST /api/patient (Content-Type: multipart/form-data)
     */
    //@PostMapping(consumes = { MediaType.MULTIPART_FORM_DATA_VALUE })
    @PostMapping(path ="/patient-Picture", consumes = MediaType.MULTIPART_FORM_DATA_VALUE )
    public ResponseEntity<PatientSummaryResponse> registerWithAvatar(
            @ModelAttribute PatientRegistrationRequest req,
            @RequestParam(name = "avatar", required = false) MultipartFile avatar) {

            PatientSummaryResponse response = service.registerWithAvatar(req, avatar);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

        // Upload avatar for an existing patient by MRN
        @PostMapping(path = "/patient-picture", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
        public ResponseEntity<Void> uploadAvatar(@RequestParam("mrn") String mrn,
                @RequestParam("file") MultipartFile file) {
            service.uploadAvatarByMrn(mrn, file);
            return ResponseEntity.ok().build();
        }

        // Fetch avatar bytes (serve image). Returns bytes and content-type header.
        @GetMapping("/avatar")
        public ResponseEntity<byte[]> getAvatar(@RequestParam("mrn") String mrn) {
            PatientAvatar av = service.getAvatarByMrn(mrn);
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.parseMediaType(av.getContentType() == null ? MediaType.APPLICATION_OCTET_STREAM_VALUE : av.getContentType()));
            headers.setContentLength(av.getSize());
            headers.set(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + av.getFileName() + "\"");
            return new ResponseEntity<>(av.getData(), headers, HttpStatus.OK);
    }

    // ... existing other endpoints (findByMrn, search, listAll, etc.) remain unchanged ...
}

