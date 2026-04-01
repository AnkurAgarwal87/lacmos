package com.nic.lacmos.service;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

import org.json.JSONObject;
import org.json.XML;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.nic.lacmos.dto.AdvocateBillDocumentsDTO;
import com.nic.lacmos.dto.BillSummaryResponse;
import com.nic.lacmos.dto.CaseAdvocateDTO;
import com.nic.lacmos.dto.DocumentDTO;
import com.nic.lacmos.dto.FetchDocumentResponseDTO;
import com.nic.lacmos.dto.SecLawBillRequest;
import com.nic.lacmos.formengine.FormEngineRequestBean;
import com.nic.lacmos.formengine.FormService;
import com.nic.lacmos.formengine.RefDoc;
import com.nic.lacmos.model.RequestInfo;
import com.nic.lacmos.model.RequestRegDocs;
import com.nic.lacmos.repository.BillRepository;
import com.nic.lacmos.repository.LawCaseBillDispatchRepository;
import com.nic.lacmos.repository.RequestInfoRepository;
import com.nic.lacmos.util.JacksonJSONUtil;
import com.nic.lacmos.util.JsonFilterUtil;
import com.nic.lacmos.util.LawUtility;
import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;
import com.nic.lacmos.property.reader.PropertyReader;

import jakarta.transaction.Transactional;

@Service
public class BillService {

	@Autowired
	private RequestInfoRepository repository;
	@Autowired
    private ObjectMapper objectMapper;
	
	@Autowired(required = true)
	private PropertyReader PropertyReader;
	
	@Autowired
	private FormService FormService;
	
	@Autowired
	private DocumentService documentService; 
	
	@Autowired
    private LawCaseBillDispatchRepository billRepository;
    
	@Transactional
    public UUID saveBillForm(UUID caseMasterGuid,
    		SecLawBillRequest billRequestDTO,
                             String user,
                             String ip,
                             String uri, String authToken) {

		RequestInfo reqInfo = null;
		try {
        // Convert DTO → JSON
		AdvocateBillDocumentsDTO advBillDoc = billRequestDTO.getAdvocateBillDocuments();
		List<DocumentDTO> documentList = advBillDoc.getDocuments();
		billRequestDTO.setAdvocateBillDocuments(null);
        JsonNode jsonNode = objectMapper.valueToTree(billRequestDTO);
        
        CaseAdvocateDTO caseDetails = billRequestDTO.getCaseDetails();
        caseMasterGuid = caseDetails.getCaseMasterGuid();

        //save bill-detais json in request info table.
        RequestInfo entity = RequestInfo.builder()
                .caseMasterGuid(caseMasterGuid)
                .dataJson(jsonNode)
                .createdBy(user)
                .createdIpAddr(ip)
                .createdUri(uri)
                .build();

        reqInfo = repository.save(entity);            
        

        	//call mongo db for save document and save mongo doc id,case id and request info guid in RequestRegDocs table
        	documentService.uploadBase64DocumentList(documentList, uri, caseMasterGuid, reqInfo.getRequestInfoGuid());
        	String sectionCode = "MCD_LACMOS";
        	
            String pdfPath = generatePdfForm(jsonNode, sectionCode);
            
            System.out.println("pdfc save and generated path is  "+pdfPath);

            if (pdfPath != null && !pdfPath.isEmpty()) {

                    System.out.println("Enter to the pushRectifiedApplicationToFormEnginePostMan");
                    //pushRectifiedApplicationToFormEnginePostMan(requestInfo, pdfPath, authToken,orgCodeSTP);
                    pushRectifiedApplicationToFormEnginePostMan(jsonNode, pdfPath, authToken,sectionCode, advBillDoc);

                    /// return "Your Application Submitted Successfully Your Application Number is
                    /// ";
            } else {
                    throw new RuntimeException("PDF path is empty");
            }

    } catch (Exception e) {
            throw new RuntimeException("Error while submitting application", e);
    }

        return reqInfo.getRequestInfoGuid();
    }
	
	private String generatePdfForm(JsonNode requestInfo, String sectionCode) throws IOException {
		/* ================= Fetch stored JSON ================= */
				
		String jsonString = objectMapper.writeValueAsString(requestInfo);
		JSONObject jsonObject = new JSONObject(jsonString);
				
	    JsonNode billDetails = requestInfo.get("BILL_DETAILS");
	    JsonNode bankDetails = requestInfo.get("BANK_DETAILS");
	    JsonNode billSummary = requestInfo.get("BILL_SUMMARY");
	    JsonNode caseDetails = requestInfo.get("CASE_DETAIL");
	    
	    String registrationNumber =
	    		caseDetails.get("registrationNumber").asText();
	    
	    
		String rootFolder = PropertyReader.getProperty("docs.root.folder").trim();
		System.out.println("path root folder :- "+rootFolder);
		LocalDate now = LocalDate.now();

		 String year = String.valueOf(now.getYear());
		 String monthName = now.getMonth().name();
		 monthName = monthName.charAt(0) + monthName.substring(1).toLowerCase();
		String moduleCode = "Law-Bill";
		String regDirectoryFilePath = rootFolder + File.separator + year
		        + File.separator + moduleCode
		        + File.separator + registrationNumber;

		System.out.println("regDirectoryFilePath generat pdf :- "+regDirectoryFilePath);
		
	 // ==============================
	    // 🔹 Extract BILL_DETAILS fields
	    // ==============================

	    String billSubmissionDate =
	            billDetails.get("billSubmissionDate").asText();

	    
	    int hearingCount =
	            billDetails.get("hearingCount").asInt();    
	    
	    // ==============================
	    // 🔹 Extract BANK_DETAILS fields
	    // ==============================

	    String pan =
	            bankDetails.get("pan").asText();
	    String accountNo =
	            bankDetails.get("accountNo").asText();

	    String address =
	            bankDetails.get("address").asText();
	    String bankName =
	            bankDetails.get("bankName").asText();
	    String rtgsNeftCode =
	            bankDetails.get("rtgsNeftCode").asText();   
	    
	    
	 // ==============================
	    // 🔹 Extract CASE_DETAILS fields
	    // ==============================

	    	    
	    String courtNameEn =
	    		caseDetails.get("courtNameEn").asText();
	    String caseTypeNameEn =
	    		caseDetails.get("caseTypeNameEn").asText();
	    String caseNumber =
	    		caseDetails.get("caseNumber").asText();

	    String caseYear =
	    		caseDetails.get("caseYear").asText();
	    String petitioner =
	    		caseDetails.get("petitioner").asText();
	    
	    String respondent =
	    		caseDetails.get("respondent").asText();

	    String advocateName =
	    		caseDetails.get("advocateName").asText();
	    String advocateType =
	    		caseDetails.get("advocateType").asText();

	    String mrNumber =
	    		caseDetails.get("mrNumber").asText();	    
	    
	        

	    // ==============================
	    // 🔹 Extract BILL_SUMMARY fields
	    // ==============================

	    double professionalFee =
	            billSummary.get("professionalFee").asDouble();
	    double clerkage =
	            billSummary.get("clerkage").asDouble();
	    double perHearing =
	            billSummary.get("hearingCharge").asDouble();
	    double draftingFee =
	            billSummary.get("draftingFee").asDouble();
	    double miscExpenses =
	            billSummary.get("miscExpense").asDouble();

	    double total =
	            billSummary.get("total").asDouble();
	             
	    	    		
		File dir = new File(regDirectoryFilePath);
		if (!dir.exists())
			dir.mkdirs();
		String pdfPath = regDirectoryFilePath + File.separator + "registration_form.pdf";
		System.out.println("generatePdfForm pdfPath registration_form :"+pdfPath);
		
		
		String htmlTemplatePath = rootFolder + File.separator + year
		        + File.separator + moduleCode
		        + File.separator + "Regform"
		        + File.separator + "template"
		        + File.separator + "registrationForm.html";

		System.out.println("HTML Template Path: " + htmlTemplatePath);
		
		// Validate file exists
		File htmlFile = new File(htmlTemplatePath);
		
		System.out.println("test 1 "+htmlFile);

		try (OutputStream os = new FileOutputStream(pdfPath)) {

		    PdfRendererBuilder builder = new PdfRendererBuilder();

		    // 1️⃣ Read HTML from filesystem
		    String html = java.nio.file.Files.readString(
		            htmlFile.toPath(),
		            StandardCharsets.UTF_8
		    );

		    // 2️⃣ Replace placeholders
		    html = html.replace("{{registrationNumber}}", registrationNumber)
		            .replace("{{courtNameEn}}", courtNameEn)
		            .replace("{{caseTypeNameEn}}", caseTypeNameEn)
		            .replace("{{caseNumber}}", caseNumber)
		            .replace("{{caseYear}}", caseYear)
		            .replace("{{petitioner}}", petitioner)
		            .replace("{{respondent}}", respondent)
		            .replace("{{advocateName}}", advocateName)
		            .replace("{{advocateType}}", advocateType)
		            .replace("{{mrNumber}}", mrNumber)
		            .replace("{{professionalFee}}", String.valueOf(professionalFee))
		            .replace("{{clerkage}}", String.valueOf(clerkage))
		            .replace("{{perHearing}}", String.valueOf(perHearing))
		            .replace("{{draftingFee}}", String.valueOf(draftingFee))
		            .replace("{{miscExpenses}}", String.valueOf(miscExpenses))
		            .replace("{{total}}", String.valueOf(total))
		            .replace("{{pan}}", pan)
		            .replace("{{accountNo}}", accountNo)
		            .replace("{{address}}", address)
		            .replace("{{bankName}}", bankName)
		            .replace("{{rtgsNeftCode}}", rtgsNeftCode)
		            .replace("{{billSubmissionDate}}", billSubmissionDate)
		            .replace("{{hearingCount}}", String.valueOf(hearingCount));

		    // 3️⃣ Base URI (VERY IMPORTANT for CSS / images)
		    String baseUri = htmlFile.getParentFile().toURI().toString();

		    // 4️⃣ Build PDF
		    builder.withHtmlContent(html, baseUri);
		    builder.toStream(os);
		    builder.run();

		    System.out.println("✅ PDF created successfully at: " + pdfPath);
			String watermarkImagePath = rootFolder
			        + File.separator + "2026"
			        + File.separator + moduleCode
			        + File.separator + "Regform"
			        + File.separator + "template"
			        + File.separator + "mcd_logo_head.png";
			System.out.println("watermarkImagePath "+watermarkImagePath);
			//String watermarkImagePath = "Template/mcd_logo_head.png"; // <-- your watermark image path
			//addImageWatermark(pdfPath, watermarkImagePath);
			return pdfPath;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}

	}
	
/////////////////////////////////////////////Form Engine Code /////////////////////////////////////////////////////////////
	
	private void pushRectifiedApplicationToFormEnginePostMan(JsonNode requestInfo, String pdfPath, String authToken,
			String orgCodeSTP, AdvocateBillDocumentsDTO advBillDoc) throws JsonProcessingException {

		System.out.println(
				"IN pushRectifiedApplicationToFormEnginePostMan  and path  " + pdfPath + "orgCodeSTP" + orgCodeSTP);
		String ProcessStatusCode = PropertyReader.getProperty("process.status.code").trim();
		String corporationCode = PropertyReader.getProperty("app.corporation.mcd").trim();
        String reqServiceCode = PropertyReader.getProperty("formEngine.reqService.Code").trim();
		String feDocCode = PropertyReader.getProperty("formEngine.doc.Code").trim();

		if (requestInfo == null) {
			throw new RuntimeException("RequestInfoEntity cannot be null");
		}
		
		JsonNode FEJson = changeJsonForFE(requestInfo);

		// String requestApplicable = corporationCode + "||" + "ITDEPTHQ";
		String requestApplicable = corporationCode + "||" + "LAWDEPTHQ";

		/* ================= Fetch stored JSON ================= */

	    ObjectMapper objectMapper = new ObjectMapper();

	    // Convert requestInfo to JSON String
	    String requestDataJson = objectMapper.writeValueAsString(FEJson);

		if (requestDataJson == null || requestDataJson.isBlank()) {
			throw new RuntimeException("Request data JSON is empty");
		}
		
		System.out.println("requestDataJson }}}}}}}}"+requestDataJson);
		// LawUtility.
		String encodedJson = LawUtility.encodeBase64(requestDataJson);
		
		
		System.out.println("requets data jsone /n"+encodedJson);
		
		System.out.println("requestApplicable  /n"+requestApplicable);
		
		System.out.println("pdfPath  /n "+pdfPath);
		

		File docsFolder = new File(pdfPath);
		byte[] moduleBytes = LawUtility.convertFileToByteArray(docsFolder);
		String encodedModule = Base64.getUrlEncoder().encodeToString(moduleBytes);
		
		System.out.println("encodedModule+++++  "+encodedModule);

		/* ================= DEBUG LOG ================= */

		/* ================= DEBUG PRINT ================= */
		System.out.println("=========== FORM ENGINE DEBUG ===========");
		System.out.println("corporationCode      : " + corporationCode);
		System.out.println("orgCodeSTP in request           : " + orgCodeSTP);
		System.out.println("requestApplicable    : " + requestApplicable);
        System.out.println("processStatusCode    : " + ProcessStatusCode);
		System.out.println("feServiceCode        : " + feDocCode);
        System.out.println("========================================");
		// String jsonString = requestInfo.getDataJson();
		JSONObject jsonObject = new JSONObject(requestDataJson);
		//String subject = jsonObject.optString("subject", "");
		/* ================= Documents ================= */

		List<RefDoc> objRefDoc = new ArrayList<>();

		List<DocumentDTO> documentList = advBillDoc.getDocuments();
		if (advBillDoc != null && !advBillDoc.getDocuments().isEmpty()) {

			int count = 0;

			// for (RequestRegDocs requestRegDocs : requestRegDocsList) {
			for (DocumentDTO document : documentList) {

				if (document.getDocsSubmissionInfoGuid() == null
						|| document.getDocsSubmissionInfoGuid().trim().isEmpty()) {
					continue;
				}

				RefDoc refDoc = new RefDoc();
				refDoc.setDocDesc(document.getDocsNameEn());

				refDoc.setDocCode("REF_DOC");

				byte[] bytes = null;
				/*
				 * File file = new File( PropertyReader.getProperty("docs.root.folder").trim() +
				 * requestRegDocs.getCreatedUri());
				 */
				File file = new File(PropertyReader.getProperty("docs.root.folder").trim() + "/docs");

				System.out.println("********IN file* check ******" + file);
				refDoc.setDocNameExt((file.getName()));

				if(document.getFileBase64() != null) {
				byte[] decodedBytes = Base64.getDecoder().decode(document.getFileBase64());
				// Encode bytes to URL-safe Base64
				String base64Url = Base64.getUrlEncoder().withoutPadding().encodeToString(decodedBytes);

				refDoc.setDoc(base64Url);
				}

				objRefDoc.add(refDoc);

				count++;
			}

			System.out.println("********fetch mongo db doc in Succeuully fetch Mogo BD data   ******");

		}
		/* ================= Form Engine Request ================= */


		FormEngineRequestBean formBean = new FormEngineRequestBean();
		formBean.setRequestDescription("Preamble" + "," + "Central");
		formBean.setRequestServiceCode(reqServiceCode);
		formBean.setRequestDescription("ram");
		formBean.setProcessCode(ProcessStatusCode);
		formBean.setApplicationNumber("MR981"); // BEST
		//// PRACTICE
		formBean.setRequestIdentifier("579ace87-9dfe-4595-b7a0-6eea14252b9b");
		formBean.setRequestApplicable(requestApplicable);
		formBean.setRequestDoc(encodedModule);
		formBean.setDataJson(encodedJson);
	    formBean.setDataXml("");
		formBean.setLinkedToApplicationNumber("");
		formBean.setRefDocs(Collections.emptyList());
	    //formBean.setRefDocs(objRefDoc);
	    String json = JacksonJSONUtil.convertObjectToJson(formBean);
	    //String json = JSONUtil.convertObjectToJson(jsonObject);
	    System.out.println("FORM ENGINE REQUEST JSON : " + json);
	    JSONObject response = FormService.formEngineServise(json, authToken);
		System.out.println("FORM ENGINE RESPONSE : " + response);
	}
	
	public JsonNode changeJsonForFE(JsonNode request){
		
		Map<String, Set<String>> allowedFields = Map.of(

	            "BILL_DETAILS", Set.of(
	                    "billSubmissionDate",
	                    "disposedDate"
	            ),

	            "CASE_DETAIL", Set.of(
	                    "advocateDetailGuid",
	                    "docsSubmissionInfoGuid",
	                    "advocateName",
	                    "advocateType",
	                    "registrationNumber",
	                    "registrationDate",
	                    "refCaseAdvocateGuid",
	                    "caseNumber",
	                    "courtNameGuid",
	                    "caseYear",
	                    "caseTypeGuid",
	                    "caseTitle",
	                    "caseDescription",
	                    "mrNumber",
	                    "createdDate",
	                    "petitioner",
	                    "respondent",
	                    "caseMasterGuid",
	                    "caseTypeNameEn",
	                    "courtNameEn",
	                    "isDrafted",
	                    "docsUri",
	                    "advocateMobileNumber"
	            ),

	            "BANK_DETAILS", Set.of(
	                    "address",
	                    "accountNo",
	                    "pan",
	                    "bankName",
	                    "rtgsNeftCode"
	            ),

	            "BILL_SUMMARY", Set.of(
	                    "professionalFee",
	                    "clerkage",
	                    "perHearing",
	                    "draftingFee",
	                    "miscExpenses",
	                    "total"
	            ),

	            "HEARING_DETAILS", Set.of(
	                    "hearingDates",
	                    "hearingCount"
	            )
	    );
		
		JsonNode filtered = JsonFilterUtil.filter(request, allowedFields);
		return filtered;
	}
	
	
	
	/*private void addImageWatermark(String pdfPath, String imagePath) {
		try (PDDocument document = PDDocument.load(new File(pdfPath))) {
			PDImageXObject pdImage = PDImageXObject.createFromFile(imagePath, document);
			for (PDPage page : document.getPages()) {
				PDRectangle rect = page.getMediaBox();
				float pageWidth = rect.getWidth();
				float pageHeight = rect.getHeight();
				float imageWidth = pdImage.getWidth();
				float imageHeight = pdImage.getHeight();
				float scale = 0.5f;
				float scaledWidth = imageWidth * scale;
				float scaledHeight = imageHeight * scale;
				float x = (pageWidth - scaledWidth) / 2;
				float y = (pageHeight - scaledHeight) / 2;
				PDPageContentStream contentStream = new PDPageContentStream(document, page,
						PDPageContentStream.AppendMode.APPEND, true, true);
				contentStream.saveGraphicsState();
				PDExtendedGraphicsState graphicsState = new PDExtendedGraphicsState();
				graphicsState.setNonStrokingAlphaConstant(0.15f);
				contentStream.setGraphicsStateParameters(graphicsState);
				contentStream.drawImage(pdImage, x, y, scaledWidth, scaledHeight);
				contentStream.restoreGraphicsState();
				contentStream.close();
			}
			document.save(pdfPath);
			System.out.println("✅ Image watermark added successfully!");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}*/
	
	public JsonNode getDataJsonByCaseMasterGuid(UUID caseMasterGuid) {
        return repository.findByCaseMasterGuid(caseMasterGuid)
                .map(request -> request.getDataJson())
                .orElse(null);
    }
	
	public BillSummaryResponse getBillSummary(
            UUID courtGuid,
            UUID advocateGuid,
            Integer hearing) {

        return billRepository.getBillSummary(courtGuid, advocateGuid, hearing);
    }
	

}

