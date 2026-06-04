package com.hrmanagement.controller;

import com.hrmanagement.dto.request.ContractRequest;
import com.hrmanagement.dto.response.ContractResponse;
import com.hrmanagement.usecase.ContractUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/contracts")
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor
public class ContractController {

    private final ContractUseCase contractUseCase;

    /** GET /api/contracts */
    @GetMapping
    public ResponseEntity<List<ContractResponse>> findAll() {
        return ResponseEntity.ok(contractUseCase.findAll());
    }

    /** GET /api/contracts/{id} */
    @GetMapping("/{id}")
    public ResponseEntity<ContractResponse> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(contractUseCase.findById(id));
    }

    /** POST /api/contracts */
    @PostMapping
    public ResponseEntity<ContractResponse> create(@Valid @RequestBody ContractRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(contractUseCase.create(request));
    }

    /** PUT /api/contracts/{id} */
    @PutMapping("/{id}")
    public ResponseEntity<ContractResponse> update(
            @PathVariable Integer id,
            @Valid @RequestBody ContractRequest request) {
        return ResponseEntity.ok(contractUseCase.update(id, request));
    }

    /** DELETE /api/contracts/{id} */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        contractUseCase.delete(id);
        return ResponseEntity.noContent().build();
    }
}
