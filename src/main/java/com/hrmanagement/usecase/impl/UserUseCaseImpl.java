package com.hrmanagement.usecase.impl;

import com.hrmanagement.dto.request.LoginRequest;
import com.hrmanagement.dto.request.RegisterRequest;
import com.hrmanagement.dto.response.AuthResponse;
import com.hrmanagement.entity.AppUser;
import com.hrmanagement.exception.BusinessException;
import com.hrmanagement.exception.ResourceNotFoundException;
import com.hrmanagement.mapper.UserMapper;
import com.hrmanagement.repository.UserRepository;
import com.hrmanagement.security.JwtService;
import com.hrmanagement.usecase.UserUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class UserUseCaseImpl implements UserUseCase {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final JwtService jwtService;

    @Override
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByDocumentNumber(request.getDocumentNumber())) {
            throw new BusinessException("Document number already registered: " + request.getDocumentNumber());
        }
        AppUser saved = userRepository.save(userMapper.toEntity(request));
        String token = jwtService.generateToken(saved.getDocumentNumber());
        log.info("User registered: id={}, doc={}", saved.getId(), saved.getDocumentNumber());

        AuthResponse response = userMapper.toAuthResponse(saved);
        response.setToken(token);
        return response;
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        AppUser user = userRepository.findByDocumentNumber(request.getDocumentNumber())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with document: " + request.getDocumentNumber()));

        String token = jwtService.generateToken(user.getDocumentNumber());
        log.info("User logged in: id={}, doc={}", user.getId(), user.getDocumentNumber());

        AuthResponse response = userMapper.toAuthResponse(user);
        response.setToken(token);
        return response;
    }

    @Override
    @Transactional(readOnly = true)
    public List<AuthResponse> findAll() {
        return userRepository.findAll().stream()
                .map(u -> {
                    AuthResponse r = userMapper.toAuthResponse(u);
                    r.setToken(null); // never expose tokens on list
                    return r;
                })
                .toList();
    }
}
