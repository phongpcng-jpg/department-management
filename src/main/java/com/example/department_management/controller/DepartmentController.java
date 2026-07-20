package com.example.department_management.controller;

import com.example.department_management.message.CommonMessage;
import com.example.department_management.message.DepartmentMessage;
import com.example.department_management.models.dtos.request.DepartmentCreateDTO;
import com.example.department_management.models.dtos.wrapper.ApiResponse;
import com.example.department_management.models.entities.Department;
import com.example.department_management.services.IDepartmentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/departments")
@RequiredArgsConstructor
public class DepartmentController {

    private final IDepartmentService departmentService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<Department> createDepartment(
            @Valid @RequestBody DepartmentCreateDTO dto){

        return ApiResponse.<Department>builder()
                .status(CommonMessage.SUCCESS)
                .message(DepartmentMessage.CREATE_SUCCESS)
                .data(departmentService.createDepartment(dto))
                .build();

    }

}
