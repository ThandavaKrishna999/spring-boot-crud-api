package com.example.employeemanagement;

import com.example.employeemanagement.entity.Employee;
import com.example.employeemanagement.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
public class EmployeeRepositoryTest{
    @Autowired
    private EmployeeRepository employeeRepository;
    @Test
    void testFindAll() {

        Employee emp = new Employee();
        emp.setName("Krishna");

        employeeRepository.save(emp);

        List<Employee> employees = employeeRepository.findAll();

        assertNotNull(employees);
        assertEquals(1, employees.size());
        assertEquals("Krishna", employees.get(0).getName());
    }
}