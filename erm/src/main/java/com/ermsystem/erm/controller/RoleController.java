package com.ermsystem.erm.controller;

import com.ermsystem.erm.dto.RoleDto;
import com.ermsystem.erm.entity.Role;
import com.ermsystem.erm.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/security")
@RequiredArgsConstructor
public class RoleController {

    private final RoleService roleService;

    @PostMapping("/roles")
    public ResponseEntity<Role> createRole(@RequestBody RoleDto dto) {
        return ResponseEntity.ok(roleService.createRole(dto));
    }

    @PutMapping("/roles/{roleId}")
    public ResponseEntity<Role> updateRole(
            @PathVariable Long roleId,
            @RequestBody RoleDto dto
    ) {
        return ResponseEntity.ok(roleService.updateRole(roleId, dto));
    }

    @GetMapping("/roles")
    public List<Role> allRoles() {
        return roleService.allRoles();
    }

    @PostMapping("/permissions")
    public ResponseEntity<?> createPermission(@RequestParam String name) {
        return ResponseEntity.ok(roleService.createPermission(name));
    }
}









