package com.hrmanagement.repository;

import com.hrmanagement.entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Integer> {

    List<Application> findByStatus(String status);

    List<Application> findByApplicantId(Integer applicantId);
}
