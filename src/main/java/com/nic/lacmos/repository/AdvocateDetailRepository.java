package com.nic.lacmos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.nic.lacmos.model.AdvocateDetail;

import java.util.List;
import java.util.UUID;

public interface AdvocateDetailRepository
        extends JpaRepository<AdvocateDetail, UUID> {

    @Query("select a.advocateName from AdvocateDetail a")
    List<String> findAllAdvocateNames();
    
    @Query("select a.advocateName from AdvocateDetail a where a.advocateDetailGuid = :guid")
    String findAdvocateNameByGuid(UUID guid);
    
    List<AdvocateDetail> findByAdvocateTypeGuid(UUID advocateTypeGuid);

    // Optional: only active advocates
    List<AdvocateDetail> findByAdvocateTypeGuidAndIsActiveTrue(UUID advocateTypeGuid);
    
    AdvocateDetail findByAdvocateDetailGuid(UUID advocateDetailGuid);
}