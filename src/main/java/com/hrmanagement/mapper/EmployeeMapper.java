package com.hrmanagement.mapper;

import com.hrmanagement.dto.request.EmployeeRequest;
import com.hrmanagement.dto.response.EmployeeResponse;
import com.hrmanagement.entity.Employee;
import org.mapstruct.*;

import java.util.List;


@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface EmployeeMapper {

    @Mapping(target = "employeeId", ignore = true)
    @Mapping(source = "jobTitle", target = "jobRole",
            conditionExpression = "java(request.getJobRole() == null || request.getJobRole().isBlank())")
    Employee toEntity(EmployeeRequest request);

    @Mapping(source = "jobRole", target = "jobTitle")
    @Mapping(target = "status", constant = "Active")
    EmployeeResponse toResponse(Employee employee);

    List<EmployeeResponse> toResponseList(List<Employee> employees);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "employeeId", ignore = true)
    void updateEntityFromRequest(EmployeeRequest request, @MappingTarget Employee employee);
}
