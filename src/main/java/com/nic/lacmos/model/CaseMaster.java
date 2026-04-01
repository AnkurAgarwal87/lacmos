package com.nic.lacmos.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "case_master", schema = "lacmos")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CaseMaster {

    @Id
    @Column(name = "case_master_guid")
    private UUID caseMasterGuid;

    @Column(name = "case_type_guid", nullable = false)
    private UUID caseTypeGuid;

    @Column(name = "court_type_guid", nullable = false)
    private UUID courtTypeGuid;

    @Column(name = "court_name_guid", nullable = false)
    private UUID courtNameGuid;

    @Column(name = "case_number")
    private String caseNumber;

    @Column(name = "mr_number")
    private String mrNumber;

    @Column(name = "petitioner")
    private String petitioner;

    @Column(name = "respondent")
    private String respondent;

    @Column(name = "case_year", nullable = false)
    private Integer caseYear;

    @Column(name = "case_title", nullable = false)
    private String caseTitle;

    @Column(name = "case_description")
    private String caseDescription;

    @Column(name = "filing_date", nullable = false)
    private LocalDate filingDate;

    @Column(name = "registration_date")
    private LocalDateTime registrationDate;
    
    @Column(name = "mr_entry_date")
    private LocalDateTime mr_entry_date;

    @Column(name = "case_priority")
    private String casePriority;
    
    /*@Column(name = "doc_id")
    private String docId;*/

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
    
    @Column(name = "registration_number")
    private String registrationNumber;
    
    @Column(name = "status_code")
    private String statusCode;
    
}