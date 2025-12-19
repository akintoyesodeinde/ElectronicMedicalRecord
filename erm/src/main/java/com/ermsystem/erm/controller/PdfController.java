package com.ermsystem.erm.controller;

import com.ermsystem.erm.service.PdfManagerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/pdf")
@RequiredArgsConstructor
public class PdfController {

    private final PdfManagerService pdfManagerService;

//    /**
//     * Request a PDF snapshot (vitals + nursing sheet). Background job returns PdfRecord.
//     */
//    @PostMapping("/vitals/{mrn}")
//    public ResponseEntity<PdfRecord> startVitalsPdfJob(@PathVariable String mrn) {
//        PdfRecord record = pdfManagerService.requestVitalsPdf(mrn);
//        return ResponseEntity.ok(record);
//    }
//
//    /**
//     * Request multi-series chart generation in background.
//     * Body: optional array of series names e.g. ["TEMPERATURE","PULSE"]
//     * If absent generates all series.
//     */
//    @PostMapping("/chart/multi/{mrn}")
//    public ResponseEntity<PdfRecord> startMultiSeriesChartJob(
//            @PathVariable String mrn,
//            @RequestBody(required = false) List<String> series) {
//
//        Set<ChartService.SeriesType> set = null;
//        if (series != null && !series.isEmpty()) {
//            set = series.stream().map(String::toUpperCase)
//                    .map(ChartService.SeriesType::valueOf)
//                    .collect(Collectors.toSet());
//        }
//        PdfRecord record = pdfManagerService.requestVitalsMultiChart(mrn, set);
//        return ResponseEntity.ok(record);
//    }
//
//    /**
//     * List jobs for MRN
//     */
//    @GetMapping("/list/{mrn}")
//    public ResponseEntity<List<PdfRecord>> listJobs(@PathVariable String mrn) {
//        return ResponseEntity.ok(pdfManagerService.listByMrn(mrn));
//    }
//
//    /**
//     * Download generated file when ready
//     */
//    @GetMapping("/download/{recordId}")
//    public void downloadPdf(@PathVariable UUID recordId, HttpServletResponse response) throws Exception {
//        Path file = pdfManagerService.getCompletedFile(recordId);
//        // Determine content type by extension
//        String fileName = file.getFileName().toString().toLowerCase();
//        String contentType = fileName.endsWith(".png") ? "image/png" : "application/pdf";
//        response.setContentType(contentType);
//        response.setHeader("Content-Disposition", "attachment; filename=\"" + file.getFileName().toString() + "\"");
//        try (InputStream in = Files.newInputStream(file)) {
//            IOUtils.copy(in, response.getOutputStream());
//            response.flushBuffer();
//        }
//    }
}
