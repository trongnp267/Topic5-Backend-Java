package com.example.Lab1_Buoi12_BackendJava.repository;

import com.example.Lab1_Buoi12_BackendJava.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee,Integer> {
}
