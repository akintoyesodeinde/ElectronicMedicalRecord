package com.ermsystem.erm.LabOrder;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "lab_attachments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LabAttachment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // keep numeric for performance/history
    private Long id;

    private String fileName;
    private String contentType;

    @Lob
    @Column(name = "payload")
    private byte[] payload;

    private long size;
}












//package com.ermsystem.erm.entity;
//
//import jakarta.persistence.*;
//import lombok.*;
//import java.util.UUID;
//
//@Entity
//@Table(name = "lab_attachments")
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
//public class LabAttachment {
//    @Id
//    @GeneratedValue(strategy = GenerationType.UUID)
//    private UUID id;
//
//    private String fileName;
//    private String contentType;
//
//    @Lob
//    @Column(columnDefinition = "bytea")
//    private byte[] payload;
//
//    // metadata
//    private long size;
//
//    // optionally, you can store storageType / storagePath if you want (S3 or FS)
//    private String storageType;
//    private String storagePath;
//}
