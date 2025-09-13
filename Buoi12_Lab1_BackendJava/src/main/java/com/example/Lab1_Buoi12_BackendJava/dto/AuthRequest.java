package com.example.Lab1_Buoi12_BackendJava.dto;

import jakarta.validation.constraints.NotNull;

public record AuthRequest(
        @NotNull(message = "username is not null")
        String username,
        @NotNull(message = "password is not null")
        String password
) {
}
