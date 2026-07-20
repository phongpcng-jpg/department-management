package com.example.department_management.models.dtos.response;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class DepartmentResponseDTO {

    private Long id;

    private String name;

}