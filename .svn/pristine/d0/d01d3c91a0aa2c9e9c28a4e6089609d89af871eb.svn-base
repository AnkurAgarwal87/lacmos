package com.nic.lacmos.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nic.lacmos.model.MstCaseType;
import com.nic.lacmos.repository.MstCaseTypeRepository;

import java.util.List;
import java.util.UUID;

@Service
public class MstCaseTypeService {

        
    @Autowired
    private MstCaseTypeRepository repository;

    
    public List<MstCaseType> getAllCaseTypes() {
        return repository.findAll();
    }

    public List<MstCaseType> getActiveCaseTypes() {
        return repository.findByIsActive(true);
    }

    public MstCaseType getByGuid(UUID guid) {
        return repository.findById(guid)
                .orElseThrow(() -> new RuntimeException("Case Type not found"));
    }
}