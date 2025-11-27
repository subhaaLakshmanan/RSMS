package com.ridsys.rsms.controller;

import javax.servlet.http.HttpServletRequest;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ridsys.rsms.models.MsoMaster;
import com.ridsys.rsms.repository.MsoMasterRepository;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.IsactiveService;
import com.ridsys.rsms.service.SmsService;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("api/sms")
public class SMSController {
	@Autowired
	private SmsService smsService;

	@Autowired
	private MsoMasterRepository msomasterRepository;

	@Autowired
	private IsactiveService is;

	@PostMapping("/normalSms")
	public ResponseEntity<?> sendsms(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "mobile is must") String mobile,
			@RequestParam @NotBlank(message = "amount is must") String amount,
			@RequestParam @NotNull(message = "type is must") Integer type,
			@RequestParam @NotNull(message = "client type is must") String client,
			@RequestParam @NotNull(message = "customer number is must") String cusmobileno,
			@RequestParam(required = false) String customername, @RequestParam(required = false) String remarks,
			@RequestParam(required = false) String customerno, @RequestParam(required = false) String voucherno,
			@RequestParam(required = false) String curbal, @RequestParam(required = false) String expirydate,
			HttpServletRequest request) {

		return processSms(mobile, amount, type, client, customername, remarks, customerno, voucherno, curbal,
				expirydate, request, username,cusmobileno);

	}

	private ResponseEntity<?> processSms(String mobile, String amount, int type, String client, String customername,
			String remarks, String customerno, String voucherNo, String curbal, String expirydate,
			HttpServletRequest request, String username,String customermobileno) {

		try {

			MsoMaster mso = msomasterRepository.getMsoMasterDetails();

			if (is.pink4sms.equals(mso.getMsgApiKey()) && client.contains(is.pink4sms)) { // Siddeshwar - ping4sms
				return smsService.sendPing4Sms(mobile, amount, type, customermobileno, request.getRemoteAddr(), username);

			} else if (is.textsms.equals(mso.getMsgApiKey()) && client.contains(is.textsms)) { // Sahyog - textsms
				return smsService.sendTextSms(customermobileno, amount, type, customername, remarks, customerno, voucherNo,
						curbal, expirydate, username, request.getRemoteAddr());
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("No Message service"));
			}
		} catch (Exception e) {
			System.out.println("Excetption in processms:" + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}
}
