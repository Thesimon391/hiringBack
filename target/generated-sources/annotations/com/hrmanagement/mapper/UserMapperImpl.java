package com.hrmanagement.mapper;

import com.hrmanagement.dto.request.RegisterRequest;
import com.hrmanagement.dto.response.AuthResponse;
import com.hrmanagement.entity.AppUser;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-05-30T16:02:32-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.8 (Amazon.com Inc.)"
)
@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public AppUser toEntity(RegisterRequest request) {
        if ( request == null ) {
            return null;
        }

        AppUser.AppUserBuilder appUser = AppUser.builder();

        appUser.fullName( request.getFullName() );
        appUser.documentType( request.getDocumentType() );
        appUser.documentNumber( request.getDocumentNumber() );
        appUser.age( request.getAge() );

        appUser.role( "USER" );

        return appUser.build();
    }

    @Override
    public AuthResponse toAuthResponse(AppUser user) {
        if ( user == null ) {
            return null;
        }

        AuthResponse authResponse = new AuthResponse();

        authResponse.setId( user.getId() );
        authResponse.setFullName( user.getFullName() );
        authResponse.setDocumentType( user.getDocumentType() );
        authResponse.setDocumentNumber( user.getDocumentNumber() );
        authResponse.setAge( user.getAge() );
        authResponse.setRole( user.getRole() );

        return authResponse;
    }
}
