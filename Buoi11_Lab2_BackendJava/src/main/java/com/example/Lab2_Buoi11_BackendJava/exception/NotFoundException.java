package com.example.Lab2_Buoi11_BackendJava.exception;

public class NotFoundException extends RuntimeException{
    public NotFoundException(int id) {
        super("Not found with id: " + id);
    }
}
