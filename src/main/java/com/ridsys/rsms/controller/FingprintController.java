package com.ridsys.rsms.controller;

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
public class FingprintController {
	@Autowired
	FingerPrintService fingerprintService;

	@PostMapping("/sendFingerPrint")
	public ResponseEntity<?> sendfingerpirnt(@Validated @RequestBody FingerprintRequest fp) {
		if (fp != null) {

			return fingerprintService.sendfingerprint(fp);
		} else {

			return ResponseEntity.badRequest().body(new MessageResponse("Please Check Your Input"));
		}

	}

	@PostMapping("/stopFingerPrint")
	public ResponseEntity<?> stopfingerpirnt(@Validated @RequestBody FingerprintRequest fp) {
		if (fp != null) {
			return fingerprintService.stopfingerprint(fp);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check Your Input"));
		}
	}

	@GetMapping("/getfingerprint")
	public ResponseEntity<?> initialloadfingerprint(@RequestParam String role, @RequestParam String username) {
		if (role != null && !role.equals("") && !username.equals("") && username != null) {
			return fingerprintService.loadinitialfingerprint();
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Check your input"));
		}
	}
}
