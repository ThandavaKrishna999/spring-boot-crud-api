package com.example.employeemanagement.exception;

public class DepartmentNotFoundException extends RuntimeException{
    public DepartmentNotFoundException(long departmentId){
        super ("Department not found: "+ departmentId);
    }

}
