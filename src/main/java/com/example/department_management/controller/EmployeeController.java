package com.example.department_management.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.department_management.message.EmployeeMessage;
import com.example.department_management.models.dtos.request.EmployeeCreateDTO;
import com.example.department_management.models.dtos.response.EmployeeResponseDTO;
import com.example.department_management.models.dtos.wrapper.ApiResponse;
import com.example.department_management.models.enums.ResponseStatus;
import com.example.department_management.services.IEmployeeService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final IEmployeeService employeeService;

    @PostMapping
    public ResponseEntity<ApiResponse<EmployeeResponseDTO>> createEmployee(
            @Valid @RequestBody EmployeeCreateDTO dto){

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                    ApiResponse.<EmployeeResponseDTO>builder()
                        .status(ResponseStatus.SUCCESS)
                        .message(EmployeeMessage.CREATE_SUCCESS)
                        .data(employeeService.createEmployee(dto))
                        .build()
                );

    }

}
