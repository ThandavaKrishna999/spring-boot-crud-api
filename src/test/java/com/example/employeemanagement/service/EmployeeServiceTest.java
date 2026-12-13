package com.example.employeemanagement.service;

import com.example.employeemanagement.dto.EmployeeDTO;
import com.example.employeemanagement.entity.Department;
import com.example.employeemanagement.entity.Employee;
import com.example.employeemanagement.exception.DepartmentNotFoundException;
import com.example.employeemanagement.exception.EmployeeNotFoundException;
import com.example.employeemanagement.mapper.EmployeeMapper;
import com.example.employeemanagement.repository.DepartmentRepository;
import com.example.employeemanagement.repository.EmployeeRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @Mock
    private DepartmentRepository departmentRepository;

    @Mock
    private EmployeeMapper employeeMapper;

    @InjectMocks
    private EmployeeService employeeService;

    @Test
    void testGetAllEmployees() {

        when(employeeRepository.findAll())
                .thenReturn(List.of());

        Collection<EmployeeDTO> result =
                employeeService.getAllEmployees();

        assertNotNull(result);
        assertEquals(0, result.size());

        verify(employeeRepository).findAll();
    }

    @Test
    void testGetAllEmployeesWithData() {

        Department department = new Department();
        department.setId(1);

        Employee employee = new Employee();
        employee.setId(1);
        employee.setName("Krishna");
        employee.setDepartment(department);

        when(employeeRepository.findAll())
                .thenReturn(List.of(employee));

        when(employeeMapper.toDTO(employee))
                .thenReturn(new EmployeeDTO(1, "Krishna", 1));

        Collection<EmployeeDTO> result =
                employeeService.getAllEmployees();

        assertEquals(1, result.size());
        assertEquals("Krishna", result.iterator().next().getName());
        assertEquals(1, result.iterator().next().getDepartmentId());

        verify(employeeRepository).findAll();
    }

    @Test
    void testGetEmployeeById() {

        Department department = new Department();
        department.setId(1);

        Employee employee = new Employee();
        employee.setId(1);
        employee.setName("Krishna");
        employee.setDepartment(department);

        when(employeeRepository.findById(1))
                .thenReturn(Optional.of(employee));

        when(employeeMapper.toDTO(employee))
                .thenReturn(new EmployeeDTO(1, "Krishna", 1));

        EmployeeDTO result = employeeService.getEmployeeById(1);

        assertEquals(1, result.getId());
        assertEquals("Krishna", result.getName());
        assertEquals(1, result.getDepartmentId());

        verify(employeeRepository).findById(1);
    }

    @Test
    void testGetEmployeeByIdNotFound() {

        when(employeeRepository.findById(999))
                .thenReturn(Optional.empty());

        assertThrows(
                EmployeeNotFoundException.class,
                () -> employeeService.getEmployeeById(999)
        );

        verify(employeeRepository).findById(999);
    }

    @Test
    void testAddEmployee() {

        EmployeeDTO dto = new EmployeeDTO(null, "Krishna", 1);

        Department department = new Department();
        department.setId(1);

        when(departmentRepository.findById(1))
                .thenReturn(Optional.of(department));

        when(employeeRepository.save(any(Employee.class)))
                .thenAnswer(invocation -> {
                    Employee employee = invocation.getArgument(0);
                    employee.setId(10);
                    return employee;
                });

        when(employeeMapper.toDTO(any(Employee.class)))
                .thenAnswer(invocation -> {
                    Employee saved = invocation.getArgument(0);

                    return new EmployeeDTO(
                            saved.getId(),
                            saved.getName(),
                            saved.getDepartment().getId()
                    );
                });

        EmployeeDTO result = employeeService.addEmployee(dto);

        assertEquals(10, result.getId());
        assertEquals("Krishna", result.getName());
        assertEquals(1, result.getDepartmentId());

        verify(departmentRepository).findById(1);
        verify(employeeRepository).save(any(Employee.class));
    }

    @Test
    void testAddEmployeeDepartmentNotFound() {

        EmployeeDTO dto = new EmployeeDTO(null, "Krishna", 999);

        when(departmentRepository.findById(999))
                .thenReturn(Optional.empty());

        assertThrows(
                DepartmentNotFoundException.class,
                () -> employeeService.addEmployee(dto)
        );

        verify(departmentRepository).findById(999);

        verify(employeeRepository, never())
                .save(any(Employee.class));
    }

    @Test
    void testDeleteEmployee() {

        when(employeeRepository.existsById(1))
                .thenReturn(true);

        employeeService.deleteEmployee(1);

        verify(employeeRepository).existsById(1);
        verify(employeeRepository).deleteById(1);
    }

    @Test
    void testDeleteEmployeeNotFound() {

        when(employeeRepository.existsById(999))
                .thenReturn(false);

        assertThrows(
                EmployeeNotFoundException.class,
                () -> employeeService.deleteEmployee(999)
        );

        verify(employeeRepository).existsById(999);

        verify(employeeRepository, never())
                .deleteById(999);
    }

    @Test
    void testUpdateEmployee() {

        Department oldDepartment = new Department();
        oldDepartment.setId(1);

        Department newDepartment = new Department();
        newDepartment.setId(2);

        Employee employee = new Employee();
        employee.setId(10);
        employee.setName("Old Name");
        employee.setDepartment(oldDepartment);

        EmployeeDTO dto = new EmployeeDTO(null, "Krishna", 2);

        when(employeeRepository.findById(10))
                .thenReturn(Optional.of(employee));

        when(departmentRepository.findById(2))
                .thenReturn(Optional.of(newDepartment));

        employeeService.updateEmployee(10, dto);

        assertEquals("Krishna", employee.getName());
        assertEquals(2, employee.getDepartment().getId());

        verify(employeeRepository).save(employee);
    }

    @Test
    void testUpdateEmployeeNotFound() {

        EmployeeDTO dto = new EmployeeDTO(null, "Krishna", 2);

        when(employeeRepository.findById(999))
                .thenReturn(Optional.empty());

        assertThrows(
                EmployeeNotFoundException.class,
                () -> employeeService.updateEmployee(999, dto)
        );

        verify(employeeRepository, never())
                .save(any(Employee.class));

        verify(departmentRepository, never())
                .findById(2);
    }

    @Test
    void testUpdateEmployeeDepartmentNotFound() {

        Employee employee = new Employee();
        employee.setId(10);
        employee.setName("Old Name");

        Department oldDepartment = new Department();
        oldDepartment.setId(1);
        employee.setDepartment(oldDepartment);

        EmployeeDTO dto = new EmployeeDTO(null, "Krishna", 999);

        when(employeeRepository.findById(10))
                .thenReturn(Optional.of(employee));

        when(departmentRepository.findById(999))
                .thenReturn(Optional.empty());

        assertThrows(
                DepartmentNotFoundException.class,
                () -> employeeService.updateEmployee(10, dto)
        );

        assertEquals("Krishna", employee.getName());

        verify(employeeRepository, never())
                .save(any(Employee.class));
    }
}