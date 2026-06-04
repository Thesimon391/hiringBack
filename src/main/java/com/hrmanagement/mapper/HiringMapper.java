package com.hrmanagement.mapper;

import com.hrmanagement.dto.request.HiringRequest;
import com.hrmanagement.dto.response.HiringResponse;
import com.hrmanagement.entity.Hiring;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface HiringMapper {

    @Mapping(target = "hiringId", ignore = true)
    @Mapping(target = "application", ignore = true)
    Hiring toEntity(HiringRequest request);

    @Mapping(source = "application.applicationId", target = "applicationId")
    HiringResponse toResponse(Hiring hiring);

    List<HiringResponse> toResponseList(List<Hiring> list);
}
