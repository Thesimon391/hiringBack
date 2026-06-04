package com.hrmanagement.mapper;

import com.hrmanagement.dto.request.HiringRequest;
import com.hrmanagement.dto.response.HiringResponse;
import com.hrmanagement.entity.Application;
import com.hrmanagement.entity.Hiring;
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
public class HiringMapperImpl implements HiringMapper {

    @Override
    public Hiring toEntity(HiringRequest request) {
        if ( request == null ) {
            return null;
        }

        Hiring.HiringBuilder hiring = Hiring.builder();

        hiring.hiringDate( request.getHiringDate() );
        hiring.contractType( request.getContractType() );
        hiring.finalSalary( request.getFinalSalary() );

        return hiring.build();
    }

    @Override
    public HiringResponse toResponse(Hiring hiring) {
        if ( hiring == null ) {
            return null;
        }

        HiringResponse hiringResponse = new HiringResponse();

        hiringResponse.setApplicationId( hiringApplicationApplicationId( hiring ) );
        hiringResponse.setHiringId( hiring.getHiringId() );
        hiringResponse.setHiringDate( hiring.getHiringDate() );
        hiringResponse.setContractType( hiring.getContractType() );
        hiringResponse.setFinalSalary( hiring.getFinalSalary() );

        return hiringResponse;
    }

    @Override
    public List<HiringResponse> toResponseList(List<Hiring> list) {
        if ( list == null ) {
            return null;
        }

        List<HiringResponse> list1 = new ArrayList<HiringResponse>( list.size() );
        for ( Hiring hiring : list ) {
            list1.add( toResponse( hiring ) );
        }

        return list1;
    }

    private Integer hiringApplicationApplicationId(Hiring hiring) {
        if ( hiring == null ) {
            return null;
        }
        Application application = hiring.getApplication();
        if ( application == null ) {
            return null;
        }
        Integer applicationId = application.getApplicationId();
        if ( applicationId == null ) {
            return null;
        }
        return applicationId;
    }
}
