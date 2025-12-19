package com.ermsystem.erm.LIS_RIS;

import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface ImagingResultService {
    ImagingResultDTO createFromDto(ImagingResultDTO dto);

    ImagingResultDTO createWithReportFileAndDicom(Long labOrderId,
                                                  String mrn,
                                                  MultipartFile reportFile,
                                                  MultipartFile dicomFile,
                                                  ImagingResultDTO metadata);

    ImagingResultDTO createWithReportFile(Long labOrderId, String mrn, MultipartFile reportFile, ImagingResultDTO metadata);
    ImagingResultDTO findById(Long id);
    List<ImagingResultDTO> findByMrn(String mrn);
    List<ImagingResultDTO> findByLabOrderId(Long labOrderId);
    void delete(Long id);
    Resource fetchRenderedInstance(String studyUid, String seriesUid, String instanceUid);
}





















//package com.ermsystem.erm.LIS_RIS;
//
//
//
//
//import java.util.List;
//
//public interface ImagingResultService {
//    ImagingResultDTO saveImagingResult(ImagingResultDTO dto);
//    ImagingResultDTO getImagingResult(Long id);
//    List<ImagingResultDTO> getPatientImagingResults(String patientIdOrMrn);
//    List<ImagingResultDTO> getImagingByMrn(String mrn);
//    void deleteImagingResult(Long id);
//}
