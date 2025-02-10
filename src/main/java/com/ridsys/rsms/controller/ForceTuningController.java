package com.ridsys.rsms.controller;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;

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

import com.ridsys.rsms.models.ForceTuning;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.ForceTuningService;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/force")
@Validated
public class ForceTuningController {
	@Autowired
	ForceTuningService forcetuningService;

	@PostMapping("/sendforce")
	public ResponseEntity<?> sendforce(@Valid @RequestBody ForceTuning ft) {
		if (ft.getRole() != null && ft.getUsername() != null && ft.getIntendid() != null && ft.getIntendto() != null
				&& !ft.getRole().equals("") && !ft.getUsername().equals("") && !ft.getIntendid().equals("")
				&& !ft.getIntendto().equals("")) {
			return forcetuningService.sendForce(ft);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check Your Input"));
		}
	}
	@GetMapping("/getForceTuningList")
	public ResponseEntity<?>getForceTuningList(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username)
	{
		return forcetuningService.getForceTuningList();
	}

}
