package com.nic.lacmos.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nic.lacmos.model.DocsSelectionType;
import com.nic.lacmos.repository.CaseMasterRepository;


@Service
public class DocsSelectionTypeService {
	
	
	
	@Autowired
	private CaseMasterRepository caseMasterRepository;

	public List<DocsSelectionType> getDocsSelection(String code, String param) {
		List<DocsSelectionType> findDocs = null;

		findDocs = caseMasterRepository.findDocs("2025-2026", "NEW", code);

		return findDocs;
	}
}
