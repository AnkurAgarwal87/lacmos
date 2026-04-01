package com.nic.lacmos.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.nic.lacmos.dto.CaseTypeResponseDTO;
import com.nic.lacmos.model.RefCourtCaseType;

public interface RefCourtCaseTypeRepository extends JpaRepository<RefCourtCaseType, UUID> {

	@Query("""
	        SELECT new com.nic.lacmos.dto.CaseTypeResponseDTO(
	            ct.caseTypeGuid,
	            ct.caseTypeNameEn,
	            ct.description
	        )
	        FROM RefCourtCaseType r
	        JOIN r.caseType ct
	        JOIN r.court c
	        WHERE c.courtNameGuid = :courtGuid
	          AND r.isActive = true
	          AND ct.isActive = true
	          AND c.isActive = true
	    """)
	    List<CaseTypeResponseDTO> findCaseTypesByCourtGuid(@Param("courtGuid") UUID courtGuid);
}
