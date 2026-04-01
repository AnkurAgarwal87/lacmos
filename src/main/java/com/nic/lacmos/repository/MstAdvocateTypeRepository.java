package com.nic.lacmos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nic.lacmos.model.MstAdvocateType;

import java.util.UUID;

public interface MstAdvocateTypeRepository
        extends JpaRepository<MstAdvocateType, UUID> {
}