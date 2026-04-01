package com.nic.lacmos.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nic.lacmos.model.RequestInfo;

public interface RequestInfoRepository extends JpaRepository<RequestInfo, UUID> {
	
	// 🔥 Fetch full entity
    Optional<RequestInfo> findByCaseMasterGuid(UUID caseMasterGuid);
}