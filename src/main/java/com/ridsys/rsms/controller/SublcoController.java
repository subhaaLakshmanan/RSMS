package com.ridsys.rsms.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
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

import com.ridsys.rsms.request.SublcoCreateRequest;
import com.ridsys.rsms.request.SublcoUpdateRequest;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.SublcoService;

import lombok.NonNull;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/sublco")
@Validated
public class SublcoController {
	@Autowired
	private SublcoService sublcoService;

	@GetMapping("/getAllSublcoListByOperatorId")
	public ResponseEntity<?> getAllSublcoListByOperatorId(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid) {
		if (role != null && username != null && operatorid != null) {
			return sublcoService.getAllSublcoListByOperatorId(operatorid);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@PostMapping("/sublcoCreate")
	public ResponseEntity<?> getAllSublcoListByOperatorId(@Valid @RequestBody SublcoCreateRequest sub) {
		if (sub != null) {
			return sublcoService.sublcoCreate(sub);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@PostMapping("/sublcoUpdate")
	public ResponseEntity<?> sublcoUpdate(@Valid @RequestBody SublcoUpdateRequest sub) {
		if (sub != null) {
			return sublcoService.sublcoUpdate(sub);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@PostMapping("/sublcoDelete")
	public ResponseEntity<?> sublcoDelete(@RequestParam @NotBlank(message = "role can't be empty") String role,
			@RequestParam @NotBlank(message = "username is not empty and username is not null") String username,
			@RequestParam @NotEmpty(message = "id is not empty") @NotNull(message = "id is not null") List<Integer> id,
			@RequestParam @NotNull(message = "type is must") Boolean type) {
		if (role != null && username != null && id != null && type != null) {
			System.out.println("username:" + username);
			return sublcoService.sublcoDelete(id, type);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getallAreaList")
	public ResponseEntity<?> getallAreaList(@RequestParam @NotBlank(message = "role can't be empty") String role,
			@RequestParam @NotBlank(message = "username is not empty") String username,
			@RequestParam @NotNull(message = "id is not null") Integer retailerid,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid) {
		if (role != null && username != null && retailerid != null && operatorid != null) {
			System.out.println("username:" + username);
			return sublcoService.getallAreaList(retailerid, operatorid);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@PostMapping("/sublcoUpdateArea")
	public ResponseEntity<?> sublcoUpdateArea(@RequestParam @NotBlank(message = "role can't be empty") String role,
			@RequestParam @NotBlank(message = "username is not empty") String username,
			@RequestParam @NotNull(message = "id is not null") Integer retailerid,
			@RequestParam @NotNull(message = "arealist is must") @NotEmpty(message = "arealist is not empty") String arealist,
			@RequestParam @NotNull(message = "webtype is must") Boolean webtype,
			@RequestParam @NotNull(message = "areatype is must") Boolean areatype) {
		if (role != null && username != null && retailerid != null && arealist != null) {
			System.out.println("username:" + username);
			return sublcoService.sublcoUpdateArea(retailerid, arealist,webtype,areatype);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getsublcoDatewiseReport")
	public ResponseEntity<?> getsublcoDatewiseReport(
			@RequestParam @NotBlank(message = "role can't be empty") String role,
			@RequestParam @NotBlank(message = "username is not empty") String username,
			@RequestParam @NotNull(message = "retailerid is not null") Integer retailerid,
			@RequestParam @NotNull(message = "operatorid is not null") Integer operatorid,
			@RequestParam @NotBlank(message = "fromdate is not empty") String fromdate,
			@RequestParam @NotBlank(message = "todate is not empty") String todate) {
		if (role != null && username != null && retailerid != null && operatorid != null && fromdate != null
				&& todate != null) {
			System.out.println("username:" + username);
			return sublcoService.getsublcoDatewiseReport(retailerid, operatorid, fromdate, todate);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getsublcoMonthwiseReport")
	public ResponseEntity<?> getsublcoMonthwiseReport(
			@RequestParam @NotBlank(message = "role can't be empty") String role,
			@RequestParam @NotBlank(message = "username is not empty") String username,
			@RequestParam @NotNull(message = "retailerid is not null") Integer retailerid,
			@RequestParam @NotNull(message = "operatorid is not null") Integer operatorid,
			@RequestParam @NotNull(message = "fromdate is not empty") Integer month,
			@RequestParam @NotNull(message = "todate is not empty") Integer year) {
		if (role != null && username != null && retailerid != null && operatorid != null && month != null
				&& year != null && month != 0 && year != 0) {
			System.out.println("username:" + username);
			return sublcoService.getsublcoMonthwiseReport(retailerid, operatorid, month, year);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getsublcoMonthwisePdfReport")
	public ResponseEntity<?> getsublcoMonthwisePdfReport(
			@RequestParam @NotBlank(message = "role can't be empty") String role,
			@RequestParam @NotBlank(message = "username is not empty") String username,
			@RequestParam @NotNull(message = "retailerid is not null") Integer retailerid,
			@RequestParam @NotNull(message = "operatorid is not null") Integer operatorid,
			@RequestParam @NotNull(message = "fromdate is not empty") Integer month,
			@RequestParam @NotNull(message = "todate is not empty") Integer year, HttpServletResponse response) {
		if (role != null && username != null && retailerid != null && operatorid != null && month != null
				&& year != null && month != 0 && year != 0) {
			System.out.println("username:" + username);
			return sublcoService.getsublcoMonthwisePdfReport(retailerid, operatorid, month, year, response);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getallPermissionList")
	public ResponseEntity<?> getallPermissionList(@RequestParam @NotBlank(message = "role can't be empty") String role,
			@RequestParam @NotBlank(message = "username is not empty") String username,
			@RequestParam @NotNull(message = "id is not null") Integer retailerid) {
		if (role != null && username != null && retailerid != null) {
			System.out.println("username:" + username);
			return sublcoService.getallPermissionList(retailerid);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@PostMapping("/sublcoUpdatePermission")
	public ResponseEntity<?> sublcoUpdatePermission(
			@RequestParam @NotBlank(message = "role can't be empty") String role,
			@RequestParam @NotBlank(message = "username is not empty") String username,
			@RequestParam @NotNull(message = "retailerid is not null") Integer retailerid,
			@RequestParam @NotBlank(message = "permission list is must") String permissionlist,
			@RequestParam @NotNull(message = "webtype is must") Boolean webtype,
			@RequestParam @NotNull(message = "permissiontype is must") Boolean permissiontype
			
			) {
		if (role != null && username != null && retailerid != null && permissionlist != null) {
			System.out.println("username:" + username);
			return sublcoService.sublcoUpdatePermission(retailerid, permissionlist,webtype,permissiontype);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getPaymentGateWayList")
	public ResponseEntity<?> getPaymentGateWayList(@RequestParam @NotBlank(message = "role can't be empty") String role,
			@RequestParam @NotBlank(message = "username is not empty") String username) {
		if (role != null && username != null) {
			return sublcoService.getPaymentGateWayList();
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@PostMapping("/sublcoUpdatePaymentGateway")
	public ResponseEntity<?> sublcoUpdatePaymentGateway(
			@RequestParam @NotBlank(message = "role can't be empty") String role,
			@RequestParam @NotBlank(message = "username is not empty") String username,
			@RequestParam @NotNull(message = "retailerid is must") Integer retailerid,
			@RequestParam @NotNull(message = "paymentgatewayid is must") Integer paymentid) {
		if (role != null && username != null) {
			return sublcoService.sublcoUpdatePaymentGateway(retailerid, paymentid);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	// get login sublco details
	@GetMapping("/getSublcoDetails")
	public ResponseEntity<?> getSublcoDetails(@RequestParam @NotBlank(message = "role is must") String role,
			@NotBlank(message = "username is must") String username) {
		return sublcoService.getSublcoDetails(role, username);
	}

	@GetMapping("/getSublcoLoginDashboardCount")
	public ResponseEntity<?> getSublcoLoginDashboardCount(@RequestParam @NotBlank(message = "role is must") String role,
			@NotBlank(message = "username is must") String username,
			@NotNull(message = "retailer id is must") Integer retailerid) {
		return sublcoService.getSublcoLoginDashboardCount(role, username, retailerid);
	}

	@PostMapping("/changeSublcoPassword")
	public ResponseEntity<?> changeSublcoPassword(@RequestParam @NotBlank(message = "role is must") String role,
			@NotBlank(message = "username is must") String username,
			@NotBlank(message = "oldpassword is must") String oldpassword,
			@NotBlank(message = "newpassword is must") String newpassword,
			@NotBlank(message = "confirmpassword is must") String confirmpassword,
			@NotNull(message = "retailerid is must") Integer retailerid, HttpServletRequest request) {
		return sublcoService.changeSublcoPassword(oldpassword, newpassword, confirmpassword, retailerid,role,username);
	}

	@PostMapping("/sublcoOnlineInitialRequest")
	public ResponseEntity<?> sublcoOnlineInitialRequest(@RequestParam @NotBlank(message = "role is must") String role,
			@NotBlank(message = "username is must") String username, @NotNull(message = "amount is must") Double amount,
			@NotNull(message = "operatorid is must") Integer retailerid, HttpServletRequest request) {
		return sublcoService.sublcoOnlineInitialRequest(amount, retailerid, request);
	}

	@PostMapping("/sublcoOnlineFailurelRecharge")
	public ResponseEntity<?> sublcoOnlineFailurelRecharge(@RequestParam @NotBlank(message = "role is must") String role,
			@NotBlank(message = "username is must") String username, @NotNull(message = "amount is must") Double amount,
			@NotNull(message = "retailerid is must") Integer retailerid,
			@NotBlank(message = "transactionid is must") String transactionid,
			@NotBlank(message = "paymentstatus is must") String paymentstatus,
			@NotBlank(message = "hash is must") String hash, HttpServletRequest request) {
		return sublcoService.sublcoOnlineFailurelRecharge(amount, retailerid, transactionid, paymentstatus, hash);
	}
	@GetMapping("/getSublcoRechargeHistory")
	public ResponseEntity<?> getSublcoRechargeHistory(@RequestParam @NotBlank(message = "role is must") String role,
			@NotBlank(message = "username is must") String username,
			@NotNull(message = "fromdate is must") String fromdate,
			@NotBlank(message = "todate is must")String todate,
			@NotNull(message = "retailerid is must")Integer retailerid,
			@NotNull(message = "status")Integer status) {
		return sublcoService.getSublcoRechargeHistory(fromdate,todate, retailerid,status);
	}
	
	@PostMapping("/sublcoRazorpayOnlineInitialRequest")
	public ResponseEntity<?> sublcoOnlinerechargeRazorpayInitialRequest(@RequestParam @NotBlank(message = "role is must") String role,
			@NotBlank(message = "username is must") String username, @NotNull(message = "amount is must") Double amount,
			@NotNull(message = "retailerid")Integer retailerid,
			@NotBlank(message = "device id is must")String android_id,@NotBlank(message = "android id is must")String device_id,
			@NotNull(message = "type is must")Integer type, HttpServletRequest request) {
		return sublcoService.sublcoOnlinerechargeRazorpayInitialRequest(amount,retailerid,android_id,device_id,type,role,request);
	}
	@PostMapping("/sublcoRazorpayOnlineFailureOrSuccessRecharge")
	public ResponseEntity<?> sublcoRazorpayOnlineFailureOrSuccessRecharge(@RequestParam @NotBlank(message = "role is must") String role,
			@NotBlank(message = "username is must") String username,
			@NotNull(message = "retailerid is must") Integer retailerid,
			@NotBlank(message = "orderid")String orderid,
			@NotBlank(message = "rsmsorderid")String rsmsorderid,
			@NotBlank(message = "signature")String signature,
			@NotBlank(message = "paymentid")String paymentid,
			@NotNull(message = "status")Boolean status,
			@NotNull(message = "type is must")Integer type,
			@NotBlank(message = "device id is must")String android_id,
			@NotBlank(message = "android id is must")String device_id,
			 HttpServletRequest request) {
		return sublcoService.sublcoRazorpayFailureorSuccess(retailerid,orderid,rsmsorderid,signature,paymentid,status,type,role,android_id,device_id,request);
	}
	
	
	
	@PostMapping("/sublcoAgripayOnlineRechargeRequest")
	public ResponseEntity<?> sublcoAgripayOnlineRechargeRequest(@RequestParam @NotBlank(message = "role is must") String role,
			@NotBlank(message = "username is must") String username, @NotNull(message = "amount is must") Double amount,
			@NotNull(message = "retailerid")Integer retailerid,
			@NotBlank(message = "device id is must")String android_id,@NotBlank(message = "android id is must")String device_id,
			@NotNull(message = "type is must")Integer type, HttpServletRequest request) {
		return sublcoService.sublcoAgripayOnlineRechargeRequest(retailerid,amount,android_id,device_id,role,type,request);
	}
	
	@PostMapping("/sublcoAgripayFailureorSuccess")
	public ResponseEntity<?> sublcoAgripayFailureorSuccess(@RequestParam @NotBlank(message = "role is must") String role,
			@NotBlank(message = "username is must") String username, 
						@NotNull(message = "retailerid is must") Integer retailerid,
			@NotBlank(message = "transactionid is must") String response,
			@NotBlank(message = "device id is must")String android_id,@NotBlank(message = "android id is must")String device_id,
			@NotNull(message = "type is must")Integer type,
			 HttpServletRequest request) {
		return sublcoService.sublcoAgripayFailureorSuccess(retailerid,response,android_id,device_id,type,role,request);
	}
	
	
	
}
