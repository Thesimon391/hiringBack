package com.hrmanagement.mapper;

import com.hrmanagement.dto.request.ApplicationRequest;
import com.hrmanagement.dto.response.ApplicationResponse;
import com.hrmanagement.entity.Application;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface ApplicationMapper {

    @Mapping(target = "applicationId", ignore = true)
    @Mapping(target = "hiring", ignore = true)
    Application toEntity(ApplicationRequest request);

    ApplicationResponse toResponse(Application application);

    List<ApplicationResponse> toResponseList(List<Application> list);
}
