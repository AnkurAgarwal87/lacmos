package com.nic.lacmos.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.nic.lacmos.dto.BillSummaryResponse;
import com.nic.lacmos.model.LawCaseBillDispatchDetail;

@Repository
public interface LawCaseBillDispatchRepository extends JpaRepository<LawCaseBillDispatchDetail, Long>{

	
	@Query(value = "SELECT * FROM lacmos.calculate_bill_summary(:courtGuid,:advocateGuid,:hearing)", nativeQuery = true)
	BillSummaryResponse getBillSummary(UUID courtGuid, UUID advocateGuid, Integer hearing);
}
