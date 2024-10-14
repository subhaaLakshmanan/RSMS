package com.ridsys.rsms.controller;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.apache.commons.math3.fitting.leastsquares.ParameterValidator;

//import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ridsys.rsms.DTO.OperatorDTO;
import com.ridsys.rsms.DTO.Operator_permissionDTO;
import com.ridsys.rsms.repository.LcoBusinessRepository;
import com.ridsys.rsms.request.AreaRequest;
import com.ridsys.rsms.request.CreateOperatorRequest;
import com.ridsys.rsms.request.RechargeRequest;
import com.ridsys.rsms.request.StreetRequest;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.OperatorService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/operator")
@Validated
public class OperatorController {
	@Autowired
	private OperatorService opertorService;

	@PostMapping("/createOperator")
	public ResponseEntity<?> createOperator(@Valid @RequestBody CreateOperatorRequest requestobject)
			throws IOException {
		System.out.println("req:" + requestobject);
		return opertorService.createOperators(requestobject);
	}

	@PostMapping("/EditOperator")
	public ResponseEntity<?> editOperator(@Valid @RequestBody OperatorDTO editobj) {
		if (editobj == null || editobj.equals("")) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		} else {
			return opertorService.EditOperator(editobj);
		}

	}

	@PostMapping("/setOperatorPermission")
	public ResponseEntity<?> editOperatorPermission(@Valid @RequestBody Operator_permissionDTO obj) {
		if (obj == null || obj.equals("")) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		} else {
			return opertorService.EditOperatorPermission(obj);
		}
	}

	@PostMapping("/CreateLcoBussiness")
	public ResponseEntity<?> setLcoBusiness(
			@RequestParam("businessname") @NotEmpty(message = "business name is required") String businessname,
			@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username) {

		return opertorService.createLcoBusiness(businessname);

	}

	@GetMapping("/getOperatorlist")
	public ResponseEntity<?> getoperatorlist(@RequestParam @NotNull(message = "role is required") String role,
			@RequestParam @NotNull(message = "username is required") String username) {

		return opertorService.getOperatorList();

	}

//get operator details operator id 0 means load all operator details
	@GetMapping("/getOperatorDetails")
	public ResponseEntity<?> getOperatorDetails(@RequestParam @NotNull(message = "role is required") String role,
			@RequestParam @NotNull(message = "username is required") String username,
			@RequestParam @NotNull(message = "operatorid is required") Integer operatorid) {

		return opertorService.getOperatorDetails(role, operatorid);

	}

	@GetMapping("/getlcoBusinesslist")
	public ResponseEntity<?> getlcobusinesslist(@RequestParam @NotNull(message = "role is required") String role,
			@RequestParam @NotNull(message = "username is required") String username) {

		return opertorService.gelcoBusinessList();

	}

	@GetMapping("/getPaymentGatewayList")
	public ResponseEntity<?> getpaymentgatewaylist(@RequestParam @NotNull(message = "role is required") String role,
			@RequestParam @NotNull(message = "username is required") String username) {

		return opertorService.getPaymentGatewayList();

	}

	@GetMapping("/getAreaListByOperatorId")
	public ResponseEntity<?> getarealistbyoperator(@RequestParam @NotNull(message = "role is required") String role,
			@RequestParam @NotNull(message = "username is required") String username,
			@RequestParam @NotNull(message = "operator id is required") Integer operatorid) {

		return opertorService.getAreaListByOperatorId(operatorid);

	}

	@PostMapping("/CreateArea")
	public ResponseEntity<?> createarea(@Valid @RequestBody AreaRequest area) {
		if (area.getRole() == null || area.getRole().isEmpty() || area.getUsername() == null
				|| area.getUsername().isEmpty() || area.getOperatorid() == null || area.getOperatorid() == 0
				|| area.getName() == null || area.getName().isEmpty() || area.getPincode() == null
				|| area.getPincode() == 0) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		} else {
			return opertorService.createArea(area);
		}
	}

	@PostMapping("/UpdateArea")
	public ResponseEntity<?> updatearea(@Valid @RequestBody AreaRequest area) {
		if (area.getRole() == null || area.getRole().isEmpty() || area.getUsername() == null
				|| area.getUsername().isEmpty() || area.getOperatorid() == null || area.getOperatorid() == 0
				|| area.getName() == null || area.getName().isEmpty() || area.getPincode() == null
				|| area.getPincode() == 0 || area.getId() == 0) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		} else {
			return opertorService.UpdateArea(area);
		}
	}

	@GetMapping("/getAreaDetailsById")
	public ResponseEntity<?> getareadetailsbyid(@RequestParam @NotNull(message = "role is required") String role,
			@RequestParam @NotNull(message = "username is required") String username, @RequestParam int id) {
		if (role == null || role.isEmpty() || username == null || username.isEmpty() || id == 0) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		} else {
			return opertorService.getAreaDetailsById(id);
		}
	}

	@GetMapping("/GetStreetListByAreaId")
	public ResponseEntity<?> getstreetlistbyareaid(@RequestParam @NotNull(message = "role is required") String role,
			@RequestParam @NotNull(message = "username is required") String username, @RequestParam Integer areaid) {
		if (role == null || role.isEmpty() || username == null || username.isEmpty() || areaid == 0 || areaid == null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		} else {
			return opertorService.getStreetListByAreaId(areaid);
		}
	}

	@PostMapping("/CreateStreet")
	public ResponseEntity<?> createstreet(@Valid @RequestBody StreetRequest street) {
		if (street.getRole() == null || street.getRole().isEmpty() || street.getUsername() == null
				|| street.getUsername().isEmpty() || street.getAreaid() == null || street.getAreaid() == 0
				|| street.getStreetname() == null || street.getStreetname().isEmpty()) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		} else {
			return opertorService.createStreet(street);
		}
	}

	@PostMapping("/UpdateStreet")
	public ResponseEntity<?> updatestreet(@Valid @RequestBody StreetRequest street) {
		if (street.getRole() == null || street.getRole().isEmpty() || street.getUsername() == null
				|| street.getUsername().isEmpty() || street.getAreaid() == null || street.getAreaid() == 0
				|| street.getStreetname() == null || street.getStreetname().isEmpty() || street.getId() == 0) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		} else {
			return opertorService.UpdateStreet(street);
		}
	}

	@GetMapping("/GetStreetDetailsById")
	public ResponseEntity<?> getstreetdetailsbyid(
			@RequestParam @NotNull(message = "role is required") @NotEmpty(message = "role is must") String role,
			@RequestParam @NotNull(message = "username is required") @NotEmpty(message = "Username is must") String username,
			@RequestParam @NotNull(message = "ID is required") @Positive(message = "ID must be positive") Integer id) {

		return opertorService.getStreetDetailsById(id);

	}

	@GetMapping("/GetPackagewiseRechargeDetailsforPiechart")
	public ResponseEntity<?> getpackagewiserechargedetails(
			@RequestParam @NotNull(message = "role is required") @NotEmpty(message = "role is must") String role,
			@RequestParam @NotNull(message = "username is required") @NotEmpty(message = "Username is must") String username,
			@RequestParam @NotNull(message = "ID is required") @Positive(message = "ID must be positive") Integer packageid,
			@RequestParam @NotNull(message = "Operator ID is required") @Positive(message = "Operator Id must be positive") Integer operatorid) {

		return opertorService.getrechargeDetailsforPieChart(packageid, operatorid);

	}

	@GetMapping("/GetPackagewiseRechargeDetailsforBarchart")
	public ResponseEntity<?> getpackagewiserechargedetailsbarchart(
			@RequestParam @NotNull(message = "role is required") @NotEmpty(message = "role is must") String role,
			@RequestParam @NotNull(message = "username is required") @NotEmpty(message = "Username is must") String username,
			@RequestParam @NotNull(message = "opertor ID is required") @Positive(message = "operator ID must be positive") Integer operatorid) {

		return opertorService.getrechargeDetailsforBarChart(operatorid);

	}

	@GetMapping("CheckRechargeCredentials")
	public ResponseEntity<?> checkrechargecredentials(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotEmpty(message = "userid is required") String userid,
			@RequestParam @NotEmpty(message = "password is required") String password,
			@RequestParam @NotNull(message = "type is must") Integer type) {
		return opertorService.checkRechargeCredentials(userid, password, role,type);
	}

	@GetMapping("/GetRechargeDetailsByFdTdOpid")
	public ResponseEntity<?> getrechargedetails(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotEmpty(message = "fromdate is required") String fromdate,
			@RequestParam @NotEmpty(message = "todate is required") String todate,
			@RequestParam @NotNull(message = "Operator id is required") Integer operatorid) {
		return opertorService.getRechargeDetailsByFromDateTodateOperatorid(fromdate, todate, operatorid, role);
	}

	@PostMapping("/bulkOperatorRecharge")
	public ResponseEntity<?> bulkoperatorrecharge(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "Opertor is required") @NotEmpty(message = "Operator is must") List<Integer> operatorlist,
			@RequestParam @NotNull(message = "Amount is required") Double amount,
			@RequestParam @NotNull(message = "remarks is required") String remarks) {

		return opertorService.BulkOperatorRecharge(operatorlist, amount, remarks);

	}

	@PostMapping("/singleOperatorRecharge")
	public ResponseEntity<?> singleoperatorrecharge(@Valid @RequestBody RechargeRequest recharge,
			HttpServletRequest request) {

		return opertorService.singleOperatorRecharge(recharge, request);

	}

	@GetMapping("/getRechargeDetailsByDate")
	public ResponseEntity<?> getRechargeDetaisByDate(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "date is must") @NotEmpty(message = "date is required") String date) {
		return opertorService.getRechargeDetailsByDate(date);
	}

	@GetMapping("/getRecharegDetailsByYearAndMonth")
	public ResponseEntity<?> getrechargedetailsbyyearandmonth(
			@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "month is must") Integer month,
			@RequestParam @NotNull(message = "Year is must") Integer year) {
		return opertorService.getRechargeDetailsByYearAndMonth(month, year);
	}

	@GetMapping("/getRechargeDetailsByYear")
	public ResponseEntity<?> getrechargedetailsbyyear(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "Year is must") Integer year) {
		return opertorService.getRechargeDetailsByYear(year);
	}

	@GetMapping("/getRefundListByOperatorId")
	public ResponseEntity<?> getrefundlistbyoperatorid(
			@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "isenablesmartcard is must") Boolean isenablesmartcard) {
		return opertorService.getRefundDetailsByOperatorId(operatorid,isenablesmartcard);
	}

	@GetMapping("/getRefundListByOperatorIdAndSmartcard")
	public ResponseEntity<?> getrefundlistbyoperatoridandsmartcard(
			@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "smartcard is must") @NotEmpty(message = "smartcard is must") String smartcard) {
		return opertorService.getRefundDetailsByOperatoridSmartcard(operatorid, smartcard);

	}

	@GetMapping("/getRechargeDetailsById")
	public ResponseEntity<?> getrechargedetailsbyid(
			@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "id is must") Integer id) {
		return opertorService.getRechargeDetailsById(id);
	}
	
	@PostMapping("/refundAmount")
	public ResponseEntity<?> refundamount(
			@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "id is must") Integer id,
			@RequestParam @NotNull(message = "amount is required") Double amount,
			@RequestParam @NotEmpty(message = "remarks is required") String remarks,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "isenable smartcard is required") Boolean isenablesmartcard,
			HttpServletRequest request) {
		return opertorService.RefundAmount(id,amount,remarks,operatorid,isenablesmartcard,request);
	}

}
