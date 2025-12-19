package com.ermsystem.erm.repository;


import com.ermsystem.erm.entity.UserProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.User;

import java.util.Optional;
import java.util.UUID;


public interface UserProfileRepository  extends JpaRepository<UserProfile, UUID> {
    // boolean existsByEmail(String email);
    Optional<User> findByEmail(String email);
}

