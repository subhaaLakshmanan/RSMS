package com.ridsys.rsms.service;

import java.util.List;


import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.ridsys.rsms.request.CreateHybridUserRequest;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.security.HybridClientConfig;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
//@FeignClient(name = "user-check", url = "http://rbdigital.ridsys.in:8585/Hybrid", configuration = HybridClientConfig.class)
//@FeignClient(name = "user-check", url = "http://rdigital.ridsys.in:8585/Hybrid", configuration = HybridClientConfig.class)
//@FeignClient(name = "user-check", url = "http://amareshwara.ridsys.in:8585/Hybrid", configuration = HybridClientConfig.class)
@FeignClient(name = "user-check", url = "http://192.168.70.201:8989/Hybrid", configuration = HybridClientConfig.class)
//@FeignClient(name = "user-check", url = "http://scnw.ridsys.in:8585/Hybrid", configuration = HybridClientConfig.class)
//@FeignClient(name = "user-check", url = "http://103.183.47.213:8585/Hybrid", configuration = HybridClientConfig.class)
//@FeignClient(name = "user-check", url = "https://cas.ridsys.in:8585/Hybrid", configuration = HybridClientConfig.class)
//@FeignClient(name = "user-check", url = "https://jcmpy.ridsys.in:8585/Hybrid", configuration = HybridClientConfig.class)
public interface HybridClient {

	@GetMapping(value = "/api/user/getUserValidation")
	ResponseEntity<?> getUserValidation(@RequestParam String role, @RequestParam String username,
			@RequestParam String mobileno);

	@PostMapping(value = "/api/user/CreateUser")
	ResponseEntity<MessageResponse> CreateUser(@RequestBody CreateHybridUserRequest hybriduserreq);

	@PostMapping("/api/user/TransferLco")
	ResponseEntity<?> TransferLco(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "newoperatorid is must") Long newoperatorid,
			@RequestParam @NotNull(message = "oldoperatorid is must") Long oldoperatorid,
			@RequestParam @NotBlank(message = "userid is must") String userids,
			@RequestParam @NotBlank(message = "areaname is must")String areaname);

	@PostMapping("/api/user/EditUser")
	ResponseEntity<?> EditUser(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "customername is must") String customername,
			@RequestParam @NotBlank(message = "mobileno is must") String mobileno,
			@RequestParam @NotBlank(message = "password is must") String password,
			@RequestParam @NotBlank(message = "area is must") String area,
			@RequestParam @NotNull(message = "hybridid is must") Long hybridid,
			@RequestParam @NotNull(message = "status")Boolean status
			);

	@GetMapping(value = "/api/user/getUserValidationByHybridid")
	ResponseEntity<?> getUserValidationByHybridid(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "mobileno is must") String mobileno,
			@RequestParam @NotNull(message = "hybridid is must") Long hybridid);

	@PostMapping("/api/user/PasswordUpdate")
	ResponseEntity<?> PasswordUpdate(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "hybridid is must") Long hybridid,
			@RequestParam @NotBlank(message = "password is must") String password,
			@RequestParam @NotNull(message = "ishybrid") Boolean ishybrid);

}
