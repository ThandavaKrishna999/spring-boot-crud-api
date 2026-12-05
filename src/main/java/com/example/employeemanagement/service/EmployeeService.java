package com.example.employeemanagement.service;
import com.example.employeemanagement.dto.EmployeeDTO;
import org.springframework.stereotype.Service;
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
        return employeeRepository.getEmployeeById(id);
    }
    public void updateEmployee(int id, EmployeeDTO employee){
        if (employeeRepository.getEmployeeById(id) != null){
            employeeRepository.updateEmployee(id,employee);
        } else {
            throw new RuntimeException("Employee not found");
        }
    }
    public void deleteEmployee(int id){
        if (employeeRepository.getEmployeeById(id) != null){
            employeeRepository.deleteEmployee(id);
        } else {
            throw new RuntimeException("Employee not found");
        }
    }


}
