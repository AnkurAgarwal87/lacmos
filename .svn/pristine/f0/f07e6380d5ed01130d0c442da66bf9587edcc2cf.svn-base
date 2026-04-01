package com.nic.lacmos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nic.lacmos.model.MstCaseType;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface MstCaseTypeRepository extends JpaRepository<MstCaseType, UUID> {

    List<MstCaseType> findByIsActive(Boolean isActive);

    Optional<MstCaseType> findByCaseTypeNameEn(String caseTypeNameEn);
}