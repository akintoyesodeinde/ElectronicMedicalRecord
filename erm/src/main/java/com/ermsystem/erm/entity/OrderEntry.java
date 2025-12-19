package com.ermsystem.erm.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class OrderEntry {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String mrn;
    private String orderType; // lab, radiology, treatment
    private String description;
    private LocalDateTime orderedAt;
    private String status;
}
