package com.nic.lacmos.util;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.nic.lacmos.dto.UserDetails;

public class LawUtility {

	
	public static String encodeBase64xml(String stringToEncode) {
		byte[] encodedBytes = stringToEncode.getBytes();
		byte[] dataByte = Base64.getUrlEncoder().encode(encodedBytes);
		return new String(dataByte);
	}
	
	public static byte[] decodeBase64ToBytesfe(String encodedString) {
	    encodedString = encodedString.trim().replace(" ", "+");
	    return Base64.getDecoder().decode(encodedString);
	}
	
	public static byte[] decodeBase64ToBytes(String encodedString) {
		byte[] dataByte = Base64.getUrlDecoder().decode(encodedString);
		return dataByte;
	}

	public static byte[] convertFileToByteArray(File file) {
	    try (FileInputStream fis = new FileInputStream(file);
	         ByteArrayOutputStream baos = new ByteArrayOutputStream()) {

	        byte[] buffer = new byte[8192];
	        int bytesRead;

	        while ((bytesRead = fis.read(buffer)) != -1) {
	            baos.write(buffer, 0, bytesRead);
	        }

	        return baos.toByteArray();

	    } catch (IOException e) {
	        throw new RuntimeException("Failed to read file", e);
	    }
	}
	
	public static String encodeBase64(String json) {
		return Base64.getEncoder().encodeToString(json.getBytes(StandardCharsets.UTF_8));
	}
	
	public static UserDetails getUserDetailsFromJwt(String token) throws JsonMappingException, JsonProcessingException {
		ObjectMapper mapper = new ObjectMapper();
		
	    if (token.startsWith("Bearer ")) {
            token = token.substring(7); 
        }
        String[] parts = token.split("\\.");
        if (parts.length != 3) {
            throw new IllegalArgumentException("Invalid JWT format");
        }
        String payloadJson = new String(Base64.getUrlDecoder().decode(parts[1]));
        return mapper.readValue(payloadJson, UserDetails.class);
    
	}


	/*public static String convetoxml(String json) {
		try {
			ObjectMapper jsonMapper = new ObjectMapper();
			Object obj = jsonMapper.readValue(json, Object.class);

			XmlMapper xmlMapper = new XmlMapper();
			return xmlMapper.writeValueAsString(obj);

		} catch (Exception e) {
			throw new RuntimeException("JSON to XML conversion failed", e);
		}
	}*/

}
