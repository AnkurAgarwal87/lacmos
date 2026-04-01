package com.nic.lacmos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nic.lacmos.model.MstCourt;
import com.nic.lacmos.model.MstCourtType;

import java.util.List;
import java.util.UUID;

public interface MstCourtRepository extends JpaRepository<MstCourt, UUID> {

    List<MstCourt> findByCourtTypeGuid(MstCourtType courtType);

    List<MstCourt> findByCourtTypeGuidAndIsActiveTrue(MstCourtType courtType);
}