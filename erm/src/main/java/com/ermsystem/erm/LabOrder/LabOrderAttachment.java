package com.ermsystem.erm.LabOrder;

import com.ermsystem.erm.LabOrder.LabOrder;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;



@Entity
@Table(name = "lab_order_attachments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LabOrderAttachment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // keep numeric for performance/history
    private Long id;

    @Column(length = 255)
    private String filename;

    @Column(length = 255)
    private String contentType;

    private Long fileSize;

    @Column(length = 500)
    private String storagePath;

    @Column(length = 50)
    private String storageType;

    @Lob
    @Column(columnDefinition = "LONGBLOB")
    private byte[] data;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lab_order_id")
    private LabOrder labOrder;
}
