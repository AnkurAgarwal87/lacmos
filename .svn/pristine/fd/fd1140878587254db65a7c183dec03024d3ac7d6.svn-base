package com.nic.lacmos.service;

import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.nic.lacmos.dto.UserDetails;


@Service
public class SwagamService {

	public UserDetails getUserByCred(String token) {

        String url = "https://stag.mcdonline.nic.in/swagamservice/user/by/cred";

        RestTemplate restTemplate = new RestTemplate();

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", token);   // Bearer token
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<String> entity = new HttpEntity<>(headers);

        ResponseEntity<UserDetails> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                entity,
                UserDetails.class
        );

        return response.getBody();
    }
}
