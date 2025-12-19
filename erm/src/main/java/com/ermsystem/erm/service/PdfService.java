package com.ermsystem.erm.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PdfService {

//    private final Path storageDir = Path.of(System.getProperty("java.io.tmpdir"), "erm-pdfs");
//
//    public Path generateVitalsPdf(Vitals vitals, NursingSheetDTO sheet) throws Exception {
//        if (!Files.exists(storageDir)) Files.createDirectories(storageDir);
//
//        String filename = String.format("vitals_%s_%s.pdf", vitals.getMrn(), System.currentTimeMillis());
//        Path out = storageDir.resolve(filename);
//
//        try (PDDocument doc = new PDDocument()) {
//            PDPage page = new PDPage(PDRectangle.LETTER);
//            doc.addPage(page);

//            try (PDPageContentStream cs = new PDPageContentStream(doc, page)) {
//                cs.setFont(PDType1Font.HELVETICA_BOLD, 16);
//                cs.beginText();
//                cs.newLineAtOffset(50, 700);
//                cs.showText("Vitals Snapshot");
//                cs.endText();
//
//                cs.setFont(PDType1Font.HELVETICA, 12);
//                int y = 660;
//                cs.beginText();
//                cs.newLineAtOffset(50, y);
//                cs.showText("Patient MRN: " + vitals.getMrn());
//                cs.endText();
//
//                y -= 20;
//                cs.beginText();
//                cs.newLineAtOffset(50, y);
//                cs.showText("Recorded At: " + (vitals.getRecordedAt() != null ?
//                        vitals.getRecordedAt().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME) : ""));
//                cs.endText();
//
//                y -= 20;
//                cs.beginText();
//                cs.newLineAtOffset(50, y);
//                cs.showText("Temperature: " + vitals.getTemperature());
//                cs.endText();
//
//                y -= 18;
//                cs.beginText();
//                cs.newLineAtOffset(50, y);
//                cs.showText("Pulse: " + vitals.getPulse());
//                cs.endText();
//
//                y -= 18;
//                cs.beginText();
//                cs.newLineAtOffset(50, y);
//                cs.showText("Respiratory Rate: " + vitals.getRespiratoryRate());
//                cs.endText();
//
//                y -= 18;
//                cs.beginText();
//                cs.newLineAtOffset(50, y);
//                cs.showText("Blood Pressure: " + vitals.getBloodPressure());
//                cs.endText();
//
//                // Nursing sheet summary
//                y -= 30;
//                cs.setFont(PDType1Font.HELVETICA_BOLD, 14);
//                cs.beginText();
//                cs.newLineAtOffset(50, y);
//                cs.showText("Nursing Sheet Snapshot:");
//                cs.endText();
//
//                y -= 20;
//                cs.setFont(PDType1Font.HELVETICA, 11);
//                cs.beginText();
//                cs.newLineAtOffset(50, y);
//                cs.showText(sheet.getVitalSummary() != null ? sheet.getVitalSummary() : "");
//                cs.endText();
//
//                y -= 20;
//                cs.beginText();
//                cs.newLineAtOffset(50, y);
//                cs.showText("Notes: " + (sheet.getNotes() != null ? sheet.getNotes() : ""));
//                cs.endText();
////            }
//
//            doc.save(out.toFile());
//        }
//
//        return out;
//    }
}
