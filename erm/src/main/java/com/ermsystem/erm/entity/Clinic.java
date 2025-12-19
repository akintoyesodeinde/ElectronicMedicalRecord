package com.ermsystem.erm.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "clinics")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Clinic {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // clinic/display name
    @Column(name = "name", nullable = false, length = 255)
    private String name;

    // optional hospital related fields
    @Column(name = "hospital_name", length = 255)
    private String hospitalName;

    @Column(name = "hospital_location", length = 255)
    private String hospitalLocation;

    @Column(length = 50)
    private String phone;

    @Column(length = 150)
    private String email;
}
