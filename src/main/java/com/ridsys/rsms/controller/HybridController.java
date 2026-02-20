package com.ridsys.rsms.controller;

import java.util.Map;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.ridsys.rsms.service.HybridService;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/hybrid")
public class HybridController {

	@Autowired
	private HybridService hybridService;

	@GetMapping("/info")
	public Map<String, Object> gethybridinfo(@RequestParam @NotNull(message = "hybridid is must") Long hybridid,
			@RequestParam @NotBlank(message = "role is must") String role) {
		return hybridService.getHybridInfo(hybridid, role);
	}

	@PostMapping("/updateHybridId")
	public ResponseEntity<?> updatehybridid(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@NotNull(message = "hybridid is mut") Long hybridid,
			@NotBlank(message = "mobile no is must") String mobileno) {
		return hybridService.updatehybridid(hybridid, mobileno, role, username);
	}

	@PostMapping("/uploadPhoto")
	public ResponseEntity<?> uploadPhoto(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "file is must") MultipartFile file,
			@RequestParam @NotNull(message = "hybridid is must") Long hybridid,
			@RequestParam @NotNull(message = "type is must") Integer type

	) {
		// type 1 is oprator type 2 is subscriber
		return hybridService.uploadPhoto(file, hybridid, role, username, type);

	}

	@PostMapping("/passwordupdate")
	public ResponseEntity<?> updatepassword(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "hybridid is must") Long hybridid,
			@NotBlank(message = "password") String password) {
		return hybridService.updatepassword(role, hybridid, password);
	}

	@PostMapping("/checkUser")
	public ResponseEntity<?> checkUser(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "userid is must") String userid,
			@NotBlank(message = "mobileno") String mobileno, @RequestParam @NotNull(message = "id is must") int id) {
		return hybridService.checkUser(role, username, userid, mobileno, id);
	}

	@GetMapping("/getSublcoSublist")
	public ResponseEntity<?> getSublcoSublist(@RequestParam @NotNull(message = "hybrid id is must") Long hybridid,
			@RequestParam @NotBlank(message = "role is must") String role) {
		return hybridService.getSublcoSublist(role, hybridid);
	}

	@PostMapping("/updateUsernameHybridId")
	public ResponseEntity<?> updateUsernameHybridId(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@NotNull(message = "hybridid is mut") Long hybridid, @NotBlank(message = "userid no is must") String userid,
			@RequestParam @NotBlank(message = "password is must") String password,
			@NotNull(message = "id is must") Integer id, @NotBlank(message = "mobile is must") String mobileno) {
		return hybridService.updateUsernameHybridId(hybridid, userid, password, role, id, mobileno);
	}

	@PostMapping("/SubscriberEdit")
	public ResponseEntity<?> subscriberedit(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotNull(message = "hybridid is must") Long hybridid,
			@RequestParam @NotNull(message = "areaid is must") Integer areaid,
			@RequestParam @NotNull(message = "streetid is must") Integer streetid,
			@RequestParam @NotNull(message = "password is must") String password,
			@RequestParam @NotNull(message = "customer name is must") String customername,
			@RequestParam @NotEmpty(message = "mobileno is must") String mobileno) {
		return hybridService.subscriberEdit(hybridid, areaid, streetid, password, customername, mobileno);

	}

	@PostMapping("/userCheck")
	public ResponseEntity<?> userCheck(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "userid is must") String userid,
			@NotBlank(message = "mobileno") String mobileno) {
		return hybridService.userCheck(role, userid, mobileno);
	}

	

	
	@PostMapping("/updateUsernameMobileHybridId")
	public ResponseEntity<?> updateUsernameMobileHybridId(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@NotNull(message = "hybridid is mut") Long hybridid,
			@NotBlank(message = "mobile no is must") String mobileno,
			@NotBlank(message = "newuserid is mut") String newuserid,
			@NotBlank(message = "newmobileno no is must") String newmobileno,
			@NotBlank(message = "password is must")String password,
			@NotBlank(message = "olduserid is must")String olduserid

	) {
		return hybridService.updateUsernameMobileHybridId(hybridid, mobileno, role, username,newuserid,newmobileno,password,olduserid);
	}

//	@PostMapping("/EditUser")
//	public ResponseEntity<?>EditUser(@RequestParam @NotBlank(message="role is must") String role,@RequestParam @NotBlank(message="username is must")String username,@RequestParam @NotBlank(message="customername is must")String customername,@RequestParam @NotBlank(message="mobileno is must")String mobileno,@RequestParam @NotBlank(message="password is must")String password,
//			@RequestParam @NotBlank(message="area is must")String areaname,@RequestParam @NotNull(message="hybridid is must")Long hybridid)
//	{
//		return null;
//	}

}
