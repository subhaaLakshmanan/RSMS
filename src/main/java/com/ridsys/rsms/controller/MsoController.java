package com.ridsys.rsms.controller;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.ridsys.rsms.request.MsoUpdateRequest;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.MsoService;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/mso")
@Validated
public class MsoController {

	@Autowired
	private MsoService msoService;

	@GetMapping("/getMsoDetails")
	public ResponseEntity<?> getMsoDetails(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username) {
		if (role != null && username != null) {
			return msoService.getMsoDetails();
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@PostMapping("/uploadMsoLogo")
	public ResponseEntity<?> uploadMsoLogo(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "file is must") MultipartFile file) {
		if (role != null && username != null && file != null) {
			return msoService.uploadMsoLogo(file);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@PostMapping("/updateMso")
	public ResponseEntity<?> updateMso(@Valid @RequestBody MsoUpdateRequest mq) {
		if (mq != null) {
			return msoService.updateMso(mq);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	

}
