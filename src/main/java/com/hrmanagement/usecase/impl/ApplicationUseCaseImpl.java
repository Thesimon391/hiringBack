package com.hrmanagement.usecase.impl;

import com.hrmanagement.dto.request.ApplicationRequest;
import com.hrmanagement.dto.response.ApplicationResponse;
import com.hrmanagement.entity.Application;
import com.hrmanagement.exception.ResourceNotFoundException;
import com.hrmanagement.mapper.ApplicationMapper;
import com.hrmanagement.repository.ApplicationRepository;
import com.hrmanagement.usecase.ApplicationUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.csv.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class ApplicationUseCaseImpl implements ApplicationUseCase {

    private final ApplicationRepository applicationRepository;
    private final ApplicationMapper applicationMapper;

    @Override
    @Transactional(readOnly = true)
    public List<ApplicationResponse> findAll() {
        return applicationMapper.toResponseList(applicationRepository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public ApplicationResponse findById(Integer id) {
        return applicationMapper.toResponse(findEntityById(id));
    }

    @Override
    public ApplicationResponse create(ApplicationRequest request) {
        Application saved = applicationRepository.save(applicationMapper.toEntity(request));
        log.info("Application created: id={}", saved.getApplicationId());
        return applicationMapper.toResponse(saved);
    }

    @Override
    public void delete(Integer id) {
        applicationRepository.delete(findEntityById(id));
    }

    @Override
    public List<ApplicationResponse> importFromCsv(InputStream csvStream) throws Exception {
        List<Application> list = new ArrayList<>();

        try (Reader reader = new InputStreamReader(csvStream, StandardCharsets.UTF_8);
             CSVParser parser = CSVFormat.DEFAULT.builder()
                     .setHeader()
                     .setSkipHeaderRecord(true)
                     .setIgnoreHeaderCase(true)
                     .setTrim(true)
                     .build()
                     .parse(reader)) {

            for (CSVRecord r : parser) {
                Application a = Application.builder()
                        .applicationDate(LocalDate.parse(r.get("application_date")))
                        .status(r.get("status"))
                        .applicationMethod(r.get("application_method"))
                        .educationLevel(r.get("education_level"))
                        .applicantId(Integer.parseInt(r.get("applicant_id")))
                        .vacancyId(Integer.parseInt(r.get("vacancy_id")))
                        .build();
                list.add(a);
            }
        }

        List<Application> saved = applicationRepository.saveAll(list);
        log.info("CSV import: {} applications persisted", saved.size());
        return applicationMapper.toResponseList(saved);
    }

    private Application findEntityById(Integer id) {
        return applicationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found: " + id));
    }
}
