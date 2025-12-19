package com.ermsystem.erm.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PdfManagerService {
//
//    private final PdfRecordRepository pdfRecordRepository;
//    private final PdfJobService pdfJobService;
//
//    public PdfRecord requestVitalsPdf(String mrn) {
//        PdfRecord record = PdfRecord.builder()
//                .mrn(mrn)
//                .type("VITALS_SNAPSHOT")
//                .status(PdfRecord.Status.PENDING)
//                .createdAt(LocalDateTime.now())
//                .build();
//        pdfRecordRepository.save(record);
//
//        pdfJobService.generateVitalsPdfAsync(record.getId(), mrn);
//        return record;
//    }
//
//    public PdfRecord requestVitalsMultiChart(String mrn, Set<com.ermsystem.erm.service.ChartService.SeriesType> series) {
//        PdfRecord record = PdfRecord.builder()
//                .mrn(mrn)
//                .type("CHART_SNAPSHOT")
//                .status(PdfRecord.Status.PENDING)
//                .createdAt(LocalDateTime.now())
//                .build();
//        pdfRecordRepository.save(record);
//
//        pdfJobService.generateVitalsMultiChartAsync(record.getId(), mrn, series);
//        return record;
//    }
//
//    public List<PdfRecord> listByMrn(String mrn) {
//        return pdfRecordRepository.findByMrnOrderByCreatedAtDesc(mrn);
//    }
//
//    public Path getCompletedFile(UUID recordId) {
//        PdfRecord record = pdfRecordRepository.findById(recordId)
//                .orElseThrow(() -> new RuntimeException("Record not found"));
//        if (record.getStatus() != PdfRecord.Status.COMPLETED) {
//            throw new RuntimeException("File not ready");
//        }
//        Path path = Path.of(record.getFilePath());
//        if (!Files.exists(path)) throw new RuntimeException("File missing");
//        return path;
//    }
}
