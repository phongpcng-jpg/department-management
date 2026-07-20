package com.example.department_management.services;

import com.example.department_management.models.dtos.request.EmployeeCreateDTO;
import com.example.department_management.models.dtos.response.EmployeeResponseDTO;

public interface IEmployeeService {

    EmployeeResponseDTO createEmployee(EmployeeCreateDTO dto);

}
