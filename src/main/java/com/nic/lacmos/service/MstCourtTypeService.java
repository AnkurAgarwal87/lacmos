package com.nic.lacmos.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nic.lacmos.model.MstCourtType;
import com.nic.lacmos.repository.MstCourtTypeRepository;

import java.util.List;

@Service
public class MstCourtTypeService {

    @Autowired
    private MstCourtTypeRepository repository;

    public List<MstCourtType> findAll() {
        return repository.findAll();
    }
}