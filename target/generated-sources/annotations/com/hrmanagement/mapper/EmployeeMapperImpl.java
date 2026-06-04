package com.hrmanagement.mapper;

import com.hrmanagement.dto.request.EmployeeRequest;
import com.hrmanagement.dto.response.EmployeeResponse;
import com.hrmanagement.entity.Employee;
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
public class EmployeeMapperImpl implements EmployeeMapper {

    @Override
    public Employee toEntity(EmployeeRequest request) {
        if ( request == null ) {
            return null;
        }

        Employee.EmployeeBuilder employee = Employee.builder();

        if ( request.getJobRole() == null || request.getJobRole().isBlank() ) {
            employee.jobRole( request.getJobTitle() );
        }
        employee.fullName( request.getFullName() );
        employee.department( request.getDepartment() );
        employee.salary( request.getSalary() );
        employee.hireDate( request.getHireDate() );

        return employee.build();
    }

    @Override
    public EmployeeResponse toResponse(Employee employee) {
        if ( employee == null ) {
            return null;
        }

        EmployeeResponse employeeResponse = new EmployeeResponse();

        employeeResponse.setJobTitle( employee.getJobRole() );
        employeeResponse.setEmployeeId( employee.getEmployeeId() );
        employeeResponse.setFullName( employee.getFullName() );
        employeeResponse.setJobRole( employee.getJobRole() );
        employeeResponse.setDepartment( employee.getDepartment() );
        employeeResponse.setSalary( employee.getSalary() );
        employeeResponse.setHireDate( employee.getHireDate() );

        employeeResponse.setStatus( "Active" );

        return employeeResponse;
    }

    @Override
    public List<EmployeeResponse> toResponseList(List<Employee> employees) {
        if ( employees == null ) {
            return null;
        }

        List<EmployeeResponse> list = new ArrayList<EmployeeResponse>( employees.size() );
        for ( Employee employee : employees ) {
            list.add( toResponse( employee ) );
        }

        return list;
    }

    @Override
    public void updateEntityFromRequest(EmployeeRequest request, Employee employee) {
        if ( request == null ) {
            return;
        }

        if ( request.getFullName() != null ) {
            employee.setFullName( request.getFullName() );
        }
        if ( request.getJobRole() != null ) {
            employee.setJobRole( request.getJobRole() );
        }
        if ( request.getDepartment() != null ) {
            employee.setDepartment( request.getDepartment() );
        }
        if ( request.getSalary() != null ) {
            employee.setSalary( request.getSalary() );
        }
        if ( request.getHireDate() != null ) {
            employee.setHireDate( request.getHireDate() );
        }
    }
}
