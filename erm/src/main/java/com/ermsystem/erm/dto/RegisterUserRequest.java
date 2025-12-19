package com.ermsystem.erm.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.util.List;

@Data
public class RegisterUserRequest {
    @NotBlank private String name;
    @Email @NotBlank private String email;
    @NotBlank @Size(min=6) private String password;
    private String title;
    private String teamName;
    private String phoneNumber;
    @NotBlank private String department;
    private String specialty;
    private String sex;
    private Long roleId;
    private String hospitalName;
    private String hospitalLocation;
    private List<Long> roleIds;
}
