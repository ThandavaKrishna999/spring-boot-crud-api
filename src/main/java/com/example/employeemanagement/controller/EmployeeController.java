package com.example.employeemanagement.controller;

import com.example.employeemanagement.config.AppProperties;
import com.example.employeemanagement.dto.EmployeeDTO;
import com.example.employeemanagement.service.EmployeeService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.Collection;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
public class EmployeeController {

    private static final Logger log =
            LoggerFactory.getLogger(EmployeeController.class);

    @Value("${app.company-name}")
    private String companyName;

    private final AppProperties appProperties;
    private final EmployeeService employeeService;

    public EmployeeController(
            EmployeeService employeeService,
            AppProperties appProperties) {

        this.employeeService = employeeService;
        this.appProperties = appProperties;
    }

    @GetMapping("/company")
    public String getCompanyName() {
        return companyName;
    }

    @GetMapping("/app-info")
    public String getAppInfo() {

        log.debug("Fetching application information");

        return appProperties.getCompanyName() + " | "
                + appProperties.getVersion() + " | "
                + appProperties.getSupportEmail();
    }

    @GetMapping("/employees")
    public Collection<EmployeeDTO> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    @GetMapping("/employees/{id}")
    public EmployeeDTO getEmployeeById(@PathVariable int id) {
        return employeeService.getEmployeeById(id);
    }

    @PostMapping("/employees")
    public ResponseEntity<EmployeeDTO> addEmployee(
            @Valid @RequestBody EmployeeDTO employee) {

        EmployeeDTO savedEmployee = employeeService.addEmployee(employee);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(savedEmployee.getId())
                .toUri();

        return ResponseEntity.created(location).body(savedEmployee);
    }

    @PutMapping("/employees/{id}")
    public ResponseEntity<EmployeeDTO> updateEmployee(
            @PathVariable int id,
            @Valid @RequestBody EmployeeDTO employee) {

        employee.setId(id);

        employeeService.updateEmployee(id, employee);

        EmployeeDTO updatedEmployee =
                employeeService.getEmployeeById(id);

        return ResponseEntity.ok(updatedEmployee);
    }

    @DeleteMapping("/employees/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable int id) {

        employeeService.deleteEmployee(id);

        return ResponseEntity.noContent().build();
    }
}