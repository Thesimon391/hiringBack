package com.hrmanagement.usecase;

import com.hrmanagement.dto.request.HiringRequest;
import com.hrmanagement.dto.response.HiringResponse;

import java.util.List;

public interface HiringUseCase {

    List<HiringResponse> findAll();

    HiringResponse findById(Integer id);

    HiringResponse create(HiringRequest request);

    void delete(Integer id);
}
