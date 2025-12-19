package com.ermsystem.erm.service;

import com.ermsystem.erm.dto.RoleDto;
import com.ermsystem.erm.entity.Permission;
import com.ermsystem.erm.entity.Role;
import com.ermsystem.erm.repository.PermissionRepository;
import com.ermsystem.erm.repository.RoleRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class RoleService {

    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;

    public Role createRole(RoleDto dto) {
        if (roleRepository.findByName(dto.getName()).isPresent()) {
            throw new RuntimeException("Role already exists");
        }

        Role role = new Role();
        role.setName(dto.getName());
        role.setPermissions(new HashSet<>());

        if (dto.getPermissionIds() != null) {
            dto.getPermissionIds().forEach(permId -> {
                Permission p = permissionRepository.findById(permId)
                        .orElseThrow(() -> new RuntimeException("Permission not found: " + permId));
                role.getPermissions().add(p);
            });
        }

        return roleRepository.save(role);
    }

    public Role updateRole(Long roleId, RoleDto dto) {
        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new RuntimeException("Role not found"));

        if (dto.getName() != null) role.setName(dto.getName());

        // Replace permission list
        if (dto.getPermissionIds() != null) {
            role.getPermissions().clear();
            dto.getPermissionIds().forEach(id -> {
                Permission p = permissionRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Permission not found: " + id));
                role.getPermissions().add(p);
            });
        }

        return roleRepository.save(role);
    }

    public Permission createPermission(String name) {
        if (permissionRepository.findByName(name).isPresent()) {
            throw new RuntimeException("Permission exists");
        }
        Permission p = Permission.builder().name(name).build();
        return permissionRepository.save(p);
    }

    public List<Role> allRoles() {
        return roleRepository.findAll();
    }
}


