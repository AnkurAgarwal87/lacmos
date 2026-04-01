package com.nic.lacmos.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CaseRegistrationRequest {

	@JsonProperty("SEC_LAW_CASE_DETAIL")
	private CaseMasterRequestDTO SEC_LAW_CASE_DETAIL;
	@JsonProperty("UploadRequiredDocuments")
    private UploadRequiredDocumentsDTO UploadRequiredDocuments;
}
