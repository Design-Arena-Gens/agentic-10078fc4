package com.farm.service;

import com.farm.dto.request.AuthRequest;
import com.farm.dto.request.RegisterUserRequest;
import com.farm.dto.response.AuthResponse;
import com.farm.dto.response.UserResponse;
import com.farm.entity.User;
import com.farm.exception.AuthenticationException;
import com.farm.repository.UserRepository;
import com.farm.security.JwtTokenService;
import java.time.Instant;
import java.util.Set;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtTokenService jwtTokenService;
    private final UserService userService;
    private final UserRepository userRepository;

    public AuthService(AuthenticationManager authenticationManager,
                       JwtTokenService jwtTokenService,
                       UserService userService,
                       UserRepository userRepository) {
        this.authenticationManager = authenticationManager;
        this.jwtTokenService = jwtTokenService;
        this.userService = userService;
        this.userRepository = userRepository;
    }

    public AuthResponse login(AuthRequest request) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            String token = jwtTokenService.generateToken(userDetails);
            Instant expiresAt = jwtTokenService.extractExpiration(token);
            User user = userRepository.findByUsername(userDetails.getUsername()).orElseThrow();
            user.setLastLoginAt(Instant.now());
            userRepository.save(user);
            Set<String> roles = userDetails.getAuthorities().stream()
                    .map(grantedAuthority -> grantedAuthority.getAuthority())
                    .collect(java.util.stream.Collectors.toSet());
            return new AuthResponse(token, Instant.now(), expiresAt, userDetails.getUsername(), roles);
        } catch (org.springframework.security.core.AuthenticationException ex) {
            throw new AuthenticationException("Invalid username or password");
        }
    }

    public UserResponse register(RegisterUserRequest request) {
        return userService.register(request);
    }
}
