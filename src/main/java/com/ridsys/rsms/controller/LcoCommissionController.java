package com.ridsys.rsms.controller;

import java.util.List;

import org.apache.commons.codec.binary.StringUtils;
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

import com.ridsys.rsms.DTO.LcoCommissionDTO;
import com.ridsys.rsms.DTO.OperatorDTO;
import com.ridsys.rsms.request.AddMembershipRequest;
import com.ridsys.rsms.request.UpdateLcoMembershipRequest;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.LcoCommissionService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/lcocommission")
@Validated
public class LcoCommissionController {

	@Autowired
	private LcoCommissionService lcocommissionService;

	@GetMapping("/GetLcoGroupMasterList")
	public ResponseEntity<?> getlcogroupmasterlist(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username) {
		return lcocommissionService.getLcogroupmasterList();
	}

	@GetMapping("/getLcoCommissionListByLcoGroupId")
	public ResponseEntity<?> getlcocommissionlistbylcogroupid(
			@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "lco group id is must") Integer lcogroupid) {
		return lcocommissionService.getLcocommissionListByLcoGroupid(lcogroupid);
	}

	@GetMapping("/getLcoCommissionDetailsById")
	public ResponseEntity<?> getlcocommissionDetailsbyId(
			@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "Id is must") Integer id) {
		return lcocommissionService.getlcoCommissionDetailsById(id);
	}

	@PostMapping("updateLcoCommission")
	public ResponseEntity<?> updatelcocommission(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "Id is must") Integer id,
			@RequestParam @NotNull(message = "istax") Boolean istax,
			@RequestParam @NotNull(message = "ispercentage") Boolean ispercentage,
			@RequestParam @NotNull(message = "commission is must") Double commission) {
		return lcocommissionService.updateLcoCommission(id, istax, ispercentage, commission);
	}

	@GetMapping("/getproductMembershipList")
	public ResponseEntity<?> getproductMembershipList(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "product type is must") Integer producttype,
			@RequestParam @NotNull(message = "lco group id is must") Integer lcogroupid) {
		return lcocommissionService.getproductMembershipList(producttype, lcogroupid);
	}

	@PostMapping("/addProductMembership")
	public ResponseEntity<?> addproductmembership(@Valid @RequestBody AddMembershipRequest addmemreq) {
		return lcocommissionService.addProductMembsership(addmemreq.getProducttype(), addmemreq.getLcogroupid(),
				addmemreq.getLcocommissionlist(), addmemreq.getRole());
	}

	@GetMapping("/GetLcoGroupDetails")
	public ResponseEntity<?> getLcoGroupDetails(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username) {

		return lcocommissionService.getLcoGroupdetails();
				

	}

	@PostMapping("/createLcoGroup")
	public ResponseEntity<?> createlcogroup(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "group name  is must") @NotEmpty(message = "group name is required") String groupname) {
		return lcocommissionService.createLcoGroup(groupname);
	}
	@GetMapping("/getMembershipcountForPiechart")
		public ResponseEntity<?> getmembershipcountforreport(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username) {
		return lcocommissionService.getMembershipCountForReport();
	}
	
	@GetMapping("/getOperatorlistByGroupId")
	public ResponseEntity<?> getoperatorlistbylcogroupid(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "lco group id is must") Integer lcogroupid) {
		return lcocommissionService.getOperatorListByLcoGroupId(lcogroupid);
	}
	
	@GetMapping("/GetLcoGroupMasterListNotInLcogroupId")
	public ResponseEntity<?> getlcogroupmasterlistNotinid(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "lcogroupid is required") Integer lcogroupid) {
		return lcocommissionService.getLcogroupmasterListNotInLcogroupId(lcogroupid);
	}
	@PostMapping("/updateLcoMembership")
	public ResponseEntity<?> updatelcomembership(@Valid @RequestBody UpdateLcoMembershipRequest updatelcoreq) {
		System.out.println("updatelcoreqrole"+updatelcoreq.getRole()+"username:"+updatelcoreq.getUsername()+"lcogroupd:"+updatelcoreq.getLcogroupid()+"lcomemsshiplist:"+updatelcoreq.getLcomembershiplist());
		return lcocommissionService.updateLcoMembership(updatelcoreq);
	}
@GetMapping("/getOperatorMembershipFUP")
public ResponseEntity<?> getopertormembershipFUP(@RequestParam @NotEmpty(message = "role is required") String role,
		@RequestParam @NotEmpty(message = "username is required") String username) {
    return lcocommissionService.getOperatorMembershipFUPList();
}

@PostMapping("/createlcomembershipFUP")
public ResponseEntity<?> createlcomembershipfup(@RequestParam @NotEmpty(message = "role is required") String role,
		@RequestParam @NotEmpty(message = "username is required") String username,
		@RequestParam @NotNull(message = "operatorid is required") Integer operatorid,
		@RequestParam @NotNull(message = "used count is required") Integer usedcount,
		@RequestParam @NotNull(message = "share count is required") Integer sharecount) {
    return lcocommissionService.createLcoMembershipFUP(operatorid,usedcount,sharecount);
}
@GetMapping("/getLcoMembershipFUPDetails")
public ResponseEntity<?> getLcoMembershipFUPDetails(@RequestParam @NotEmpty(message = "role is required") String role,
		@RequestParam @NotEmpty(message = "username is required") String username,
		@RequestParam @NotNull(message = "id is required") Integer id) {
    return lcocommissionService.getLcoMembershipFUPDetails(id);
}
@PostMapping("/updateLcoMembershipFUPDetails")
public ResponseEntity<?> updateLcoMembershipFUPDetails(@RequestParam @NotEmpty(message = "role is required") String role,
		@RequestParam @NotEmpty(message = "username is required") String username,
		@RequestParam @NotNull(message = "id is required") Integer id,
		@RequestParam @NotNull(message = "share count is must") Integer sharecount,
		@RequestParam @NotNull(message = "lcogroupid is must") Integer lcogroupid) {
    return lcocommissionService.updateLcoMembershipFUPDetails(id,sharecount,lcogroupid);
}
	
}
