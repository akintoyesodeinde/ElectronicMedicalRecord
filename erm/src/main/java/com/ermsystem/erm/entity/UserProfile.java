package com.ermsystem.erm.entity;


import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "user_profiles")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class UserProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(columnDefinition = "CHAR(36)", nullable = false, updatable = false)
    private UUID id;

    private String title;
    private String username;
    private String name;
    private String teamName;
    private String phoneNumber;
    private String email;
    private String hospitalName;
    private String hospitalLocation;
    private String password;

    private boolean twoFactorEnabled;

    private String profilePictureUrl;

    @Column(columnDefinition = "LONGBLOB")
    private byte[] profilePicture;

    @Lob
    @Column(columnDefinition = "LONGBLOB")
    private byte[] avatar;
}