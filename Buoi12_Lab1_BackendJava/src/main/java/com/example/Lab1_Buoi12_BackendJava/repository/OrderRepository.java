package com.example.Lab1_Buoi12_BackendJava.repository;

import com.example.Lab1_Buoi12_BackendJava.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Integer> {
    List<Order> findByEmployee_Id(int id);
}
