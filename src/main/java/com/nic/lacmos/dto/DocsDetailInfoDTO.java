package com.nic.lacmos.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true) // optional but safe
public class DocsDetailInfoDTO {

	private String fileName;
    private String docsNameEn;
    private String documentCode;
    private String docsInfoDescription;
    private String docsSubmissionInfoGuid;

    // keep these if needed
    private String docType;
    private String contentType;

}
