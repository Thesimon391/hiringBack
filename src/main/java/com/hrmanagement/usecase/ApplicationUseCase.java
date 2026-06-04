package com.hrmanagement.usecase;

import com.hrmanagement.dto.request.ApplicationRequest;
import com.hrmanagement.dto.response.ApplicationResponse;

import java.util.List;

public interface ApplicationUseCase {

    List<ApplicationResponse> findAll();

    ApplicationResponse findById(Integer id);

    ApplicationResponse create(ApplicationRequest request);

    void delete(Integer id);

    List<ApplicationResponse> importFromCsv(java.io.InputStream csvStream) throws Exception;
}
