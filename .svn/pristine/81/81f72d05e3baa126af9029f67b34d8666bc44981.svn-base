package com.nic.lacmos.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nic.lacmos.model.RefChargeMap;

public interface RefChargeMapRepository extends JpaRepository<RefChargeMap, Long> {

	List<RefChargeMap> findByCourtTypeGuid(UUID courtTypeGuid);

}
