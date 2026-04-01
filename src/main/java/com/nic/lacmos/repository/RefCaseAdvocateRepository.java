package com.nic.lacmos.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.nic.lacmos.dto.CaseAdvocateProjection;
import com.nic.lacmos.model.RefCaseAdvocate;

@Repository
public interface RefCaseAdvocateRepository extends JpaRepository<RefCaseAdvocate, UUID> {
	
	@Query(value = """
	        SELECT 
	            ad.advocate_name AS advocateName,
	            mtt.advocate_type_name_en AS advocateType,
	            ad.advocate_mobile_number AS advocateMobileNumber,
	            rca.party_role AS partyRole,

	            rca.case_master_guid AS caseMasterGuid,
	            lcm.case_type_guid AS caseTypeGuid,
	            lcm.court_name_guid AS courtNameGuid,

	            lcm.case_number AS caseNumber,
	            mc.court_name_en AS courtNameEn,
	            lcm.mr_number AS mrNumber,
	            lcm.petitioner AS petitioner,
	            lcm.respondent AS respondent,
	            mct.case_type_name_en AS caseTypeNameEn,
	            lcm.case_year AS caseYear,
	            lcm.case_title AS caseTitle,
	            lcm.case_description AS caseDescription,

	            lcm.filing_date AS filingDate,
	            lcm.registration_date AS registrationDate,

	            lcm.case_priority AS casePriority,
	            lcm.police_station_name AS policeStationName,
	            lcm.fir_number AS firNumber,
	            lcm.act_section_details AS actSectionDetails,
	            lcm.bench_name AS benchName,
	            lcm.assigned_judge_name AS assignedJudgeName,

	            rrd.docs_submission_info_guid AS docsSubmissionInfoGuid,
	            rrd.docs_uri AS docsUri,
	            rrd.is_drafted AS isDrafted,

	            rca.created_date AS createdDate,
	            rca.ref_case_advocate_guid AS refCaseAdvocateGuid,
	            ad.advocate_detail_guid AS advocateDetailGuid,
	            lcm.registration_number As registrationNumber,
	            lcm.status_code As caseStatus,
	            ps.process_status_description As processStatus

	        FROM lacmos.ref_case_advocate rca
	        LEFT JOIN lacmos.case_master lcm 
	            ON lcm.case_master_guid = rca.case_master_guid 
	            AND rca.is_active = true
	            
	        INNER JOIN mst.process_status ps 
	            ON lcm.status_code = ps.process_status_code     

	        JOIN lacmos.mst_court mc 
	            ON mc.court_guid = lcm.court_name_guid

	        JOIN lacmos.advocate_detail ad 
	            ON ad.advocate_detail_guid = rca.advocate_detail_guid
	            
	        JOIN lacmos.mst_advocate_type mtt 
	            ON mtt.advocate_type_guid = ad.advocate_type_guid    

	        INNER JOIN lacmos.request_reg_docs rrd 
	            ON rrd.case_master_guid = lcm.case_master_guid

	        INNER JOIN lacmos.mst_case_type mct 
	            ON mct.case_type_guid = lcm.case_type_guid

	        LEFT JOIN mst.assessment_year as1 
	            ON as1.start_year = lcm.case_year
	            
	        ORDER BY lcm.created_date DESC;    
	        """,
	        nativeQuery = true)
	    List<CaseAdvocateProjection> fetchFullCaseData();
	
	@Query(value = """
	        SELECT 
	            ad.advocate_name AS advocateName,
	            mtt.advocate_type_name_en AS advocateType,
	            ad.advocate_mobile_number AS advocateMobileNumber,
	            rca.party_role AS partyRole,

	            rca.case_master_guid AS caseMasterGuid,
	            lcm.case_type_guid AS caseTypeGuid,
	            lcm.court_name_guid AS courtNameGuid,

	            lcm.case_number AS caseNumber,
	            mc.court_name_en AS courtNameEn,
	            lcm.mr_number AS mrNumber,
	            lcm.petitioner AS petitioner,
	            lcm.respondent AS respondent,
	            mct.case_type_name_en AS caseTypeNameEn,
	            lcm.case_year AS caseYear,
	            lcm.case_title AS caseTitle,
	            lcm.case_description AS caseDescription,

	            lcm.filing_date AS filingDate,
	            lcm.registration_date AS registrationDate,

	            lcm.case_priority AS casePriority,
	            lcm.police_station_name AS policeStationName,
	            lcm.fir_number AS firNumber,
	            lcm.act_section_details AS actSectionDetails,
	            lcm.bench_name AS benchName,
	            lcm.assigned_judge_name AS assignedJudgeName,

	            rrd.docs_submission_info_guid AS docsSubmissionInfoGuid,
	            rrd.docs_uri AS docsUri,
	            rrd.is_drafted AS isDrafted,

	            rca.created_date AS createdDate,
	            rca.ref_case_advocate_guid AS refCaseAdvocateGuid,
	            ad.advocate_detail_guid AS advocateDetailGuid,
	            lcm.registration_number As registrationNumber,
	            lcm.status_code As caseStatus,
	            ps.process_status_description As processStatus

	        FROM lacmos.ref_case_advocate rca
	        LEFT JOIN lacmos.case_master lcm 
	            ON lcm.case_master_guid = rca.case_master_guid 
	            AND rca.is_active = true
	            
	        INNER JOIN mst.process_status ps 
	            ON lcm.status_code = ps.process_status_code     

	        JOIN lacmos.mst_court mc 
	            ON mc.court_guid = lcm.court_name_guid

	        JOIN lacmos.advocate_detail ad 
	            ON ad.advocate_detail_guid = rca.advocate_detail_guid
	            
	        JOIN lacmos.mst_advocate_type mtt 
	            ON mtt.advocate_type_guid = ad.advocate_type_guid    

	        LEFT JOIN lacmos.request_reg_docs rrd 
	            ON rrd.case_master_guid = lcm.case_master_guid

	        INNER JOIN lacmos.mst_case_type mct 
	            ON mct.case_type_guid = lcm.case_type_guid

	        LEFT JOIN mst.assessment_year as1 
	            ON as1.start_year = lcm.case_year

	        WHERE ad.advocate_detail_guid = :advocateGuid
	        
	        ORDER BY lcm.created_date DESC;
	        """,
	        nativeQuery = true)
	List<CaseAdvocateProjection> fetchFullCaseDataByAdvocateGuid(
	        @Param("advocateGuid") UUID advocateGuid);	
		
		
	@Query(value = """
	        SELECT DISTINCT ON (lcm.case_master_guid)
	            ad.advocate_name AS advocateName,
	            mtt.advocate_type_name_en AS advocateType,
	            mtt.advocate_type_guid AS advocateTypeGuid,
	            ad.advocate_mobile_number AS advocateMobileNumber,
	            rca.party_role AS partyRole,
	            rca.case_master_guid AS caseMasterGuid,
	            lcm.case_type_guid AS caseTypeGuid,
	            lcm.mr_entry_date AS mrEntryDate,
	            lcm.court_name_guid AS courtNameGuid,
	            lcm.case_number AS caseNumber,
	            mc.court_name_en AS courtNameEn,
	            mc.court_type_guid AS courtTypeGuid,
	            lcm.mr_number AS mrNumber,
	            lcm.petitioner AS petitioner,
	            lcm.respondent AS respondent,
	            mct.case_type_name_en AS caseTypeNameEn,
	            lcm.case_year AS caseYear,
	            lcm.case_title AS caseTitle,
	            lcm.case_description AS caseDescription,
	            lcm.filing_date AS filingDate,
	            lcm.registration_date AS registrationDate,
	            lcm.case_priority AS casePriority,
	            lcm.police_station_name AS policeStationName,
	            lcm.fir_number AS firNumber,
	            lcm.act_section_details AS actSectionDetails,
	            lcm.bench_name AS benchName,
	            lcm.assigned_judge_name AS assignedJudgeName,
	            rrd.docs_submission_info_guid AS docsSubmissionInfoGuid,
	            rrd.docs_uri AS docsUri,
	            rrd.is_drafted AS isDrafted,
	            rca.created_date AS createdDate,
	            rca.ref_case_advocate_guid AS refCaseAdvocateGuid,
	            ad.advocate_detail_guid AS advocateDetailGuid,
	            lcm.registration_number As registrationNumber
	        FROM lacmos.ref_case_advocate rca
	        LEFT JOIN lacmos.case_master lcm 
	            ON lcm.case_master_guid = rca.case_master_guid 
	            AND rca.is_active = TRUE
	        JOIN lacmos.mst_court mc 
	            ON mc.court_guid = lcm.court_name_guid
	        JOIN lacmos.advocate_detail ad 
	            ON ad.advocate_detail_guid = rca.advocate_detail_guid
	        JOIN lacmos.mst_advocate_type mtt 
	            ON mtt.advocate_type_guid = ad.advocate_type_guid
	        LEFT JOIN lacmos.request_reg_docs rrd 
	            ON rrd.case_master_guid = lcm.case_master_guid
	        INNER JOIN lacmos.mst_case_type mct 
	            ON mct.case_type_guid = lcm.case_type_guid
	        LEFT JOIN mst.assessment_year as1 
	            ON as1.start_year = lcm.case_year
	        WHERE lcm.case_master_guid = :caseMasterGuid
	        """, nativeQuery = true)
	    List<CaseAdvocateProjection> findCaseDetailsByCaseMasterGuid(
	            @Param("caseMasterGuid") UUID caseMasterGuid
	    );
	
	RefCaseAdvocate findByCaseMasterGuid(UUID caseGuid);
	
	
}
