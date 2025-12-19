package com.ermsystem.erm.LabOrder;

import org.mapstruct.*;
import com.ermsystem.erm.dto.AttachmentDto;
import com.ermsystem.erm.LabOrder.LabOrderDto;
import com.ermsystem.erm.LabOrder.LabOrderCreateRequest;
import com.ermsystem.erm.LabOrder.LabOrder;
import com.ermsystem.erm.LabOrder.LabOrderAttachment;
import org.springframework.web.bind.annotation.Mapping;

import java.util.List;


@Mapper(componentModel = "spring")
public interface LabOrderMapper {

    LabOrderDto toDto(LabOrder entity);

    @InheritInverseConfiguration(name = "toDto")
    //@Mapping(target = "attachments", ignore = true) // attachments handled separately
    LabOrder fromCreateRequest(LabOrderCreateRequest req);



    // ====================================
    //  ATTACHMENTS MAPPING (ENTITY → DTO)
    // ====================================
    @Named("attachmentsToDto")
    default List<AttachmentDto> mapAttachmentList(List<LabOrderAttachment> attachments) {
        if (attachments == null) return null;

        return attachments.stream().map(a -> AttachmentDto.builder()
                .id(a.getId())
                .fileName(a.getFilename())
                .contentType(a.getContentType())
                .size(a.getFileSize())
                .build()
        ).toList();
    }
}
