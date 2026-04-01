package com.nic.lacmos.service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.nic.lacmos.dto.DocsDetailInfoDTO;
import com.nic.lacmos.dto.DocumentDTO;
import com.nic.lacmos.dto.DocumentUploadResponse;
import com.nic.lacmos.dto.FetchDocumentResponseDTO;
import com.nic.lacmos.dto.IgnoreFileBase64Mixin;
import com.nic.lacmos.dto.RegistrationDocsResponse;
import com.nic.lacmos.model.RequestRegDocs;
import com.nic.lacmos.repository.RequestRegDocsRepository;

@Service
public class DocumentService {

	@Autowired
	private RequestRegDocsRepository requestRegDocsRepository;
	
	private static final Logger LOGGER = LoggerFactory.getLogger(DocumentService.class);
	private final RestTemplate restTemplate = new RestTemplate();

	public String uploadBase64Document(List<DocumentDTO> document, String authorization) throws Exception {

		// LOGGER.info("uploadDocument() method call in DocumentMongoServiceImpl");
		DocumentDTO docRequest = document.get(0);
		String fileBase64 = docRequest.getFileBase64();
		String fileName = docRequest.getFileName();
		//String contentType = docRequest.getFileType();

		// String contentType="application/pdf";

		String url = "https://stag.mcdonline.nic.in/swagamservice/docrepo/addDocument";// URL to upload the document

		// 🧾 Build request body
		Map<String, Object> requestBody = new HashMap<>();
		requestBody.put("name", fileName);
		requestBody.put("document", fileBase64); // already Base64
		requestBody.put("contentType", "application/pdf"); // application/pdf

		// 🌐 Headers
		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.set("Authorization", authorization);
		// headers.set("Authorization", "Bearer " + authorization);

		HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);

		ResponseEntity<String> response = restTemplate.postForEntity(url, entity, String.class);
		String responseBody = response.getBody();
		System.out.println("API RESPONSE: " + responseBody);
		ObjectMapper mapper = new ObjectMapper();
		DocumentUploadResponse uploadResponse = mapper.readValue(response.getBody(), DocumentUploadResponse.class);

		String docId = uploadResponse.getDocId();
		System.out.println("DOC ID = " + docId);
		return docId;

	}
	
	public void uploadBase64DocumentList(List<DocumentDTO> document, String authorization, UUID caseGuid, UUID reqInfoGuid) throws Exception {

		// LOGGER.info("uploadDocument() method call in DocumentMongoServiceImpl");
		ObjectMapper objectMapper = new ObjectMapper();
		objectMapper.addMixIn(DocumentDTO.class, IgnoreFileBase64Mixin.class);
		for (DocumentDTO docRequest : document) {
			String fileBase64 = docRequest.getFileBase64();
			if(fileBase64 == null)
				continue;
			String fileName = docRequest.getFileName();
			//String contentType = docRequest.getFileType();

			// String contentType="application/pdf";

			String url = "https://stag.mcdonline.nic.in/swagamservice/docrepo/addDocument";// URL to upload the document

			// 🧾 Build request body
			Map<String, Object> requestBody = new HashMap<>();
			requestBody.put("name", fileName);
			requestBody.put("document", fileBase64); // already Base64
			requestBody.put("contentType", "application/pdf"); // application/pdf

			// 🌐 Headers
			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_JSON);
			headers.set("Authorization", authorization);
			// headers.set("Authorization", "Bearer " + authorization);

			HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);

			ResponseEntity<String> response = restTemplate.postForEntity(url, entity, String.class);
			String responseBody = response.getBody();
			System.out.println("API RESPONSE: " + responseBody);
			ObjectMapper mapper = new ObjectMapper();
			DocumentUploadResponse uploadResponse = mapper.readValue(response.getBody(), DocumentUploadResponse.class);

			String docId = uploadResponse.getDocId();
			System.out.println("DOC ID = " + docId);
			
			RequestRegDocs req = new RequestRegDocs();

			req.setRequestDocsGuid(UUID.randomUUID());
			req.setCaseMasterGuid(caseGuid);
			req.setRequestInfoGuid(reqInfoGuid);
			req.setDocsSubmissionInfoGuid(docRequest.getDocsSubmissionInfoGuid());
			req.setDocsUri(docRequest.getFileName());
			req.setMongoDocId(docId);

			try {
				req.setDocsDetailInfoJson(objectMapper.writeValueAsString(docRequest));
			} catch (JsonProcessingException e) {
				throw new RuntimeException("Failed to convert document to JSON", e);
			}

			// ----- Mandatory DB fields -----
			req.setIsDrafted(false);
			req.setIsSubmitted(false);
			req.setIsActive(true);

			req.setCreatedBy("Advocate");
			req.setCreatedDate(LocalDateTime.now());
			req.setCreatedIpAddr("120");

			requestRegDocsRepository.save(req);

		}
		
	}
	
	public FetchDocumentResponseDTO fetchDocument(String docId, String token) {
//    	 LOGGER.info("fetchDocument() method call in DocumentMongoServiceImpl");
		//adddocurl = https://stag.mcdonline.nic.in/swagamservice
		String url = "https://stag.mcdonline.nic.in/swagamservice/docrepo/get/" + docId;
		// String url = adddocurl + "/docrepo/get/" + docId;

		HttpHeaders headers = new HttpHeaders();
		headers.setBearerAuth(token);

		// 🔑 REQUIRED (this fixes 415)
		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.setAccept(List.of(MediaType.APPLICATION_JSON));

		HttpEntity<Void> entity = new HttpEntity<>(headers);

		try {
			ResponseEntity<FetchDocumentResponseDTO> response = restTemplate.exchange(url, HttpMethod.GET, entity,
					FetchDocumentResponseDTO.class);

			return response.getBody();

		} catch (Exception ex) {

			// 🔴 Any unexpected error
			LOGGER.error("Unexpected error while fetching document", ex);
			// throw new DocumentFetchException("Internal error while fetching document");
			throw ex;
		}
	}
	
	/*public List<RequestRegDocs> getDocsByCaseMasterGuid(UUID caseMasterGuid) {
	    return requestRegDocsRepository.findByCaseMasterGuid(caseMasterGuid);
	}*/
	
	public RegistrationDocsResponse getDocsByCaseMasterGuid(UUID caseMasterGuid, String token) {

		LOGGER.info("Fetching documents for caseGuid={}", caseMasterGuid);
		List<RequestRegDocs> docs = requestRegDocsRepository.findByCaseMasterGuid(caseMasterGuid);

		LOGGER.info("Total documents found={}", docs.size());

		/* 4️⃣ Fetch Mongo document for EACH row */
		for (RequestRegDocs doc : docs) {

			if (token == null) {
				LOGGER.warn("Skipping Mongo fetch due to missing token");
				break;
			}

			// String docId = doc.getDocsId(); // or docsSubmissionInfoGuid
			String docId = doc.getMongoDocId();

			if (docId == null || docId.isBlank()) {
				LOGGER.warn("docId missing for requestDocsGuid={}", doc.getRequestDocsGuid());
				continue;
			}

			FetchDocumentResponseDTO documentContent = fetchDocument(docId, token);
			ObjectMapper objectMapper = new ObjectMapper();

			String detailJson = doc.getDocsDetailInfoJson();
			if (detailJson != null && !detailJson.isBlank()) {
				try {
					DocsDetailInfoDTO detailInfo = objectMapper.readValue(detailJson, DocsDetailInfoDTO.class);

					doc.setDocsInfoSignedData(detailInfo.getFileName());

				} catch (Exception e) {
					LOGGER.error("Failed to parse docsDetailInfoJson for requestDocsGuid={}", doc.getRequestDocsGuid(),
							e);
				}
			}

			doc.setMongoDocId(documentContent.getDoc());
			LOGGER.debug("Mongo doc fetched for mongo docId={}", docId);
		}

		/* 5️⃣ Prepare response */
		RegistrationDocsResponse response = new RegistrationDocsResponse();
		// response.setRegistrationNumber(regNo);
		// response.setRequestInfoGuid(requestInfo.getRequestInfoGuid());
		// response.setAssessmentYearGuid(requestInfo.getAssessmentYearGuid());
		// response.setSubmissionTypeGuid(requestInfo.getSubmissionTypeGuid());
		response.setTotalDocuments(docs.size());
		response.setDocuments(docs);

		return response;
	}

}
