package com.hrmanagement.dto.response;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class HiringResponse {
    private Integer hiringId;
    private LocalDate hiringDate;
    private String contractType;
    private BigDecimal finalSalary;
    private Integer applicationId;
}
