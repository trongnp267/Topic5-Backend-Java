package com.example.Lab1_Buoi12_BackendJava.dto;

import com.example.Lab1_Buoi12_BackendJava.entity.Role;
import jakarta.validation.constraints.NotNull;

public record RegisterRequest(
        @NotNull(message = "Username is empty")
        String username,
        @NotNull(message = "Password is empty")
        String password,
        Role role
) {
}
