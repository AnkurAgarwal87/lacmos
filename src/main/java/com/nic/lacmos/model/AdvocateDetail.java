package com.nic.lacmos.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "advocate_detail", schema = "lacmos")
public class AdvocateDetail {

    // ❌ Not primary key → no @GeneratedValue
    @Column(name = "advocate_detail_id")
    private Long advocateDetailId;

    // ✅ PRIMARY KEY
    @Id
    @Column(name = "advocate_detail_guid", nullable = false)
    private UUID advocateDetailGuid;

    @Column(name = "advocate_name", nullable = false, length = 100, unique = true)
    private String advocateName;

    @Column(name = "advocate_mobile_number", nullable = false, length = 15)
    private String advocateMobileNumber;

    @Column(name = "advocate_email_id", nullable = false, length = 100)
    private String advocateEmailId;

    @Column(name = "advocate_address", nullable = false)
    private String advocateAddress;

    @Column(name = "advocate_description")
    private String advocateDescription;

    @Column(name = "account_holder_name")
    private String accountHolderName;

    @Column(name = "account_number")
    private String accountNumber;

    @Column(name = "micr_code")
    private String micrCode;

    @Column(name = "ifsc_code")
    private String ifscCode;

    @Column(name = "branch_address")
    private String branchAddress;

    @Column(name = "pan_number")
    private String panNumber;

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

    // 🔗 Foreign Key Mapping (Recommended)
    /*@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "advocate_type_guid")
    private MstAdvocateType advocateType;*/
    
    @Column(name = "advocate_type_guid")
    private UUID advocateTypeGuid;

    // getters & setters
}