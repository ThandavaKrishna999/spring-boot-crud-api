package com.example.employeemanagement;

import com.example.employeemanagement.entity.Employee;
import com.example.employeemanagement.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.List;

@DataJpaTest
public class EmployeeRepositoryTest{
    @Autowired
    private EmployeeRepository employeeRepository;
    @Test
    public void probeFindAllBehavior(){
        Employee emp = new Employee();
        emp.setName("lol");
        employeeRepository.save(emp);
        List<Employee> list = employeeRepository.findAll();
        System.out.println(list.getClass().getName());
        System.out.println(list.size());
        try{
            list.add(new Employee("probe"));
            System.out.println("Add success");
        } catch(Exception e) {
            System.out.println(e.getClass().getName() + e.getMessage());
        }
        System.out.println(list.size());
        System.out.println(employeeRepository.count());
    }
}