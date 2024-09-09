package com.ridsys.rsms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.BulkService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/bulk/")
public class BulkController {
	@Autowired
	BulkService bulkService;

	@GetMapping("/getFirstTimeActivationListByDate")
	public ResponseEntity<?> getfirsttimeactivationlist(@RequestParam String role, @RequestParam String username,
			@RequestParam String remarks, @RequestParam String date) {
		if (role == null || role.isEmpty() || username.isEmpty() || username == null || remarks == null
				|| remarks.isEmpty() || date == null || date.isEmpty()) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please Check your input"));
		} else {
			return bulkService.getFirstimeActivationFilterlist(remarks, date);
		}

	}

	@GetMapping("/getFristTimeActivationRefresh")
	public ResponseEntity<?> getfirsttimerefresh(@RequestParam String role, @RequestParam String username,
			@RequestParam String remarks) {
		if (role == null || role.isEmpty() || username.isEmpty() || username == null || remarks == null
				|| remarks.isEmpty()) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please Check your input"));
		} else {
			return bulkService.getFirstimeActivationRefresh(remarks);
		}

	}

	@GetMapping("/getPackageListForFirstTimeActivation")
	public ResponseEntity<?> getpackagelistforfirsttimeActivatin(@RequestParam String role,
			@RequestParam String username, @RequestParam int type) {
		if (role == null || role.isEmpty() || username.isEmpty() || username == null || type == 0) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please Check your input"));
		} else {
			return bulkService.getPackageListForFirstTimeActivation(type);
		}

	}

	@PostMapping("/uploadFirsttimeActivation")
	public ResponseEntity<?> uploadfirsttimeactivation(@RequestBody String role, @RequestParam String username,
			@RequestParam MultipartFile file, @RequestParam int packageid, @RequestParam int type,
			@RequestParam int plantype, @RequestParam String plan) {
		//type is 1 is activation 2 is deactivation // plan type is plan,date to date,date // plan is based on plan type value
		if (role == null || role.isEmpty() || username.isEmpty() || username == null || packageid == 0 || type == 0
				|| file == null || file.isEmpty() || plantype == 0 || plan == null || plan.isEmpty()) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please Check your input"));
		} else {
			return bulkService.uploadFirsttimeActivation(file, packageid, type, plantype, role, plan);
		}

	}

}
