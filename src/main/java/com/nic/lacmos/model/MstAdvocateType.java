package com.nic.lacmos.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Entity
@Table(name = "mst_advocate_type", schema = "lacmos")
public class MstAdvocateType {

    // ❌ Not PK → no @GeneratedValue
    @Column(name = "advocate_type_id")
    private Long advocateTypeId;

    // ✅ PRIMARY KEY
    @Id
    @Column(name = "advocate_type_guid", nullable = false)
    private UUID advocateTypeGuid;

    @Column(name = "advocate_type_code", nullable = false, length = 100)
    private String advocateTypeCode;

    @Column(name = "advocate_type_name_en", nullable = false, length = 200, unique = true)
    private String advocateTypeNameEn;

    @Column(name = "advocate_type_name_rl", nullable = false, length = 200)
    private String advocateTypeNameRl;

    @Column(name = "advocate_type_name_hi", nullable = false, length = 200)
    private String advocateTypeNameHi;

    @Column(name = "is_active")
    private Boolean isActive;

    @Column(name = "created_by", nullable = false)
    private String createdBy;

    @Column(name = "created_date", nullable = false)
    private LocalDateTime createdDate;

    @Column(name = "created_ip_addr", nullable = false)
    private String createdIpAddr;

    @Column(name = "created_mac_addr")
    private String createdMacAddr;

    @Column(name = "created_remarks")
    private String createdRemarks;

    @Column(name = "created_uri")
    private String createdUri;

    @Column(name = "modified_by")
    private String modifiedBy;

    @Column(name = "modified_date")
    private LocalDateTime modifiedDate;

    @Column(name = "modified_ip_addr")
    private String modifiedIpAddr;

    @Column(name = "modified_mac_addr")
    private String modifiedMacAddr;

    @Column(name = "modified_remarks")
    private String modifiedRemarks;

    @Column(name = "modified_uri")
    private String modifiedUri;

    // getters & setters
}