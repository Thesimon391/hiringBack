package com.hrmanagement.usecase.impl;

import com.hrmanagement.dto.request.HiringRequest;
import com.hrmanagement.dto.response.HiringResponse;
import com.hrmanagement.entity.Application;
import com.hrmanagement.entity.Hiring;
import com.hrmanagement.exception.ResourceNotFoundException;
import com.hrmanagement.mapper.HiringMapper;
import com.hrmanagement.repository.ApplicationRepository;
import com.hrmanagement.repository.HiringRepository;
import com.hrmanagement.usecase.HiringUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class HiringUseCaseImpl implements HiringUseCase {

    private final HiringRepository hiringRepository;
    private final ApplicationRepository applicationRepository;
    private final HiringMapper hiringMapper;

    @Override
    @Transactional(readOnly = true)
    public List<HiringResponse> findAll() {
        return hiringMapper.toResponseList(hiringRepository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public HiringResponse findById(Integer id) {
        return hiringMapper.toResponse(findEntityById(id));
    }

    @Override
    public HiringResponse create(HiringRequest request) {
        Application application = applicationRepository.findById(request.getApplicationId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Application not found: " + request.getApplicationId()));

        Hiring hiring = hiringMapper.toEntity(request);
        hiring.setApplication(application);

        Hiring saved = hiringRepository.save(hiring);
        log.info("Hiring created: id={}, applicationId={}", saved.getHiringId(), request.getApplicationId());
        return hiringMapper.toResponse(saved);
    }

    @Override
    public void delete(Integer id) {
        hiringRepository.delete(findEntityById(id));
    }

    private Hiring findEntityById(Integer id) {
        return hiringRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Hiring record not found: " + id));
    }
}
