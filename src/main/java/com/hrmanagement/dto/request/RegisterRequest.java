package com.hrmanagement.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class RegisterRequest {

    @NotBlank(message = "fullName is required")
    private String fullName;

    @NotBlank(message = "documentType is required")
    private String documentType;

    @NotBlank(message = "documentNumber is required")
    private String documentNumber;

    @Min(value = 16, message = "age must be at least 16")
    private Integer age;
}
