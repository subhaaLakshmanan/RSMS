package com.ridsys.rsms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Role;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ridsys.rsms.request.MailRequest;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.MailService;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/mail")
public class MailController {
	@Autowired
	MailService mailService;

	@PostMapping("/sendMail")
	public ResponseEntity<?> sendmail(@Validated @RequestBody MailRequest mq) {
		if (mq != null) {
			return mailService.sendmail(mq);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getMailList")
	public ResponseEntity<?> getMailList(@RequestParam String role, @RequestParam String username) {
		if (role != null && !role.equals("") && username != null && !username.equals("")) {
			return mailService.getMailList();
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}

	}

	@GetMapping("/getMail")
	public ResponseEntity<?> getMail(@RequestParam String role, @RequestParam String username, @RequestParam Long id) {
		if (role != null && !role.equals("") && username != null && !username.equals("") && id != 0) {
			return mailService.getMail(id);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}

	}

	@PostMapping("/resendMail")
	public ResponseEntity<?> resendmail(@RequestParam String role, @RequestParam String username,
			@RequestParam Long id) {
		if (role != null && !role.equals("") && username != null && !username.equals("") && id != 0) {
			return mailService.resendmail(id);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}

	}
}
