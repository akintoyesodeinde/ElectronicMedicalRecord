package com.ermsystem.erm.LIS_RIS;

import com.ermsystem.erm.dto.PatientRegistrationRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/imaging-results")
@RequiredArgsConstructor
public class ImagingResultController {

    private final ImagingResultService service;

    /**
     * JSON create: accepts ImagingResultDTO (attachmentId may be pre-existing)
     * POST /api/imaging-results
     */
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ImagingResultDTO> createFromDto(@RequestBody ImagingResultDTO dto) {
        ImagingResultDTO saved = service.createFromDto(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    /**
     * Multipart create: upload report file and metadata in same request.
     * POST /api/imaging-results/upload
     * form-data:
     *  - labOrderId (number)  <-- required
     *  - mrn (string)         <-- required
     *  - file (file)          <-- required (PDF, txt)
     *  - metadata (json string) <-- optional ImagingResultDTO JSON for other fields
     */
    @PostMapping(path = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ImagingResultDTO> createWithFile(
            @RequestParam Long labOrderId,
            @RequestParam String mrn,

            // metadata fields
            @RequestParam(required = false) Long patientId,
            @RequestParam(required = false) String patientName,
            @RequestParam(required = false) String studyUid,
            @RequestParam(required = false) String modality,
            @RequestParam(required = false) String studyDescription,
            @RequestParam(required = false) String studyDate, // parse to LocalDateTime
            @RequestParam(required = false) String pacsUrl,
            @RequestParam(required = false) String reportText,
            @RequestParam(required = false) String uploadedBy,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String viewerEmbedHtml,

            @RequestParam("file") MultipartFile file
    ) {

        ImagingResultDTO metadata = new ImagingResultDTO();
        metadata.setMrn(mrn);
        metadata.setPatientId(patientId);
        metadata.setPatientName(patientName);
        metadata.setStudyUid(studyUid);
        metadata.setModality(modality);
        metadata.setStudyDescription(studyDescription);

        if (studyDate != null && !studyDate.isEmpty()) {
            metadata.setStudyDate(LocalDateTime.parse(studyDate));
        }

        metadata.setPacsUrl(pacsUrl);
        metadata.setReportText(reportText);
        metadata.setUploadedBy(uploadedBy);
        metadata.setStatus(status);
        metadata.setViewerEmbedHtml(viewerEmbedHtml);

        ImagingResultDTO saved = service.createWithReportFile(labOrderId, mrn, file, metadata);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }






//    @PostMapping(path = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
//    public ResponseEntity<ImagingResultDTO> createWithFile(
//            @ModelAttribute ImagingResultDTO metadata,
//            @RequestParam(name = "labOrderId") Long labOrderId,
//             @RequestParam(name = "mrn") String mrn,
//                    @RequestParam(name = "file", required = false) MultipartFile file
//    ) {
//        if (metadata == null) metadata = new ImagingResultDTO();
//        ImagingResultDTO saved = service.createWithReportFile(labOrderId, mrn, file, metadata);
//        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
//    }

    @GetMapping("/{id}")
    public ResponseEntity<ImagingResultDTO> get(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @GetMapping("/mrn/{mrn}")
    public ResponseEntity<List<ImagingResultDTO>> getByMrn(@PathVariable String mrn) {
        return ResponseEntity.ok(service.findByMrn(mrn));
    }

    @GetMapping("/laborder/{labOrderId}")
    public ResponseEntity<List<ImagingResultDTO>> getByLabOrder(@PathVariable Long labOrderId) {
        return ResponseEntity.ok(service.findByLabOrderId(labOrderId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Proxy to serve an instance rendered image from PACS (via DICOMweb). Example usage:
     * GET /api/imaging-results/rendered/{studyUid}/{seriesUid}/{instanceUid}
     */
    @GetMapping("/rendered/{studyUid}/{seriesUid}/{instanceUid}")
    public ResponseEntity<Resource> getRendered(@PathVariable String studyUid,
                                                @PathVariable String seriesUid,
                                                @PathVariable String instanceUid) {
        Resource r = service.fetchRenderedInstance(studyUid, seriesUid, instanceUid);
        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_JPEG)
                .body(r);
    }
}













//package com.ermsystem.erm.LIS_RIS;
//
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/imaging-results")
//@RequiredArgsConstructor
//public class ImagingResultController {
//
//    private final ImagingResultService service;
//
//    @PostMapping
//    public ResponseEntity<ImagingResultDTO> create(@RequestBody ImagingResultDTO dto) {
//        ImagingResultDTO saved = service.saveImagingResult(dto);
//        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
//    }
//
//    @GetMapping("/{id}")
//    public ResponseEntity<ImagingResultDTO> get(@PathVariable Long id) {
//        return ResponseEntity.ok(service.getImagingResult(id));
//    }
//
//    /**
//     * Retrieves imaging results for either MRN or patientId.
//     * Example: /api/imaging-results/patient/12345
//     */
//    @GetMapping("/patient/{patientIdOrMrn}")
//    public ResponseEntity<List<ImagingResultDTO>> getByPatient(@PathVariable String patientIdOrMrn) {
//        return ResponseEntity.ok(service.getPatientImagingResults(patientIdOrMrn));
//    }
//
//    @GetMapping("/mrn/{mrn}")
//    public ResponseEntity<List<ImagingResultDTO>> getByMrn(@PathVariable String mrn) {
//        return ResponseEntity.ok(service.getImagingByMrn(mrn));
//    }
//
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> delete(@PathVariable Long id) {
//        service.deleteImagingResult(id);
//        return ResponseEntity.noContent().build();
//    }
//}
