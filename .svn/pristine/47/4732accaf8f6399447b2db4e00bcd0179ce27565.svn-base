package com.nic.lacmos.service;

import java.util.Map;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class TokenServiceImpl implements TokenService {

	private static final Logger LOGGER = LoggerFactory.getLogger(TokenServiceImpl.class);

	private final RestTemplate restTemplate = new RestTemplate();

	@Override
	public String fetchToken() {

		String url = "https://stag.mcdonline.nic.in/swagamservice/IntApis/user/token?u=&e=gaurav.verma@mcd.nic.in&m=";

		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.set("cc", "560a1095-d633-4678-898b-266029beae1f");

		HttpEntity<Void> entity = new HttpEntity<>(headers);

		try {
			ResponseEntity<Map> response = restTemplate.exchange(url, HttpMethod.GET, entity, Map.class);
			Map<String, Object> body = response.getBody();
			if (body != null && body.get("token") != null) {
				return body.get("token").toString();
			}
			LOGGER.error("Token missing in response: {}", body);
			return null; // ✅ SAFE RETURN

		} catch (HttpClientErrorException ex) {

			if (ex.getStatusCode() == HttpStatus.UNAUTHORIZED || ex.getStatusCode() == HttpStatus.FORBIDDEN) {
				LOGGER.error("Unauthorized while fetching token. Status={} Body={}", ex.getStatusCode(),
						ex.getResponseBodyAsString());
				return null; // ✅ DO NOT THROW
			}
			LOGGER.error("Client error while fetching token. Status={} Body={}", ex.getStatusCode(),
					ex.getResponseBodyAsString(), ex);
			return null;
		} catch (Exception ex) {
			LOGGER.error("Unexpected error while fetching token", ex);
			return null; // ✅ DO NOT THROW
		}
	}
}
