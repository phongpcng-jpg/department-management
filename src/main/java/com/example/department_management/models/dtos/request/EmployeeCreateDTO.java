package com.example.department_management.models.dtos.request;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class EmployeeCreateDTO {

    @NotBlank(message = "Họ tên không được để trống.")
    private String fullName;

    @NotBlank(message = "Email không được để trống.")
    @Email(message = "Email không đúng định dạng.")
    private String email;

    @Pattern(
            regexp = "^(03|05|07|08|09)\\d{8}$",
            message = "Số điện thoại không hợp lệ."
    )
    private String phone;

    @DecimalMin(
            value = "5000000",
            message = "Lương phải lớn hơn hoặc bằng 5.000.000."
    )
    @NotNull(message = "Lương không được để trống.")
    private BigDecimal salary;

    @NotNull(message = "Phòng ban không được để trống.")
    private Long departmentId;

}
