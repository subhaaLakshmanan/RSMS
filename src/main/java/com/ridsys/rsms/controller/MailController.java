package com.ridsys.rsms.controller;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import org.springframework.beans.factory.annotation.Autowired;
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
@Validated
public class MailController {
	@Autowired
	MailService mailService;

	@PostMapping("/sendMail")
	public ResponseEntity<?> sendmail(@Valid @RequestBody MailRequest mq) {
		if (mq != null) {
			return mailService.sendmail(mq);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getMailList")
	public ResponseEntity<?> getMailList(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username) {

		return mailService.getMailList();

	}

	@GetMapping("/getMail")
	public ResponseEntity<?> getMail(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "id is must") Long id) {
		if (id != 0 && id != null) {
			return mailService.getMail(id);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}

	}

	@PostMapping("/resendMail")
	public ResponseEntity<?> resendmail(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "id is must") Long id) {
		if (id != 0 && id != null) {
			return mailService.resendmail(id);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}

	}
}
