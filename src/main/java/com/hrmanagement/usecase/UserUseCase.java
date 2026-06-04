package com.hrmanagement.usecase;

import com.hrmanagement.dto.request.LoginRequest;
import com.hrmanagement.dto.request.RegisterRequest;
import com.hrmanagement.dto.response.AuthResponse;

import java.util.List;

public interface UserUseCase {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);

    List<AuthResponse> findAll();
}
