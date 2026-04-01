package com.nic.lacmos.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "mst_court_type", schema = "lacmos")
public class MstCourtType {

    // ❌ NOT PRIMARY KEY → no @GeneratedValue
    @Column(name = "court_type_id")
    private Long courtTypeId;

    // ✅ PRIMARY KEY
    @Id
    @Column(name = "court_type_guid", nullable = false)
    private UUID courtTypeGuid;

    @Column(name = "court_type_name_en", nullable = false, length = 100, unique = true)
    private String courtTypeNameEn;

    @Column(name = "court_type_code", nullable = false, length = 100)
    private String courtTypeCode;

    @Column(name = "description")
    private String description;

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
    
    /*@JsonIgnore
    @OneToMany(mappedBy = "courtType", fetch = FetchType.LAZY)
    private List<MstCourt> courts;*/

    // getters & setters
}
