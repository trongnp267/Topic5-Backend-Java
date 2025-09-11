package com.example.Lab1_Buoi12_BackendJava.service;

import com.example.Lab1_Buoi12_BackendJava.dto.AuthRequest;
import com.example.Lab1_Buoi12_BackendJava.dto.AuthResponse;
import com.example.Lab1_Buoi12_BackendJava.dto.RegisterRequest;
import com.example.Lab1_Buoi12_BackendJava.dto.RegisterResponse;
import com.example.Lab1_Buoi12_BackendJava.entity.Role;
import com.example.Lab1_Buoi12_BackendJava.entity.User;
import com.example.Lab1_Buoi12_BackendJava.exception.InvalidCredentialsException;
import com.example.Lab1_Buoi12_BackendJava.exception.ResourceNotFoundException;
import com.example.Lab1_Buoi12_BackendJava.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final JwtService jwt;

    @Autowired
    public AuthService(UserRepository userRepository, JwtService jwt) {
        this.userRepository = userRepository;
        this.jwt = jwt;
    }

    @Transactional
    public RegisterResponse register(RegisterRequest registerRequest){
        if(registerRequest.username() == null || registerRequest.username().isEmpty()){
            throw new InvalidCredentialsException("Username is empty");
        }

        if(registerRequest.password() == null || registerRequest.password().isEmpty()){
            throw new InvalidCredentialsException("Password is empty");
        }

        if(userRepository.existsByUsername(registerRequest.username())) {
            throw new ResourceNotFoundException("Username is already in use");
        }

        User u = new User();
        u.setUsername(registerRequest.username());
        u.setPasswordHash(BCrypt.hashpw(registerRequest.password(), BCrypt.gensalt()));
        u.setRole(registerRequest.role() == null ? Role.USER : registerRequest.role());

        User savedUser = userRepository.save(u);

        return new RegisterResponse(savedUser.getUsername(), savedUser.getRole());
    }

    @Transactional
    public AuthResponse login(AuthRequest req) {
        var u = userRepository.findByUsername(req.username())
                .orElseThrow(() -> new InvalidCredentialsException("Invalid credentials"));

        if(!BCrypt.checkpw(req.password(), u.getPasswordHash())) {
            throw new InvalidCredentialsException("Invalid credentials");
        }

        return new AuthResponse(jwt.generateToken(u));
    }
}
