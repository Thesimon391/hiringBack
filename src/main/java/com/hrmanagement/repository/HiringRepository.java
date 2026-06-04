package com.hrmanagement.repository;

import com.hrmanagement.entity.Hiring;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HiringRepository extends JpaRepository<Hiring, Integer> {

    List<Hiring> findByContractType(String contractType);

    boolean existsByApplicationApplicationId(Integer applicationId);
}
