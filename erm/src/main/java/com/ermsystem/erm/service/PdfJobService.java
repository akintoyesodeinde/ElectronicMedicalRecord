package com.ermsystem.erm.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PdfJobService {

//    private final PdfRecordRepository pdfRecordRepository;
//    private final VitalsRepository vitalsRepository;
//    private final NursingSheetService nursingSheetService;
//    private final PdfService pdfService;
//    private final ChartService chartService;
//
//    @Async
//    public void generateVitalsPdfAsync(UUID pdfRecordId, String mrn) {
//        log.info("Async PDF generation started for MRN {}", mrn);
//        PdfRecord record = pdfRecordRepository.findById(pdfRecordId).orElseThrow();
//
//        record.setStatus(PdfRecord.Status.IN_PROGRESS);
//        pdfRecordRepository.save(record);

//        try {
//            Vitals latest = vitalsRepository.findFirstByMrnOrderByRecordedAtDesc(mrn)
//                    .orElseThrow(() -> new RuntimeException("No vitals found for MRN: " + mrn));
//
//            NursingSheetDTO sheetDto = nursingSheetService.createFromVitals(latest);
//            Path pdfPath = pdfService.generateVitalsPdf(latest, sheetDto);
//
//            record.setStatus(PdfRecord.Status.COMPLETED);
//            record.setFilePath(pdfPath.toAbsolutePath().toString());
//            record.setThumbnailPath(null);
//            record.setCompletedAt(LocalDateTime.now());
//            pdfRecordRepository.save(record);
//
//            log.info("PDF generation completed for MRN {}", mrn);
//        } catch (Exception e) {
//            log.error("Failed to generate PDF for MRN {}: {}", mrn, e.getMessage(), e);
//            record.setStatus(PdfRecord.Status.FAILED);
//            pdfRecordRepository.save(record);
//        }
 //   }

//    @Async
//    public void generateVitalsMultiChartAsync(UUID pdfRecordId, String mrn, Set<ChartService.SeriesType> series) {
//        log.info("Async multi-series chart generation started for MRN {}", mrn);
//        PdfRecord record = pdfRecordRepository.findById(pdfRecordId).orElseThrow();
//
//        record.setStatus(PdfRecord.Status.IN_PROGRESS);
//        pdfRecordRepository.save(record);

//        try {
//            List<Vitals> vitals = vitalsRepository.findAllByMrnOrderByRecordedAtAsc(mrn);
//            if (vitals.isEmpty()) throw new RuntimeException("No vitals for MRN: " + mrn);
//
//            ChartService.ChartResult result = chartService.generateVitalsMultiSeriesChart(mrn, series);
//            record.setStatus(PdfRecord.Status.COMPLETED);
//            record.setFilePath(result.fullPath().toAbsolutePath().toString());
//            record.setThumbnailPath(result.thumbnailPath().toAbsolutePath().toString());
//            record.setCompletedAt(LocalDateTime.now());
//            pdfRecordRepository.save(record);
//
//            log.info("Multi-series Chart generation completed for MRN {}", mrn);
//        } catch (Exception e) {
//            log.error("Failed to generate multi-series chart for MRN {}: {}", mrn, e.getMessage(), e);
//            record.setStatus(PdfRecord.Status.FAILED);
//            pdfRecordRepository.save(record);
//        }
    //}
}
