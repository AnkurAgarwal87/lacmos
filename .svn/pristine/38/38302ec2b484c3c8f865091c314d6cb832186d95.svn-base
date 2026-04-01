package com.nic.lacmos.formengine;

import java.io.BufferedInputStream;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

import javax.net.ssl.HttpsURLConnection;

import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nic.lacmos.property.reader.PropertyReader;

import lombok.extern.slf4j.Slf4j;

@SuppressWarnings("unused")
@Slf4j
@Service("formService")
public class FormService {

	@Autowired
	private PropertyReader propertiesReader;

	public JSONObject formEngineServise(String data, String authToken) {
		JSONObject jsonObject = null;
		try {
			String json = data;

			URL url = new URL(propertiesReader.getProperty("formEngine.redirect.url").trim());

			System.out.println("************URL**************" + url);
			// String redirectUrl = formEngineRedirectUrl;

			// if (url == null || url.trim().isEmpty()) {
			// throw new IllegalStateException("Property 'formEngine.redirect.url' is
			// missing or empty");
			// }

			// URL url = new URL(redirectUrl.trim());

			HttpURLConnection conn = (HttpURLConnection) url.openConnection();
			conn.setConnectTimeout(5000);
			conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
			conn.setDoOutput(true);
			conn.setRequestMethod("POST");

			conn.setRequestProperty("Authorization", "Bearer " + authToken);
			conn.connect();
			OutputStream os = conn.getOutputStream();
			os.write(json.getBytes("UTF-8"), 0, json.getBytes("UTF-8").length);
			os.close();

			// read the response
			int responseCode = conn.getResponseCode();
			log.info("GET Response Code :: aks" + responseCode);

			if (responseCode == HttpsURLConnection.HTTP_OK) { // success or Record not found
				BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));

				String inputLine;
				StringBuffer response = new StringBuffer();

				while ((inputLine = in.readLine()) != null) {
					response.append(inputLine);
				}
				in.close();
				// System.out.println("sever response for formEngineServise method-> Roz4 -->> "
				// +response.toString());
				return new JSONObject(response.toString());

			} else {
				if (responseCode == HttpsURLConnection.HTTP_BAD_REQUEST
						|| responseCode == HttpsURLConnection.HTTP_UNAUTHORIZED
						|| responseCode == HttpsURLConnection.HTTP_NOT_FOUND) {

					System.out.println("Statuscode for formEngineServise aks5 " + conn.getResponseMessage());

					return new JSONObject(responseCode);

				}
				System.out.println("request not worked for formEngineServise method aks6");
			}

			if (responseCode == HttpsURLConnection.HTTP_OK) {
				BufferedInputStream in = new BufferedInputStream(conn.getInputStream());
				String result = toString();
				jsonObject = new JSONObject(result);
				System.out.println("responseCode == HttpsURLConnection.HTTP_OK jsonObject aks105" + jsonObject);
				in.close();
				conn.disconnect();
			}

			// }
		} catch (Exception e) {
			e.printStackTrace();
		}
		return jsonObject;
	}

	public static JSONArray getFormEngineStatusDetais(String applicationNumber, String processCode,
			String authorization) {
		StringBuffer response = new StringBuffer();
		JSONObject jsonObject = null;
		JSONArray jsonArray = null;
		String postParameters = "?applicationNumber=" + applicationNumber + "&processCode=" + processCode
				+ "&statusType=CURRENT";
		try {
			URL url = new URL("https://stag.mcdonline.nic.in/swagamservice/fe/request/status/docs");
			URL urlToRequest = new URL(url + postParameters);
			HttpURLConnection urlConnection = (HttpURLConnection) urlToRequest.openConnection();
			urlConnection.setConnectTimeout(5000);
			urlConnection.setRequestProperty("Content-Type", "application/json;");
			urlConnection.setDoOutput(true);
			urlConnection.setRequestMethod("GET");
			// urlConnection.setRequestProperty("Authorization", authorization);
			String token = authorization.replace("Bearer ", "");
			urlConnection.setRequestProperty("Authorization", "Bearer " + token);

			// urlConnection.setRequestProperty("Authorization","Bearer" +authorization);
			urlConnection.connect();

			int responseCode = urlConnection.getResponseCode();
			if (responseCode == HttpsURLConnection.HTTP_OK) { // success or Record not found
				BufferedReader in = new BufferedReader(new InputStreamReader(urlConnection.getInputStream()));
				String inputLine = null;
				while ((inputLine = in.readLine()) != null) {
					response.append(inputLine);
				}
				in.close();

				jsonArray = new JSONArray(response.toString());

			} else {
				if (responseCode == HttpsURLConnection.HTTP_BAD_REQUEST) {
					jsonObject = new JSONObject(response.toString());

				}
			}
			return jsonArray;
		} catch (Exception e) {
		}
		return jsonArray;
	}

}
