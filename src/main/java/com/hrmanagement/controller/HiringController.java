package com.hrmanagement.controller;

import com.hrmanagement.dto.request.HiringRequest;
import com.hrmanagement.dto.response.HiringResponse;
import com.hrmanagement.usecase.HiringUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hirings")
@RequiredArgsConstructor
public class HiringController {

    private final HiringUseCase hiringUseCase;

    @GetMapping
    public ResponseEntity<List<HiringResponse>> findAll() {
        return ResponseEntity.ok(hiringUseCase.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<HiringResponse> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(hiringUseCase.findById(id));
    }

    @PostMapping
    public ResponseEntity<HiringResponse> create(@Valid @RequestBody HiringRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(hiringUseCase.create(request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        hiringUseCase.delete(id);
        return ResponseEntity.noContent().build();
    }
}
