package com.ridsys.rsms.controller;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import com.ridsys.rsms.models.Fingerprint;
import com.ridsys.rsms.request.FingerprintRequest;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.FingerPrintService;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/fingerprint")
@Validated
public class FingprintController {
	@Autowired
	FingerPrintService fingerprintService;

	@PostMapping("/sendFingerPrint")
	public ResponseEntity<?> sendfingerpirnt(@Valid @RequestBody FingerprintRequest fp) {
		if (fp != null && !fp.equals("null")) {

			return fingerprintService.sendfingerprint(fp);
		} else {

			return ResponseEntity.badRequest().body(new MessageResponse("Please Check Your Input"));
		}

	}
	@PostMapping("/sendfingerprintSchedule")
	public ResponseEntity<?> sendfingerprintSchedule(@Valid @RequestBody FingerprintRequest fp) {
		if (fp != null && !fp.equals("null")) {

			return fingerprintService.sendfingerprintSchedule(fp);
		} else {

			return ResponseEntity.badRequest().body(new MessageResponse("Please Check Your Input"));
		}

	}
	@PostMapping("/stopFingerPrint")
	public ResponseEntity<?> stopfingerpirnt(@Valid @RequestBody FingerprintRequest fp) {
		if (fp != null && !fp.equals("")) {
			return fingerprintService.stopfingerprint(fp);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check Your Input"));
		}
	}
	
	@PostMapping("/stopFingerPrintSchedule")
	public ResponseEntity<?> stopFingerPrintSchedule(@Valid @RequestBody FingerprintRequest fp) {
		if (fp != null && !fp.equals("")) {
			return fingerprintService.stopFingerPrintSchedule(fp);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check Your Input"));
		}
	}

	@GetMapping("/getfingerprint")
	public ResponseEntity<?> initialloadfingerprint(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username) {
		
			return fingerprintService.loadinitialfingerprint();
		
	}
	
	
	@GetMapping("/getfingerprintListSchedule")
	public ResponseEntity<?> fingerprintSchedule(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,@RequestParam  boolean isschedule) {
		
			return fingerprintService.fingerprintSchedule(isschedule);
		
	}
}
