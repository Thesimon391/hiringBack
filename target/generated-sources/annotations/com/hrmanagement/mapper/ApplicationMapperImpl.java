package com.hrmanagement.mapper;

import com.hrmanagement.dto.request.ApplicationRequest;
import com.hrmanagement.dto.response.ApplicationResponse;
import com.hrmanagement.entity.Application;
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
public class ApplicationMapperImpl implements ApplicationMapper {

    @Override
    public Application toEntity(ApplicationRequest request) {
        if ( request == null ) {
            return null;
        }

        Application.ApplicationBuilder application = Application.builder();

        application.applicationDate( request.getApplicationDate() );
        application.status( request.getStatus() );
        application.applicationMethod( request.getApplicationMethod() );
        application.educationLevel( request.getEducationLevel() );
        application.applicantId( request.getApplicantId() );
        application.vacancyId( request.getVacancyId() );

        return application.build();
    }

    @Override
    public ApplicationResponse toResponse(Application application) {
        if ( application == null ) {
            return null;
        }

        ApplicationResponse applicationResponse = new ApplicationResponse();

        applicationResponse.setApplicationId( application.getApplicationId() );
        applicationResponse.setApplicationDate( application.getApplicationDate() );
        applicationResponse.setStatus( application.getStatus() );
        applicationResponse.setApplicationMethod( application.getApplicationMethod() );
        applicationResponse.setEducationLevel( application.getEducationLevel() );
        applicationResponse.setApplicantId( application.getApplicantId() );
        applicationResponse.setVacancyId( application.getVacancyId() );

        return applicationResponse;
    }

    @Override
    public List<ApplicationResponse> toResponseList(List<Application> list) {
        if ( list == null ) {
            return null;
        }

        List<ApplicationResponse> list1 = new ArrayList<ApplicationResponse>( list.size() );
        for ( Application application : list ) {
            list1.add( toResponse( application ) );
        }

        return list1;
    }
}
