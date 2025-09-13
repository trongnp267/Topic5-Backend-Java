package com.example.Lab1_Buoi12_BackendJava.controller;

import com.example.Lab1_Buoi12_BackendJava.dto.AuthRequest;
import com.example.Lab1_Buoi12_BackendJava.dto.AuthResponse;
import com.example.Lab1_Buoi12_BackendJava.dto.RegisterRequest;
import com.example.Lab1_Buoi12_BackendJava.dto.RegisterResponse;
import com.example.Lab1_Buoi12_BackendJava.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService service;
    public AuthController(AuthService service){ this.service = service; }

    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> register(@Valid @RequestBody RegisterRequest req) {
        return ResponseEntity.ok(service.register(req));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody AuthRequest req) {
        return ResponseEntity.ok(service.login(req));
    }
}

