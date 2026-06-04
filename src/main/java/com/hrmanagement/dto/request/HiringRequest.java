package com.hrmanagement.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class HiringRequest {

    @NotNull
    private LocalDate hiringDate;

    @NotBlank
    private String contractType;

    @NotNull
    @DecimalMin("0.0")
    private BigDecimal finalSalary;

    @NotNull
    private Integer applicationId;
}
