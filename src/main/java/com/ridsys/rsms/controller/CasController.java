package com.ridsys.rsms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.CasService;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/cas")
public class CasController {
	@Autowired
	CasService casService;

	@GetMapping("/getcaslist")
	public ResponseEntity<?> getcaslist(@RequestParam String role, @RequestParam String username) {
		if (role != null && username != null) {
			return casService.getallcaslist();
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("check Your Input"));
		}
	}

}
