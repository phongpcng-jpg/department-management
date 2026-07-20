package com.example.department_management.services.impl;

import org.springframework.stereotype.Service;

import com.example.department_management.models.dtos.request.EmployeeCreateDTO;
import com.example.department_management.models.entities.Department;
import com.example.department_management.models.entities.Employee;
import com.example.department_management.models.repositories.IDepartmentRepository;
import com.example.department_management.models.repositories.IEmployeeRepository;
import com.example.department_management.services.IEmployeeService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl
        implements IEmployeeService {

    private final IEmployeeRepository employeeRepository;

    private final IDepartmentRepository departmentRepository;

    @Override
    public Employee createEmployee(EmployeeCreateDTO dto) {

        Department department =
                departmentRepository.findById(dto.getDepartmentId())
                        .orElseThrow();

        Employee employee = Employee.builder()
                .fullName(dto.getFullName())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .salary(dto.getSalary())
                .department(department)
                .build();

        return employeeRepository.save(employee);

    }

}
