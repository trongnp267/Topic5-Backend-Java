package com.example.Lab1_Buoi12_BackendJava.repository;

import com.example.Lab1_Buoi12_BackendJava.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    boolean existsByUsername(String username);
}
