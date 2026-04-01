package com.nic.lacmos.service;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nic.lacmos.model.RefChargeMap;
import com.nic.lacmos.repository.RefChargeMapRepository;

@Service
public class ChargeMapService {

	@Autowired
    private RefChargeMapRepository repository;

    public List<RefChargeMap> getChargeByCourtType(UUID courtTypeGuid) {
        return repository.findByCourtTypeGuid(courtTypeGuid);
    }
}
