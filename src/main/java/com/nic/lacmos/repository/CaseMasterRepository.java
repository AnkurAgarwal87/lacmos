package com.nic.lacmos.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.nic.lacmos.model.CaseMaster;
import com.nic.lacmos.model.DocsSelectionType;

@Repository
public interface CaseMasterRepository extends JpaRepository<CaseMaster, UUID> {
	
	/*@Query(value = """
	        select 
	            dsi.docs_submission_info_guid as docsSubmissionInfoGuid,
	            dsi.docs_code as docsCode,
	            dsi.docs_name_en as docsNameEn,
	            ay.assessment_year_description as assessmentYearDescription,
	            ay.assessment_year_guid as assessmentYearGuid,
	            rst.request_submission_type_name_en as requestSubmissionTypeNameEn,
	            rst.request_submission_type_code as requestSubmissionTypeCode,
	            rdm.submitted_type_code as submittedTypeCode
	        from lacmos.ref_docs_map rdm
	        inner join mst.docs_submission_info dsi 
	            on rdm.docs_submission_info_guid = dsi.docs_submission_info_guid
	        inner join mst.assessment_year ay 
	            on ay.assessment_year_guid = rdm.assessment_year_guid
	        inner join mst.request_submission_type rst 
	            on rst.request_submission_type_guid = rdm.request_submission_type_guid
	        where rdm.is_active = true
			  and rdm.submitted_type_code ilike 'USR'
	          and rdm.submitted_type_code ilike :submittedType
	          and ay.assessment_year_description = :assessmentYear
	          and rst.request_submission_type_code = :requestType
	        """, nativeQuery = true)
	    List<DocsSelectionType> findDocs(
	            @Param("assessmentYear") String assessmentYear,
	            @Param("requestType") String requestType
	    );*/
	
	@Query(value = """
	        select 
	            dsi.docs_submission_info_guid as docsSubmissionInfoGuid,
	            dsi.docs_code as docsCode,
	            dsi.docs_name_en as docsNameEn,
	            ay.assessment_year_description as assessmentYearDescription,
	            ay.assessment_year_guid as assessmentYearGuid,
	            rst.request_submission_type_name_en as requestSubmissionTypeNameEn,
	            rst.request_submission_type_code as requestSubmissionTypeCode,
	            rdm.submitted_type_code as submittedTypeCode
	        from lacmos.ref_docs_map rdm
	        inner join mst.docs_submission_info dsi 
	            on rdm.docs_submission_info_guid = dsi.docs_submission_info_guid
	        inner join mst.assessment_year ay 
	            on ay.assessment_year_guid = rdm.assessment_year_guid
	        inner join mst.request_submission_type rst 
	            on rst.request_submission_type_guid = rdm.request_submission_type_guid
	        where rdm.is_active = true
	          and rdm.submitted_type_code ilike :submittedType
	          and ay.assessment_year_description = :assessmentYear
	          and rst.request_submission_type_code = :requestType
	        """, nativeQuery = true)
	    List<DocsSelectionType> findDocs(
	            @Param("assessmentYear") String assessmentYear,
	            @Param("requestType") String requestType,
	            @Param("submittedType") String submittedType
	    );
	boolean existsByMrNumberIgnoreCase(String mrNumber);
	
}