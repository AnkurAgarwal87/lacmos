package com.nic.lacmos.service;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nic.lacmos.dto.CaseTypeResponseDTO;
import com.nic.lacmos.repository.RefCourtCaseTypeRepository;

@Service
public class CourtCaseTypeService {

	@Autowired
	private RefCourtCaseTypeRepository repository;

    

    public List<CaseTypeResponseDTO> getCaseTypesByCourt(UUID courtGuid) {
        return repository.findCaseTypesByCourtGuid(courtGuid);
    }
}
