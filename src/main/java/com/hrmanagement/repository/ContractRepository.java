package com.hrmanagement.repository;

import com.hrmanagement.entity.Contract;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContractRepository extends JpaRepository<Contract, Integer> {

    List<Contract> findByStatus(String status);

    long countByStatus(String status);

    boolean existsByContractCode(String contractCode);
}
