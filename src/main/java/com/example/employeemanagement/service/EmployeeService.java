package com.example.employeemanagement.service;
import com.example.employeemanagement.dto.EmployeeDTO;
import org.springframework.stereotype.Service;
import com.example.employeemanagement.exception.EmployeeNotFoundException;
import com.example.employeemanagement.repository.EmployeeRepository;
import java.util.Collection;
@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;
    public EmployeeService(EmployeeRepository employeeRepository){
        this.employeeRepository=employeeRepository;
    }
    public void addEmployee(EmployeeDTO employee){
        employeeRepository.addEmployee(employee);
    }
    public Collection<EmployeeDTO> getAllEmployees(){
        return employeeRepository.getAllEmployees();
    }
    public EmployeeDTO getEmployeeById(int id){
        EmployeeDTO employee = employeeRepository.getEmployeeById(id);
        if (employee != null){
            return employee;
        } else {
            throw new EmployeeNotFoundException((long) id);
        }


    }
    public void updateEmployee(int id, EmployeeDTO employee){
        if (employeeRepository.getEmployeeById(id) != null){
            employeeRepository.updateEmployee(id,employee);
        } else {
            throw new EmployeeNotFoundException((long) id);
        }
    }
    public void deleteEmployee(int id){
        if (employeeRepository.getEmployeeById(id) != null){
            employeeRepository.deleteEmployee(id);
        } else {
            throw new EmployeeNotFoundException((long) id);
        }
    }


}
