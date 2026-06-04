package com.hrmanagement.dto.response;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class EmployeeResponse {
    private Integer employeeId;
    private String fullName;
    private String jobRole;
    private String department;
    private BigDecimal salary;
    private LocalDate hireDate;


    private String jobTitle;
    private String status;
}
