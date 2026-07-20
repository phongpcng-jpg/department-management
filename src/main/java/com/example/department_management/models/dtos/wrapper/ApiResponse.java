package com.example.department_management.models.dtos.wrapper;

import com.example.department_management.models.enums.ResponseStatus;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse<T> {

    private ResponseStatus status;

    private String message;

    private T data;

}
