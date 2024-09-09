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

import com.ridsys.rsms.request.ScrollVersionRequest;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.ScrollVersionService;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/scroll")
public class ScrollingController {

	@Autowired
	ScrollVersionService scrollversionService;

	@PostMapping("/sendscroll")
	public ResponseEntity<?> sendscroll(@Validated @RequestBody ScrollVersionRequest sq) {

		if (sq != null && !sq.equals("")) {

			return scrollversionService.sendscroll(sq);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check Your Input"));

		}

	}

	@GetMapping("/getScrollversionList")
	public ResponseEntity<?> getscrolllist(@Validated @RequestParam String role, @RequestParam String username) {
		if (role != null && username != null && !role.equals("") && !username.equals("")) {
			return scrollversionService.getscrolllist();
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check Your Input"));
		}
	}

	@PostMapping("/stopscrollmsg")
	public ResponseEntity<?> stopscrollmsg(@RequestParam int id, @RequestParam String role,
			@RequestParam String username) {
		if (role != null && username != null && !role.equals("") && !username.equals("") && id != 0) {
			return scrollversionService.stopscrollmsg(id);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check Your Input"));
		}
	}

	@GetMapping("/getScrollversion")
	public ResponseEntity<?> getscrollversion(@RequestParam int id, @RequestParam String role,
			@RequestParam String username) {
		if (role != null && username != null && !role.equals("") && !username.equals("") && id != 0) {
			return scrollversionService.getscrollversion(id);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check Your Input"));
		}
	}
}
