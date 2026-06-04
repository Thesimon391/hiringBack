package com.hrmanagement.usecase;

import com.hrmanagement.dto.request.EmployeeRequest;
import com.hrmanagement.dto.response.EmployeeResponse;

import java.util.List;

public interface EmployeeUseCase {

    List<EmployeeResponse> findAll();

    EmployeeResponse findById(Integer id);

    EmployeeResponse create(EmployeeRequest request);

    EmployeeResponse update(Integer id, EmployeeRequest request);

    void delete(Integer id);

    List<EmployeeResponse> importFromCsv(java.io.InputStream csvStream) throws Exception;


    byte[] exportCsv() throws Exception;
}
