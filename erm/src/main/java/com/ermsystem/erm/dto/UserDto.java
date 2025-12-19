package com.ermsystem.erm.dto;



import lombok.Data;

@Data
public class UserDto {
    private Long id;
    private String name;
    private String email;
    private String teamName;
    private String phoneNumber;
    private String department;
    private String specialty;
    private String sex;
    private String title;
    private boolean twoFactorEnabled;
    private String hospitalName;
    private String hospitalLocation;
    private byte[] avatar;
}
