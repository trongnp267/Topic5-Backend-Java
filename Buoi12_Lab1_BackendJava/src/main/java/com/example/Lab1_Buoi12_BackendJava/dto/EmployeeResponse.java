package com.example.Lab1_Buoi12_BackendJava.dto;

import java.time.LocalDate;

public class EmployeeResponse {
    private int id;
    private String firstName;
    private String lastName;
    private LocalDate birthDate;
    private Integer supervisorId;

    public EmployeeResponse(int id, String firstName, String lastName, LocalDate birthDate, Integer supervisorId) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthDate = birthDate;
        this.supervisorId = supervisorId;
    }

    public int getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public Integer getSupervisorId() {
        return supervisorId;
    }
}