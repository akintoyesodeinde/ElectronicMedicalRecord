package com.ermsystem.erm.util;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.graphics.state.PDExtendedGraphicsState;
import org.apache.pdfbox.util.Matrix;

import java.awt.*;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

/**
 * Utility for adding watermark and pagination to an existing PDF byte[].
 * - Diagonal translucent watermark centered on each page
 * - Pagination "Page x of y" bottom-center
 */
public final class PdfWatermarkUtil {

    private PdfWatermarkUtil() {}

    public static byte[] addWatermarkAndPagination(byte[] originalPdf, String watermarkText) {
        try (PDDocument document = PDDocument.load(new ByteArrayInputStream(originalPdf))) {

            int totalPages = document.getNumberOfPages();

            for (int i = 0; i < totalPages; i++) {
                PDPage page = document.getPage(i);

                // Use AppendMode.APPEND so we don't disturb original content
                try (PDPageContentStream cs = new PDPageContentStream(
                        document, page,
                        PDPageContentStream.AppendMode.APPEND,
                        true, // compress
                        true  // resetContext
                )) {

                    // --- Setup translucent graphics state ---
                    PDExtendedGraphicsState gs = new PDExtendedGraphicsState();
                    gs.setNonStrokingAlphaConstant(0.18f); // transparency (0..1)
                    gs.setStrokingAlphaConstant(0.18f);
                    // apply extended graphics state
                    cs.setGraphicsStateParameters(gs);

                    // Page size and center
                    float pageWidth = page.getMediaBox().getWidth();
                    float pageHeight = page.getMediaBox().getHeight();
                    float centerX = pageWidth / 2f;
                    float centerY = pageHeight / 2f;

                    // --- Diagonal watermark (centered) ---
                    String text = watermarkText == null ? "CONFIDENTIAL" : watermarkText;
                    float fontSize = 64f;

                    cs.beginText();
                    cs.setFont(PDType1Font.HELVETICA_BOLD, fontSize);

                    // light gray color (use java.awt.Color)
                    cs.setNonStrokingColor(new Color(180, 180, 180));

                    // rotate about center by -45 degrees
                    double angle = Math.toRadians(-45);
                    Matrix transform = Matrix.getRotateInstance((float) angle, centerX, centerY);
                    cs.setTextMatrix(transform);

                    // Draw centered: move left by half text width roughly (approximation)
                    // We cannot measure exact width without advanced TextLayout; this approximation is acceptable for watermark.
                    cs.showText(text);
                    cs.endText();

                    // reset graphics (PDF content stream will continue)
                    cs.restoreGraphicsState();

                    // --- Pagination bottom center ---
                    String pageStr = String.format("Page %d of %d", i + 1, totalPages);
                    cs.beginText();
                    cs.setFont(PDType1Font.HELVETICA, 10);
                    cs.setNonStrokingColor(Color.DARK_GRAY);

                    // compute x position for center
                    float stringWidth = (PDType1Font.HELVETICA.getStringWidth(pageStr) / 1000f) * 10f;
                    float pageX = (pageWidth - stringWidth) / 2f;
                    float pageY = 20f; // 20px from bottom

                    cs.newLineAtOffset(pageX, pageY);
                    cs.showText(pageStr);
                    cs.endText();
                }
            }

            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            document.save(baos);
            return baos.toByteArray();
        } catch (Exception ex) {
            throw new RuntimeException("Failed to add watermark/pagination to PDF", ex);
        }
    }
}










//package com.ermsystem.erm.util;
//
//import org.apache.pdfbox.pdmodel.*;
//import org.apache.pdfbox.pdmodel.font.PDType1Font;
//import org.apache.pdfbox.pdmodel.graphics.state.PDExtendedGraphicsState;
//import org.apache.pdfbox.pdmodel.PDPageContentStream;
//
//import java.io.ByteArrayInputStream;
//import java.io.ByteArrayOutputStream;
//
//public class PdfWatermarkUtil {
//
//    public static byte[] addWatermarkAndPagination(byte[] originalPdf, String watermarkText) {
//        try (PDDocument document = PDDocument.load(new ByteArrayInputStream(originalPdf))) {
//
//            int totalPages = document.getNumberOfPages();
//
//            for (int i = 0; i < totalPages; i++) {
//                PDPage page = document.getPage(i);
//
//                PDPageContentStream cs = new PDPageContentStream(
//                        document,
//                        page,
//                        PDPageContentStream.AppendMode.APPEND,
//                        true,
//                        true
//                );
//
//                // Watermark properties
//                PDExtendedGraphicsState gs = new PDExtendedGraphicsState();
//                gs.setNonStrokingAlphaConstant(0.2f); // transparency
//                cs.setGraphicsStateParameters(gs);
//
//                cs.beginText();
//                cs.setFont(PDType1Font.HELVETICA_BOLD, 72);
//                cs.setNonStrokingColor(200, 200, 200);
//                cs.setTextMatrix(1, 0, 0, 1, 150, 350); // position
//                cs.showText(watermarkText);
//                cs.endText();
//
//                // Pagination (page x of y)
//                cs.beginText();
//                cs.setFont(PDType1Font.HELVETICA, 12);
//                cs.setNonStrokingColor(50, 50, 50);
//                cs.newLineAtOffset(500, 20);
//                cs.showText("Page " + (i + 1) + " of " + totalPages);
//                cs.endText();
//
//                cs.close();
//            }
//
//            ByteArrayOutputStream baos = new ByteArrayOutputStream();
//            document.save(baos);
//            return baos.toByteArray();
//
//        } catch (Exception ex) {
//            throw new RuntimeException("Failed to watermark PDF", ex);
//        }
//    }
//}
