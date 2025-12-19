package com.ermsystem.erm.controller;


import com.ermsystem.erm.dto.ChangePasswordRequest;
import com.ermsystem.erm.dto.RegisterUserRequest;
import com.ermsystem.erm.dto.UserDto;
import com.ermsystem.erm.exception.ResourceNotFoundException;
import com.ermsystem.erm.repository.UserAvatarRepository;
import com.ermsystem.erm.repository.UserRepository;
import com.ermsystem.erm.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;



import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    private final UserRepository userRepository;
    private final UserAvatarRepository avatarRepository;


    @GetMapping
    public ResponseEntity<List<UserDto>> getAll() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getOne(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUser(id));
    }

    @PostMapping(consumes = {"multipart/form-data"})
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<UserDto> create(@ModelAttribute @Valid RegisterUserRequest req,
                                          @RequestParam(name = "avatar", required = false) MultipartFile avatar) throws Exception {
        UserDto created = userService.createUser(req, avatar);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // avatar upload endpoint already present — keep it if desired
//    public ResponseEntity<UserDto> create(@Validated @RequestBody RegisterUserRequest req) {
//        var u = userService.createUser(req);
//        return ResponseEntity.status(HttpStatus.CREATED).body(u);
//    }



    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<UserDto> update(@PathVariable Long id, @RequestBody RegisterUserRequest req) {
        var u = userService.updateUser(id, req);
        return ResponseEntity.status(HttpStatus.CREATED).body(u);
    }

//
//    @PutMapping("/{id}")
//    public ResponseEntity<UserDto> update(@PathVariable Long id, @RequestBody RegisterUserRequest req) {
//        return ResponseEntity.ok(userService.updateUser(id, req));
//    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/change-password")
    public ResponseEntity<Void> changePassword(@PathVariable Long id, @RequestBody ChangePasswordRequest req) {
        userService.changePassword(id, req);
        return ResponseEntity.ok().build();
    }

    // avatar upload endpoint (multipart)
    @PostMapping("/{id}/avatar")
    public ResponseEntity<Void> uploadAvatar(@PathVariable Long id, @RequestParam("file") MultipartFile file) throws Exception {
        if (file.getSize() > 5L * 1024L * 1024L) {
            return ResponseEntity.badRequest().build();
        }
        userService.uploadAvatar(id, file);
        return ResponseEntity.ok().build();
    }


    @GetMapping("/{id}/avatar")
    public ResponseEntity<byte[]> getAvatar(@PathVariable Long id) {
        var user = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        var avatar = avatarRepository.findTopByUserOrderByCreatedAtDesc(user)
                .orElseThrow(() -> new ResourceNotFoundException("Avatar not found"));
        return ResponseEntity.ok()
                .header("Content-Type", avatar.getContentType())
                .body(avatar.getData());
    }

}

