package com.ermsystem.erm.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "doctors")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // MySQL AUTO_INCREMENT
    private Long id;

    @Column(name = "first_name", nullable = false, length = 150)
    private String firstName;

    @Column(name = "last_name", length = 150)
    private String lastName;

    private String title;        // e.g. Dr.
    private String specialty;

    @Column(length = 50)
    private String phone;

    @Column(length = 150)
    private String email;

    public String getFullName() {
        String f = (firstName == null ? "" : firstName.trim());
        String l = (lastName == null ? "" : lastName.trim());
        return (f + " " + l).trim();
    }
}
