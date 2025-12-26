// src/main/java/com/kasir_zoom_sport/manajemen_api_zoom_sport/service/JwtService.java

package com.kasir_zoom_sport.manajemen_api_zoom_sport.service;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.Map;
import java.util.function.Function;

@Service
public class JwtService {

    // Secret key & expiration
    private static final String SECRET_KEY = "pXb1k3rM9vLz4Jq2wC8xN7tR5hY6uA1dF3eG4hI7jK9lM0nO2";
    private static final long JWT_EXPIRATION_MS = 1000 * 60 * 60 * 24; // 1 hari

    private Key getSignInKey() {
        byte[] keyBytes = SECRET_KEY.getBytes(StandardCharsets.UTF_8);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    // AMBIL USERNAME
    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    // PERBAIKI: extractClaim (generic method)
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    // AMBIL SEMUA CLAIMS
    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSignInKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    // CEK EXPIRATION
    private boolean isTokenExpired(String token) {
        return extractClaim(token, Claims::getExpiration).before(new Date());
    }

    // VALIDASI TOKEN
    public boolean isTokenValid(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        return (username.equals(userDetails.getUsername())) && !isTokenExpired(token);
    }

    // GENERATE TOKEN DENGAN ROLE
    public String generateToken(Map<String, Object> extraClaims, UserDetails userDetails) {
        return Jwts.builder()
                .setClaims(extraClaims) // role masuk sini
                .setSubject(userDetails.getUsername())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + JWT_EXPIRATION_MS)) // 1 hari
                .signWith(getSignInKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    // OVERLOAD: generate tanpa extra claims
    public String generateToken(UserDetails userDetails) {
        return generateToken(Map.of(), userDetails);
    }
}