package com.nic.lacmos.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Data;

@Data
public class CaseAdvocateDTO {

	private String advocateMobileNumber;
    private String registrationNumber;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate registrationDate;

    private UUID refCaseAdvocateGuid;
    private String caseTypeNameEn;
    private String courtNameEn;
    private String partyRole;
    private Boolean isDrafted;
    private String docsUri;
    private UUID caseMasterGuid;
    private UUID docsSubmissionInfoGuid;
    private UUID advocateDetailGuid;
    private String advocateName;
    private UUID caseTypeGuid;
    private UUID courtNameGuid;
    private String caseNumber;
    private String casePriority;
    private String caseYear;
    private String caseTitle;
    private String caseDescription;
    private String mrNumber;
    private String respondent;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate filingDate;

    private String petitioner;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSSSS")
    private LocalDateTime createdDate;

    private String advocateType;
    private String firNumber;
    private String benchName;
    private String processStatus;
    private String caseStatus;
    private String assignedJudgeName;
    private String policeStationName;
    private String actSectionDetails;

    // ✅ Default Constructor (MANDATORY for Jackson)
    public CaseAdvocateDTO() {
    }

    // ✅ Getters and Setters
}
