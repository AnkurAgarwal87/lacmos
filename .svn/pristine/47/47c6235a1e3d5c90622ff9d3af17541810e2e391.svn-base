package com.nic.lacmos.controller;

import java.io.IOException;
import java.util.Base64;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.nic.lacmos.constant.AppConstant;
import com.nic.lacmos.dto.ApiResponse;
import com.nic.lacmos.dto.CaseAdvocateProjection;
import com.nic.lacmos.dto.CaseMasterRequestDTO;
import com.nic.lacmos.dto.CaseRegistrationRequest;
import com.nic.lacmos.dto.CaseTypeResponseDTO;
import com.nic.lacmos.dto.DocumentDTO;
import com.nic.lacmos.dto.FetchDocumentResponseDTO;
import com.nic.lacmos.dto.FormSubmitParam;
import com.nic.lacmos.dto.RegistrationDocsResponse;
import com.nic.lacmos.dto.UserDetails;
import com.nic.lacmos.model.AssessmentYear;
import com.nic.lacmos.model.DocsSelectionType;
import com.nic.lacmos.service.AssessmentYearService;
import com.nic.lacmos.service.CaseAdvocateService;
import com.nic.lacmos.service.CaseMasterService;
import com.nic.lacmos.service.CourtCaseTypeService;
import com.nic.lacmos.service.DocsSelectionTypeService;
import com.nic.lacmos.service.DocumentService;
import com.nic.lacmos.service.SwagamService;
import com.nic.lacmos.service.TokenService;
import com.nic.lacmos.util.JacksonJSONUtil;
import com.nic.lacmos.util.LawUtility;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/cases")
public class CaseMasterController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CaseMasterController.class);
	
    @Autowired
    private CaseMasterService caseMasterService;
        
    @Autowired
    private DocumentService documentService;
    
    @Autowired
    private DocsSelectionTypeService docsSelectionTypeService;
    
    @Autowired
    private AssessmentYearService assessmentYearService;
    
    @Autowired
    private CourtCaseTypeService courtCaseTypeService;
    
    @Autowired
    private CaseAdvocateService caseAdvocateService;
    
    @Autowired
    private SwagamService swagamService;
  
	@PostMapping("/register")
	public ResponseEntity<ApiResponse> registerCase(@RequestHeader("Authorization") String token,
			@RequestBody FormSubmitParam param) {

		// ----- Case details -----
		try {
			String data = param.getFormParam().getData();
			CaseRegistrationRequest request = JacksonJSONUtil.convertJsonToObject(data, CaseRegistrationRequest.class);

			CaseMasterRequestDTO caseDetail = request.getSEC_LAW_CASE_DETAIL();
			LOGGER.info("Case request Detail: {}", request.getSEC_LAW_CASE_DETAIL());
			String docId = null;

			// ----- Documents -----
			List<DocumentDTO> documents = request.getUploadRequiredDocuments().getDocuments();
			try {
				docId = documentService.uploadBase64Document(documents, token.substring(7));
				LOGGER.info("docId is : {}", docId);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			caseMasterService.saveCase(caseDetail, documents, docId);
			ApiResponse<String> response = new ApiResponse<>(true, "Case registered successfully", docId);

			return ResponseEntity.ok(response);
		} catch (Exception e) {

			LOGGER.error("Error while registering case", e);

			ApiResponse<String> response = new ApiResponse<>(false, "Case registration failed", null);

			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
		}

        //return ResponseEntity.ok("Case registered successfully");
    }
    
	@GetMapping(value = "/findDocSelectionType/{type}")
	public List<DocsSelectionType> getDocSelectionType(@PathVariable("type") String type) throws IOException {

		LOGGER.info("type is : {}", type);
		return docsSelectionTypeService.getDocsSelection(type, null);

	}
    
	@GetMapping("/fetch/{docId}")
	public FetchDocumentResponseDTO fetch(@PathVariable String docId, @RequestHeader("Authorization") String token) {

		token = token.replace("Bearer ", ""); // clean token

		return documentService.fetchDocument(docId, token);
	}
	
	@GetMapping("/assessment-years")
	public List<AssessmentYear> getRecentAssessmentYears() {
		List<AssessmentYear> last5Created = assessmentYearService.getLast5Created();
		return last5Created;
	}
	
	@GetMapping("/{courtGuid}/case-types")
    public ResponseEntity<List<CaseTypeResponseDTO>> getCaseTypes(
            @PathVariable UUID courtGuid) {

		List<CaseTypeResponseDTO> caseTypesByCourt = courtCaseTypeService.getCaseTypesByCourt(courtGuid);
		
        return ResponseEntity.ok(caseTypesByCourt);
    }
	
	//Get all law cases list for dashboard
	
	@GetMapping("/full-details")
	public ResponseEntity<?> getAllCases(@RequestHeader("Authorization") String token)
			throws JsonMappingException, JsonProcessingException {

		LOGGER.info("Received request for full case details");
		
		UserDetails userDetails = swagamService.getUserByCred(token);
		
		//UserDetails userDetails = LawUtility.getUserDetailsFromJwt(token);
		String userGuid = userDetails.getUserGuid();
		String roleCode = userDetails.getRoleCode();

		LOGGER.info("User GUID: {}, Role Code: {}", userGuid, roleCode);
		UUID uuid = UUID.fromString(userGuid);

		List<CaseAdvocateProjection> allCaseDetails;
		if (AppConstant.ROLE_CODE.equalsIgnoreCase(roleCode)) {
			LOGGER.info("Fetching all case details (Admin access)");
			allCaseDetails = caseAdvocateService.getAllCaseDetails();
		} else {
			LOGGER.info("Fetching case details for user: {}", uuid);
			allCaseDetails = caseAdvocateService.getAllCaseDetailsByUserGuid(uuid);
		}

		LOGGER.info("Total cases fetched: {}", allCaseDetails != null ? allCaseDetails.size() : 0);

		return ResponseEntity.ok(allCaseDetails);
	}
	
	//Get single law cases on the basis of case id.
	//Get case data for view purpose.
		
	@GetMapping("/registration/{caseId}")
    public ResponseEntity<?> getSingleCase(@PathVariable UUID caseId) {
		
		CaseAdvocateProjection singleCaseDetails = caseAdvocateService.getSingleCaseDetails(caseId);
		
        return ResponseEntity.ok(singleCaseDetails);
    }
	//fetch document data on the basis of case_master_guid
	
	@GetMapping("/docs/{caseGuid}")
    public RegistrationDocsResponse getUploadedDocs(@PathVariable UUID caseGuid,@RequestHeader("authorization") String token) {

		LOGGER.info("case guid is {},"+caseGuid);
        return documentService.getDocsByCaseMasterGuid(caseGuid,token.substring(7));
        
}
	
	@GetMapping("/check-mr/{mrNumber}")
	public ResponseEntity<?> checkMrNumber(@PathVariable String mrNumber) {

	    boolean exists = caseMasterService.isMrNumberExists(mrNumber);

	    return ResponseEntity.ok(Map.of(
	            "mrNumber", mrNumber,
	            "exists", exists
	    ));
	}

    
    
}