package com.ermsystem.erm.service;

import com.ermsystem.erm.dto.SoapNoteRequest;
import com.ermsystem.erm.dto.SoapNoteResponse;
import com.ermsystem.erm.entity.Encounter;
import com.ermsystem.erm.entity.Visit;
import com.ermsystem.erm.entity.SoapNote;
import com.ermsystem.erm.exception.ResourceNotFoundException;
import com.ermsystem.erm.mapper.SoapNoteMapper;
import com.ermsystem.erm.repository.EncounterRepository;
import com.ermsystem.erm.repository.VisitRepository;
import com.ermsystem.erm.repository.SoapNoteRepository;
import lombok.RequiredArgsConstructor;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.ByteArrayOutputStream;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class SoapNoteService {

    private final SoapNoteRepository repo;
    private final VisitRepository visitRepository;
    private final EncounterRepository encounterRepository;
    private final SoapTemplateService templateService; // your existing service
    private final ActivityLogService logService;

    public SoapNoteResponse create(SoapNoteRequest req) {
        // Validate patient existence if you like by MRN (caller can check)
        SoapNote ent = SoapNoteMapper.toEntity(req);

        Visit v = null;
        if (req.getVisitId() != null) {
            v = visitRepository.findById(req.getVisitId())
                    .orElseThrow(() -> new ResourceNotFoundException("Visit not found: " + req.getVisitId()));
            ent.setVisit(v);
        } else {
            ent.setVisit(null); // explicit
        }

        Encounter e = null;
        if (req.getEncounterId() != null) {
             e = encounterRepository.findById(req.getEncounterId())
                    .orElseThrow(() -> new ResourceNotFoundException("Encounter not found: " + req.getEncounterId()));
            ent.setEncounter(e);
        } else {
            ent.setEncounter(null); // explicit
        }

        SoapNote saved = repo.save(ent);
        logService.log("SOAP_CREATE", req.getMrn(), "Created SOAP note (type=" + req.getNoteType() + ")");
        return SoapNoteMapper.toDto(saved);
    }

    public SoapNoteResponse update(Long id, SoapNoteRequest req) {
        var existing = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("SOAP note not found: " + id));

        if (req.getSubjective() != null) existing.setSubjective(req.getSubjective());
        if (req.getObjective() != null) existing.setObjective(req.getObjective());
        if (req.getAssessment() != null) existing.setAssessment(req.getAssessment());
        if (req.getPlan() != null) existing.setPlan(req.getPlan());
        if (req.getNoteType() != null) existing.setNoteType(req.getNoteType());
        if (req.getFollowUp() != null) existing.setFollowUp(req.getFollowUp());
        if (req.getAuthor() != null) existing.setAuthor(req.getAuthor());

        SoapNote s = repo.save(existing);
        logService.log("SOAP_UPDATE", s.getMrn(), "Updated SOAP note id=" + s.getId());
        return SoapNoteMapper.toDto(s);
    }

    @Transactional(readOnly = true)
    public SoapNoteResponse get(Long id) {
        return repo.findById(id).map(SoapNoteMapper::toDto)
                .orElseThrow(() -> new ResourceNotFoundException("SOAP note not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<SoapNoteResponse> listByMrn(String mrn) {
        return repo.findByMrnOrderByCreatedAtDesc(mrn)
                .stream().map(SoapNoteMapper::toDto).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public byte[] exportPdf(Long id) {
        SoapNote s = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("SOAP note not found: " + id));
        return buildPdfBytes(s);
    }

    private byte[] buildPdfBytes(SoapNote s) {
        // Simple PDF generation using PDFBox. For more complex layouts use HTML-to-PDF.
        try (PDDocument doc = new PDDocument()) {
            PDPage page = new PDPage(PDRectangle.LETTER);
            doc.addPage(page);
            var baos = new ByteArrayOutputStream();
            try (PDPageContentStream cs = new PDPageContentStream(doc, page)) {
                cs.beginText();
                cs.setFont(PDType1Font.HELVETICA_BOLD, 14);
                cs.newLineAtOffset(50, 720);
                cs.showText("SOAP Note");
                cs.newLineAtOffset(0, -18);
                cs.setFont(PDType1Font.HELVETICA, 10);
                cs.showText("MRN: " + s.getMrn() + "    Type: " + s.getNoteType() + "    Author: " + s.getAuthor());
                cs.newLineAtOffset(0, -18);
                cs.showText("Created: " + (s.getCreatedAt() != null ? s.getCreatedAt().toString() : ""));
                cs.newLineAtOffset(0, -22);

                // S
                cs.setFont(PDType1Font.HELVETICA_BOLD, 12);
                cs.showText("S: ");
                cs.newLineAtOffset(20, -16);
                cs.setFont(PDType1Font.HELVETICA, 11);
                writeMultiline(cs, s.getSubjective(), 80);

                // O
                cs.newLineAtOffset(0, -12);
                cs.setFont(PDType1Font.HELVETICA_BOLD, 12);
                cs.showText("O: ");
                cs.newLineAtOffset(20, -16);
                cs.setFont(PDType1Font.HELVETICA, 11);
                writeMultiline(cs, s.getObjective(), 80);

                // A
                cs.newLineAtOffset(0, -12);
                cs.setFont(PDType1Font.HELVETICA_BOLD, 12);
                cs.showText("A: ");
                cs.newLineAtOffset(20, -16);
                cs.setFont(PDType1Font.HELVETICA, 11);
                writeMultiline(cs, s.getAssessment(), 80);

                // P
                cs.newLineAtOffset(0, -12);
                cs.setFont(PDType1Font.HELVETICA_BOLD, 12);
                cs.showText("P: ");
                cs.newLineAtOffset(20, -16);
                cs.setFont(PDType1Font.HELVETICA, 11);
                writeMultiline(cs, s.getPlan(), 80);

                cs.endText();
            }

            doc.save(baos);
            return baos.toByteArray();
        } catch (Exception e) {
            throw new RuntimeException("Failed to generate PDF", e);
        }
    }

    private void writeMultiline(PDPageContentStream cs, String text, int maxCharsPerLine) throws Exception {
        if (text == null) text = "";
        String[] words = text.split("\\s+");
        StringBuilder line = new StringBuilder();
        for (String w : words) {
            if (line.length() + w.length() + 1 > maxCharsPerLine) {
                cs.showText(line.toString());
                cs.newLineAtOffset(0, -14);
                line = new StringBuilder();
            }
            if (line.length() > 0) line.append(' ');
            line.append(w);
        }
        if (line.length() > 0) {
            cs.showText(line.toString());
        }
    }
}
