package com.nic.lacmos.dto;

import java.util.List;

import com.nic.lacmos.model.RequestRegDocs;

import lombok.Data;

@Data
public class RegistrationDocsResponse {

	//private String registrationNumber;
    private String requestInfoGuid;
    private String assessmentYearGuid;
    private String submissionTypeGuid;
    private int totalDocuments;
    private List<RequestRegDocs> documents;

    // getters & setters
}
