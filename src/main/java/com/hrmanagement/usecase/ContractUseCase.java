package com.hrmanagement.usecase;

import com.hrmanagement.dto.request.ContractRequest;
import com.hrmanagement.dto.response.ContractResponse;

import java.util.List;

public interface ContractUseCase {

    List<ContractResponse> findAll();

    ContractResponse findById(Integer id);

    ContractResponse create(ContractRequest request);

    ContractResponse update(Integer id, ContractRequest request);

    void delete(Integer id);

    byte[] exportCsv() throws Exception;
}
