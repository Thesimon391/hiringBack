package com.hrmanagement.usecase.impl;

import com.hrmanagement.dto.request.ContractRequest;
import com.hrmanagement.dto.response.ContractResponse;
import com.hrmanagement.entity.Contract;
import com.hrmanagement.exception.ResourceNotFoundException;
import com.hrmanagement.mapper.ContractMapper;
import com.hrmanagement.repository.ContractRepository;
import com.hrmanagement.usecase.ContractUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.csv.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class ContractUseCaseImpl implements ContractUseCase {

    private final ContractRepository contractRepository;
    private final ContractMapper contractMapper;

    @Override
    @Transactional(readOnly = true)
    public List<ContractResponse> findAll() {
        return contractMapper.toResponseList(contractRepository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public ContractResponse findById(Integer id) {
        return contractMapper.toResponse(findEntityById(id));
    }

    @Override
    public ContractResponse create(ContractRequest request) {
        if (request.getContractType() == null) request.setContractType("Fixed-term");
        if (request.getStatus() == null) request.setStatus("Active");
        Contract saved = contractRepository.save(contractMapper.toEntity(request));
        log.info("Contract created: id={}, code={}", saved.getId(), saved.getContractCode());
        return contractMapper.toResponse(saved);
    }

    @Override
    public ContractResponse update(Integer id, ContractRequest request) {
        Contract existing = findEntityById(id);
        contractMapper.updateEntityFromRequest(request, existing);
        return contractMapper.toResponse(contractRepository.save(existing));
    }

    @Override
    public void delete(Integer id) {
        Contract existing = findEntityById(id);
        contractRepository.delete(existing);
        log.info("Contract deleted: id={}", id);
    }

    @Override
    public byte[] exportCsv() throws Exception {
        List<Contract> contracts = contractRepository.findAll();
        try (ByteArrayOutputStream out = new ByteArrayOutputStream();
             PrintWriter writer = new PrintWriter(new OutputStreamWriter(out, StandardCharsets.UTF_8));
             CSVPrinter printer = new CSVPrinter(writer,
                     CSVFormat.DEFAULT.builder()
                             .setHeader("id", "contract_code", "employee_name", "job_title",
                                     "contract_type", "start_date", "end_date", "salary", "status")
                             .build())) {

            for (Contract c : contracts) {
                printer.printRecord(
                        c.getId(), c.getContractCode(), c.getEmployeeName(), c.getJobTitle(),
                        c.getContractType(), c.getStartDate(), c.getEndDate(),
                        c.getSalary(), c.getStatus());
            }
            printer.flush();
            return out.toByteArray();
        }
    }

    private Contract findEntityById(Integer id) {
        return contractRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contract not found: " + id));
    }
}
