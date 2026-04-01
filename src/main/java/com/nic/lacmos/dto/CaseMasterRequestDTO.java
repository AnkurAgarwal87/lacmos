package com.nic.lacmos.dto;

import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class CaseMasterRequestDTO {

	private UUID caseGuid;   // if present → update
	private String caseTypeGuid;
    private String courtNameGuid;
    private String caseNumber;
    private String masterRegistrationNumber;
    private String plaintiffName;
    private String defendantName;
    private String caseYear;
    private String caseTitle;
    private String caseDescription;
    private String caseRegisteredDate;
    private String casePriority;
    private String advocateTypeGuid;
    
 // ✅ Correct mapping
    @JsonProperty("mr_entry_date")
    private String mrEntryDate;
    
    
    //private AdvocateDetailDTO advocateDetailGuid;
    private UUID advocateDetailGuid;
     

    //private List<AdvocateRequest> advocates;
    
 // 🔥 ADD THIS
	/*
	 * private List<DocumentRequest> documents;
	 * 
	 * @Data
	 * 
	 * @NoArgsConstructor
	 * 
	 * @AllArgsConstructor public static class AdvocateRequest { private UUID
	 * advocateDetailGuid; private String partyRole; }
	 * 
	 * // 🔥 DOCUMENT DTO
	 * 
	 * @Data
	 * 
	 * @NoArgsConstructor
	 * 
	 * @AllArgsConstructor public static class DocumentRequest { private String
	 * fileName; private String fileType; private String base64Data; }
	 */
}
