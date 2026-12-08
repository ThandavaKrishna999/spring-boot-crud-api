package com.example.employeemanagement.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class EmployeeDTO {

    private Integer id;
    @NotBlank
    @Size(min = 2, max = 50)
    private String name;
    @NotNull
    private Integer departmentId;

    public EmployeeDTO(){

    }
    public EmployeeDTO(Integer id,String name, Integer departmentId){
        this.id = id;
        this.name = name;
        this.departmentId=departmentId;
    }
    public Integer getId(){
        return id;
    }
    public void setId(Integer id){
        this.id=id;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name=name;
    }
    public Integer getDepartmentId(){
        return departmentId;
    }
    public void setDepartmentId(Integer departmentId){
        this.departmentId=departmentId;
    }

}
