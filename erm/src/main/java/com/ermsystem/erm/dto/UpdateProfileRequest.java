package com.ermsystem.erm.dto;


import lombok.Data;

@Data
public class UpdateProfileRequest {
    private String name;
    private String teamName;
    private String email;
    private String phoneNumber;
    private byte[] avatar;
}
