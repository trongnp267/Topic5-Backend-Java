package com.example.Lab1_Buoi12_BackendJava.dto;


import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public class OrderRequest {
    @NotNull(message = "OrderDate data is required")
    private LocalDateTime orderDate;

    private int employeeId;

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDateTime orderDate) {
        this.orderDate = orderDate;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }
}
