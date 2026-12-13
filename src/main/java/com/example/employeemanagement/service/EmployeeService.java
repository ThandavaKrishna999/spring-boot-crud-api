package com.example.employeemanagement.service;

import com.example.employeemanagement.dto.EmployeeDTO;
import com.example.employeemanagement.entity.Employee;
import com.example.employeemanagement.exception.DepartmentNotFoundException;
import com.example.employeemanagement.exception.EmployeeNotFoundException;
import com.example.employeemanagement.repository.DepartmentRepository;
import com.example.employeemanagement.repository.EmployeeRepository;
import com.example.employeemanagement.entity.Department;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.employeemanagement.mapper.EmployeeMapper;

import java.util.Collection;
import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final EmployeeMapper employeeMapper;

    public EmployeeService(
            EmployeeRepository employeeRepository,
            DepartmentRepository departmentRepository,
            EmployeeMapper employeeMapper) {

        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
        this.employeeMapper = employeeMapper;
    }



    // Add Employee
    @Transactional
    public EmployeeDTO addEmployee(EmployeeDTO employeeDTO) {

        Employee employee = new Employee();

        employee.setName(employeeDTO.getName());

        Department department = departmentRepository.findById(employeeDTO.getDepartmentId()).orElseThrow(() -> new DepartmentNotFoundException((long) employeeDTO.getDepartmentId()));
        employee.setDepartment(department);

        Employee savedEmployee = employeeRepository.save(employee);

        return employeeMapper.toDTO(savedEmployee);
    }

    // Get All Employees
    @Transactional(readOnly = true)
    public Collection<EmployeeDTO> getAllEmployees() {

        List<Employee> employees = employeeRepository.findAll();


        return employees.stream()
                .map(employeeMapper::toDTO)
                .toList();

    }

    // Get Employee By ID
    @Transactional(readOnly = true)
    public EmployeeDTO getEmployeeById(int id) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException((long) id));

        return employeeMapper.toDTO(employee);
    }

    // Update Employee
    @Transactional
    public void updateEmployee(int id, EmployeeDTO employeeDTO) {


        Employee employee = employeeRepository.findById(id).orElseThrow(() ->new EmployeeNotFoundException((long) id));
        employee.setName(employeeDTO.getName());
        Department department = departmentRepository.findById(employeeDTO.getDepartmentId()).orElseThrow( () -> new DepartmentNotFoundException((long) employeeDTO.getDepartmentId()));
        employee.setDepartment(department);
        employeeRepository.save(employee);
    }

    // Delete Employee
    @Transactional
    public void deleteEmployee(int id) {

        if (!employeeRepository.existsById(id)) {
            throw new EmployeeNotFoundException((long) id);
        }

        employeeRepository.deleteById(id);
    }
}