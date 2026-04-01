//package com.app.mcd.preamble.formengine;
//
//import java.io.Serializable;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//
//public final class JSONUtil implements Serializable {
//
//	private static final long serialVersionUID = 1L;
//	private static final ObjectMapper mapper = new ObjectMapper();
//	
//	public static String convertObjectToJson(Object object) {
//		try {
//			String json = mapper.writeValueAsString(object);
//			return json;
//		} catch (Exception exception) {
//			throw new RuntimeException(exception);
//		}
//	}
//	
//	public static Object convertJsonToObject(String json, Class<?> objectClass) {
//		try {
//			Object object = mapper.readValue(json, objectClass);
//			return object;
//		} catch (Exception exception) {
//			throw new RuntimeException(exception);
//		}
//	}
//}
