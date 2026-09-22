package com.ps040.auth.dto;
import com.ps040.auth.entity.Role;
import jakarta.validation.constraints.*;
public record RegisterRequest(@NotBlank String username, @Email @NotBlank String email, @Size(min=6) String password, Role role) {}
