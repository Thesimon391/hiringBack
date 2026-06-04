package com.hrmanagement.usecase.impl;

import com.hrmanagement.dto.response.DashboardSummaryResponse;
import com.hrmanagement.repository.ContractRepository;
import com.hrmanagement.repository.EmployeeRepository;
import com.hrmanagement.repository.UserRepository;
import com.hrmanagement.usecase.DashboardUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class DashboardUseCaseImpl implements DashboardUseCase {

    private final UserRepository userRepository;
    private final EmployeeRepository employeeRepository;
    private final ContractRepository contractRepository;

    @Override
    public DashboardSummaryResponse getSummary() {
        return DashboardSummaryResponse.builder()
                .users(userRepository.count())
                .employees(employeeRepository.count())
                .contracts(contractRepository.count())
                .activeContracts(contractRepository.countByStatus("Active"))
                .activeEmployees(employeeRepository.count())
                .build();
    }
}
