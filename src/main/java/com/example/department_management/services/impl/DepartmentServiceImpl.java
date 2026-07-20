package com.example.department_management.services.impl;

import com.example.department_management.models.dtos.request.DepartmentCreateDTO;
import com.example.department_management.models.entities.Department;
import com.example.department_management.models.repositories.IDepartmentRepository;
import com.example.department_management.services.IDepartmentService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements IDepartmentService {

    private final IDepartmentRepository repository;

    @Override
    public Department createDepartment(DepartmentCreateDTO dto) {

        Department department = Department.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .build();

        return repository.save(department);

    }

}