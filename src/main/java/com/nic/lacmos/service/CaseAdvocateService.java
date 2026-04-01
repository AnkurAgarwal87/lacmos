package com.nic.lacmos.service;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nic.lacmos.dto.CaseAdvocateProjection;
import com.nic.lacmos.repository.RefCaseAdvocateRepository;

@Service
public class CaseAdvocateService {

	@Autowired
	private RefCaseAdvocateRepository repository;

    
    public List<CaseAdvocateProjection> getAllCaseDetails() {
        return repository.fetchFullCaseData();
    }
    
    public List<CaseAdvocateProjection> getAllCaseDetailsByUserGuid(UUID userGuid) {
        return repository.fetchFullCaseDataByAdvocateGuid(userGuid);
    }
    
    public CaseAdvocateProjection getSingleCaseDetails(UUID id) {
    	
        List<CaseAdvocateProjection> caseDetailsList = repository.findCaseDetailsByCaseMasterGuid(id);
        CaseAdvocateProjection caseDetails = caseDetailsList.get(0);
        return caseDetails;
        
    }
}
