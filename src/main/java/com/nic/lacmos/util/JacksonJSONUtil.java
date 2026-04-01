package com.nic.lacmos.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.Serializable;


public final class JacksonJSONUtil implements Serializable {

	
	
	
    private static final long serialVersionUID = 1L;
    private static final ObjectMapper mapper = new ObjectMapper();
    
    static {
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

    public static String convertObjectToJson(Object object) {
        try {
            String json = mapper.writeValueAsString(object);
            return json;
        } catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }

    /*public static Object convertJsonToObject(String json, Class<?> objectClass) {
        try {
            Object object = mapper.readValue(json, objectClass);
            return object;
        } catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }*/
    public static <T> T convertJsonToObject(String json, Class<T> clazz) {
        try {
            return mapper.readValue(json, clazz);
        } catch (Exception e) {
            throw new RuntimeException("Failed to convert JSON to object", e);
        }
    }
    
    
}