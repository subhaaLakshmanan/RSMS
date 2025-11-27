package com.ridsys.rsms.service.Impl;

import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import org.springframework.web.util.UriUtils;

import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.models.Log;
import com.ridsys.rsms.models.User;
import com.ridsys.rsms.repository.LogRepository;
import com.ridsys.rsms.repository.UserRepository;
import com.ridsys.rsms.request.RestTemplateFactory;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.SmsService;

@Service
public class SMSServiceImpl implements SmsService {
	@Autowired
	private LogRepository logRepository;
	@Autowired
	private UserRepository userRepository;
	
	private final RestTemplate restTemplate = new RestTemplate();
	
//	RestTemplate restTemplate = RestTemplateFactory.getRestTemplateWithCert();

//	@Autowired
//	@Qualifier("unsafeRestTemplate")
//	private RestTemplate restTemplate;
	@Override
	public ResponseEntity<?> sendPing4Sms(String mobileno, String amount, int type, String cusmobileno, String ip,
			String username) {
		try {

			String API_KEY = "b42108bc680febc9c9400b00fe4824e5";
			String SENDER = "SCNAFZ";
			String BASE_URL = "https://site.ping4sms.com/api/smsapi";
			String templateId = getTemplateId(type);
			String sms = getMessage(type, amount);
			String url = "";

			if (type == 1) {
				url = BASE_URL + "?key=" + API_KEY + "&route=2" + "&sender=" + SENDER + "&number=" + mobileno + "&sms="
						+ UriUtils.encode(sms, StandardCharsets.UTF_8) + "&templateid=" + templateId;
			} else{
				url = BASE_URL + "?key=" + API_KEY + "&route=2" + "&sender=" + SENDER + "&number=" + cusmobileno
						+ "&sms=" + UriUtils.encode(sms, StandardCharsets.UTF_8) + "&templateid=" + templateId;
			}
//			return ResponseEntity.ok(restTemplate.getForObject(url, String.class)); 

			System.out.println("url:" + url);
			ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
			boolean msgResult = response.getStatusCode() == HttpStatus.OK;
			System.out.println("response:" + response);
			User usr = userRepository.getLoginByUsername(username);
			Long userid = usr != null ? usr.getId() : 0l;
			String remarks = (type == 2) ? "Package Recharge" : (type == 1) ? "Lco Online Recharge" : "Expiry Message";

			String msgRes = msgResult ? "Success" : "Failure";
			String data = "opmobileno:" + mobileno + "customermobile:" + cusmobileno + ":amount:" + amount
					+ ":msgresponse:" + msgRes;

			insertLog(ip, remarks, data, userid);

			return ResponseEntity.ok(new MessageResponse("SMS sent: " + msgRes));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}

	private void insertLog(String ip, String remarks, String data, Long userid) {

		try {

			Log l = new Log(ip, remarks, "Sms Service", data, Dateformat.getcurrentdatetime(), userid);
			logRepository.save(l);
		} catch (Exception e) {
			System.out.println("Exception in insertlog:" + e.getMessage());
		}
	}

	public String getTemplateId(int type) {
		String templateid = "";
		try {
			if (type == 1) {
				// operator wallet recharge
				templateid = "1607100000000321394";
			} else if (type == 2) {
				// package recharge
				templateid = "1607100000000321393";
			} else if (type == 3) {
				// expiry message
				templateid = "1607100000000321396";

			}
		} catch (Exception e) {
			System.out.println("template id" + e.getMessage());
		}
		return templateid;
	}

	public String getMessage(int type, String amount) {
		String msg = "";
		try {

			if (type == 1) {
				// operator wallet recharge
				msg = "Dear Customer, Payment of amount Rs." + amount
						+ " is received. Thank You From Siddeshwar Cable Network.";
			} else if (type == 2) {
				// package recharge
				msg = "Dear Customer, Payment of amount Rs." + amount
						+ " is received for cable services, for Help office -8792145574. Thank You from Siddeshwar Cable Network.";
			} else if (type == 3) {
				// expiry message
				msg = "Dear Customer Please recharge your STB for discontinuing your service,Office - 8792145574. Ignore if recharged.Siddeshwar Cable Network";

			}
		} catch (Exception e) {
			System.out.println("msg " + e.getMessage());
		}
		return msg;
	}
	

	@Override
	public ResponseEntity<?> sendTextSms(String mobileno, String amount, int type, String customername, String remarks,
			String customerno, String VoucherNo, String curbal, String expirydate, String username, String ip) {
		try {

			String senderid = "UDAYTV";
			String BASE_URL = "http://www.smsidea.co.in/sendsms.aspx";
//			String frommobile = "9904409946";
			String frommobile = "9978603822";
			String password = "cable@123@cable";
//String sms="";
			String sms = getTextMessage(type, amount, customername, remarks, customerno, VoucherNo, curbal, expirydate);
//			String url = BASE_URL + "?" + "&mobile=" + frommobile + "&pass=" + password + "&senderid=" + senderid
//					+ "&to=" + mobileno + "&msg=" + UriUtils.encode(sms, StandardCharsets.UTF_8);

			
			sms = sms.trim().replaceAll("\\s+", " "); // optional cleanup

			URI uri = UriComponentsBuilder
			        .fromHttpUrl(BASE_URL)
			        .queryParam("mobile", frommobile)
			        .queryParam("pass", password)
			        .queryParam("senderid", senderid)
			        .queryParam("to", mobileno)
			        .queryParam("msg", sms)
			        .build()
			        .encode()
			        .toUri();
			System.out.println("sms:"+sms+"url:"+uri.toString());

			HttpHeaders headers = new HttpHeaders();
			headers.set("User-Agent", "Mozilla/5.0");
			headers.setAccept(Collections.singletonList(MediaType.TEXT_PLAIN));

			HttpEntity<String> entity = new HttpEntity<>(headers);

			ResponseEntity<String> response = restTemplate.exchange(uri, HttpMethod.GET, entity, String.class);
			
//			ResponseEntity<String> response = restTemplate.getForEntity(uri, String.class);

			System.out.println("Status: " + response.getStatusCode());
			System.out.println("Response Body: " + response.getBody());
//			return ResponseEntity.ok(restTemplate.getForObject(url, String.class));
			
//			ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
			
			
			System.out.println("api rsponse:"+response);
			boolean msgResult = response.getStatusCode() == HttpStatus.OK;
			System.out.println("response:" + response);
			User usr = userRepository.getLoginByUsername(username);
			Long userid = usr != null ? usr.getId() : 0l;
			remarks = (type == 2) ? "Package Recharge" : (type == 1) ? "Lco Online Recharge" : "Other";

			String msgRes = msgResult ? "Success" : "Failure";
			String data = "customermobile:" + mobileno + ":amount:" + amount + ":msgresponse:" + msgRes;

			insertLog(ip, remarks, data, userid);

			return ResponseEntity.ok(new MessageResponse("SMS sent: " + msgRes));
		} 
//			catch (HttpStatusCodeException e) {
//		    System.out.println("HTTP Error: " + e.getStatusCode());
//		    System.out.println("Response Body: " + e.getResponseBodyAsString());
//		    e.printStackTrace();
//		    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("HTTP Error: " + e.getMessage()));
//		}
catch (Exception e) {
//		    e.printStackTrace();
		    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("General Error: " + e.getMessage()));
		}
	}

	public String getTextMessage(int type, String amount, String customername, String remarks, String customerno,
			String VoucherNo, String curbal, String expirydate) {
		String msg = "";
		try {

			String RechargeDate = Dateformat.getcurrentdatetime();
			if (type == 1) {
				// operator wallet recharge
				msg = "Dear " + customername + " your Recharge " + RechargeDate + " and Amount Rs. " + amount + " And "
						+ remarks + " UDAY TV.";
			} else if (type == 2) {
				// package recharge
				msg = "Dear Subscriber " + customername + " No: " + customerno + " Bill No is:" + VoucherNo + " Date : "
						+ RechargeDate + " Amount is: " + amount + " And Rest Balance is :" + curbal
						+ " Pay Successfully Thanks UDAY TV.";
			} else if (type == 3) {
				// expiry message
				msg = "Dear " + customername + " CustomerID :  " + customerno + " Your services will expire on "
						+ expirydate + " UDAY TV.";

			}
		} catch (Exception e) {
			System.out.println("msg " + e.getMessage());
		}
		return msg;
	}

}
