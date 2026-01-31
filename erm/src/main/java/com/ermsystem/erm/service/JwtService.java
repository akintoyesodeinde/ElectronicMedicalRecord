package com.ermsystem.erm.service;


import com.ermsystem.erm.entity.User;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class JwtService {
    private final AppProperties props; // wrapper for properties (below)

    private Key getSigningKey() {
        return Keys.hmacShaKeyFor(props.getJwtSecret().getBytes());
    }

    public String generateAccessToken(User user) {
        long expMillis = System.currentTimeMillis() + props.getAccessTokenExpirationSec() * 1000L;
        Date exp = new Date(expMillis);
        Map<String,Object> claims = new HashMap<>();
        claims.put("email", user.getEmail());
        claims.put("name", user.getName());
        // include roles and permissions as strings:
        claims.put("roles", user.getRoles().stream().map(r->r.getName()).collect(Collectors.toList()));
        var jws = Jwts.builder()
                .setSubject(user.getEmail())
                .setClaims(claims)
                .setIssuedAt(new Date())
                .setExpiration(exp)
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
        return jws;
    }

    public String generateRefreshToken() {
        long expMillis = System.currentTimeMillis() + props.getRefreshTokenExpirationSec() * 1000L;
        Date exp = new Date(expMillis);
        return Jwts.builder()
                .setId(UUID.randomUUID().toString())
                .setIssuedAt(new Date())
                .setExpiration(exp)
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    public Jws<Claims> parseClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token);
    }
}





















