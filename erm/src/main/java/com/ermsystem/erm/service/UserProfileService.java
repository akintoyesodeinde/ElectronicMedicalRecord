package com.ermsystem.erm.service;

//import jakarta.transaction.Transactional;

//@Service
//@Transactional
public class UserProfileService {
//
//   private final UserRepository userRepository;
//  private final UserService userService;
//  private final AuthService authService;
////
//
//
//    public UserProfileService(UserRepository userRepository, UserService userService, AuthService authService) {
//        this.userRepository = userRepository;
//        this.userService = userService;
//        this.authService = authService;
//}

//
//    public UserProfileService(UserRepository userRepository
//                             // PasswordEncoder passwordEncoder
//                                ///AuthService authService) {
//        this.userRepository = userRepository;
//        //this.passwordEncoder = passwordEncoder;
//        this.userService = userService;
//    }
//
//
////    @GetMapping("/me")
////    public ResponseEntity<UserDto> getCurrentUser() {
////        return ResponseEntity.ok(userService.getCurrentUserProfile());
////    }
//
//
//        public User getCurrentUser() {
//            var auth = SecurityContextHolder.getContext().getAuthentication();
//            String email = userService.getName();
//            return userRepository.findByEmail(email)
//                    .orElseThrow(() -> new UsernameNotFoundException("User not found"));
//        }
//
//
//
//    public org.springframework.security.core.userdetails.User getCurrentUser() {
//        UserDetails ud = getCurrentUserAsUserDetails();
//        if (ud instanceof org.springframework.security.core.userdetails.User) {
//            return (org.springframework.security.core.userdetails.User) ud;
//        }
//        return org.springframework.security.core.userdetails.User.withUsername(ud.getUsername())
//                .password(ud.getPassword() == null ? "" : ud.getPassword())
//                .authorities(ud.getAuthorities())
//                .accountExpired(false)
//                .accountLocked(false)
//                .credentialsExpired(false)
//                .disabled(false)
//                .build();
//    }
//
//    public UserDetails getCurrentUserAsUserDetails() {
//        User profile = getErmAuthenticatedUserProfile();
//
//        List<SimpleGrantedAuthority> authorities = (profile == null)
//                ? List.of(new SimpleGrantedAuthority("ROLE_USER"))
//                : (profile.getRoles() == null
//                ? List.of(new SimpleGrantedAuthority("ROLE_USER"))
//                : profile.getRoles().stream()
//                .map(r -> new SimpleGrantedAuthority(r.getName()))
//                .collect(Collectors.toList()));
//
//        return org.springframework.security.core.userdetails.User.withUsername(profile.getEmail())
//                .password(profile.getPassword() == null ? "" : profile.getPassword())
//                .authorities(authorities)
//                .accountExpired(false)
//                .accountLocked(false)
//                .credentialsExpired(false)
//                .disabled(false)
//                .build();
//    }
//
//    public UserProfileDto getCurrentUserProfile() {
//        UserProfile u = getErmAuthenticatedUserProfile();
//        return toDto(u);
//    }
//
//    public UserDto updateProfile(UpdateProfileRequest request, MultipartFile profilePicture) {
//        User u = getErmAuthenticatedUserProfile();
//
//        if (request.getName() != null) u.setName(request.getName());
//        if (request.getTeamName() != null) u.setTeamName(request.getTeamName());
//        if (request.getEmail() != null) u.setEmail(request.getEmail());
//        if (request.getPhoneNumber() != null) u.setPhoneNumber(request.getPhoneNumber());
//
//        if (profilePicture != null && !profilePicture.isEmpty()) {
//            if (profilePicture.getSize() > 5L * 1024L * 1024L) {
//                throw new IllegalArgumentException("Profile picture too large");
//            }
//            try {
//                u.setProfilePicture(profilePicture.getBytes());
//                u.setProfilePictureUrl(profilePicture.getOriginalFilename());
//            } catch (IOException e) {
//                throw new RuntimeException("Failed to store profile picture", e);
//            }
//        }
//
//        userRepository.save(u);
//        return toDto(u);
//    }
//
//    public void changePassword(ChangePasswordRequest req) {
//        User user = getErmAuthenticatedUserProfile();
//        if (!passwordEncoder.matches(req.getOldPassword(), user.getPassword())) {
//            throw new IllegalArgumentException("Old password is incorrect");
//        }
//        if (!req.getNewPassword().equals(req.getConfirmNewPassword())) {
//            throw new IllegalArgumentException("New passwords do not match");
//        }
//        user.setPassword(passwordEncoder.encode(req.getNewPassword()));
//        userRepository.save(user);
//    }
//
//    public void deleteUser(Long id) {
//        User u = userRepository.findById(id)
//                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));
//        userRepository.delete(u);
//    }
//
//    private UserProfileDto toDto(UserProfile u) {
//        return new UserProfileDto(
//                u.getId(),
//                u.getName(),
//                u.getTeamName(),
//                null,
//                u.getHospitalName(),
//                u.getHospitalLocation(),
//                u.getEmail(),
//                u.getPhoneNumber(),
//                null,
//                u.getProfilePictureUrl(),
//                u.isTwoFactorEnabled()
//        );
   // }
}
