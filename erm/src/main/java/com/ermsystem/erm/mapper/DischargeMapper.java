package com.ermsystem.erm.mapper;

import com.ermsystem.erm.dto.DischargeRequest;
import com.ermsystem.erm.dto.DischargeResponse;
import com.ermsystem.erm.entity.DischargeRecord;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface DischargeMapper {
    DischargeRecord toEntity(DischargeRequest req);

    DischargeResponse toDto(DischargeRecord entity);
}
