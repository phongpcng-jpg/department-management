package com.example.department_management.services;

import com.example.department_management.models.dtos.request.DepartmentCreateDTO;
import com.example.department_management.models.entities.Department;

public interface IDepartmentService {

    Department createDepartment(DepartmentCreateDTO dto);

}