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
import com.ridsys.rsms.request.AreaUpdateRequest;
import com.ridsys.rsms.request.CreateOperatorRequest;
import com.ridsys.rsms.request.RechargeRequest;
import com.ridsys.rsms.request.StreetRequest;
import com.ridsys.rsms.request.StreetUpdateRequest;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.OperatorService;

import javax.servlet.http.HttpServletRequest;
import javax.validation.ConstraintViolationException;
import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;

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
		if (requestobject != null) {
			return opertorService.createOperators(requestobject);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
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

		if (role != null && username != null && businessname != null) {
			return opertorService.createLcoBusiness(businessname);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

	@GetMapping("/getOperatorlist")
	public ResponseEntity<?> getoperatorlist(@RequestParam @NotNull(message = "role is required") String role,
			@RequestParam @NotNull(message = "username is required") String username) {

		if (role != null && username != null) {
			return opertorService.getOperatorList();
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

//get operator details operator id 0 means load all operator details
	@GetMapping("/getOperatorDetails")
	public ResponseEntity<?> getOperatorDetails(@RequestParam @NotNull(message = "role is required") String role,
			@RequestParam @NotNull(message = "username is required") String username,
			@RequestParam @NotNull(message = "operatorid is required") Integer operatorid) {

		if (role != null && operatorid != null) {
			return opertorService.getOperatorDetails(role, operatorid);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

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

		if (operatorid != null) {
			return opertorService.getAreaListByOperatorId(operatorid);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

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
	public ResponseEntity<?> updatearea(@Valid @RequestBody AreaUpdateRequest area) {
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
			@RequestParam @NotNull(message = "username is required") String username,
			@RequestParam @NotNull(message = "id is must") Integer id) {
		if (role == null || role.isEmpty() || username == null || username.isEmpty() || id == 0 || id == null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		} else {
			return opertorService.getAreaDetailsById(id);
		}
	}

	@GetMapping("/GetStreetListByAreaId")
	public ResponseEntity<?> getstreetlistbyareaid(@RequestParam @NotNull(message = "role is required") String role,
			@RequestParam @NotNull(message = "username is required") String username,
			@RequestParam @NotNull(message = "areaid is must") Integer areaid) {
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
	public ResponseEntity<?> updatestreet(@Valid @RequestBody StreetUpdateRequest street) {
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

		if (id != null) {
			return opertorService.getStreetDetailsById(id);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

	@GetMapping("/GetPackagewiseRechargeDetailsforPiechart")
	public ResponseEntity<?> getpackagewiserechargedetails(
			@RequestParam @NotNull(message = "role is required") @NotEmpty(message = "role is must") String role,
			@RequestParam @NotNull(message = "username is required") @NotEmpty(message = "Username is must") String username,
			@RequestParam @NotNull(message = "ID is required") @Positive(message = "ID must be positive") Integer packageid,
			@RequestParam @NotNull(message = "Operator ID is required") @Positive(message = "Operator Id must be positive") Integer operatorid) {

		if (packageid != null && operatorid != null) {
			return opertorService.getrechargeDetailsforPieChart(packageid, operatorid);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

	@GetMapping("/GetPackagewiseRechargeDetailsforBarchart")
	public ResponseEntity<?> getpackagewiserechargedetailsbarchart(
			@RequestParam @NotNull(message = "role is required") @NotEmpty(message = "role is must") String role,
			@RequestParam @NotNull(message = "username is required") @NotEmpty(message = "Username is must") String username,
			@RequestParam @NotNull(message = "opertor ID is required") @Positive(message = "operator ID must be positive") Integer operatorid) {

		if (operatorid != null) {
			return opertorService.getrechargeDetailsforBarChart(operatorid);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

	@GetMapping("CheckRechargeCredentials")
	public ResponseEntity<?> checkrechargecredentials(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotEmpty(message = "userid is required") String userid,
			@RequestParam @NotEmpty(message = "password is required") String password,
			@RequestParam @NotNull(message = "type is must") Integer type) {

		if (role != null && username != null && type != null && password != null && userid != null) {
			return opertorService.checkRechargeCredentials(userid, password, role, type);
		} else {

			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/GetRechargeDetailsByFdTdOpid")
	public ResponseEntity<?> getrechargedetails(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotEmpty(message = "fromdate is required") String fromdate,
			@RequestParam @NotEmpty(message = "todate is required") String todate,
			@RequestParam @NotNull(message = "Operator id is required") Integer operatorid) {
		if (role != null && fromdate != null && todate != null && operatorid != null && username != null) {
			return opertorService.getRechargeDetailsByFromDateTodateOperatorid(fromdate, todate, operatorid, role);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@PostMapping("/bulkOperatorRecharge")
	public ResponseEntity<?> bulkoperatorrecharge(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "operatorlist is required") @NotEmpty(message = "Operatorlist is must") List<Integer> operatorlist,
			@RequestParam @NotNull(message = "Amount is required") Double amount,
			@RequestParam @NotNull(message = "remarks is required") String remarks) {

		if (role != null && username != null && operatorlist != null && amount != null && remarks != null) {
			return opertorService.BulkOperatorRecharge(operatorlist, amount, remarks);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

	@PostMapping("/singleOperatorRecharge")
	public ResponseEntity<?> singleoperatorrecharge(@Valid @RequestBody RechargeRequest recharge,
			HttpServletRequest request) {

		if (recharge != null) {
			return opertorService.singleOperatorRecharge(recharge, request);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

	@GetMapping("/getRechargeDetailsByDate")
	public ResponseEntity<?> getRechargeDetaisByDate(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "date is must") @NotEmpty(message = "date is required") String date) {
		if (role != null && username != null && date != null) {
			return opertorService.getRechargeDetailsByDate(date);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getRecharegDetailsByYearAndMonth")
	public ResponseEntity<?> getrechargedetailsbyyearandmonth(
			@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "month is must") Integer month,
			@RequestParam @NotNull(message = "Year is must") Integer year) {
		if (role != null && username != null && month != null && year != null) {
			return opertorService.getRechargeDetailsByYearAndMonth(month, year);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getRechargeDetailsByYear")
	public ResponseEntity<?> getrechargedetailsbyyear(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "Year is must") Integer year) {
		if (role != null && year != null && username != null) {
			return opertorService.getRechargeDetailsByYear(year);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getRefundListByOperatorId")
	public ResponseEntity<?> getrefundlistbyoperatorid(
			@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "isenablesmartcard is must") Boolean isenablesmartcard) {
		if (role != null && username != null && operatorid != null && isenablesmartcard != null) {
			return opertorService.getRefundDetailsByOperatorId(operatorid, isenablesmartcard);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getRefundListByOperatorIdAndSmartcard")
	public ResponseEntity<?> getrefundlistbyoperatoridandsmartcard(
			@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "smartcard is must") @NotEmpty(message = "smartcard is must") String smartcard) {
		if (role != null && username != null && operatorid != null && operatorid!=0 && smartcard != null) {
			return opertorService.getRefundDetailsByOperatoridSmartcard(operatorid, smartcard);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getRechargeDetailsById")
	public ResponseEntity<?> getrechargedetailsbyid(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "id is must") Integer id) {
		if (id != null) {
			return opertorService.getRechargeDetailsById(id);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@PostMapping("/refundAmount")
	public ResponseEntity<?> refundamount(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "id is must") Integer id,
			@RequestParam @NotNull(message = "amount is required") Double amount,
			@RequestParam @NotEmpty(message = "remarks is required") String remarks,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "isenable smartcard is required") Boolean isenablesmartcard,
			HttpServletRequest request) {

		if (role != null && id != null && amount != null && remarks != null && operatorid != null
				&& isenablesmartcard != null) {
			return opertorService.RefundAmount(id, amount, remarks, operatorid, isenablesmartcard, request);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	// getting operator invoice bill

	@GetMapping("/getAllOperatorInvoiceBillByMonthYear")
	public ResponseEntity<?> getAllOperatorInvoiceBillByMonthYear(
			@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "month is must") Integer month,
			@RequestParam @NotNull(message = "year is must") Integer year) {
		if (role != null && username != null && month != null && year != null) {
			return opertorService.getAllOperatorInvoiceBillByMonthYear(month, year);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	// operator invoice bill generation
	@PostMapping("/generateOperatorInvoiceBill")
	public ResponseEntity<?> getrechargedetailsbyid(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "month is must") Integer month,
			@RequestParam @NotNull(message = "year is must") Integer year) {
		if (role != null && username != null && month != null && year != null) {
			return opertorService.generateOperatorInvoiceBill(month, year);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getAllAreaList")
	public ResponseEntity<?> getAllAreaList(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username) {

		if (role != null && username != null && !role.equals("") && !username.equals("")) {
			return opertorService.getAllAreaList();
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check  your input"));
		}

	}

	@PostMapping("/activeORDeactiveArea")
	public ResponseEntity<?> activeORDeactiveArea(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "selectedareaid is must") List<Integer> id,
			@RequestParam @NotNull(message = "type is must") Boolean type) {

		if (role != null && username != null && !role.equals("") && !username.equals("") && id != null && type!=null) {
			return opertorService.activeORDeactiveArea(id,type);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check  your input"));
		}

	}
	@GetMapping("/getAllStreetList")
	public ResponseEntity<?> getAllStreetList(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username) {

		if (role != null && username != null && !role.equals("") && !username.equals("")) {
			return opertorService.getAllStreetList();
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check  your input"));
		}

	}
	@PostMapping("/activeORDeactiveStreet")
	public ResponseEntity<?> activeORDeactiveStreet(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "selectedstreetid is must") List<Integer> id,
			@RequestParam @NotNull(message = "type is must") Boolean type) {

		if (role != null && username != null && !role.equals("") && !username.equals("") && id != null && type!=null) {
			return opertorService.activeORDeactiveStreet(id,type);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check  your input"));
		}

	}

}
