package com.ermsystem.erm.LabOrder;

import com.ermsystem.erm.dto.AttachmentDto;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-08T06:02:27+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.8 (Oracle Corporation)"
)
@Component
public class LabOrderMapperImpl implements LabOrderMapper {

    @Override
    public LabOrderDto toDto(LabOrder entity) {
        if ( entity == null ) {
            return null;
        }

        LabOrderDto.LabOrderDtoBuilder labOrderDto = LabOrderDto.builder();

        labOrderDto.id( entity.getId() );
        labOrderDto.mrn( entity.getMrn() );
        labOrderDto.patientName( entity.getPatientName() );
        labOrderDto.patientGender( entity.getPatientGender() );
        labOrderDto.patientAge( entity.getPatientAge() );
        labOrderDto.requestedBy( entity.getRequestedBy() );
        labOrderDto.testCategory( entity.getTestCategory() );
        labOrderDto.testName( entity.getTestName() );
        labOrderDto.priority( entity.getPriority() );
        labOrderDto.orderType( entity.getOrderType() );
        labOrderDto.status( entity.getStatus() );
        labOrderDto.specimen( entity.getSpecimen() );
        labOrderDto.specimenNotes( entity.getSpecimenNotes() );
        labOrderDto.attachments( labOrderAttachmentListToAttachmentDtoList( entity.getAttachments() ) );
        labOrderDto.clinicName( entity.getClinicName() );
        labOrderDto.requestedAt( entity.getRequestedAt() );
        labOrderDto.takenBy( entity.getTakenBy() );
        labOrderDto.specimenTakenAt( entity.getSpecimenTakenAt() );
        labOrderDto.submittedBy( entity.getSubmittedBy() );
        labOrderDto.submittedAt( entity.getSubmittedAt() );
        labOrderDto.approvedBy( entity.getApprovedBy() );
        labOrderDto.approvedAt( entity.getApprovedAt() );
        labOrderDto.rejected( entity.isRejected() );
        labOrderDto.rejectionReason( entity.getRejectionReason() );
        labOrderDto.additionalNotes( entity.getAdditionalNotes() );

        return labOrderDto.build();
    }

    @Override
    public LabOrder fromCreateRequest(LabOrderCreateRequest req) {
        if ( req == null ) {
            return null;
        }

        LabOrder.LabOrderBuilder labOrder = LabOrder.builder();

        labOrder.mrn( req.getMrn() );
        labOrder.patientName( req.getPatientName() );
        labOrder.patientGender( req.getPatientGender() );
        labOrder.patientAge( req.getPatientAge() );
        labOrder.requestedBy( req.getRequestedBy() );
        labOrder.testCategory( req.getTestCategory() );
        labOrder.testName( req.getTestName() );
        labOrder.priority( req.getPriority() );
        labOrder.orderType( req.getOrderType() );
        labOrder.specimen( req.getSpecimen() );
        labOrder.specimenNotes( req.getSpecimenNotes() );
        labOrder.clinicName( req.getClinicName() );
        labOrder.requestedAt( req.getRequestedAt() );
        labOrder.additionalNotes( req.getAdditionalNotes() );
        labOrder.attachments( attachmentDtoListToLabOrderAttachmentList( req.getAttachments() ) );

        return labOrder.build();
    }

    protected AttachmentDto labOrderAttachmentToAttachmentDto(LabOrderAttachment labOrderAttachment) {
        if ( labOrderAttachment == null ) {
            return null;
        }

        AttachmentDto.AttachmentDtoBuilder attachmentDto = AttachmentDto.builder();

        attachmentDto.id( labOrderAttachment.getId() );
        attachmentDto.contentType( labOrderAttachment.getContentType() );

        return attachmentDto.build();
    }

    protected List<AttachmentDto> labOrderAttachmentListToAttachmentDtoList(List<LabOrderAttachment> list) {
        if ( list == null ) {
            return null;
        }

        List<AttachmentDto> list1 = new ArrayList<AttachmentDto>( list.size() );
        for ( LabOrderAttachment labOrderAttachment : list ) {
            list1.add( labOrderAttachmentToAttachmentDto( labOrderAttachment ) );
        }

        return list1;
    }

    protected LabOrderAttachment attachmentDtoToLabOrderAttachment(AttachmentDto attachmentDto) {
        if ( attachmentDto == null ) {
            return null;
        }

        LabOrderAttachment.LabOrderAttachmentBuilder labOrderAttachment = LabOrderAttachment.builder();

        labOrderAttachment.id( attachmentDto.getId() );
        labOrderAttachment.contentType( attachmentDto.getContentType() );

        return labOrderAttachment.build();
    }

    protected List<LabOrderAttachment> attachmentDtoListToLabOrderAttachmentList(List<AttachmentDto> list) {
        if ( list == null ) {
            return null;
        }

        List<LabOrderAttachment> list1 = new ArrayList<LabOrderAttachment>( list.size() );
        for ( AttachmentDto attachmentDto : list ) {
            list1.add( attachmentDtoToLabOrderAttachment( attachmentDto ) );
        }

        return list1;
    }
}
