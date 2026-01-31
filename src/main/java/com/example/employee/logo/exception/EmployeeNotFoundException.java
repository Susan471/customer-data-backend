package com.example.employee.logo.exception;

public class EmployeeNotFoundException extends RuntimeException {
    public EmployeeNotFoundException(String message) {

        super(message);
    }
}
