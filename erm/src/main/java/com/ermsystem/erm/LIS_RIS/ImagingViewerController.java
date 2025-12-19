













//package com.ermsystem.erm.LIS_RIS;
//
//import com.ermsystem.erm.LabOrder.LabOrderAttachmentService;
//import com.ermsystem.erm.LabOrder.LabOrderAttachment;
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.MediaType;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/viewer")
//@RequiredArgsConstructor
//public class ImagingViewerController {
//
//    private final ImagingResultService imagingResultService;
//    private final LabOrderAttachmentService attachmentService;
//
//    /**
//     * Simple embedded viewer page.
//     * - If result has pacsUrl -> show iframe embedding the URL
//     * - If result has attachmentId -> serve the bytes via a simple img tag
//     *
//     * Example:
//     * GET /viewer/result/123
//     */
//    @GetMapping("/result/{id}")
//    public ResponseEntity<String> viewResult(@PathVariable Long id) {
//        ImagingResultDTO dto = imagingResultService.getImagingResult(id);
//
//        String html;
//        if (dto.getPacsUrl() != null && !dto.getPacsUrl().isBlank()) {
//            // embed PACS viewer (most PACS support embedding or open in a new tab)
//            html = "<!doctype html><html><head><meta charset='utf-8'><title>Imaging Viewer</title></head><body>" +
//                    "<h3>Imaging Study: " + escape(dto.getStudyDescription()) + "</h3>" +
//                    "<iframe src=\"" + escape(dto.getPacsUrl()) + "\" width='100%' height='800' style='border: none;'></iframe>" +
//                    "</body></html>";
//            return ResponseEntity.ok().contentType(MediaType.TEXT_HTML).body(html);
//        }
//
//        if (dto.getAttachmentId() != null) {
//            // link to existing attachment download endpoint (we reuse your attachments endpoint)
//            String imgUrl = "/api/lab/" + "attachments/" + dto.getAttachmentId() + "/download";
//            // Note: your current attachment controller is under /api/lab/{labOrderId}/attachments/{attachmentId}/download.
//            // If you want a direct link you might need to add a public attachment endpoint; fallback is to use a tiny proxy below.
//            html = "<!doctype html><html><head><meta charset='utf-8'><title>Imaging Viewer</title></head><body>" +
//                    "<h3>Imaging Study: " + escape(dto.getStudyDescription()) + "</h3>" +
//                    "<p>If image does not display, download the attachment below.</p>" +
//                    "<img src='/api/imaging-results/attachment/" + dto.getAttachmentId() + "' alt='image' style='max-width:100%;height:auto;' />" +
//                    "<p><a href='/api/imaging-results/attachment/" + dto.getAttachmentId() + "?download'>Download</a></p>" +
//                    "</body></html>";
//            return ResponseEntity.ok().contentType(MediaType.TEXT_HTML).body(html);
//        }
//
//        html = "<!doctype html><html><head><meta charset='utf-8'><title>Imaging Viewer</title></head><body>" +
//                "<h3>No viewer available for this study</h3><p>Either the study has no PACS link or stored images.</p>" +
//                "</body></html>";
//        return ResponseEntity.ok().contentType(MediaType.TEXT_HTML).body(html);
//    }
//
//    private String escape(String s) {
//        if (s == null) return "";
//        return s.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;").replace("\"","&quot;");
//    }
//}
