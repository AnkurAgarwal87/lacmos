package com.nic.lacmos.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public interface CaseAdvocateProjection {

	String getAdvocateName();
	String getAdvocateType();
	UUID getAdvocateTypeGuid();
    String getAdvocateMobileNumber();
    String getPartyRole();

    UUID getCaseMasterGuid();
    UUID getCaseTypeGuid();
    UUID getCourtNameGuid();
    UUID getCourtTypeGuid();
    String getCaseNumber();
    String getMrEntryDate();
    String getCourtNameEn();
    String getMrNumber();
    String getPetitioner();
    String getRespondent();
    String getCaseTypeNameEn();
    String getCaseYear();
    String getCaseTitle();
    String getCaseDescription();

    java.time.LocalDate getFilingDate();
    java.time.LocalDate getRegistrationDate();

    String getCasePriority();
    String getPoliceStationName();
    String getFirNumber();
    String getActSectionDetails();
    String getBenchName();
    String getAssignedJudgeName();

    UUID getDocsSubmissionInfoGuid();
    String getDocsUri();
    Boolean getIsDrafted();

    LocalDateTime getCreatedDate();
    UUID getRefCaseAdvocateGuid();
    UUID getAdvocateDetailGuid();
    String getRegistrationNumber();
    String getCaseStatus();
    String getProcessStatus();
}
