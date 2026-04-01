package com.nic.lacmos.model;

import java.time.LocalDateTime;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "ref_case_advocate", schema = "lacmos")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class RefCaseAdvocate {

    @Id
    @Column(name = "ref_case_advocate_guid")
    private UUID refCaseAdvocateGuid;

    @Column(name = "case_master_guid", nullable = false)
    private UUID caseMasterGuid;

    @Column(name = "advocate_detail_guid", nullable = false)
    private UUID advocateDetailGuid;

    @Column(name = "party_role")
    private String partyRole;

    @Column(name = "is_active")
    private Boolean isActive = true;

    @Column(name = "created_by", nullable = false)
    private String createdBy;

    @Column(name = "created_date")
    private LocalDateTime createdDate;

    @Column(name = "created_ip_addr", nullable = false)
    private String createdIpAddr;

    @Column(name = "created_uri")
    private String createdUri;
}