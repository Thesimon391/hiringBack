package com.hrmanagement.controller;

import com.hrmanagement.dto.request.LoginRequest;
import com.hrmanagement.dto.request.RegisterRequest;
import com.hrmanagement.dto.response.AuthResponse;
import com.hrmanagement.usecase.UserUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserUseCase userUseCase;

    /** POST /api/users/register  — called from Register.jsx */
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userUseCase.register(request));
    }

    /** POST /api/users/login  — called from Login.jsx */
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(userUseCase.login(request));
    }

    /** GET /api/users  — called from api.js getUsers() */
    @GetMapping
    public ResponseEntity<List<AuthResponse>> findAll() {
        return ResponseEntity.ok(userUseCase.findAll());
    }
}
