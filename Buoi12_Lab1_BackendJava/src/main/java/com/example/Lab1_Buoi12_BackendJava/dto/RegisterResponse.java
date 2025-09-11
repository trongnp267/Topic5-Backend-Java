package com.example.Lab1_Buoi12_BackendJava.dto;

import com.example.Lab1_Buoi12_BackendJava.entity.Role;

public record RegisterResponse(
        String username,
        Role role
) {
}
