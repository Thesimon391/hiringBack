package com.hrmanagement.repository;

import com.hrmanagement.entity.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<AppUser, Integer> {

    Optional<AppUser> findByDocumentNumber(String documentNumber);

    boolean existsByDocumentNumber(String documentNumber);
}
