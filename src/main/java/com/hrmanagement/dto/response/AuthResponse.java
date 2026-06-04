package com.hrmanagement.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuthResponse {
    private Integer id;
    private String fullName;
    private String documentType;
    private String documentNumber;
    private Integer age;
    private String role;
    private String token;
}
