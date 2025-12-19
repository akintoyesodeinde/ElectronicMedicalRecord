package com.ermsystem.erm.service;


import com.ermsystem.erm.entity.User;
import com.ermsystem.erm.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    private final UserRepository userRepository;
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(email).orElseThrow(()->new UsernameNotFoundException("Not found"));
        var authorities = user.getRoles().stream()
                .flatMap(r -> {
                    // return role name and permissions as authorities
                    return r.getPermissions().stream().map(p -> new SimpleGrantedAuthority(p.getName()));
                })
                .collect(Collectors.toSet());
        // add role names as authorities (prefixed accordingly)
        user.getRoles().forEach(r -> authorities.add(new SimpleGrantedAuthority(r.getName())));

        return new org.springframework.security.core.userdetails.User(
                user.getEmail(),
                user.getPassword(),
                authorities
        );
    }
}

