package com.ermsystem.erm.mapper;

import com.ermsystem.erm.dto.VitalsDTO;
import com.ermsystem.erm.entity.Vitals;
import org.mapstruct.Mapper;





@Mapper(componentModel = "spring")
public interface VitalsMapper {

    VitalsDTO toDto(Vitals vitals);

    Vitals toEntity(VitalsDTO dto);
}





//package com.ermsystem.erm.mapper;
//
//import com.ermsystem.erm.dto.VitalsDTO;
//import com.ermsystem.erm.entity.Vitals;
//import org.mapstruct.Mapper;
//import org.mapstruct.factory.Mappers;
//
//@Mapper(componentModel = "spring")
//public interface VitalsMapper {
//    VitalsMapper INSTANCE = Mappers.getMapper(VitalsMapper.class);
//
//    VitalsDTO toDto(Vitals vitals);
//    Vitals toEntity(VitalsDTO dto);
//}
