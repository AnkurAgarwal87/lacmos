package com.nic.lacmos.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nic.lacmos.model.AssessmentYear;
import com.nic.lacmos.repository.AssessmentYearRepository;

@Service
public class AssessmentYearService {

	@Autowired
    private AssessmentYearRepository repository;

    public List<AssessmentYear> getLast5Created() {
        return repository.findLast5AssessmentYears();
    }
	
}
