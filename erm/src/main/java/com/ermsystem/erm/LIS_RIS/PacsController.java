package com.ermsystem.erm.LIS_RIS;

import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/pacs")
@RequiredArgsConstructor
public class PacsController {

    private final DicomWebService dicomWebService;

    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> uploadDicom(@RequestParam("file") MultipartFile file) {
        DicomWebService.OrthancUploadResult r = dicomWebService.uploadToOrthanc(file);
        return ResponseEntity.status(HttpStatus.CREATED).body(r);
    }

    @GetMapping("/rendered/{studyUid}/{seriesUid}/{instanceUid}")
    public ResponseEntity<Resource> getRendered(@PathVariable String studyUid,
                                                @PathVariable String seriesUid,
                                                @PathVariable String instanceUid) {
        Resource r = (Resource) dicomWebService.retrieveRenderedInstance(studyUid, seriesUid, instanceUid);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.IMAGE_JPEG);
        return new ResponseEntity<>(r, headers, HttpStatus.OK);
    }
}
