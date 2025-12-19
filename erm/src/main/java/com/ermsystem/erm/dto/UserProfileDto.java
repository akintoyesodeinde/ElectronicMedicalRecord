package com.ermsystem.erm.dto;


import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@Data
@AllArgsConstructor
public class UserProfileDto {
    private UUID id;
    private String name;
    private String teamName;
    private String title;
    private String hospitalName;
    private String hospitalLocation;
    private String email;
    private String phoneNumber;
    private String profilePicture;
    private String profilePictureUrl;
    private boolean twoFactorEnabled;
}






