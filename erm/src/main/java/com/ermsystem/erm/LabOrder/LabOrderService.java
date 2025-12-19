package com.ermsystem.erm.LabOrder;

import com.ermsystem.erm.LIS_RIS.ImagingResultDTO;
import com.ermsystem.erm.dto.ApproveResultRequest;
import com.ermsystem.erm.dto.ResultSubmissionRequest;
import com.ermsystem.erm.dto.SpecimenCollectionRequest;
import com.ermsystem.erm.enums.OrderStatus;

import java.util.List;
import java.util.UUID;


public interface LabOrderService {

    LabOrderDto createOrder(LabOrderCreateRequest req);

    LabOrderDto takeSpecimen(Long labOrderId, SpecimenCollectionRequest req);

    LabOrderDto submitResult(Long labOrderId, ResultSubmissionRequest req);

    LabOrderDto approveResult(Long labOrderId, ApproveResultRequest req);

    LabOrderDto rejectOrder(Long labOrderId, String reason, String performedBy);

    List<LabOrderDto> getAllOrders();

    List<LabOrderDto> getOrdersByStatus(OrderStatus status);

    long countPendingOrders();

    LabOrderDto getOrderById(Long id);

    List<LabOrderDto> getOrdersByMrn(String mrn);

    byte[] generateLabOrderPdf(Long id);

    List<ImagingResultDTO> getImagingForOrder(Long id);
}
