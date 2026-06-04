package com.hrmanagement.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class ContractRequest {

    @NotBlank(message = "contractCode is required")
    private String contractCode;

    @NotNull(message = "startDate is required")
    private LocalDate startDate;

    private LocalDate endDate;

    private String contractType;
    private String employeeName;
    private String jobTitle;
    private BigDecimal salary;
    private String status;
}
