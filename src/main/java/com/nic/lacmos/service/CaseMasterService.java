package com.nic.lacmos.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.nic.lacmos.constant.AppConstant;
import com.nic.lacmos.dto.AdvocateDetailDTO;
import com.nic.lacmos.dto.CaseMasterRequestDTO;
import com.nic.lacmos.dto.CaseMasterResponseDTO;
import com.nic.lacmos.dto.DocumentDTO;
import com.nic.lacmos.dto.IgnoreFileBase64Mixin;
import com.nic.lacmos.model.AdvocateDetail;
import com.nic.lacmos.model.CaseMaster;
import com.nic.lacmos.model.RefCaseAdvocate;
import com.nic.lacmos.model.RequestRegDocs;
import com.nic.lacmos.repository.CaseMasterRepository;
import com.nic.lacmos.repository.RefCaseAdvocateRepository;
import com.nic.lacmos.repository.RequestRegDocsRepository;
import com.nic.lacmos.util.RandomNumberGenerator;

//import jakarta.transaction.Transactional;

@Service
public class CaseMasterService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CaseMasterService.class);

	@Autowired
	private CaseMasterRepository caseMasterRepo;

	@Autowired
	private RefCaseAdvocateRepository advocateRepo;

	@Autowired
	private RequestRegDocsRepository requestRegDocsRepository;

	@Autowired
	private AdvocateDetailService advocateService;

	/*
	 * @Transactional public UUID saveCase(CaseMasterRequestDTO dto,
	 * List<DocumentDTO> documents, String docId) {
	 * 
	 * // UUID caseGuid = UUID.randomUUID(); UUID caseGuid; CaseMaster caseMaster;
	 * // AdvocateDetailDTO advocateDTO = dto.getAdvocateDetailGuid(); UUID
	 * advocateDetailGuid = dto.getAdvocateDetailGuid(); boolean isNewCase =
	 * (dto.getCaseGuid() == null); // String advocateDetailGuidStrig =
	 * advocateDTO.getAdvocateDetailGuid(); // UUID advocateDetailGuid =
	 * UUID.fromString(advocateDetailGuidStrig); AdvocateDetail advocateDetail =
	 * advocateService.getAdvocateByAdvocateDetail(advocateDetailGuid);
	 * 
	 * if (dto.getCaseGuid() != null) { // UPDATE caseGuid = dto.getCaseGuid();
	 * 
	 * caseMaster = caseMasterRepo.findById(caseGuid).orElseThrow(() -> new
	 * RuntimeException("Case not found"));
	 * 
	 * // caseMaster.setModifiedBy("Advocate"); //
	 * caseMaster.setModifiedDate(LocalDateTime.now()); }
	 * 
	 * else { // ---------- Save Case Master ---------- caseGuid =
	 * UUID.randomUUID(); caseMaster = new CaseMaster();
	 * caseMaster.setCaseMasterGuid(caseGuid);
	 * 
	 * caseMaster.setCreatedBy("Advocate");
	 * caseMaster.setCreatedDate(LocalDateTime.now());
	 * caseMaster.setCreatedIpAddr("120"); caseMaster.setCreatedUri("/doc"); String
	 * registrationNumber = RandomNumberGenerator.randomNumber();
	 * caseMaster.setRegistrationNumber(registrationNumber); }
	 * 
	 * caseMaster.setCaseTypeGuid(UUID.fromString(dto.getCaseTypeGuid()));
	 * caseMaster.setCourtNameGuid(UUID.fromString(dto.getCourtNameGuid()));
	 * 
	 * caseMaster.setCaseNumber(dto.getCaseNumber());
	 * caseMaster.setMrNumber(dto.getMasterRegistrationNumber());
	 * 
	 * caseMaster.setPetitioner(dto.getPlaintiffName());
	 * caseMaster.setRespondent(dto.getDefendantName());
	 * 
	 * // caseMaster.setCaseYear(Integer.parseInt(dto.getCaseYear())); Integer
	 * caseYear = null;
	 * 
	 * if (dto.getCaseYear() != null && !dto.getCaseYear().isEmpty()) { caseYear =
	 * Integer.parseInt(dto.getCaseYear()); } caseMaster.setCaseYear(caseYear);
	 * caseMaster.setCaseTitle(dto.getCaseTitle());
	 * caseMaster.setCaseDescription(dto.getCaseDescription());
	 * 
	 * caseMaster.setRegistrationDate(LocalDateTime.now());
	 * caseMaster.setCasePriority(dto.getCasePriority());
	 * 
	 * LOGGER.info("mr_entry_date={}", dto.getMrEntryDate());
	 * LOGGER.info("caseRegisteredDate={}", dto.getCaseRegisteredDate());
	 * 
	 * // MR Entry Date if (dto.getMrEntryDate() != null &&
	 * !dto.getMrEntryDate().isBlank()) { LocalDate mrDate =
	 * LocalDate.parse(dto.getMrEntryDate());
	 * caseMaster.setMr_entry_date(mrDate.atStartOfDay()); } else {
	 * caseMaster.setMr_entry_date(null); }
	 * 
	 * // Case Registration Date if (dto.getCaseRegisteredDate() != null &&
	 * !dto.getCaseRegisteredDate().isBlank()) { LocalDate regDate =
	 * LocalDate.parse(dto.getCaseRegisteredDate());
	 * caseMaster.setRegistrationDate(regDate.atStartOfDay()); } else {
	 * caseMaster.setRegistrationDate(null); } //
	 * caseMaster.setMr_entry_date(dto.getMr_entry_date()); //
	 * caseMaster.setDocId(docId);
	 * 
	 * caseMaster.setStatusCode( (dto.getCaseNumber() != null &&
	 * !dto.getCaseNumber().trim().isEmpty()) ? AppConstant.CASE_SUBMITTED :
	 * AppConstant.CASE_DRAFTED);
	 * 
	 * caseMasterRepo.save(caseMaster);
	 * 
	 * // ------------------------- // 2️⃣ Save REF_CASE_ADVOCATE //
	 * -------------------------
	 * 
	 * // Detect advocate change boolean advocateChanged = false;
	 * 
	 * RefCaseAdvocate existingRef = advocateRepo.findByCaseMasterGuid(caseGuid); //
	 * if (existingRef != null) { if (!isNewCase && existingRef != null) {
	 * 
	 * UUID oldAdvocate = existingRef.getAdvocateDetailGuid(); UUID newAdvocate =
	 * advocateDetail.getAdvocateDetailGuid(); advocateChanged =
	 * !oldAdvocate.equals(newAdvocate); if (advocateChanged) {
	 * LOGGER.info("Advocate changed for case {}", caseGuid); } // UPDATE
	 * existingRef.setAdvocateDetailGuid(advocateDetail.getAdvocateDetailGuid()); //
	 * existingRef.setModifiedBy("SYSTEM"); //
	 * existingRef.setModifiedDate(LocalDateTime.now());
	 * 
	 * advocateRepo.save(existingRef); } else {
	 * 
	 * if (advocateDetail != null && advocateDetail.getAdvocateDetailGuid() != null)
	 * {
	 * 
	 * // RefCaseAdvocate ref = new RefCaseAdvocate(); // INSERT RefCaseAdvocate ref
	 * = new RefCaseAdvocate(); ref.setRefCaseAdvocateGuid(UUID.randomUUID());
	 * ref.setCaseMasterGuid(caseGuid);
	 * ref.setAdvocateDetailGuid(advocateDetail.getAdvocateDetailGuid());
	 * 
	 * // Optional ref.setPartyRole("PETITIONER"); // or RESPONDENT / BOTH
	 * 
	 * ref.setIsActive(true); ref.setCreatedBy("SYSTEM");
	 * ref.setCreatedDate(LocalDateTime.now()); ref.setCreatedIpAddr("127.0.0.1");
	 * ref.setCreatedUri("/api/case/save");
	 * 
	 * advocateRepo.save(ref); } }
	 * 
	 * // ---------- Save Documents ---------- ObjectMapper objectMapper = new
	 * ObjectMapper(); objectMapper.addMixIn(DocumentDTO.class,
	 * IgnoreFileBase64Mixin.class);
	 * 
	 * if (advocateChanged) { List<RequestRegDocs> oldDocs =
	 * requestRegDocsRepository .findByCaseMasterGuidAndIsActiveTrue(caseGuid);
	 * 
	 * for (RequestRegDocs doc : oldDocs) { doc.setIsActive(false);
	 * doc.setModifiedBy("Advocate"); doc.setModifiedDate(LocalDateTime.now());
	 * requestRegDocsRepository.save(doc); }
	 * 
	 * LOGGER.info("All old documents deactivated for case {}", caseGuid); }
	 * 
	 * if (isNewCase || advocateChanged) {
	 * 
	 * for (DocumentDTO doc : documents) {
	 * 
	 * RequestRegDocs req = new RequestRegDocs();
	 * 
	 * req.setRequestDocsGuid(UUID.randomUUID()); req.setCaseMasterGuid(caseGuid);
	 * req.setDocsSubmissionInfoGuid(doc.getDocsSubmissionInfoGuid());
	 * req.setDocsUri(doc.getFileName()); req.setMongoDocId(docId);
	 * 
	 * try { req.setDocsDetailInfoJson(objectMapper.writeValueAsString(doc)); }
	 * catch (JsonProcessingException e) { throw new
	 * RuntimeException("Failed to convert document to JSON", e); }
	 * 
	 * // ----- Mandatory DB fields ----- req.setIsDrafted(false);
	 * req.setIsSubmitted(false); req.setIsActive(true);
	 * 
	 * req.setCreatedBy("Advocate"); req.setCreatedDate(LocalDateTime.now());
	 * req.setCreatedIpAddr("120");
	 * 
	 * requestRegDocsRepository.save(req); }
	 * 
	 * } else { LOGGER.info("Documents NOT updated (advocate not changed)."); }
	 * 
	 * return caseGuid; }
	 */
	
	
	@Transactional
	public UUID saveCase(CaseMasterRequestDTO dto, List<DocumentDTO> documents, String docId) {

	    boolean isNewCase = (dto.getCaseGuid() == null);
	    UUID caseGuid;
	    CaseMaster caseMaster;

	    // --------------------------
	    // 1️⃣ Handle CaseMaster
	    // --------------------------
	    if (isNewCase) {
	        caseGuid = UUID.randomUUID();
	        caseMaster = new CaseMaster();
	        caseMaster.setCaseMasterGuid(caseGuid);
	        caseMaster.setCreatedBy("Advocate");
	        caseMaster.setCreatedDate(LocalDateTime.now());
	        caseMaster.setCreatedIpAddr("120");
	        caseMaster.setCreatedUri("/doc");
	        caseMaster.setRegistrationNumber(RandomNumberGenerator.randomNumber());
	    } else {
	        caseGuid = dto.getCaseGuid();
	        caseMaster = caseMasterRepo.findById(caseGuid)
	            .orElseThrow(() -> new RuntimeException("Case not found"));
	    }

	    // Common updates
	    caseMaster.setCaseTypeGuid(UUID.fromString(dto.getCaseTypeGuid()));
	    caseMaster.setCourtNameGuid(UUID.fromString(dto.getCourtNameGuid()));
	    caseMaster.setCaseNumber(dto.getCaseNumber());
	    caseMaster.setMrNumber(dto.getMasterRegistrationNumber());
	    caseMaster.setPetitioner(dto.getPlaintiffName());
	    caseMaster.setRespondent(dto.getDefendantName());
	    caseMaster.setCaseYear(dto.getCaseYear() != null && !dto.getCaseYear().isEmpty()
	            ? Integer.parseInt(dto.getCaseYear()) : null);
	    caseMaster.setCaseTitle(dto.getCaseTitle());
	    caseMaster.setCaseDescription(dto.getCaseDescription());
	    caseMaster.setCasePriority(dto.getCasePriority());

	    // MR Entry Date
	    if (dto.getMrEntryDate() != null && !dto.getMrEntryDate().isBlank()) {
	        caseMaster.setMr_entry_date(LocalDate.parse(dto.getMrEntryDate()).atStartOfDay());
	    } else {
	        caseMaster.setMr_entry_date(null);
	    }

	    // Registration Date
	    if (dto.getCaseRegisteredDate() != null && !dto.getCaseRegisteredDate().isBlank()) {
	        caseMaster.setRegistrationDate(LocalDate.parse(dto.getCaseRegisteredDate()).atStartOfDay());
	    } else if (isNewCase) {
	        caseMaster.setRegistrationDate(LocalDateTime.now());
	    }

	    // Status Code
	    caseMaster.setStatusCode((dto.getCaseNumber() != null && !dto.getCaseNumber().trim().isEmpty())
	            ? AppConstant.CASE_SUBMITTED
	            : AppConstant.CASE_DRAFTED);

	    caseMasterRepo.save(caseMaster);

	    // --------------------------
	    // 2️⃣ Handle Advocate
	    // --------------------------
	    UUID advocateDetailGuid = dto.getAdvocateDetailGuid();
	    AdvocateDetail advocateDetail = advocateService.getAdvocateByAdvocateDetail(advocateDetailGuid);
	    boolean advocateChanged = false;

	    RefCaseAdvocate existingRef = advocateRepo.findByCaseMasterGuid(caseGuid);

	    if (!isNewCase && existingRef != null) {
	        advocateChanged = !Objects.equals(existingRef.getAdvocateDetailGuid(), advocateDetail.getAdvocateDetailGuid());
	        if (advocateChanged) {
	            LOGGER.info("Advocate changed for case {}", caseGuid);
	            existingRef.setAdvocateDetailGuid(advocateDetail.getAdvocateDetailGuid());
	            advocateRepo.save(existingRef);
	        }
	    } else if (advocateDetail != null && advocateDetail.getAdvocateDetailGuid() != null) {
	        // New advocate reference
	        RefCaseAdvocate ref = new RefCaseAdvocate();
	        ref.setRefCaseAdvocateGuid(UUID.randomUUID());
	        ref.setCaseMasterGuid(caseGuid);
	        ref.setAdvocateDetailGuid(advocateDetail.getAdvocateDetailGuid());
	        ref.setPartyRole("PETITIONER"); // Optional
	        ref.setIsActive(true);
	        ref.setCreatedBy("SYSTEM");
	        ref.setCreatedDate(LocalDateTime.now());
	        ref.setCreatedIpAddr("127.0.0.1");
	        ref.setCreatedUri("/api/case/save");
	        advocateRepo.save(ref);
	    }

	    // --------------------------
	    // 3️⃣ Handle Documents
	    // --------------------------
	    ObjectMapper objectMapper = new ObjectMapper();
	    objectMapper.addMixIn(DocumentDTO.class, IgnoreFileBase64Mixin.class);

	    boolean uploadDocuments = isNewCase || (advocateChanged && documents != null && !documents.isEmpty());

	    if (uploadDocuments) {

	        if (advocateChanged && !isNewCase) {
	            // Deactivate old documents before saving new ones
	            List<RequestRegDocs> oldDocs = requestRegDocsRepository
	                    .findByCaseMasterGuidAndIsActiveTrue(caseGuid);

	            oldDocs.forEach(doc -> {
	                doc.setIsActive(false);
	                doc.setModifiedBy("Advocate");
	                doc.setModifiedDate(LocalDateTime.now());
	            });
	            requestRegDocsRepository.saveAll(oldDocs);
	            LOGGER.info("All old documents deactivated for case {}", caseGuid);
	        }

	        // Save new documents
	        for (DocumentDTO doc : documents) {
	            RequestRegDocs newDoc = new RequestRegDocs();
	            newDoc.setRequestDocsGuid(UUID.randomUUID());
	            newDoc.setCaseMasterGuid(caseGuid);
	            newDoc.setDocsSubmissionInfoGuid(doc.getDocsSubmissionInfoGuid());
	            newDoc.setDocsUri(doc.getFileName());
	            newDoc.setMongoDocId(docId);
	            newDoc.setIsDrafted(false);
	            newDoc.setIsSubmitted(false);
	            newDoc.setIsActive(true);
	            newDoc.setCreatedBy("Advocate");
	            newDoc.setCreatedDate(LocalDateTime.now());
	            newDoc.setCreatedIpAddr("120");

	            try {
	                newDoc.setDocsDetailInfoJson(objectMapper.writeValueAsString(doc));
	            } catch (JsonProcessingException e) {
	                throw new RuntimeException("Failed to convert document to JSON", e);
	            }

	            requestRegDocsRepository.save(newDoc);
	        }
	    } else {
	        LOGGER.info("Documents NOT updated (advocate not changed or no new documents uploaded).");
	    }

	    return caseGuid;
	}

	public List<CaseMasterResponseDTO> fetchAllCases() {

		return caseMasterRepo.findAll().stream().map(caseMaster -> {
			CaseMasterResponseDTO dto = new CaseMasterResponseDTO();

			// dto.setCaseMasterGuid(caseMaster.getCaseMasterGuid());
			// dto.setCaseTypeGuid(caseMaster.getCaseTypeGuid());
			// dto.setCourtTypeGuid(caseMaster.getCourtTypeGuid());
			// dto.setCourtNameGuid(caseMaster.getCourtNameGuid());

			dto.setCaseNumber(caseMaster.getCaseNumber());
			dto.setMrNumber(caseMaster.getMrNumber());
			dto.setPetitioner(caseMaster.getPetitioner());
			dto.setRespondent(caseMaster.getRespondent());

			// dto.setCaseYear(caseMaster.getCaseYear());
			dto.setCaseTitle(caseMaster.getCaseTitle());
			dto.setCaseDescription(caseMaster.getCaseDescription());

			dto.setFilingDate(caseMaster.getFilingDate());
			// dto.setRegistrationDate(caseMaster.getRegistrationDate());
			dto.setCasePriority(caseMaster.getCasePriority());

			// dto.setDocId(caseMaster.getDocId());
			dto.setCreatedDate(caseMaster.getCreatedDate());

			return dto;
		}).collect(Collectors.toList());
	}

	public boolean isMrNumberExists(String mrNumber) {
		return caseMasterRepo.existsByMrNumberIgnoreCase(mrNumber);
	}

}