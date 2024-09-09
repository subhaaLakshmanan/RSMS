package com.ridsys.rsms.controller;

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

import com.ridsys.rsms.request.MessageRequest;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.MessageService;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/message")
public class MessageController {
	@Autowired
	MessageService messageService;

	@PostMapping("/sendmessage")
	public ResponseEntity<?> sendmessage(@Validated @RequestBody MessageRequest ms) {

		if (ms.getRole() != null && ms.getUsername() != null && !ms.getRole().equals("")
				&& !ms.getUsername().equals("")) {
			return messageService.sendmessage(ms);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check Your Input"));
		}
	}

	@GetMapping("/getMessageList")
	public ResponseEntity<?> getMessagelist(@RequestParam String role, @RequestParam String username) {
		if (role != null && username != null && !role.equals("") && !username.equals("")) {
			return messageService.getMessagelist();
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check Your Input"));
		}
	}

	@GetMapping("/getMessage")
	public ResponseEntity<?> getMessagelist(@RequestParam int id, @RequestParam String role,
			@RequestParam String username) {
		if (role != null && username != null && !role.equals("") && !username.equals("") && id != 0) {
			return messageService.getMessage(id);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check Your Input"));
		}
	}

	@PostMapping("/resendMessage")
	public ResponseEntity<?> resendMessage(@RequestParam int id, @RequestParam String role,
			@RequestParam String username) {
		if (role != null && username != null && !role.equals("") && !username.equals("") && id != 0) {
			return messageService.resendMessage(id);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check Your Input"));
		}
	}

	@PostMapping("/stopMessage")
	public ResponseEntity<?> stopMessage(@RequestParam String role, @RequestParam String username,
			@RequestParam int id) {
		if (role != null && username != null && !role.equals("") && !username.equals("") && id != 0) {
			return messageService.stopMessage(id);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check Your Input"));
		}
	}

}
