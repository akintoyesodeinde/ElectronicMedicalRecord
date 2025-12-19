package com.ermsystem.erm.security;



import com.ermsystem.erm.entity.Permission;
import com.ermsystem.erm.entity.Role;
import com.ermsystem.erm.entity.User;
import com.ermsystem.erm.repository.PermissionRepository;
import com.ermsystem.erm.repository.RoleRepository;
import com.ermsystem.erm.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class SecuritySeeder implements CommandLineRunner {

    private final PermissionRepository permissionRepository;
    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // permissions
        var pUpload = permissionRepository.findByName("DOCUMENT_UPLOAD").orElseGet(() -> permissionRepository.save(Permission.builder().name("DOCUMENT_UPLOAD").build()));
        var pRead = permissionRepository.findByName("DOCUMENT_READ").orElseGet(() -> permissionRepository.save(Permission.builder().name("DOCUMENT_READ").build()));
        var pList = permissionRepository.findByName("DOCUMENT_LIST").orElseGet(() -> permissionRepository.save(Permission.builder().name("DOCUMENT_LIST").build()));
        var pDelete = permissionRepository.findByName("DOCUMENT_DELETE").orElseGet(() -> permissionRepository.save(Permission.builder().name("DOCUMENT_DELETE").build()));

        // admin role
        var adminRole = roleRepository.findByName("ROLE_ADMIN").orElseGet(() -> {
            Role r = Role.builder().name("ROLE_ADMIN").build();
            r.getPermissions().addAll(List.of(pUpload,pRead,pList,pDelete));
            return roleRepository.save(r);
        });

        // user role (more restricted)
        var userRole = roleRepository.findByName("ROLE_USER").orElseGet(() -> {
            Role r = Role.builder().name("ROLE_USER").build();
            r.getPermissions().addAll(List.of(pRead,pList));
            return roleRepository.save(r);
        });

        // Create admin user if not exists
        var adminEmail = "admin@example.com";
        if (!userRepository.existsByEmail(adminEmail)) {
            User u = User.builder()
                    .name("Admin")
                    .email(adminEmail)
                    .password(passwordEncoder.encode("ChangeMe123!")) // instruct reviewer to change password
                    .title("Administrator")
                    .department("IT")
                    .twoFactorEnabled(false)
                    .build();
            u.getRoles().add(adminRole);
            userRepository.save(u);
        }
    }
}
