package com.hrmanagement.dto.response;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class ContractResponse {
    private Integer id;
    private String contractCode;
    private LocalDate startDate;
    private LocalDate endDate;
    private String contractType;
    private String employeeName;
    private String jobTitle;
    private BigDecimal salary;
    private String status;
}
