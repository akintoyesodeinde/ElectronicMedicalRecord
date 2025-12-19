package com.ermsystem.erm.entity;
import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "permissions")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Permission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // MySQL AUTO_INCREMENT
    private Long id;

    @Column(unique = true, nullable = false, length = 150)
    private String name;
}
