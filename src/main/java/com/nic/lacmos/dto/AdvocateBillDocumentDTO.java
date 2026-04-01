package com.nic.lacmos.dto;

import lombok.Data;

@Data
public class AdvocateBillDocumentDTO {

	private String docsSubmissionInfoGuid;
    private String documentCode;
    private String docsNameEn;
    private String docsInfoDescription;

    private String fileName;
    private String fileBase64;

    private Boolean isMandatory;
    private Boolean isDynamic;
}
