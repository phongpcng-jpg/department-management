package com.example.department_management.services;

import com.example.department_management.models.dtos.request.EmployeeCreateDTO;
import com.example.department_management.models.entities.Employee;

public interface IEmployeeService {

    Employee createEmployee(EmployeeCreateDTO dto);

}
