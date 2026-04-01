package com.nic.lacmos.model;

//import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "mst_court", schema = "lacmos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
//@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class MstCourt {

    @Id
    @Column(name = "court_guid")
    private UUID courtNameGuid;

    @Column(name = "court_id")
    private Long courtNameId;

    @Column(name = "court_name_en", nullable = false, unique = true)
    private String courtNameEn;

    @Column(name = "court_code", nullable = false)
    private String courtCode;

    @Column(name = "court_address", nullable = false)
    private String courtAddress;

    @Column(name = "description")
    private String description;

    /*@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
        name = "court_type_guid",
        referencedColumnName = "court_type_guid"
    )
    private MstCourtType courtType;*/
    
    @Column(name = "court_type_guid")
    private UUID courtTypeGuid;

    @Column(name = "is_active")
    private Boolean isActive;

    @Column(name = "created_by")
    private String createdBy;

    @Column(name = "created_date")
    private LocalDateTime createdDate;

    @Column(name = "created_ip_addr")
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
}