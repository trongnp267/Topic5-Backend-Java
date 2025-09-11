package com.example.Lab1_Buoi12_BackendJava.dto;

import com.example.Lab1_Buoi12_BackendJava.entity.Role;

public record RegisterRequest(
        String username,
        String password,
        Role role
) {
}
