package com.ermsystem.erm.service;


import com.ermsystem.erm.dto.ChangePasswordRequest;
import com.ermsystem.erm.dto.RegisterUserRequest;
import com.ermsystem.erm.dto.UserDto;
import com.ermsystem.erm.entity.Role;
import com.ermsystem.erm.entity.User;
import com.ermsystem.erm.exception.ResourceNotFoundException;
import com.ermsystem.erm.repository.RoleRepository;
import com.ermsystem.erm.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

import com.ermsystem.erm.entity.UserAvatar;
import com.ermsystem.erm.exception.BadRequestException;

import com.ermsystem.erm.repository.UserAvatarRepository;

@Service
@RequiredArgsConstructor
@Transactional
public class UserService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserAvatarRepository avatarRepository;
    private final ActivityLogService logService;

    public List<UserDto> getAllUsers() {
        return userRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    public UserDto getUser(Long id) {
        return userRepository.findById(id).map(this::toDto)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public UserDto createUser(RegisterUserRequest req, MultipartFile avatar) {

        if (userRepository.existsByEmail(req.getEmail())) {
            throw new BadRequestException("Email already registered");
        }

        User u = User.builder()
                .name(req.getName())
                .email(req.getEmail())
                .password(passwordEncoder.encode(req.getPassword()))
                .title(req.getTitle())
                .teamName(req.getTeamName())
                .phoneNumber(req.getPhoneNumber())
                .department(req.getDepartment())
                .specialty(req.getSpecialty())
                .sex(req.getSex())
                .hospitalLocation(req.getHospitalLocation())
                .hospitalName(req.getHospitalName())
                .twoFactorEnabled(false)
                .build();

        if (req.getRoleIds() != null) {
            req.getRoleIds().forEach(roleId -> {
                Role role = roleRepository.findById(roleId)
                        .orElseThrow(() -> new BadRequestException("Role not found: " + roleId));
                u.getRoles().add(role);
            });
        }

        User saved = userRepository.save(u);

        // handle avatar file storage in separate table
        if (avatar != null && !avatar.isEmpty()) {
            if (avatar.getSize() > 5L * 1024L * 1024L) {
                throw new BadRequestException("Avatar exceeds 5MB");
            }
            try {
                UserAvatar a = UserAvatar.builder()
                        .user(saved)
                        .fileName(avatar.getOriginalFilename())
                        .contentType(avatar.getContentType())
                        .size(avatar.getSize())
                        .data(avatar.getBytes())
                        .createdAt(Instant.now())
                        .build();
                avatarRepository.save(a);
            } catch (IOException e) {
                throw new RuntimeException("Failed to read avatar", e);
            }
        }

        logService.log("USER_CREATE",
                req.getEmail(), "Created Application User: " + req.getName());


        logService.log("SAVE_PROFILE_PICTURE",
                req.getEmail(), "Added and Saved User Picture" + req.getName());




        return toDto(saved);
    }




    public UserDto updateUser(Long id, RegisterUserRequest req) {

        User existing = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (req.getName() != null) existing.setName(req.getName());
        if (req.getEmail() != null) existing.setEmail(req.getEmail());
        if (req.getPhoneNumber() != null) existing.setPhoneNumber(req.getPhoneNumber());
        if (req.getDepartment() != null) existing.setDepartment(req.getDepartment());
        if (req.getTeamName() != null) existing.setTeamName(req.getTeamName());
        if (req.getTitle() != null) existing.setTitle(req.getTitle());
        if (req.getSpecialty() != null) existing.setSpecialty(req.getSpecialty());
        if (req.getSex() != null) existing.setSex(req.getSex());
        if (req.getHospitalLocation() != null) existing.setHospitalLocation(req.getHospitalLocation());
        if (req.getHospitalName() != null) existing.setHospitalName(req.getHospitalName());

        if (req.getRoleIds() != null) {
            existing.getRoles().clear();
            req.getRoleIds().forEach(roleId -> {
                Role r = roleRepository.findById(roleId)
                        .orElseThrow(() -> new RuntimeException("Role not found: " + roleId));
                existing.getRoles().add(r);
            });
        }

        return toDto(userRepository.save(existing));
    }


    public void deleteUser(Long id) {
        userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        userRepository.deleteById(id);
    }

    public void changePassword(Long userId, ChangePasswordRequest request) {
        var user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        if (!passwordEncoder.matches(request.getOldPassword(), user.getPassword())) {
            throw new AccessDeniedException("Old password incorrect");
        }
        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);
    }


    private UserDto toDto(User u) {
        UserDto d = new UserDto();
        d.setId(u.getId());
        d.setName(u.getName());
        d.setEmail(u.getEmail());
        d.setDepartment(u.getDepartment());
        d.setPhoneNumber(u.getPhoneNumber());
        d.setTeamName(u.getTeamName());
        d.setSpecialty(u.getSpecialty());
        d.setSex(u.getSex());
        d.setTwoFactorEnabled(u.isTwoFactorEnabled());
        d.setHospitalName(u.getHospitalName());
        d.setHospitalLocation(u.getHospitalLocation());
        // avatar omitted from DTO mapping — fetch via avatar repository endpoint if needed
        return d;
    }

    public void uploadAvatar(Long id, MultipartFile file) throws Exception {
        var user = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        if (file.getSize() > 5L * 1024L * 1024L) throw new BadRequestException("Avatar too large");
        UserAvatar a = UserAvatar.builder()
                .user(user)
                .fileName(file.getOriginalFilename())
                .contentType(file.getContentType())
                .size(file.getSize())
                .data(file.getBytes())
                .createdAt(Instant.now())
                .build();
        avatarRepository.deleteByUser(user); // remove previous avatar(s)
        avatarRepository.save(a);
    }

}
