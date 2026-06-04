package com.hrmanagement.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class EmployeeRequest {

    @NotBlank(message = "fullName is required")
    private String fullName;

    @NotBlank(message = "jobRole is required")
    private String jobRole;

    private String jobTitle;

    @NotBlank(message = "department is required")
    private String department;

    @DecimalMin(value = "0.0", inclusive = false, message = "salary must be positive")
    private BigDecimal salary;

    private LocalDate hireDate;


    private String documentNumber;
    private String email;
    private String status;
}
