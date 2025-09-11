package com.example.Lab1_Buoi12_BackendJava.exception;

public class NotFoundException extends RuntimeException{
    public NotFoundException(int employee_id){
        super("Not found with id: " + employee_id);
    }
}
