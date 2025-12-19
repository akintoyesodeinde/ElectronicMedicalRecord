package com.ermsystem.erm.dto;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AttachmentDto {

    private Long id;
    private String fileName;
    private String contentType;
    private long size;
    private String base64Payload;
}

//
//package com.ermsystem.erm.dto;
//
//import lombok.*;
//
//        import java.util.UUID;
//
//@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
//public class AttachmentDto {
//    private UUID id;
//    private String fileName;
//    private String contentType;
//    private Long size;
//    // do NOT include file bytes here (we return them via download endpoint)
//}










//package com.ermsystem.erm.dto;
//
//import lombok.*;
//        import java.util.UUID;
//
//@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
//public class AttachmentDto {
//    private UUID id;
//    private String fileName;
//    private String contentType;
//    private long size;
//    private String storagePath;
//    private String storageType;
//    private String base64Payload; // controller sets this from MultipartFile
//}
