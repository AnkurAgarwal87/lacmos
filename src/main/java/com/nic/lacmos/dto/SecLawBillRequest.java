package com.nic.lacmos.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class SecLawBillRequest {

	//private SecLawCaseDispatchDetailDTO SEC_LAW_CASE_DISPATCH_DETAIL;

    //private AdvocateBillDocumentsDTO AdvocateBillDocuments;
	
	/*@JsonProperty("SEC_LAW_CASE_DISPATCH_DETAIL")
    private SecLawCaseDispatchDetailDTO secLawCaseDispatchDetail;*/

    
	@JsonProperty("BILL_DETAILS")
    private BillDetailsDTO billDetails;
	@JsonProperty("BANK_DETAILS")
    private BankDetailsDTO bankDetails;
	@JsonProperty("BILL_SUMMARY")
    private BillSummaryDTO billSummary;
    
    @JsonProperty("UploadBillDocuments")
    private AdvocateBillDocumentsDTO advocateBillDocuments;
    
    @JsonProperty("CASE_DETAIL")
    private CaseAdvocateDTO caseDetails;
    @JsonProperty("HEARING_DETAILS")
    private HearingDetailsDTO hearingDetails;
    
}
