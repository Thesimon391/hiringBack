package com.hrmanagement.dto.response;

import lombok.Data;
import java.time.LocalDate;

@Data
public class ApplicationResponse {
    private Integer applicationId;
    private LocalDate applicationDate;
    private String status;
    private String applicationMethod;
    private String educationLevel;
    private Integer applicantId;
    private Integer vacancyId;
}
