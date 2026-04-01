package com.nic.lacmos.controller;

import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.JsonNode;
import com.nic.lacmos.dto.BillSummaryResponse;
import com.nic.lacmos.dto.LawCaseBillDispatchRequestDTO;
import com.nic.lacmos.dto.SecLawBillRequest;
import com.nic.lacmos.model.RefChargeMap;
import com.nic.lacmos.service.BillService;
import com.nic.lacmos.service.ChargeMapService;
import com.nic.lacmos.service.LawCaseBillDispatchService;

import jakarta.servlet.http.HttpServletRequest;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/law")
public class LawCaseBillDispatchController {

	private static final Logger LOGGER = LoggerFactory.getLogger(LawCaseBillDispatchController.class);
	
	@Autowired
	private LawCaseBillDispatchService service;
	
	@Autowired
	private BillService billService;
	
	@Autowired
    private ChargeMapService chargeMapService;

    @PostMapping("/saveBillDetails")
    public ResponseEntity<?> saveDispatch(
            @RequestBody LawCaseBillDispatchRequestDTO request) {

    	System.out.println("HELLO");
        //LawCaseBillDispatchDetail saved = service.save(request);

        /*return ResponseEntity.ok(
                Map.of(
                        "message", "Dispatch details saved successfully",
                        "id", saved.getId()
                )
        );*/
    	return ResponseEntity.ok(
                Map.of(
                        "message", "Dispatch details saved successfully",
                        "id", ""
                )
        );
    }
    
    @PostMapping("/bill/save-advocate-bill")
    public ResponseEntity<?> saveAdvocateBill(
            @RequestBody SecLawBillRequest billRequest,
            HttpServletRequest httpRequest,@RequestHeader("authorization") String token) {

    	//LOGGER.info("Dispatch Detail: {}", request.getSecLawCaseDispatchDetail());
    	LOGGER.info("Documents Count: {}", 
    			billRequest.getAdvocateBillDocuments().getDocuments().size());
    	//SecLawCaseDispatchDetailDTO secLawCaseDispatchDetail = request.getSecLawCaseDispatchDetail();
    	
    	//String billJson = JacksonJSONUtil.convertObjectToJson(secLawCaseDispatchDetail);
    	
    	String user = "ANKUR";  // take from security context
        String ip = httpRequest.getRemoteAddr();
        String uri = httpRequest.getRequestURI();
        
        UUID uuid = UUID.fromString("ac754a14-743b-407e-acbc-f45cb54c32b9");
    	
    	billService.saveBillForm(uuid, billRequest, user, ip, uri,token.substring(7));

        // service.save(request);

        return ResponseEntity.ok("Saved successfully");
    }
    
    @GetMapping("/by-case/{caseMasterGuid}")
    public JsonNode getDataJson(@PathVariable UUID caseMasterGuid) {
        return billService.getDataJsonByCaseMasterGuid(caseMasterGuid);
    }
    
    @GetMapping("/bill/summary")
    public BillSummaryResponse getBillSummary(
            @RequestParam UUID courtGuid,
            @RequestParam UUID advocateGuid,
            @RequestParam Integer hearing) {

        return billService.getBillSummary(courtGuid, advocateGuid, hearing);
    }
    
    @GetMapping("/court/{courtTypeGuid}")
    public RefChargeMap getChargeByCourtType(
            @PathVariable UUID courtTypeGuid) {

        List<RefChargeMap> chargeByCourtType = chargeMapService.getChargeByCourtType(courtTypeGuid);
        return chargeByCourtType.get(0);
    }
	
}
