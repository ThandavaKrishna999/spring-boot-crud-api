package com.example.employeemanagement.controller;

import com.example.employeemanagement.config.AppProperties;
import com.example.employeemanagement.dto.EmployeeDTO;
import com.example.employeemanagement.exception.EmployeeNotFoundException;
import com.example.employeemanagement.security.JwtService;
import com.example.employeemanagement.service.EmployeeService;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EmployeeController.class)
@AutoConfigureMockMvc(addFilters = false)
public class EmployeeControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @MockitoBean
    private EmployeeService employeeService;
    @MockitoBean
    private AppProperties appProperties;
    @MockitoBean
    private JwtService jwtService;
    @MockitoBean
    private UserDetailsService userDetailsService;

    @Test
    void testGetAllEmployees() throws Exception {

        when(employeeService.getAllEmployees())
                .thenReturn(java.util.List.of());

        mockMvc.perform(get("/employees"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));

        verify(employeeService).getAllEmployees();
    }
    @Test
    void testGetEmployeeById() throws Exception {
        EmployeeDTO employee = new EmployeeDTO();
        employee.setId(1);
        employee.setName("Krishna");
        employee.setDepartmentId(1);

        when(employeeService.getEmployeeById(1)).thenReturn(employee);

        mockMvc.perform(get("/employees/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Krishna"))
                .andExpect(jsonPath("$.departmentId").value(1));

        verify(employeeService).getEmployeeById(1);
    }
    @Test
    void testGetEmployeeByIdNotFound() throws Exception {

        when(employeeService.getEmployeeById(999))
                .thenThrow(new EmployeeNotFoundException(999L));

        mockMvc.perform(get("/employees/999"))
                .andExpect(status().isNotFound());

        verify(employeeService).getEmployeeById(999);
    }
    @Test
    void testAddEmployee() throws Exception {

        EmployeeDTO employee = new EmployeeDTO();
        employee.setId(1);
        employee.setName("Krishna");
        employee.setDepartmentId(1);

        when(employeeService.addEmployee(any(EmployeeDTO.class)))
                .thenReturn(employee);

        mockMvc.perform(post("/employees")
                        .contentType("application/json")
                        .content("""
                            {
                                "name": "Krishna",
                                "departmentId": 1
                            }
                            """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Krishna"))
                .andExpect(header().exists("Location"));

        verify(employeeService).addEmployee(any(EmployeeDTO.class));
    }
    @Test
    void testUpdateEmployee() throws Exception {

        EmployeeDTO updatedEmployee = new EmployeeDTO();
        updatedEmployee.setId(1);
        updatedEmployee.setName("Updated Krishna");
        updatedEmployee.setDepartmentId(2);

        when(employeeService.getEmployeeById(1))
                .thenReturn(updatedEmployee);

        mockMvc.perform(put("/employees/1")
                        .contentType("application/json")
                        .content("""
                        {
                            "name": "Updated Krishna",
                            "departmentId": 2
                        }
                        """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Updated Krishna"))
                .andExpect(jsonPath("$.departmentId").value(2));

        verify(employeeService).updateEmployee(eq(1), any(EmployeeDTO.class));
        verify(employeeService).getEmployeeById(1);
    }
    @Test
    void testDeleteEmployee() throws Exception {

        mockMvc.perform(delete("/employees/1"))
                .andExpect(status().isNoContent());

        verify(employeeService).deleteEmployee(1);
    }
    @Test
    void testAddEmployeeWithInvalidData() throws Exception {

        mockMvc.perform(post("/employees")
                        .contentType("application/json")
                        .content("""
                            {
                                "name": "",
                                "departmentId": null
                            }
                            """))
                .andExpect(status().isBadRequest());

        verify(employeeService, never()).addEmployee(any(EmployeeDTO.class));
    }
    @Test
    void testUnsupportedHttpMethod() throws Exception {

        mockMvc.perform(patch("/employees/1"))
                .andExpect(status().isMethodNotAllowed());
    }
}
