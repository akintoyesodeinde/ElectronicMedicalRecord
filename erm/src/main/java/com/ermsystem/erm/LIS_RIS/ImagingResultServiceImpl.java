package com.ermsystem.erm.LIS_RIS;

import com.ermsystem.erm.LabOrder.LabOrder;
import com.ermsystem.erm.LabOrder.LabOrderAttachment;
import com.ermsystem.erm.LabOrder.LabOrderAttachmentService;
import com.ermsystem.erm.LabOrder.LabOrderRepository;
import com.ermsystem.erm.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ImagingResultServiceImpl implements ImagingResultService {

    private final ImagingResultRepository repository;
    private final LabOrderAttachmentService attachmentService;
    private final LabOrderRepository labOrderRepository;
    private final DicomWebService dicomWebService;
    private final PacsUrlGenerator pacsUrlGenerator;

    @Override
    public ImagingResultDTO createFromDto(ImagingResultDTO dto) {
        ImagingResult ent = ImagingResult.builder()
                .mrn(dto.getMrn())
                .patientId(dto.getPatientId())
                .patientName(dto.getPatientName())
                .studyUid(dto.getStudyUid())
                .seriesUid(dto.getSeriesUid())
                .instanceUid(dto.getInstanceUid())
                .modality(dto.getModality())
                .studyDescription(dto.getStudyDescription())
                .studyDate(dto.getStudyDate())
                .pacsUrl(dto.getPacsUrl() == null ? pacsUrlGenerator.generateViewerUrl(dto.getStudyUid()) : dto.getPacsUrl())
                .reportText(dto.getReportText())
                .uploadedBy(dto.getUploadedBy())
                .uploadedAt(dto.getUploadedAt() == null ? LocalDateTime.now() : dto.getUploadedAt())
                .status(dto.getStatus())
                .attachmentId(dto.getAttachmentId())
                .labOrderId(dto.getLabOrderId())
                .viewerEmbedHtml(dto.getViewerEmbedHtml())
                .build();

        ImagingResult saved = repository.save(ent);
        return toDto(saved);
    }

    /**
     * Upload both report file and DICOM file: flow:
     *  1) Upload DICOM to Orthanc -> get study/series/instance UIDs
     *  2) Save report file into lab_order_attachments (reuse existing service)
     *  3) Persist ImagingResult with UIDs
     */
    @Override
    public ImagingResultDTO createWithReportFileAndDicom(Long labOrderId,
                                                         String mrn,
                                                         MultipartFile reportFile,
                                                         MultipartFile dicomFile,
                                                         ImagingResultDTO metadata) {

        // validate lab order
        LabOrder order = labOrderRepository.findById(labOrderId)
                .orElseThrow(() -> new NotFoundException("LabOrder not found: " + labOrderId));

        // upload report file (pdf) first (optional)
        LabOrderAttachment attachment = null;
        if (reportFile != null) {
            attachment = attachmentService.upload(labOrderId, reportFile);
        }

        // upload dicom to Orthanc and capture UIDs
        DicomWebService.OrthancUploadResult orthancResult = null;
        if (dicomFile != null) {
            orthancResult = dicomWebService.uploadToOrthanc(dicomFile);
        }

        ImagingResultDTO dto = ImagingResultDTO.builder()
                .mrn(mrn)
                .patientId(metadata.getPatientId())
                .patientName(metadata.getPatientName())
                .studyUid(orthancResult != null ? orthancResult.getStudyUid() : metadata.getStudyUid())
                .seriesUid(orthancResult != null ? orthancResult.getSeriesUid() : metadata.getSeriesUid())
                .instanceUid(orthancResult != null ? orthancResult.getSopInstanceUid() : metadata.getInstanceUid())
                .modality(metadata.getModality())
                .studyDescription(metadata.getStudyDescription())
                .studyDate(metadata.getStudyDate())
                .pacsUrl(pacsUrlGenerator.generateViewerUrl(orthancResult != null ? orthancResult.getStudyUid() : metadata.getStudyUid()))
                .reportText(metadata.getReportText())
                .uploadedBy(metadata.getUploadedBy())
                .uploadedAt(LocalDateTime.now())
                .status(metadata.getStatus())
                .attachmentId(attachment != null ? attachment.getId() : metadata.getAttachmentId())
                .labOrderId(labOrderId)
                .viewerEmbedHtml(pacsUrlGenerator.generateEmbedHtml(orthancResult != null ? orthancResult.getStudyUid() : metadata.getStudyUid()))
                .build();

        return createFromDto(dto);
    }

    // old method kept for backward compatibility (only report file)
    @Override
    public ImagingResultDTO createWithReportFile(Long labOrderId, String mrn, MultipartFile reportFile, ImagingResultDTO metadata) {
        // reuse createWithReportFileAndDicom with dicomFile = null
        return createWithReportFileAndDicom(labOrderId, mrn, reportFile, null, metadata);
    }

    @Override
    public ImagingResultDTO findById(Long id) {
        ImagingResult ent = repository.findById(id).orElseThrow(() -> new NotFoundException("ImagingResult not found: " + id));
        return toDto(ent);
    }

    @Override
    public List<ImagingResultDTO> findByMrn(String mrn) {
        return repository.findByMrn(mrn).stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public List<ImagingResultDTO> findByLabOrderId(Long labOrderId) {
        return repository.findByLabOrderId(labOrderId).stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public Resource fetchRenderedInstance(String studyUid, String seriesUid, String instanceUid) {
        return dicomWebService.retrieveRenderedInstance(studyUid, seriesUid, instanceUid);
    }

    private ImagingResultDTO toDto(ImagingResult e) {
        return ImagingResultDTO.builder()
                .id(e.getId())
                .mrn(e.getMrn())
                .patientId(e.getPatientId())
                .patientName(e.getPatientName())
                .studyUid(e.getStudyUid())
                .seriesUid(e.getSeriesUid())
                .instanceUid(e.getInstanceUid())
                .modality(e.getModality())
                .studyDescription(e.getStudyDescription())
                .studyDate(e.getStudyDate())
                .pacsUrl(e.getPacsUrl())
                .reportText(e.getReportText())
                .uploadedBy(e.getUploadedBy())
                .uploadedAt(e.getUploadedAt())
                .status(e.getStatus())
                .attachmentId(e.getAttachmentId())
                .labOrderId(e.getLabOrderId())
                .viewerEmbedHtml(e.getViewerEmbedHtml())
                .build();
    }
}
