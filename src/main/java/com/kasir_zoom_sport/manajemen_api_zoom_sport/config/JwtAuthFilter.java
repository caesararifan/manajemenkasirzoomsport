// src/main/java/com/kasir_zoom_sport/manajemen_api_zoom_sport/config/JwtAuthFilter.java

package com.kasir_zoom_sport.manajemen_api_zoom_sport.config;

import com.kasir_zoom_sport.manajemen_api_zoom_sport.service.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    @Autowired private JwtService jwtService;
    @Autowired private UserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain) throws ServletException, IOException {

        final String authHeader = request.getHeader("Authorization");
        final String jwt;
        final String username;

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        jwt = authHeader.substring(7);
        username = jwtService.extractUsername(jwt);

        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            UserDetails userDetails = userDetailsService.loadUserByUsername(username);

            if (jwtService.isTokenValid(jwt, userDetails)) {
                // AMBIL ROLE DARI JWT
                String role = jwtService.extractClaim(jwt, claims -> claims.get("role", String.class));
                if (role == null || role.isBlank()) {
                    role = userDetails.getAuthorities().iterator().next().getAuthority();
                }

                // PASTIKAN ADA "ROLE_"
                if (!role.startsWith("ROLE_")) {
                    role = "ROLE_" + role.toUpperCase();
                }

                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                    userDetails,
                    null,
                    List.of(new org.springframework.security.core.authority.SimpleGrantedAuthority(role))
                );
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                // INI YANG BIKIN @PreAuthorize JALAN!
                SecurityContextHolder.getContext().setAuthentication(authToken);

                System.out.println("[JWT] Login: " + username + " | Role: " + role);
            }
        }
        filterChain.doFilter(request, response);
    }
}