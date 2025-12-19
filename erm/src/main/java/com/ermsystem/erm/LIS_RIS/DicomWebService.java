package com.ermsystem.erm.LIS_RIS;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.util.Iterator;

@Component
@RequiredArgsConstructor
public class DicomWebService {

    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;

    @Value("${pacs.orthanc-base:http://localhost:8042}")
    private String orthancBase;

    @Value("${pacs.dicomweb-base:http://localhost:8042/dicom-web}")
    private String dicomWebBase;

    /**
     * Upload to Orthanc via REST POST /instances
     * Returns parsed UIDs map (studyUid, seriesUid, instanceUid) using Orthanc response
     */
    public OrthancUploadResult uploadToOrthanc(MultipartFile dicomFile) {
        try {
            String url = orthancBase + "/instances";
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
            HttpEntity<byte[]> req = new HttpEntity<>(dicomFile.getBytes(), headers);
            ResponseEntity<String> resp = restTemplate.postForEntity(url, req, String.class);
            if (!resp.getStatusCode().is2xxSuccessful()) throw new RuntimeException("Orthanc upload failed: " + resp.getStatusCode());

            String body = resp.getBody();
            JsonNode root = objectMapper.readTree(body);

            // Orthanc returns "ID" (internal) and you can ask /instances/{id}/file or /instances/{id}/archive
            // But "MainDicomTags" may be present in returned JSON for instance
            String instanceId = root.path("ID").asText(null);

            String studyUid = null, seriesUid = null, sopUid = null;
            JsonNode main = root.path("MainDicomTags");
            if (!main.isMissingNode()) {
                studyUid = main.path("StudyInstanceUID").asText(null);
                seriesUid = main.path("SeriesInstanceUID").asText(null);
                sopUid = main.path("SOPInstanceUID").asText(null);
            } else {
                // try to fetch instance details using returned ID
                if (instanceId != null) {
                    String instUrl = orthancBase + "/instances/" + instanceId + "/download"; // or /instances/{id}
                    // fetch instance metadata:
                    String metadataUrl = orthancBase + "/instances/" + instanceId;
                    ResponseEntity<String> meta = restTemplate.getForEntity(metadataUrl, String.class);
                    JsonNode metaRoot = objectMapper.readTree(meta.getBody());
                    JsonNode tags = metaRoot.path("MainDicomTags");
                    studyUid = tags.path("StudyInstanceUID").asText(null);
                    seriesUid = tags.path("SeriesInstanceUID").asText(null);
                    sopUid = tags.path("SOPInstanceUID").asText(null);
                }
            }

            return OrthancUploadResult.builder()
                    .instanceId(instanceId)
                    .studyUid(studyUid)
                    .seriesUid(seriesUid)
                    .sopInstanceUid(sopUid)
                    .rawResponse(body)
                    .build();

        } catch (Exception e) {
            throw new RuntimeException("Failed to upload to Orthanc: " + e.getMessage(), e);
        }
    }

    /**
     * Retrieve rendered image via DICOMweb WADO-RS rendered endpoint (returns Resource with JPEG bytes)
     */
    public Resource retrieveRenderedInstance(String studyUid, String seriesUid, String instanceUid) {
        try {
            String url = String.format("%s/studies/%s/series/%s/instances/%s/rendered", dicomWebBase, studyUid, seriesUid, instanceUid);
            ResponseEntity<byte[]> r = restTemplate.exchange(url, HttpMethod.GET, null, byte[].class);
            if (!r.getStatusCode().is2xxSuccessful() || r.getBody() == null) {
                throw new RuntimeException("Failed to retrieve rendered image: " + r.getStatusCode());
            }
            return new ByteArrayResource(r.getBody());
        } catch (Exception e) {
            throw new RuntimeException("Failed to retrieve rendered instance: " + e.getMessage(), e);
        }
    }

    /**
     * QIDO-RS: search studies by PatientID
     */
    public String qidoSearchByPatientId(String patientId) {
        String url = dicomWebBase + "/studies?PatientID=" + encode(patientId);
        return restTemplate.getForObject(url, String.class);
    }

    private String encode(String s) {
        return s == null ? "" : s.replace(" ", "%20");
    }

    // small helper class
    @Builder
    @Getter
    public static class OrthancUploadResult {
        private final String instanceId;
        private final String studyUid;
        private final String seriesUid;
        private final String sopInstanceUid;
        private final String rawResponse;
    }
}
