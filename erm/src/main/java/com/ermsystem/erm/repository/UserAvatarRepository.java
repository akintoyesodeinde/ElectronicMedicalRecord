package com.ermsystem.erm.repository;

import com.ermsystem.erm.entity.UserAvatar;
import com.ermsystem.erm.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface UserAvatarRepository extends JpaRepository<UserAvatar, Long> {
    Optional<UserAvatar> findTopByUserOrderByCreatedAtDesc(User user);
    void deleteByUser(User user);
}
