package com.ridsys.rsms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.ridsys.rsms.request.SubscriberCreateRequest;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.SubscriberService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/subscriber")
@Validated
public class SubscriberController {
	@Autowired
	SubscriberService subscriberService;

	@PostMapping("/createSubscriber")
	public ResponseEntity<?> createSubscriber(@Valid @RequestBody SubscriberCreateRequest sq) {
		if (sq != null) {
			return subscriberService.createSubscriber(sq);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check  your input"));
		}
	}

	@GetMapping("/getSubscriberList")
	public ResponseEntity<?> getsubscriberlist(@RequestParam String role, @RequestParam String username,
			@RequestParam int status) {

		if (role != null && username != null && !role.equals("") && !username.equals("")) {
			return subscriberService.getsubscriberlist(role, status);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check  your input"));
		}

	}

	@GetMapping("/getExpirySubscriberByOperator")
	public ResponseEntity<?> getExpirySubscriberList(@RequestParam String role, @RequestParam String username,
			@RequestParam int operatorid, @RequestParam String fromdate, @RequestParam String todate,
			@RequestParam int format) {

		if (role != null && username != null && !role.equals("") && !username.equals("") && format != 0
				&& fromdate != null && todate != null && !fromdate.equals("") && !todate.equals("")) {
			return subscriberService.getexpirysubscriberlist(operatorid, fromdate, todate, format, role);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check  your input"));
		}

	}

	@GetMapping("/getOperatorListforSubInsert")
	public ResponseEntity<?> getoperatorlist(@RequestParam String role, @RequestParam String username) {

		if (role != null && username != null && !role.equals("") && !username.equals("")) {
			return subscriberService.getoperatorlist(role);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check  your input"));
		}

	}

	@GetMapping("/getAreaListByOperatorid")
	public ResponseEntity<?> getarealistbyopid(@RequestParam String role, @RequestParam String username,
			@RequestParam int operatorid) {

		if (role != null && username != null && !role.equals("") && !username.equals("") && operatorid != 0) {
			return subscriberService.getarealistbyOperatorid(operatorid);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check  your input"));
		}

	}

	@GetMapping("/getStreetListByAreaid")
	public ResponseEntity<?> getstreetlistbyareaid(@RequestParam String role, @RequestParam String username,
			@RequestParam int areaid) {

		if (role != null && username != null && !role.equals("") && !username.equals("") && areaid != 0) {
			return subscriberService.getstreetlistbyAreaid(areaid);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check  your input"));
		}

	}

	@GetMapping("/getAddresProofList")
	public ResponseEntity<?> getaddressprooflist(@RequestParam String role, @RequestParam String username) {

		if (role != null && username != null && !role.equals("") && !username.equals("")) {
			return subscriberService.getAddressprooflist();
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check  your input"));
		}

	}

	@GetMapping("/getIdProofList")
	public ResponseEntity<?> getidprooflist(@RequestParam String role, @RequestParam String username) {

		if (role != null && username != null && !role.equals("") && !username.equals("")) {
			return subscriberService.getIdprooflist();
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check  your input"));
		}

	}

	@PostMapping("/bulkSubscriberInsert")
	public ResponseEntity<?> bulksubscriberinsert(@RequestParam String role, @RequestParam String username,
			@RequestParam MultipartFile file, @RequestParam int operatorid, @RequestParam boolean isinsert) {
		if (role != null && username != null && !role.equals("") && !username.equals("") && file != null
				&& operatorid != 0 && !file.isEmpty()) {
			return subscriberService.BulkSubscriberInsert(file, operatorid, isinsert);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check  your input"));
		}

	}

	@GetMapping("/getActivePackagePlanList")
	public ResponseEntity<?> getpackageplanlist(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username) {
		if (role != null && username != null) {
			return subscriberService.getPackagePlanList();
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getActiveCasList")
	public ResponseEntity<?> getactivecaslist(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username) {
		if (role != null && username != null) {
			return subscriberService.getActiveCasList();
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}
	@GetMapping("/getSubDetailsBySubId")
	public ResponseEntity<?> getsubdetailsbysubid(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "subid is required")Integer subid) {
		if (role != null && username != null && subid!=0) {
			return subscriberService.getSubDetailsBySubId(subid);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}
	@GetMapping("/getSmartcardListBySubId")
	public ResponseEntity<?> getsmartcardlistbysubid(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "subid is required")Integer subid) {
		if (role != null && username != null && subid!=0) {
			return subscriberService.getSmartcardListBySubId(subid);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}
	
	@GetMapping("/getSearchDetails")
	public ResponseEntity<?> getsmartcardlistbysubid(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotEmpty(message = "searchname is required")String searchname) {
		if (role != null && username != null && searchname!=null) {
			return subscriberService.getSearchDetails(searchname,role);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}
}
