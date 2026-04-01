package com.nic.lacmos.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.nic.lacmos.model.AssessmentYear;

public interface AssessmentYearRepository extends JpaRepository<AssessmentYear, String> {

	@Query(
		      value = """
		              SELECT *
		              FROM mst.assessment_year
		              WHERE is_active = true 
		              And start_year <= EXTRACT(YEAR FROM CURRENT_DATE) 
		              ORDER BY created_date DESC
		              LIMIT 5
		              """,
		      nativeQuery = true
		    )
		    List<AssessmentYear> findLast5AssessmentYears();
}
