package com.hrmanagement.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ApplicationRequest {

    @NotNull
    private LocalDate applicationDate;

    @NotBlank
    private String status;

    @NotBlank
    private String applicationMethod;

    @NotBlank
    private String educationLevel;

    @NotNull
    private Integer applicantId;

    @NotNull
    private Integer vacancyId;
}
