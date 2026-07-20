package com.example.department_management.services.impl;

import org.springframework.stereotype.Service;

import com.example.department_management.exception.DuplicateResourceException;
import com.example.department_management.exception.ResourceNotFoundException;
import com.example.department_management.message.EmployeeMessage;
import com.example.department_management.models.dtos.request.EmployeeCreateDTO;
import com.example.department_management.models.dtos.response.DepartmentResponseDTO;
import com.example.department_management.models.dtos.response.EmployeeResponseDTO;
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
    public EmployeeResponseDTO createEmployee(EmployeeCreateDTO dto) {

        Department department =
                departmentRepository.findById(dto.getDepartmentId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        EmployeeMessage.DEPARTMENT_NOT_FOUND
                                ));

        if (employeeRepository.existsByEmail(dto.getEmail())) {
                throw new DuplicateResourceException(
                        EmployeeMessage.EMAIL_EXISTS
                );
        }

        Employee employee = Employee.builder()
                .fullName(dto.getFullName())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .salary(dto.getSalary())
                .department(department)
                .build();

        employee = employeeRepository.save(employee);

        return EmployeeResponseDTO.builder()
                .id(employee.getId())
                .fullName(employee.getFullName())
                .email(employee.getEmail())
                .phone(employee.getPhone())
                .salary(employee.getSalary())
                .department(
                        DepartmentResponseDTO.builder()
                                .id(department.getId())
                                .name(department.getName())
                                .build()
                )
                .build();

    }

}
