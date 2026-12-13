package com.example.employeemanagement.entity;

import jakarta.persistence.*;

import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "departments")
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    @OneToMany(mappedBy = "department")
    private List<Employee> employees;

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

