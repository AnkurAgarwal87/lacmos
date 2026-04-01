package com.nic.lacmos.model;

import java.io.Serializable;

public class DocsSelectionType implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String docsSubmissionInfoGuid;
    private String docsCode;
    private String docsNameEn;

    private String assessmentYearDescription;
    private String assessmentYearGuid;

    private String requestSubmissionTypeNameEn;
    private String requestSubmissionTypeCode;

    private String submittedTypeCode;
    
    

	public DocsSelectionType(String docsSubmissionInfoGuid, String docsCode, String docsNameEn,
			String assessmentYearDescription, String assessmentYearGuid, String requestSubmissionTypeNameEn,
			String requestSubmissionTypeCode, String submittedTypeCode) {
		super();
		this.docsSubmissionInfoGuid = docsSubmissionInfoGuid;
		this.docsCode = docsCode;
		this.docsNameEn = docsNameEn;
		this.assessmentYearDescription = assessmentYearDescription;
		this.assessmentYearGuid = assessmentYearGuid;
		this.requestSubmissionTypeNameEn = requestSubmissionTypeNameEn;
		this.requestSubmissionTypeCode = requestSubmissionTypeCode;
		this.submittedTypeCode = submittedTypeCode;
	}

	public String getAssessmentYearDescription() {
		return assessmentYearDescription;
	}

	public String getAssessmentYearGuid() {
		return assessmentYearGuid;
	}

	public String getRequestSubmissionTypeNameEn() {
		return requestSubmissionTypeNameEn;
	}

	public String getRequestSubmissionTypeCode() {
		return requestSubmissionTypeCode;
	}

	public String getSubmittedTypeCode() {
		return submittedTypeCode;
	}

	public void setAssessmentYearDescription(String assessmentYearDescription) {
		this.assessmentYearDescription = assessmentYearDescription;
	}

	public void setAssessmentYearGuid(String assessmentYearGuid) {
		this.assessmentYearGuid = assessmentYearGuid;
	}

	public void setRequestSubmissionTypeNameEn(String requestSubmissionTypeNameEn) {
		this.requestSubmissionTypeNameEn = requestSubmissionTypeNameEn;
	}

	public void setRequestSubmissionTypeCode(String requestSubmissionTypeCode) {
		this.requestSubmissionTypeCode = requestSubmissionTypeCode;
	}

	public void setSubmittedTypeCode(String submittedTypeCode) {
		this.submittedTypeCode = submittedTypeCode;
	}

	public String getDocsSubmissionInfoGuid() {
		return docsSubmissionInfoGuid;
	}

	public String getDocsCode() {
		return docsCode;
	}

	public String getDocsNameEn() {
		return docsNameEn;
	}

	public void setDocsSubmissionInfoGuid(String docsSubmissionInfoGuid) {
		this.docsSubmissionInfoGuid = docsSubmissionInfoGuid;
	}

	public void setDocsCode(String docsCode) {
		this.docsCode = docsCode;
	}

	public void setDocsNameEn(String docsNameEn) {
		this.docsNameEn = docsNameEn;
	}
	   
    
}
