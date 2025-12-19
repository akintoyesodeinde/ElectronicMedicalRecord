package com.ermsystem.erm.controller;


import com.ermsystem.erm.dto.*;
import com.ermsystem.erm.entity.User;
import com.ermsystem.erm.service.AuthService;
import com.ermsystem.erm.service.UserService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;



import com.ermsystem.erm.dto.ChangePasswordRequest;
import com.ermsystem.erm.dto.UpdateProfileRequest;
import com.ermsystem.erm.dto.UserDto;

import jakarta.validation.Valid;



@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
    private final UserService userService;

    @PostMapping("/login")
    public ResponseEntity<JwtResponse> login(@Validated @RequestBody LoginRequest req, HttpServletResponse response) {
        var login = authService.login(req);
        // set httpOnly cookie for refresh
        Cookie cookie = new Cookie("refreshToken", login.getRefreshToken());
        cookie.setHttpOnly(true);
        cookie.setPath("/auth/refresh");
        cookie.setMaxAge(60*60*24*14); // 14 days
        response.addCookie(cookie);
        return ResponseEntity.ok(new JwtResponse(login.getAccessToken()));
    }

    @PostMapping("/refresh")
    public ResponseEntity<JwtResponse> refresh(@CookieValue(value = "refreshToken", required = false) String refreshToken) {
        if (refreshToken == null) return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        String access = authService.refreshAccessToken(refreshToken);
        return ResponseEntity.ok(new JwtResponse(access));
    }

    /**
     * ✅ Get current logged-in user
     //     */
    @GetMapping("/me")
    public ResponseEntity<UserDto> me(Authentication authentication) {
        User u = authService.getCurrentUserFromAuthentication(authentication);
        if (u==null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(userService.getUser(u.getId()));
    }


    @PutMapping("/change-password")
    public ResponseEntity<Void> changePassword(Authentication authentication,
                                               @Valid @RequestBody ChangePasswordRequest request) {
        authService.changePassword(authentication, request);
        return ResponseEntity.noContent().build();
    }

    /**
     * Update user profile: accepts form-data fields and an optional profilePicture file
     * Example: multipart/form-data with fields name,email,phoneNumber,... and file key 'profilePicture'
     */
    @PutMapping("/edit-profile")
    public ResponseEntity<UserDto> updateProfile(Authentication authentication,
                                                 @ModelAttribute UpdateProfileRequest request,
                                                 @RequestParam(name = "profilePicture", required = false) MultipartFile profilePicture) {
        UserDto updated = authService.updateProfile(authentication, request, profilePicture);
        return ResponseEntity.ok(updated);
    }
}

