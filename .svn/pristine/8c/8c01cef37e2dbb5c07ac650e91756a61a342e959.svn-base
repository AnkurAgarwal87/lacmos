package com.nic.lacmos.model;

import java.time.LocalDateTime;
import java.util.UUID;

import org.hibernate.annotations.Type;

import com.vladmihalcea.hibernate.type.json.JsonBinaryType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "request_reg_docs", schema = "lacmos")
public class RequestRegDocs {

	@Id
	@Column(name = "request_docs_guid", nullable = false, updatable = false)
	private UUID requestDocsGuid;

    @Column(name = "request_docs_id", insertable = false, updatable = false)
    private Long requestDocsId;

    @Column(name = "case_master_guid")
    private UUID caseMasterGuid;

    @Column(name = "request_info_guid")
    private UUID requestInfoGuid;

    @Column(name = "docs_submission_info_guid", length = 36)
    private String docsSubmissionInfoGuid;

    @Column(name = "docs_uri")
    private String docsUri;

    @Type(JsonBinaryType.class)
    @Column(name = "docs_detail_info_json", columnDefinition = "jsonb")
    private String docsDetailInfoJson;

    @Column(name = "is_drafted", nullable = false)
    private Boolean isDrafted = false;

    @Column(name = "last_drafted_date")
    private LocalDateTime lastDraftedDate;

    @Column(name = "is_submitted", nullable = false)
    private Boolean isSubmitted = false;

    @Column(name = "submitted_date")
    private LocalDateTime submittedDate;

    @Column(name = "submitted_by_guid", length = 36)
    private String submittedByGuid;

    @Column(name = "is_docs_info_digitally_signed")
    private Boolean isDocsInfoDigitallySigned;

    @Column(name = "docs_info_signed_data")
    private String docsInfoSignedData;

    @Column(name = "is_active")
    private Boolean isActive;

    @Column(name = "created_by", nullable = false)
    private String createdBy;

    @Column(name = "created_date", nullable = false)
    private LocalDateTime createdDate = LocalDateTime.now();

    @Column(name = "created_ip_addr", nullable = false)
    private String createdIpAddr;

    @Column(name = "created_mac_addr")
    private String createdMacAddr;

    @Column(name = "creator_remarks")
    private String creatorRemarks;

    @Column(name = "created_uri")
    private String createdUri;

    @Column(name = "modified_by")
    private String modifiedBy;

    @Column(name = "modified_date")
    private LocalDateTime modifiedDate;

    @Column(name = "modified_ip_addr")
    private String modifiedIpAddr;

    @Column(name = "modified_mac_addr")
    private String modifiedMacAddr;

    @Column(name = "modifier_remarks")
    private String modifierRemarks;

    @Column(name = "modified_uri")
    private String modifiedUri;

    @Column(name = "mongo_doc_id")
    private String mongoDocId;
}

