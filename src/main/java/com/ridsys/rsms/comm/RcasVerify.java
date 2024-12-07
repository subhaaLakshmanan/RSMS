package com.ridsys.rsms.comm;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;

import org.apache.http.HttpResponse;

import org.apache.http.client.HttpClient;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.ridsys.rsms.DTO.PackageInformation;
import com.ridsys.rsms.models.Packages;
import com.ridsys.rsms.models.channel;
import com.ridsys.rsms.repository.PackagesRepository;
import com.ridsys.rsms.responce.MessageResponse;

import io.jsonwebtoken.io.IOException;
public class RcasVerify {

	public ResponseEntity<?> virifyproductinfo(String ip, String port, int product_id, int producttype) {
		List<channel> chanlist = new ArrayList<>();
		try {

			String URL = "http://" + ip + ":" + port + "/RCAS/productinfo.do?product_id=" + product_id
					+ "&product_type=" + producttype;

			HttpGet httpGet = new HttpGet(URL);
			HttpClient httpClient = new DefaultHttpClient();
//			System.out.println("httpresponseException:" + httpClient);
			HttpResponse response = httpClient.execute(httpGet);
//			System.out.println("httpresponseException:" + response);
			String jsonresponse = readContent(response);
//			System.out.println("jsonresponseException:" + jsonresponse);
			JSONParser parse = new JSONParser();
			JSONArray jarray = (JSONArray) parse.parse(jsonresponse);

			for (int i = 0; i < jarray.size(); i++) {
				JSONObject jobj = (JSONObject) jarray.get(i);
				String channelname = jobj.get("channel_name").toString();
				int channelid = Integer.parseInt(jobj.get("channel_id").toString());
				int productid = Integer.parseInt(jobj.get("product_id").toString());
				channel obj = new channel();
				obj.setChannelid(channelid);
				obj.setChannelname(channelname);
				obj.setProduct_id(productid);
				chanlist.add(obj);
			}
			return ResponseEntity.ok(chanlist);

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}

	private String readContent(HttpResponse response) {
		String text = "";
		InputStream in = null;
		try {
			in = response.getEntity().getContent();
			BufferedReader reader = new BufferedReader(new InputStreamReader(in));
			StringBuilder sb = new StringBuilder();
			String line = null;
			while ((line = reader.readLine()) != null) {

				sb.append(line + "\n");
			}

			text = sb.toString();
			System.out.println("readContent text: " + text);
		} catch (Exception e) {

		}

		return text;
	}

	public String checkServerStatus(String TARGET_URL) {
		System.out.println("targeturl:"+TARGET_URL);
		String result = "";
		int timeout = 5000; // 5 seconds for connection timeout
		int retries = 3; // Retry 3 times
		int waitTime = 1000; // Wait 1 second between retries

		// Set request config with timeouts
		RequestConfig requestConfig = RequestConfig.custom().setConnectTimeout(timeout)
				.setConnectionRequestTimeout(timeout).build();

		// Create HttpClient with the configured timeouts
		CloseableHttpClient client = HttpClients.custom().setDefaultRequestConfig(requestConfig).build();

		for (int attempt = 0; attempt < retries; attempt++) {
			try {
				// Send the request
				HttpGet request = new HttpGet(URI.create(TARGET_URL));
				CloseableHttpResponse response = client.execute(request);

				// Process the response
				if (response.getStatusLine().getStatusCode() == 200) {
					result = "Server responded successfully";
					System.out.println("Server responded successfully.");
					break;
				} else {
					result = "Server returned status: " + response.getStatusLine();
					System.out.println("Server returned status: " + response.getStatusLine());
				}
			} catch (java.io.IOException e) {

				System.out.println("No response from server, retrying...");
//					result="No response from server, retrying...";
				result = e.getMessage();
			}

			// Wait before retrying
			try {
				Thread.sleep(waitTime);
			} catch (InterruptedException e) {
				result = "Retry interrupted";
				System.out.println("Retry interrupted.");
				break;
			}
		}

		// Cleanup
		try {
			client.close();
		} catch (IOException | java.io.IOException e) {
			result = e.getMessage();
			System.out.println("Error closing client: " + e.getMessage());
		}
		return result;
	}
	
}
