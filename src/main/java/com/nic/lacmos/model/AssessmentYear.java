package com.nic.lacmos.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Table(name = "assessment_year", schema = "mst")
public class AssessmentYear {

	@Id
    @Column(name = "assessment_year_guid",nullable = false, updatable = false)
    private String assessmentYearGuid;

    @Column(name = "assessment_year_code")
    private String assessmentYearCode;

    @Column(name = "start_year")
    private Integer startYear;

    @Column(name = "end_year")
    private Integer endYear;

    @Column(name = "is_active")
    private Boolean isActive;
}

