package com.hrmanagement.mapper;

import com.hrmanagement.dto.request.ContractRequest;
import com.hrmanagement.dto.response.ContractResponse;
import com.hrmanagement.entity.Contract;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-05-30T16:02:32-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.8 (Amazon.com Inc.)"
)
@Component
public class ContractMapperImpl implements ContractMapper {

    @Override
    public Contract toEntity(ContractRequest request) {
        if ( request == null ) {
            return null;
        }

        Contract.ContractBuilder contract = Contract.builder();

        contract.contractCode( request.getContractCode() );
        contract.startDate( request.getStartDate() );
        contract.endDate( request.getEndDate() );
        contract.contractType( request.getContractType() );
        contract.employeeName( request.getEmployeeName() );
        contract.jobTitle( request.getJobTitle() );
        contract.salary( request.getSalary() );
        contract.status( request.getStatus() );

        return contract.build();
    }

    @Override
    public ContractResponse toResponse(Contract contract) {
        if ( contract == null ) {
            return null;
        }

        ContractResponse contractResponse = new ContractResponse();

        contractResponse.setId( contract.getId() );
        contractResponse.setContractCode( contract.getContractCode() );
        contractResponse.setStartDate( contract.getStartDate() );
        contractResponse.setEndDate( contract.getEndDate() );
        contractResponse.setContractType( contract.getContractType() );
        contractResponse.setEmployeeName( contract.getEmployeeName() );
        contractResponse.setJobTitle( contract.getJobTitle() );
        contractResponse.setSalary( contract.getSalary() );
        contractResponse.setStatus( contract.getStatus() );

        return contractResponse;
    }

    @Override
    public List<ContractResponse> toResponseList(List<Contract> contracts) {
        if ( contracts == null ) {
            return null;
        }

        List<ContractResponse> list = new ArrayList<ContractResponse>( contracts.size() );
        for ( Contract contract : contracts ) {
            list.add( toResponse( contract ) );
        }

        return list;
    }

    @Override
    public void updateEntityFromRequest(ContractRequest request, Contract contract) {
        if ( request == null ) {
            return;
        }

        if ( request.getContractCode() != null ) {
            contract.setContractCode( request.getContractCode() );
        }
        if ( request.getStartDate() != null ) {
            contract.setStartDate( request.getStartDate() );
        }
        if ( request.getEndDate() != null ) {
            contract.setEndDate( request.getEndDate() );
        }
        if ( request.getContractType() != null ) {
            contract.setContractType( request.getContractType() );
        }
        if ( request.getEmployeeName() != null ) {
            contract.setEmployeeName( request.getEmployeeName() );
        }
        if ( request.getJobTitle() != null ) {
            contract.setJobTitle( request.getJobTitle() );
        }
        if ( request.getSalary() != null ) {
            contract.setSalary( request.getSalary() );
        }
        if ( request.getStatus() != null ) {
            contract.setStatus( request.getStatus() );
        }
    }
}
