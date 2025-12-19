package com.ermsystem.erm.QuickSearch;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/quick-search/pdfs")
@RequiredArgsConstructor
public class QuickSearchPdfController {

//    private final com.ermsystem.erm.document.DocumentService documentService;
//
//    // 🔵 List ALL patient documents
//    @GetMapping("/{mrn}/documents")
//    public ResponseEntity<List<Document>> quickListByMrn(@PathVariable String mrn) {
//        return ResponseEntity.ok(documentService.listByMrn(mrn));
//    }
//
//    // 🔵 List patient documents by type
//    @GetMapping("/{mrn}/documents/by-type")
//    public ResponseEntity<List<Document>> quickListByMrnAndType(
//            @PathVariable String mrn,
//            @RequestParam DocumentType type) {
//
//        return ResponseEntity.ok(documentService.listByMrnAndType(mrn, type));
//    }
//
//    // 🔵 List ONLY lab-orders for a patient(shortcut)
//    //@PreAuthorize("hasAuthority('DOCUMENT_LIST') or hasAuthority('QUICK_SEARCH_VIEW')")
//    @GetMapping("/lab-orders")
//    public ResponseEntity<List<Document>> listLabOrders(@RequestParam String mrn) {
//        return ResponseEntity.ok(
//                documentService.listByMrnAndType(mrn, DocumentType.LAB_ORDER)
//        );
//    }
//
//    // 🔵 Download a specific patient's document (MRN + ID)
//    @GetMapping("/{mrn}/documents/{documentId}")
//    public ResponseEntity<byte[]> getPatientDocumentPdf(
//            @PathVariable String mrn,
//            @PathVariable UUID documentId,
//            HttpServletRequest req,
//            @RequestHeader(value = "X-User", required = false) String user
//    ) {
//        Document doc = documentService.getPatientSpecificDocument(documentId, mrn);
//
//        if (!doc.getMrn().equals(mrn)) {
//            return ResponseEntity.status(404).build();
//        }
//
//        byte[] data = documentService.getDocumentBytes(documentId, user, req.getRemoteAddr());
//
//        return ResponseEntity.ok()
//                .header(HttpHeaders.CONTENT_TYPE, "application/pdf")
//                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=" + doc.getFileName())
//                .body(data);
//    }
//
//    // 🔵 Download a specific Lab Order by document ID only (legacy)
//    @PreAuthorize("hasAuthority('DOCUMENT_READ')")
//    @GetMapping("/lab-orders/{documentId}")
//    public ResponseEntity<byte[]> downloadLabOrder(
//            @PathVariable UUID documentId,
//            HttpServletRequest req,
//            @RequestHeader(value = "X-User", required = false) String user
//    ) {
//        byte[] data = documentService.getDocumentBytes(documentId, user, req.getRemoteAddr());
//        return ResponseEntity.ok()
//                .header(HttpHeaders.CONTENT_TYPE, "application/pdf")
//                .body(data);
//    }
//
//
//    // UNIVERSAL PDF retrieval
//    @GetMapping("/documents/{id}/pdf")
//    //@PreAuthorize("hasAuthority('DOCUMENT_READ')")
//    public ResponseEntity<byte[]> getDocumentPdf(@PathVariable UUID id) {
//
//        byte[] pdf = documentService.getPdf(id);
//
//        HttpHeaders headers = new HttpHeaders();
//        headers.setContentType(MediaType.APPLICATION_PDF);
//        headers.setContentDispositionFormData("inline", "document-" + id + ".pdf");
//
//        return ResponseEntity.ok()
//                .headers(headers)
//                .body(pdf);
//    }
}
