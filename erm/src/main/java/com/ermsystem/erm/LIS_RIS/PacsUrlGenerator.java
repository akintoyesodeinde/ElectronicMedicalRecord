package com.ermsystem.erm.LIS_RIS;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PacsUrlGenerator {
    @Value("${pacs.viewer-base:http://localhost:8042/app/viewer}")
    private String viewerBase;

    public String generateViewerUrl(String studyUid) {
        if (studyUid == null) return null;
        return viewerBase + "?study=" + studyUid;
    }

    public String generateEmbedHtml(String studyUid) {
        String url = generateViewerUrl(studyUid);
        if (url == null) return null;
        return "<iframe src='" + escape(url) + "' width='100%' height='800' style='border:none;'></iframe>";
    }

    private String escape(String s) {
        return s == null ? "" : s.replace("'", "%27").replace("\"", "%22");
    }
}
