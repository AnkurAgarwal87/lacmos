package com.nic.lacmos.model;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "ref_court_case_type", schema = "lacmos")
public class RefCourtCaseType {

	@Id
    @Column(name = "ref_court_case_type_guid")
    private UUID refCourtCaseTypeGuid;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "court_guid", nullable = false)
    private MstCourt court;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "case_type_guid", nullable = false)
    private MstCaseType caseType;

    @Column(name = "is_active")
    private Boolean isActive;
}
