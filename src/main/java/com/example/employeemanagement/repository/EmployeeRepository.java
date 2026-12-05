package com.example.employeemanagement.repository;
import java.util.Map;
import java.util.HashMap;
import java.util.Collection;
import com.example.employeemanagement.dto.EmployeeDTO;
import org.springframework.stereotype.Repository;
@Repository
public class EmployeeRepository {
    private Map<Integer, EmployeeDTO> employees = new HashMap<>();
    public void addEmployee(EmployeeDTO employee){
        employees.put(employee.getId(),employee);
    }
    public Collection<EmployeeDTO> getAllEmployees(){
        return employees.values();
    }
    public EmployeeDTO getEmployeeById(int id){
        return employees.get(id);
    }
    public void updateEmployee(int id, EmployeeDTO employee){
        employees.put(id,employee);
    }
    public void deleteEmployee(int id){
        employees.remove(id);
    }
}
