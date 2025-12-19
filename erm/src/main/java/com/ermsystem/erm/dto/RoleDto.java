package com.ermsystem.erm.dto;


import lombok.Data;

import java.util.List;

@Data
public class RoleDto {
    private Long id;
    private String name;

    // NEW: assign multiple permissions at once
    private List<Long> permissionIds;
}
