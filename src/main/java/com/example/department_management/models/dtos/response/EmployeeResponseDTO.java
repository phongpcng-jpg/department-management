package com.example.department_management.models.dtos.response;

import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
@Builder
public class EmployeeResponseDTO {

    private Long id;

    private String fullName;

    private String email;

    private String phone;

    private BigDecimal salary;

    private DepartmentResponseDTO department;

}