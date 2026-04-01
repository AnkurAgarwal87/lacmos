package com.nic.lacmos.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nic.lacmos.model.MstAdvocateType;
import com.nic.lacmos.repository.MstAdvocateTypeRepository;

import java.util.List;

@Service
public class MstAdvocateTypeService {

    @Autowired
    private MstAdvocateTypeRepository repository;

    public List<MstAdvocateType> findAll() {
        return repository.findAll();
    }
}