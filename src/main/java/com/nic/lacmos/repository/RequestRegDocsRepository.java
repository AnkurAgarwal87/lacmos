package com.nic.lacmos.repository;


import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nic.lacmos.model.RequestRegDocs;

public interface RequestRegDocsRepository extends JpaRepository<RequestRegDocs, UUID> {

	
	List<RequestRegDocs> findByCaseMasterGuid(UUID caseMasterGuid);
	
	RequestRegDocs findByCaseMasterGuidAndDocsSubmissionInfoGuid(UUID caseMasterGuid, String docsSubmissionInfoGuid);
		
	List<RequestRegDocs> findByCaseMasterGuidAndIsActiveTrue(UUID caseMasterGuid);	
	
}
