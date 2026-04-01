//package com.app.mcd.preamble.formengine;
//
//import java.io.BufferedInputStream;
//import java.io.BufferedReader;
//import java.io.InputStreamReader;
//import java.io.OutputStream;
//import java.net.HttpURLConnection;
//import java.net.URL;
//import java.nio.charset.StandardCharsets;
//
//import org.json.JSONObject;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.stereotype.Service;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.app.mcd.preamble.controller.PreambleController;
//import com.app.mcd.preamble.utils.PropertyReader;
//
//import lombok.extern.slf4j.Slf4j;
//
//@RestController
//@Slf4j
//@Service("formEngineService")
//public class FormEngineService {
//	
//	//private static final Logger logger = Logger.getLogger(FormEngineService.class);
//	private Logger logger = LoggerFactory.getLogger(FormEngineService.class);
//	
//	public static JSONObject formEngineService(String data) {
//		 JSONObject jsonObject=null;
//		try {
//		 String json = data;
//		URL url= new URL(PropertyReader.getAppConstant("formEngine.redirect.url").trim());
//	//System.out.println(json);
//        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
//        conn.setConnectTimeout(5000);
//        conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
//        conn.setDoOutput(true);
//        conn.setRequestMethod("POST");
//      //System.out.println(data);
//        //formEngineTest
//        String username=PropertyReader.getAppConstant("formEngine.username").trim();
//		String password=PropertyReader.getAppConstant("formEngine.password").trim();
//		
//		//System.out.println("formEngine.redirect.url : "+url+", formEngine.username : "+username+", formEngine.password : "+password);		
//		
//		if(username != null && password != null && !username.isEmpty() && !password.isEmpty()){
//			String userpass = username + ":" + password;
//			String encoded = java.util.Base64.getEncoder().encodeToString((userpass).getBytes(StandardCharsets.UTF_8)); 	
//			conn.setRequestProperty("Authorization", "Basic "+encoded);
//		}
//	    conn.connect();
//		OutputStream os = conn.getOutputStream();
//		//System.out.println(json);
//		os.write(json.getBytes("UTF-8"),0,json.getBytes("UTF-8").length);
//        os.close();
//       
//        // read the response
//        int responseCode = conn.getResponseCode();
//		System.out.println("GET Response Code :: " + responseCode);
//		
//		  if (responseCode == HttpURLConnection.HTTP_OK) { //success or Record not found
//		   BufferedReader in = new BufferedReader(new
//		  InputStreamReader(conn.getInputStream()));
//		  
//		  String inputLine; StringBuffer response = new StringBuffer();
//		  
//		  while ((inputLine = in.readLine()) != null) { 
//			  response.append(inputLine); }
//		  in.close();
//		 // System.out.println("sever response for getFormEngineStatusDetais method->"
//		 // +response.toString()); 
//		  return new JSONObject(response.toString());
//		  
//		  }else { if(responseCode ==HttpURLConnection.HTTP_BAD_REQUEST || responseCode
//		  ==HttpURLConnection.HTTP_UNAUTHORIZED || responseCode
//		  ==HttpURLConnection.HTTP_NOT_FOUND) {
//					/*
//					 * System.out.println("Statuscode for getFormEngineStatusDetais "+conn.
//					 * getResponseMessage());
//					 */ 
//		  return new JSONObject(responseCode);
//		  
//		  }
//		 // System.out.println("request not worked for getFormEngineStatusDetais method "  ); 
//		  }
//		 
//		if (responseCode == HttpURLConnection.HTTP_OK) {
//		  BufferedInputStream in = new BufferedInputStream(conn.getInputStream());
//		  String result = org.apache.commons.io.IOUtils.toString(in, "UTF-8");
//		  jsonObject = new JSONObject(result);
//		  in.close(); 
//		  conn.disconnect();
//		}
//		 
//        
//       //}
//	}catch(Exception e) {
//		e.printStackTrace();
//		}
//		return jsonObject;
//	}
