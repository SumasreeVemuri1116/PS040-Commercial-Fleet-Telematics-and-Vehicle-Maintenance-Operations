package com.ps040.auth.service;

import com.ps040.auth.dto.AuthResponse;
import com.ps040.auth.dto.LoginRequest;
import com.ps040.auth.dto.RegisterRequest;
import com.ps040.auth.entity.Role;
import com.ps040.auth.entity.User;
import com.ps040.auth.repository.UserRepository;
import com.ps040.auth.security.JwtService;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository users;
    private final PasswordEncoder encoder;
    private final JwtService jwt;

    public AuthService(
            UserRepository users,
            PasswordEncoder encoder,
            JwtService jwt) {

        this.users = users;
        this.encoder = encoder;
        this.jwt = jwt;
    }

    // Register a new user
    public void register(RegisterRequest request) {

        // Check whether username or email already exists
        if (users.existsByUsername(request.username())
                || users.existsByEmail(request.email())) {

            throw new IllegalArgumentException(
                    "Username or email already exists"
            );
        }

        // Create new user
        User user = new User();

        user.setUsername(request.username());
        user.setEmail(request.email());

        // Encrypt password before saving
        user.setPassword(
                encoder.encode(request.password())
        );

        // If role is not provided, use FLEET_MANAGER
        user.setRole(
                request.role() == null
                        ? Role.FLEET_MANAGER
                        : request.role()
        );

        users.save(user);
    }

    // Login existing user
    public AuthResponse login(LoginRequest request) {

        // Find user by username
        User user = users.findByUsername(request.username())
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Invalid username or password"
                        )
                );

        // Check password
        if (!encoder.matches(
                request.password(),
                user.getPassword())) {

            throw new IllegalArgumentException(
                    "Invalid username or password"
            );
        }

        // Generate JWT token
        String token = jwt.generate(
                user.getUsername(),
                user.getRole().name()
        );

        // Return token + user information
        return new AuthResponse(
                token,
                user.getUsername(),
                user.getRole().name()
        );
    }
}