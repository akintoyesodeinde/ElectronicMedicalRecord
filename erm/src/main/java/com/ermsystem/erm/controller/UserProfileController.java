package com.ermsystem.erm.controller;


import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/profile")
public class UserProfileController {



    public UserProfileController() {

    }

    /**
     * ✅ Get current logged-in user
     //     */
//    @GetMapping("/me")
//    public ResponseEntity<UserDto> getCurrentUser() {
//        return ResponseEntity.ok(userService.getCurrentUserProfile());
//    }
//
//    /**
//     * ✅ Delete user by ID
//     */
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
//        userService.deleteUser(id);
//        return ResponseEntity.noContent().build();
//    }
//
//    /**
//     * ✅ Change password of current logged-in user
//     */
//    @PutMapping("/change-password")
//    public ResponseEntity<Void> changePassword(@RequestBody ChangePasswordRequest request) {
//        userService.changePassword(request);
//        return ResponseEntity.noContent().build();
//    }
//
//    /**
//     * ✅ Update user profile (name, email, phone, picture)
//     */
//    @PutMapping("/edit-profile")
//    public ResponseEntity<UserDto> updateProfile(
//            @ModelAttribute UpdateProfileRequest request,
//            @RequestParam(required = false) MultipartFile profilePicture) {
//        return ResponseEntity.ok(userService.updateProfile(request, profilePicture));
//    }
//
//    /**
//     * ✅ Enable or Disable Two-Factor Authentication
//     */
//    @PutMapping("/2fa")
//    public ResponseEntity<Void> toggleTwoFactor(@RequestParam boolean enable) {
//        userService.toggleTwoFactorAuthentication(enable);
//        return ResponseEntity.noContent().build();
//    }
//}
}







