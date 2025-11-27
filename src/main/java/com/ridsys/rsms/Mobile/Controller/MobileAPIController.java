package com.ridsys.rsms.Mobile.Controller;

import javax.servlet.http.HttpServletRequest;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ridsys.rsms.service.SubscriberService;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/mobile")
public class MobileAPIController {
	
	@Autowired
	private SubscriberService subscriberService;

	@PostMapping("/QRSmartcardMigration")
	public ResponseEntity<?> QRSmartcardMigration(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotBlank(message = "smartcard is required") String smartcard,
			@RequestParam @NotNull(message = "operatorid is required") Integer operatorid,
			@RequestParam @NotNull(message = "subid is required") Integer subid,
			@RequestParam @NotBlank(message = "android_id is must")String android_id,
	@RequestParam @NotBlank(message = "device_id is must")String device_id,
			 HttpServletRequest request) {
		return subscriberService.QRSmartcardMigration(role, username, smartcard,operatorid,subid,android_id,device_id,request);
	}
}
