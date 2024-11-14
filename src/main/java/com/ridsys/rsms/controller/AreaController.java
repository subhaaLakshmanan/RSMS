package com.ridsys.rsms.controller;

import javax.validation.constraints.NotEmpty;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.AreaMstService;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/area")
public class AreaController {
	@Autowired
	AreaMstService areamstService;

	@GetMapping("/getallactivearea")
	public ResponseEntity<?> getallarealist(@RequestParam @NotEmpty(message = "role is must") String role, @RequestParam @NotEmpty(message = "username is must") String username) {
		if (role != null && username != null && !role.equals("") && !username.equals("")) {
			return areamstService.getallarealist();
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Check your input"));
		}
	}
}
