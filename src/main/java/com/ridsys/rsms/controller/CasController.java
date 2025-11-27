package com.ridsys.rsms.controller;

import java.util.List;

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

import com.ridsys.rsms.request.CasMasterCreateRequest;
import com.ridsys.rsms.request.CasMasterUpdateRequest;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.CasService;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/cas")
@Validated
public class CasController {
	@Autowired
	CasService casService;

	@GetMapping("/getcaslist") // active caslist
	public ResponseEntity<?> getcaslist(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username) {
		if (role != null && username != null) {
			return casService.getallcaslist(role);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("check Your Input"));
		}
	}

	@GetMapping("/getAllCasList") // all cas list
	public ResponseEntity<?> getAllCasList(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username) {
		if (role != null && username != null) {
			return casService.getAllCasList();
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("check Your Input"));
		}
	}

	@PostMapping("/createCas")
	public ResponseEntity<?> createCas(@Valid @RequestBody CasMasterCreateRequest cc) {
		if (cc != null) {
			return casService.createCas(cc);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("check Your Input"));
		}
	}

	@PostMapping("/updateCas")
	public ResponseEntity<?> updateCas(@Valid @RequestBody CasMasterUpdateRequest cc) {
		if (cc != null) {
			return casService.updateCas(cc);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}
	
	@PostMapping("/activeORDeactiveCas")
	public ResponseEntity<?> activeORDeactiveCas(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotEmpty(message = "selectedcasid is must")List<Integer> id,
			@RequestParam @NotNull(message = "type is must") Boolean type) {
		if (role != null && username != null && id!=null && type!=null) {
			return casService.activeORDeactiveCas(id,type);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("check Your Input"));
		}
	}

}
