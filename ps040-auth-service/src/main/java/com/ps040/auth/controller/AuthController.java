package com.ps040.auth.controller;
import com.ps040.auth.dto.*;

import com.ps040.auth.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/auth")

public class AuthController {
    private final AuthService service;
    public AuthController(AuthService service) { this.service=service; }
    @PostMapping("/register") public ResponseEntity<Void> register(@Valid @RequestBody RegisterRequest request) { service.register(request); return ResponseEntity.ok().build(); }
    @PostMapping("/login") public AuthResponse login(@Valid @RequestBody LoginRequest request) { return service.login(request); }
}
