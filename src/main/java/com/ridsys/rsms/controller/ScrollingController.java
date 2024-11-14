package com.ridsys.rsms.controller;

import javax.validation.Valid;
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

import com.ridsys.rsms.request.ScrollVersionRequest;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.ScrollVersionService;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/scroll")
@Validated
public class ScrollingController {

	@Autowired
	ScrollVersionService scrollversionService;

	@PostMapping("/sendscroll")
	public ResponseEntity<?> sendscroll(@Valid @RequestBody ScrollVersionRequest sq) {

		if (sq != null && !sq.equals("")) {

			return scrollversionService.sendscroll(sq);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check Your Input"));

		}

	}

	@GetMapping("/getScrollversionList")
	public ResponseEntity<?> getscrolllist(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username) {
		if (role != null && username != null && !role.equals("") && !username.equals("")) {
			return scrollversionService.getscrolllist();
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check Your Input"));
		}
	}

	@PostMapping("/stopscrollmsg")
	public ResponseEntity<?> stopscrollmsg(@RequestParam @NotNull(message = "id is must") Integer id,
			@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username) {
		if (role != null && username != null && !role.equals("") && !username.equals("") && id != 0 && id != null) {
			return scrollversionService.stopscrollmsg(id);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check Your Input"));
		}
	}

	@GetMapping("/getScrollversion")
	public ResponseEntity<?> getscrollversion(@RequestParam @NotNull(message = "id is must") Integer id,
			@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username) {
		if (role != null && username != null && !role.equals("") && !username.equals("") && id != 0 && id != null) {
			return scrollversionService.getscrollversion(id);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check Your Input"));
		}
	}
}
