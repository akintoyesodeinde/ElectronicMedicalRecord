package com.ermsystem.erm.service;


import com.ermsystem.erm.dto.LoginRequest;
import com.ermsystem.erm.dto.LoginResponse;
import com.ermsystem.erm.dto.UpdateProfileRequest;
import com.ermsystem.erm.dto.UserDto;
import com.ermsystem.erm.entity.RefreshToken;
import com.ermsystem.erm.entity.User;
import com.ermsystem.erm.repository.RefreshTokenRepository;
import com.ermsystem.erm.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.ermsystem.erm.dto.ChangePasswordRequest;
import com.ermsystem.erm.entity.UserAvatar;
import com.ermsystem.erm.exception.BadRequestException;
import com.ermsystem.erm.exception.ResourceNotFoundException;
import com.ermsystem.erm.repository.UserAvatarRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;

import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.time.Instant;






import java.time.Instant;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final RefreshTokenRepository refreshTokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final AppProperties props;
    private final UserAvatarRepository avatarRepository;
    private final ActivityLogService activityLogService; // optional logging



    public LoginResponse login(LoginRequest req) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.getEmail(), req.getPassword()));
        User user = userRepository.findByEmail(req.getEmail())
                .orElseThrow(() -> new BadCredentialsException("Invalid credentials"));

        String accessToken = jwtService.generateAccessToken(user);
        String refreshToken = jwtService.generateRefreshToken();

        var rt = RefreshToken.builder()
                .token(refreshToken)
                .user(user)
                .expiryDate(Instant.now().plusSeconds(props.getRefreshTokenExpirationSec()))
                .build();
        refreshTokenRepository.save(rt);

        activityLogService.log("USER_LOGIN", user.getEmail(), "User Login: " + user.getName());

        return new LoginResponse(accessToken, refreshToken);
    }

    public String refreshAccessToken(String refreshToken) {
        var stored = refreshTokenRepository.findByToken(refreshToken)
                .orElseThrow(() -> new BadCredentialsException("Invalid refresh token"));
        if (stored.getExpiryDate().isBefore(Instant.now())) {
            refreshTokenRepository.delete(stored);
            throw new BadCredentialsException("Refresh token expired");
        }
        User user = stored.getUser();
        return jwtService.generateAccessToken(user);
    }
//
//    public User getCurrentUserFromAuthentication(org.springframework.security.core.Authentication auth) {
//        if (auth == null) return null;
//        Object principal = auth.getPrincipal();
//        if (principal instanceof org.springframework.security.core.userdetails.UserDetails) {
//            String email = ((org.springframework.security.core.userdetails.UserDetails) principal).getUsername();
//            return userRepository.findByEmail(email).orElse(null);
//        }
//        return null;
//    }



    public User getCurrentUserFromAuthentication(Authentication auth) {
        if (auth == null) return null;
        Object principal = auth.getPrincipal();
        String username;
        if (principal instanceof UserDetails) {
            username = ((UserDetails) principal).getUsername();
        } else if (principal instanceof String) {
            username = (String) principal;
        } else {
            return null;
        }
        return userRepository.findByEmail(username).orElse(null);
    }

    /**
     * Update profile for current authenticated user.
     */
    @Transactional
    public UserDto updateProfile(Authentication auth, UpdateProfileRequest req, MultipartFile profilePicture) {
        User user = getCurrentUserFromAuthentication(auth);
        if (user == null) throw new ResourceNotFoundException("Authenticated user not found");

        // update fields
        if (req.getName() != null) user.setName(req.getName());
        if (req.getTeamName() != null) user.setTeamName(req.getTeamName());
        if (req.getEmail() != null) user.setEmail(req.getEmail());
        if (req.getPhoneNumber() != null) user.setPhoneNumber(req.getPhoneNumber());

        // ... other profile fields if needed

        // handle avatar upload: store in separate table
        if (profilePicture != null && !profilePicture.isEmpty()) {
            if (profilePicture.getSize() > 5L * 1024L * 1024L) {
                throw new BadRequestException("Profile picture exceeds 5MB");
            }
            try {
                // remove any previous avatars if you want single avatar per user
                avatarRepository.deleteByUser(user);

                UserAvatar a = UserAvatar.builder()
                        .user(user)
                        .fileName(profilePicture.getOriginalFilename())
                        .contentType(profilePicture.getContentType())
                        .size(profilePicture.getSize())
                        .data(profilePicture.getBytes())
                        .createdAt(Instant.now())
                        .build();
                avatarRepository.save(a);

                // Optionally keep a link on user entity (not storing bytes there)
            } catch (IOException e) {
                throw new RuntimeException("Failed to read profile picture", e);
            }
        }

        userRepository.save(user);

        activityLogService.log("PROFILE_UPDATE", user.getEmail(), "User updated profile: " + user.getName());

        return toDto(user);
    }

    /**
     * Change password for the logged-in user.
     */
    @Transactional
    public void changePassword(Authentication auth, ChangePasswordRequest req) {
        User user = getCurrentUserFromAuthentication(auth);
        if (user == null) throw new ResourceNotFoundException("Authenticated user not found");

        if (!passwordEncoder.matches(req.getOldPassword(), user.getPassword())) {
            throw new BadRequestException("Old password is incorrect");
        }
        if (!req.getNewPassword().equals(req.getConfirmNewPassword())) {
            throw new BadRequestException("New passwords do not match");
        }
        user.setPassword(passwordEncoder.encode(req.getNewPassword()));
        userRepository.save(user);

        activityLogService.log("PASSWORD_CHANGE", user.getEmail(), "User changed password: " + user.getName());
    }

    // Convert to UserDto (you may already have a mapper)
    private UserDto toDto(User u) {
        UserDto d = new UserDto();
        d.setId(u.getId());
        d.setName(u.getName());
        d.setEmail(u.getEmail());
        d.setTeamName(u.getTeamName());
        d.setPhoneNumber(u.getPhoneNumber());
        d.setDepartment(u.getDepartment());
        d.setSpecialty(u.getSpecialty());
        d.setSex(u.getSex());
        d.setTitle(u.getTitle());
        d.setTwoFactorEnabled(u.isTwoFactorEnabled());
        d.setHospitalName(u.getHospitalName());
        d.setHospitalLocation(u.getHospitalLocation());
        // avatar bytes omitted here (use avatar repository to fetch if needed)
        return d;
    }
}







































