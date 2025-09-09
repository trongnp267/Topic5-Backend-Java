package com.example.Lab2_Buoi11_BackendJava.repository;

import com.example.Lab2_Buoi11_BackendJava.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Integer> {
}
