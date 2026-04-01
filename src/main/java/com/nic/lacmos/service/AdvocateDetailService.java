package com.nic.lacmos.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.nic.lacmos.model.AdvocateDetail;
import com.nic.lacmos.repository.AdvocateDetailRepository;

@Service
public class AdvocateDetailService {

	
    private final RestTemplate restTemplate = new RestTemplate();
    @Autowired
    private AdvocateDetailRepository repository;
    
    
    /*public List<String> getAllAdvocateNames() {
        return repository.findAllAdvocateNames();
    }*/
    public List<AdvocateDetail> getAllAdvocateDetails() {
        return repository.findAll();
    }
    
 // (You can still keep this if you want names only)
    public List<String> getAllAdvocateNames(String authorization) {
    	
    	/*String url =
                "https://stag.mcdonline.nic.in/swagamservice/user/account/by/type?utc=UT_EMP";

            // Headers
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBearerAuth(authorization);
            //headers.set("Authorization", authorization);

            HttpEntity<Void> requestEntity = new HttpEntity<>(headers);

            ResponseEntity<String> response =
                    restTemplate.exchange(
                            url,
                            HttpMethod.GET,
                            requestEntity,
                            String.class
                    );

            String body = response.getBody();
            System.out.println("body is :"+body);*/
        return repository.findAll()
                         .stream()
                         .map(AdvocateDetail::getAdvocateName)
                         .toList();
    }
    
    public List<AdvocateDetail> getAdvocatesByType(UUID advocateTypeGuid, String authorization) {
    	
    	/*String url =
                "https://stag.mcdonline.nic.in/swagamservice/user/account/by/type?utc=UT_EMP";

            // Headers
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("Authorization", authorization);

            HttpEntity<Void> requestEntity = new HttpEntity<>(headers);

            ResponseEntity<String> response =
                    restTemplate.exchange(
                            url,
                            HttpMethod.GET,
                            requestEntity,
                            String.class
                    );

            String body = response.getBody();
            System.out.println("body is :"+body);
            return null;*/
        return repository.findByAdvocateTypeGuidAndIsActiveTrue(advocateTypeGuid);
    }
    
    public AdvocateDetail getAdvocateByAdvocateDetail(UUID advocateDetailGuid){
    	AdvocateDetail advocateDetail = repository.findByAdvocateDetailGuid(advocateDetailGuid);
    	return advocateDetail;
    }
}