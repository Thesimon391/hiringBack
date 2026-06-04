package com.hrmanagement.mapper;

import com.hrmanagement.dto.request.ContractRequest;
import com.hrmanagement.dto.response.ContractResponse;
import com.hrmanagement.entity.Contract;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface ContractMapper {

    @Mapping(target = "id", ignore = true)
    Contract toEntity(ContractRequest request);

    ContractResponse toResponse(Contract contract);

    List<ContractResponse> toResponseList(List<Contract> contracts);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    void updateEntityFromRequest(ContractRequest request, @MappingTarget Contract contract);
}
