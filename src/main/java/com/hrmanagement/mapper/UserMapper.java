package com.hrmanagement.mapper;

import com.hrmanagement.dto.request.RegisterRequest;
import com.hrmanagement.dto.response.AuthResponse;
import com.hrmanagement.entity.AppUser;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "role", constant = "USER")
    AppUser toEntity(RegisterRequest request);

    @Mapping(target = "token", ignore = true)
    AuthResponse toAuthResponse(AppUser user);
}
