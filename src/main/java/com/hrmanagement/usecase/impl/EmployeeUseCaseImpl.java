package com.hrmanagement.usecase.impl;

import com.hrmanagement.dto.request.EmployeeRequest;
import com.hrmanagement.dto.response.EmployeeResponse;
import com.hrmanagement.entity.Employee;
import com.hrmanagement.exception.ResourceNotFoundException;
import com.hrmanagement.mapper.EmployeeMapper;
import com.hrmanagement.repository.EmployeeRepository;
import com.hrmanagement.usecase.EmployeeUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.csv.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.*;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class EmployeeUseCaseImpl implements EmployeeUseCase {

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;

    @Override
    @Transactional(readOnly = true)
    public List<EmployeeResponse> findAll() {
        return employeeMapper.toResponseList(employeeRepository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public EmployeeResponse findById(Integer id) {
        return employeeMapper.toResponse(findEntityById(id));
    }

    @Override
    public EmployeeResponse create(EmployeeRequest request) {
        // If jobRole blank, fall back to jobTitle alias from frontend
        if (request.getJobRole() == null || request.getJobRole().isBlank()) {
            request.setJobRole(request.getJobTitle());
        }
        if (request.getSalary() == null) {
            request.setSalary(BigDecimal.ZERO);
        }
        if (request.getHireDate() == null) {
            request.setHireDate(LocalDate.now());
        }
        Employee saved = employeeRepository.save(employeeMapper.toEntity(request));
        log.info("Employee created: id={}, name={}", saved.getEmployeeId(), saved.getFullName());
        return employeeMapper.toResponse(saved);
    }

    @Override
    public EmployeeResponse update(Integer id, EmployeeRequest request) {
        Employee existing = findEntityById(id);
        employeeMapper.updateEntityFromRequest(request, existing);
        return employeeMapper.toResponse(employeeRepository.save(existing));
    }

    @Override
    public void delete(Integer id) {
        Employee existing = findEntityById(id);
        employeeRepository.delete(existing);
        log.info("Employee deleted: id={}", id);
    }

    // ──────────────────── CSV import ────────────────────────────────────────

    @Override
    public List<EmployeeResponse> importFromCsv(InputStream csvStream) throws Exception {
        List<Employee> imported = new ArrayList<>();

        try (Reader reader = new InputStreamReader(csvStream, StandardCharsets.UTF_8);
             CSVParser parser = CSVFormat.DEFAULT
                     .builder()
                     .setHeader()
                     .setSkipHeaderRecord(true)
                     .setIgnoreHeaderCase(true)
                     .setTrim(true)
                     .build()
                     .parse(reader)) {

            for (CSVRecord record : parser) {
                Employee e = Employee.builder()
                        .fullName(record.get("full_name"))
                        .jobRole(getOrDefault(record, "job_role", getOrDefault(record, "job_title", "Unknown")))
                        .department(getOrDefault(record, "department", "General"))
                        .salary(new BigDecimal(getOrDefault(record, "salary", "0")))
                        .hireDate(LocalDate.parse(getOrDefault(record, "hire_date",
                                LocalDate.now().toString())))
                        .build();
                imported.add(e);
            }
        }

        List<Employee> saved = employeeRepository.saveAll(imported);
        log.info("CSV import: {} employees persisted", saved.size());
        return employeeMapper.toResponseList(saved);
    }

    // ──────────────────── CSV export ────────────────────────────────────────

    @Override
    public byte[] exportCsv() throws Exception {
        List<Employee> employees = employeeRepository.findAll();
        try (ByteArrayOutputStream out = new ByteArrayOutputStream();
             PrintWriter writer = new PrintWriter(new OutputStreamWriter(out, StandardCharsets.UTF_8));
             CSVPrinter printer = new CSVPrinter(writer,
                     CSVFormat.DEFAULT.builder()
                             .setHeader("employee_id", "full_name", "job_role",
                                     "department", "salary", "hire_date")
                             .build())) {

            for (Employee e : employees) {
                printer.printRecord(
                        e.getEmployeeId(), e.getFullName(), e.getJobRole(),
                        e.getDepartment(), e.getSalary(), e.getHireDate());
            }
            printer.flush();
            return out.toByteArray();
        }
    }

    // ──────────────────── Private helpers ───────────────────────────────────

    private Employee findEntityById(Integer id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found: " + id));
    }

    private String getOrDefault(CSVRecord record, String column, String defaultValue) {
        try {
            String val = record.get(column);
            return (val == null || val.isBlank()) ? defaultValue : val;
        } catch (IllegalArgumentException e) {
            return defaultValue;
        }
    }
}
