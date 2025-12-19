package com.ermsystem.erm.LIS_RIS;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.core.io.Resource;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class DicomWebClient {

    private final RestTemplate restTemplate;

    @Value("${pacs.base-url:http://localhost:8042/dicom-web}")
    private String pacsBaseUrl; // example: http://localhost:8042/dicom-web

    /**
     * QIDO-RS search studies by patient ID (returns raw JSON string)
     */
    public String qidoSearchStudiesByPatient(String patientId) {
        String url = pacsBaseUrl + "/studies?PatientID=" + patientId;
        ResponseEntity<String> r = restTemplate.getForEntity(url, String.class);
        return r.getBody();
    }

    /**
     * WADO-RS retrieve rendered instance (image) - returns bytes as Resource
     * Example URL: /studies/{studyUid}/series/{seriesUid}/instances/{instanceUid}/rendered
     */
    public Resource retrieveRenderedInstance(String studyUid, String seriesUid, String instanceUid) {
        String url = String.format("%s/studies/%s/series/%s/instances/%s/rendered",
                pacsBaseUrl, studyUid, seriesUid, instanceUid);
        return restTemplate.getForObject(url, Resource.class);
    }

    /**
     * STOW-RS: upload DICOM bytes (octet-stream) to PACS
     * endpoint: POST /studies
     */
    public ResponseEntity<String> stowUpload(byte[] dicomBytes) {
        String url = pacsBaseUrl + "/studies";
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        HttpEntity<byte[]> req = new HttpEntity<>(dicomBytes, headers);
        return restTemplate.postForEntity(url, req, String.class);
    }

    /**
     * helper to build a pacs viewer url for a study (may vary by PACS)
     */
    public String buildViewerUrlForStudy(String studyUid) {
        // Common Orthanc viewer path: /apps/interactive-viewer/index.html#studies/{study}
        // Many deployments differ; this is configurable via PacsUrlGenerator too.
        return pacsBaseUrl.replace("/dicom-web", "") + "/app/viewer?study=" + studyUid;
    }
}
