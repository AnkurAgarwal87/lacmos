package com.nic.lacmos.service;

import java.io.BufferedInputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

import org.json.JSONObject;
import org.springframework.stereotype.Service;
import org.springframework.util.StreamUtils;

@Service
public class FEWebService {

    public JSONObject formEngineService(String data) {

        JSONObject jsonObject = null;
        HttpURLConnection conn = null;

        try {
            URL url = new URL("http://10.194.162.132/feapi-mcd/api/request/register");

            conn = (HttpURLConnection) url.openConnection();
            conn.setConnectTimeout(5000);
            conn.setReadTimeout(5000);
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            conn.setDoOutput(true);

            String username = "formenginetest";
            String password = "formenginetest";

            if (username != null && !username.isEmpty()) {
                String userpass = username + ":" + password;
                String encoded = java.util.Base64.getEncoder()
                        .encodeToString(userpass.getBytes(StandardCharsets.UTF_8));
                conn.setRequestProperty("Authorization", "Basic " + encoded);
            }

            // Write request body
            try (OutputStream os = conn.getOutputStream()) {
                os.write(data.getBytes(StandardCharsets.UTF_8));
            }

            int responseCode = conn.getResponseCode();

            // Read response
            if (responseCode == HttpURLConnection.HTTP_OK) {
                try (BufferedInputStream in =
                             new BufferedInputStream(conn.getInputStream())) {

                    String result =
                            StreamUtils.copyToString(in, StandardCharsets.UTF_8);

                    jsonObject = new JSONObject(result);
                    System.out.println(result);
                }

            } else if (responseCode == HttpURLConnection.HTTP_NOT_FOUND) {
                System.err.println("API Not Found");

            } else {
                try (BufferedInputStream in =
                             new BufferedInputStream(conn.getErrorStream())) {

                    String result =
                            StreamUtils.copyToString(in, StandardCharsets.UTF_8);

                    jsonObject = new JSONObject(result);
                    System.err.println(result);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (conn != null) {
                conn.disconnect();
            }
        }

        return jsonObject;
    }
}