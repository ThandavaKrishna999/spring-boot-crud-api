package com.example.employeemanagement;

import com.example.employeemanagement.entity.Employee;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "departments")
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    @OneToMany(mappedBy = "department")
    private List<Employee> employees;
    public Department(){

    }
    public Department(Integer id, String name){
        this.id = id;
        this.name=name;
    }
    public Integer getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public List<Employee> getEmployees(){
        return employees;
    }
    public void setId(Integer id){
        this.id = id;
    }
    public void setName(String name){
        this.name=name;
    }
    public void setEmployees(List<Employee> employees){
        this.employees = employees;
    }
}

