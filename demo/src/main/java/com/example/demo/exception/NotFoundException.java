package com.example.demo.exception;

public class NotFoundException extends RuntimeException{
    public NotFoundException(int employee_id){
        super("Not found with id: " + employee_id);
    }
}
