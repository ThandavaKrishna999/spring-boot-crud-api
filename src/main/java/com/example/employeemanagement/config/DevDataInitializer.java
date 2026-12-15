package com.example.employeemanagement.config;

import com.example.employeemanagement.entity.Department;
import com.example.employeemanagement.repository.DepartmentRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("dev")
public class DevDataInitializer {

    @Bean
    public CommandLineRunner initializeDepartments(
            DepartmentRepository departmentRepository) {

        return args -> {

            if (!departmentRepository.existsByName("Engineering")) {
                Department department = new Department();
                department.setName("Engineering");
                departmentRepository.save(department);
            }

            if (!departmentRepository.existsByName("Human Resources")) {
                Department department = new Department();
                department.setName("Human Resources");
                departmentRepository.save(department);
            }
        };
    }
}