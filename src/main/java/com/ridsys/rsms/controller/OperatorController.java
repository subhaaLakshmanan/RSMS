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
import com.ridsys.rsms.responce.ApiResponse;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.responce.PagedResponse;
import com.ridsys.rsms.service.OperatorService;

import javax.servlet.http.HttpServletRequest;
import javax.validation.ConstraintViolationException;
import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;
import javax.websocket.OnOpen;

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
			@RequestParam("businessname") @NotBlank(message = "business name is required") String businessname,
			@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username) {

		return opertorService.createLcoBusiness(businessname);

	}

	@GetMapping("/getOperatorlist")
	public ResponseEntity<?> getoperatorlist(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotNull(message = "type is must") Integer type) {
		System.out.println("type:" + type);
		return opertorService.getOperatorList(type, role, username);

	}

//get operator details operator id 0 means load all operator details
	@GetMapping("/getOperatorDetails")
	public ResponseEntity<?> getOperatorDetails(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotNull(message = "operatorid is required") Integer operatorid) {

		return opertorService.getOperatorDetails(role, operatorid);

	}

	@GetMapping("/getAllOperatorDetails")
	public ResponseEntity<?> getAllOperatorDetails(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username) {

		return opertorService.getAllOperatorDetails();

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
			@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotNull(message = "ID is required") @Positive(message = "ID must be positive") Integer packageid,
			@RequestParam @NotNull(message = "Operator ID is required") @Positive(message = "Operator Id must be positive") Integer operatorid) {

		if (packageid != 0 && operatorid != 0) {
			return opertorService.getrechargeDetailsforPieChart(packageid, operatorid);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

	@GetMapping("/GetPackagewiseRechargeDetailsforBarchart")
	public ResponseEntity<?> getpackagewiserechargedetailsbarchart(
			@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotNull(message = "opertor ID is required") @Positive(message = "operator ID must be positive") Integer operatorid) {

		if (operatorid != 0) {
			return opertorService.getrechargeDetailsforBarChart(operatorid);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

	@GetMapping("CheckRechargeCredentials")
	public ResponseEntity<?> checkrechargecredentials(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotBlank(message = "userid is required") String userid,
			@RequestParam @NotBlank(message = "password is required") String password,
			@RequestParam @NotNull(message = "type is must") Integer type) {

		if (type != 0) {
			return opertorService.checkRechargeCredentials(userid, password, role, type);
		} else {

			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/GetRechargeDetailsByFdTdOpid")
	public ResponseEntity<?> getrechargedetails(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotBlank(message = "fromdate is required") String fromdate,
			@RequestParam @NotBlank(message = "todate is required") String todate,
			@RequestParam @NotNull(message = "Operator id is required") Integer operatorid) {

		return opertorService.getRechargeDetailsByFromDateTodateOperatorid(fromdate, todate, operatorid, role);

	}

	@PostMapping("/bulkOperatorRecharge")
	public ResponseEntity<?> bulkoperatorrecharge(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotNull(message = "operatorlist is required") @NotEmpty(message = "Operatorlist is must") List<Integer> operatorlist,
			@RequestParam @NotNull(message = "Amount is required") Double amount,
			@RequestParam @NotNull(message = "remarks is required") String remarks) {

		if (amount != 0 && operatorlist.size() > 0) {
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
	public ResponseEntity<?> getRechargeDetaisByDate(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotBlank(message = "date is required") String date) {

		return opertorService.getRechargeDetailsByDate(date);

	}

	@GetMapping("/getRecharegDetailsByYearAndMonth")
	public ResponseEntity<?> getrechargedetailsbyyearandmonth(
			@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotNull(message = "month is must") Integer month,
			@RequestParam @NotNull(message = "Year is must") Integer year) {
		if (year != 0 && month != 0) {
			return opertorService.getRechargeDetailsByYearAndMonth(month, year);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getRechargeDetailsByYear")
	public ResponseEntity<?> getrechargedetailsbyyear(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotNull(message = "Year is must") Integer year) {
		if (year != 0) {
			return opertorService.getRechargeDetailsByYear(year);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getRefundListByOperatorId")
	public ResponseEntity<?> getrefundlistbyoperatorid(
			@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "isenablesmartcard is must") Boolean isenablesmartcard) {
		if (operatorid != 0) {
			return opertorService.getRefundDetailsByOperatorId(operatorid, isenablesmartcard);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getRefundListByOperatorIdAndSmartcard")
	public ResponseEntity<?> getrefundlistbyoperatoridandsmartcard(
			@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotBlank(message = "smartcard is must") String smartcard) {
		if (operatorid != 0) {
			return opertorService.getRefundDetailsByOperatoridSmartcard(operatorid, smartcard);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getRechargeDetailsById")
	public ResponseEntity<?> getrechargedetailsbyid(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotNull(message = "id is must") Integer id) {
		if (id != 0) {
			return opertorService.getRechargeDetailsById(id);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@PostMapping("/refundAmount")
	public ResponseEntity<?> refundamount(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotNull(message = "id is must") Integer id,
			@RequestParam @NotNull(message = "amount is required") Double amount,
			@RequestParam @NotBlank(message = "remarks is required") String remarks,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "isenable smartcard is required") Boolean isenablesmartcard,
			HttpServletRequest request) {

		if (id != 0 && operatorid != 0 && amount != 0) {
			return opertorService.RefundAmount(id, amount, remarks, operatorid, isenablesmartcard, request);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	// getting operator invoice bill

	@GetMapping("/getAllOperatorInvoiceBillByMonthYear")
	public ResponseEntity<?> getAllOperatorInvoiceBillByMonthYear(
			@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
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
	public ResponseEntity<?> getrechargedetailsbyid(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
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

		return opertorService.getAllAreaList();

	}

	@PostMapping("/activeORDeactiveArea")
	public ResponseEntity<?> activeORDeactiveArea(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "selectedareaid is must") List<Integer> id,
			@RequestParam @NotNull(message = "type is must") Boolean type) {

		if (id.size() > 0) {
			return opertorService.activeORDeactiveArea(id, type);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check  your input"));
		}

	}

	@GetMapping("/getAllStreetList")
	public ResponseEntity<?> getAllStreetList(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username) {

		return opertorService.getAllStreetList();

	}

	@PostMapping("/activeORDeactiveStreet")
	public ResponseEntity<?> activeORDeactiveStreet(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "selectedstreetid is must") List<Integer> id,
			@RequestParam @NotNull(message = "type is must") Boolean type) {

		if (id.size() > 0) {
			return opertorService.activeORDeactiveStreet(id, type);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check  your input"));
		}

	}

	@GetMapping("/getOpDetails")
	public ResponseEntity<?> getOpDetails(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username) {
		return opertorService.getOpDetails(role, username);
	}

	@GetMapping("/getOperatorLoginDashboardCount")
	public ResponseEntity<?> getOperatorLoginDashboardCount(
			@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username) {
		return opertorService.getOperatorLoginDashboardCount(role, username);
	}

	@GetMapping("/getMonthWiseRechargeBarchart")
	public ResponseEntity<?> getMonthWiseRechargeBarchart(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "month is must") int month,
			@RequestParam @NotNull(message = "year is must") int year,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid) {
		return opertorService.getMonthWiseRechargeBarchart(month, year, operatorid);
	}

	@GetMapping("/getMonthWisePackageRechargePiechart")
	public ResponseEntity<?> getMonthWisePackageRechargePiechart(
			@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "month is must") int month,
			@RequestParam @NotNull(message = "year is must") int year,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid) {
		return opertorService.getMonthWisePackageRechargePiechart(month, year, operatorid);
	}

	@PostMapping("/getLcoPaymentGatewayDetails")
	public ResponseEntity<?> lcogetPaymentGatewayDetails(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid, HttpServletRequest request) {
		return opertorService.lcogetPaymentGatewayDetails(operatorid);
	}

	@PostMapping("/lcoOnlineInitialRequest")
	public ResponseEntity<?> lcoOnlineInitialRequest(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "amount is must") Double amount,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid, HttpServletRequest request) {
		return opertorService.lcoOnlineInitialRequest(amount, operatorid, request);
	}

	@PostMapping("/lcoOnlineFailurelRecharge")
	public ResponseEntity<?> lcoOnlineFailurelRecharge(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "amount is must") Double amount,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotBlank(message = "transactionid is must") String transactionid,
			@RequestParam @NotBlank(message = "paymentstatus is must") String paymentstatus,
			@RequestParam @NotBlank(message = "hash is must") String hash, HttpServletRequest request) {
		return opertorService.lcoOnlineFailurelRecharge(amount, operatorid, transactionid, paymentstatus, hash);
	}

	@PostMapping("/ChangeLcoPassword")
	public ResponseEntity<?> ChangeLcoPassword(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "oldpassword is must") String oldpassword,
			@RequestParam @NotBlank(message = "newpassword is must") String newpassword,
			@RequestParam @NotBlank(message = "confirmpassword is must") String confirmpassword,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid, HttpServletRequest request) {
		return opertorService.ChangeLcoPassword(oldpassword, newpassword, confirmpassword, operatorid, role, username);
	}

	@GetMapping("/getPackageList")
	public ResponseEntity<?> getPackageList(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "type is must") Integer type) {
		return opertorService.getPackageList(operatorid, type);
	}

	@GetMapping("/getOperatorAllStreetList")
	public ResponseEntity<?> getOperatorAllStreetList(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid) {
		return opertorService.getOperatorAllStreetList(operatorid);
	}

	// for distributor get lcolist
	@GetMapping("/getAllLcoList")
	public ResponseEntity<?> getAllLcoList(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid) {
		return opertorService.getAllLcoList(operatorid);
	}

	@GetMapping("/checkLcoForceMessage")
	public ResponseEntity<?> checkLcoForceMessage(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid

	) {
		return opertorService.checkLcoForceMessage(operatorid);
	}

	@PostMapping("/lcoOfflineWalletShare")
	public ResponseEntity<?> lcoOfflineWalletShare(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "selected operatorid is must") Integer selectedopid,
			@RequestParam @NotNull(message = "amount is must") Double amount,
			@RequestParam @NotBlank(message = "remarks is must") String remarks

	) {
		return opertorService.lcoOfflineWalletShare(operatorid, selectedopid, amount, remarks);
	}

	@PostMapping("/updateLcoDiscountBytype")
	public ResponseEntity<?> updateLcoDiscountBytype(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "discount type must") Integer discount_type,
			@RequestParam @NotNull(message = "isdiscount is must") Boolean isdiscount

	) {
		return opertorService.updateLcoDiscountBytype(operatorid, discount_type, isdiscount);
	}

	@GetMapping("/getLcoDiscountListByOpidAreaid")
	public ResponseEntity<?> getLcoDiscountListByOpidAreaid(
			@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "areaid is must") Integer areaid,
			@RequestParam @NotNull(message = "type is must") Integer type,
			@RequestParam @NotNull(message = "ismso") Boolean ismso,
			@RequestParam @NotNull(message = "packagetype") Integer packagetype) {
		return opertorService.getLcoDiscountListByOpidAreaid(operatorid, areaid, type, ismso, packagetype);
	}

	@GetMapping("/getSmartcardWiseDiscountList")
	public ResponseEntity<?> getSmartcardWiseDiscountList(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "araid is must") Integer areaid,
			@RequestParam @NotBlank(message = "smartcard is must") String smartcard,
			@RequestParam @NotNull(message = "packagetype is must") Integer packagetype) {
		return opertorService.getSmartcardWiseDiscountList(operatorid, areaid, smartcard, packagetype);
	}

	@GetMapping("/getPlanDiscountDetailsByOpidPackageid")
	public ResponseEntity<?> getPlanDiscountDetailsByOpidPackageid(
			@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "orderid type must") Integer orderid,
			@RequestParam @NotNull(message = "customeramount is must") Double customer_amount,
			@RequestParam @NotNull(message = "lcocommission is must") Double lco_commission,
			@RequestParam @NotNull(message = "ismso is must") Boolean ismso,
			@RequestParam @NotNull(message = "mso_amount is must") Double mso_amount,
			@RequestParam @NotNull(message = "packagetype is must") Integer packagetype

	) {
		return opertorService.getPlanDiscountDetailsByOpidPackageid(operatorid, orderid, customer_amount,
				lco_commission, ismso, mso_amount, packagetype);
	}

	@PostMapping("/updatePlanwiseDiscount")
	public ResponseEntity<?> updatePlanwiseDiscount(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "orderid type must") Integer orderid,
			@RequestParam @NotBlank(message = "plandiscount is must") String plan_discount,
			@RequestParam @NotNull(message = "type is must") Integer type,
			@RequestParam @NotNull(message = "packagetype is must") Integer packagetype

	) {
		return opertorService.updatePlanwiseDiscount(operatorid, orderid, plan_discount, type, packagetype);
	}

	@PostMapping("updateDiscountByArea")
	public ResponseEntity<?> updateDiscountByArea(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "operatorid is must") Integer areaid,
			@RequestParam @NotNull(message = "packageid is must") Integer packageid,
			@RequestParam @NotNull(message = "ispercentage") Boolean ispercentage,
			@RequestParam @NotNull(message = "commission") Double commission,
			@RequestParam @NotNull(message = "oldcustomer amount is must") Double old_customeramount,
			@RequestParam @NotNull(message = "newcustomer amount is must") Double new_customeramount,
			@RequestParam @NotBlank(message = "smartcard is must") String smartcard,
			@RequestParam @NotNull(message = "discountvalue is must") Double discount_value,
			@RequestParam @NotNull(message = "mso_amount") Double mso_amount,
			@RequestParam @NotNull(message = "packagetype is must") Integer packagetype) {
		return opertorService.updateDiscountByArea(operatorid, areaid, packageid, ispercentage, commission,
				old_customeramount, new_customeramount, smartcard, discount_value, mso_amount, packagetype);
	}

	@GetMapping("/billCollectionReport")
	public ResponseEntity<?> billCollectionReport(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "bill type must") Integer bill_type,
			@RequestParam @NotNull(message = "useragent type is must") Integer useragent,
			@RequestParam @NotBlank(message = "fromdate is must") String fromdate,
			@RequestParam @NotBlank(message = "todate is must") String todate,
			@RequestParam @NotBlank(message = "searchname is must") String searchname) {
		return opertorService.billCollectionReport(operatorid, bill_type, useragent, fromdate, todate, searchname);
	}

	@PostMapping("updatePaybill")
	public ResponseEntity<?> updatePaybill(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotBlank(message = "smartcard is must") String smartcard,
			@RequestParam @NotNull(message = "paid amount is must") Double paid_amount,
			@RequestParam @NotNull(message = "status is must") Integer status,
			@RequestParam @NotNull(message = "useragent is must") Integer useragent,
			@RequestParam @NotNull(message = "retailerid is must") Integer retailerid,
			@RequestParam @NotNull(message = "type is must") Integer type) {
		return opertorService.updatePaybill(operatorid, smartcard, paid_amount, status, useragent, retailerid, type);
	}

	@PostMapping("/resetPayBill")
	public ResponseEntity<?> resetPayBill(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotEmpty(message = "resetid is must") List<Integer> resetid) {
		return opertorService.resetPayBill(resetid);
	}

	// not used
	@GetMapping("/getBulkRechargeList")
	public ResponseEntity<?> getBulkRechargeList(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "areaid must") Integer areaid,
			@RequestParam @NotNull(message = "streetid  is must") Integer streetid,
			@RequestParam @NotBlank(message = "fromdate is must") String fromdate,
			@RequestParam @NotBlank(message = "todate is must") String todate,
			@RequestParam @NotNull(message = "orderid is must") Integer orderid, HttpServletRequest request) {
		return opertorService.getBulkRechargeList(operatorid, areaid, streetid, orderid, fromdate, todate, role,
				request);
	}

	@GetMapping("/getSublcoDiscountList")
	public ResponseEntity<?> getSublcoDiscountList(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "orderid type must") Integer retailerid

	) {
		return opertorService.getSublcoDiscountList(operatorid, retailerid);
	}

	@PostMapping("updateSublcoDiscount")
	public ResponseEntity<?> updateSublcoDiscount(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "retailerid is must") Integer retailerid,
			@RequestParam @NotNull(message = "packageid is must") Integer packageid,
			@RequestParam @NotNull(message = "isgst") Boolean isgst,
			@RequestParam @NotNull(message = "msoamount is must") Double msoamount,
			@RequestParam @NotNull(message = "oldcustomer amount is must") Double old_msoamount,
			@RequestParam @NotNull(message = "newcustomer amount is must") Double new_msoamount) {
		return opertorService.updateSublcoDiscount(operatorid, retailerid, packageid, isgst, msoamount, old_msoamount,
				new_msoamount);
	}

	@GetMapping("/getDistributorPackageList")
	public ResponseEntity<?> getAllLcoDiscountList(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "operatorid is must") Integer distributorid) {
		return opertorService.getDistributorPackageList(operatorid, distributorid);
	}

	@PostMapping("/updatedistributorDiscount")
	public ResponseEntity<?> updateLcoDiscount(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "operatorid is must") String operatorid,
			@RequestParam @NotNull(message = "operatorid is must") Integer distributorid,
			@RequestParam @NotNull(message = "packageid") Integer packageid,
			@NotNull(message = "msoamount") Double msoamount,
			@RequestParam @NotNull(message = "oldmsoamount") Double oldmsoamount,
			@RequestParam @NotNull(message = "newmsoamount") Double newmsoamount

	) {
		return opertorService.updatedistributorDiscount(operatorid, distributorid, packageid, msoamount, oldmsoamount,
				newmsoamount);
	}

//sublco
	@GetMapping("/getRetailerListByOpid")
	public ResponseEntity<?> getRetailerListByOpid(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid)

	{
		return opertorService.getRetailerListByOpid(operatorid);
	}

	// sublco offline recharge
	@PostMapping("/retailerOfflineRecharge")
	public ResponseEntity<?> retailerOfflineRecharge(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "retaielrid is must") Integer retailerid,
			@RequestParam @NotNull(message = "amount is must") Double amount)

	{
		return opertorService.retailerOfflineRecharge(operatorid, retailerid, amount);
	}

	@PostMapping("/updateSublcoRate")
	public ResponseEntity<?> updateSublcoRate(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "retaielrid is must") Integer retailerid,
			@RequestParam @NotNull(message = "discounttype is must") Integer discounttype)

	{
		return opertorService.updateSublcoRate(operatorid, retailerid, discounttype);
	}

	@GetMapping("/searchoperator")
	public ResponseEntity<ApiResponse<PagedResponse<OperatorDTO>>> getOperators(
			@RequestParam(required = false) String operatorname, @RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size) {

		PagedResponse<OperatorDTO> paged = opertorService.searchOperators(operatorname, page, size);

		if (paged.getContent().isEmpty()) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT)
					.body(new ApiResponse<>(false, "No operators found", null));
		}

		return ResponseEntity.ok(new ApiResponse<>(true, "Operators retrieved successfully", paged));
	}

	@GetMapping("/getDynamicReportName")
	public ResponseEntity<?> getDynamicReportName(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid)

	{
		return opertorService.getDynamicReportName(role, username, operatorid);
	}

	@GetMapping("/getDynamicReportButtonName")
	public ResponseEntity<?> getDynamicReportButtonName(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "reportid is must") Integer reportid)

	{
		return opertorService.getDynamicReportButtonName(role, username, operatorid, reportid);
	}

	@GetMapping("/getDynamicReportList")
	public ResponseEntity<?> getDynamicReportList(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "reportid is must") Integer reportid,
			@RequestParam @NotBlank(message = "fromdate is must") String fromdate,
			@RequestParam @NotBlank(message = "todate is must") String todate,
			@RequestParam @NotNull(message = "spinid is must") Integer spinid)

	{
		return opertorService.getDynamicReportList(role, username, operatorid, reportid, fromdate, todate, spinid);
	}

	@GetMapping("/getLcoAccountsReport")
	public ResponseEntity<?> getLcoAccountsReport(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "useragent is must") Integer useragent,
			@RequestParam @NotBlank(message = "fromdate is must") String fromdate,
			@RequestParam @NotBlank(message = "todate is must") String todate,
			@RequestParam @NotNull(message = "status is must") Integer status,
			@RequestParam @NotNull(message = "retailerid is must") Integer retailerid

	)

	{
		return opertorService.getLcoAccountsReport(role, username, operatorid, fromdate, todate, useragent, status,
				retailerid);
	}

	@GetMapping("/getDistributorReport")
	public ResponseEntity<?> getDistributorReport(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "useragent is must") Integer distributorid,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotBlank(message = "fromdate is must") String fromdate,
			@RequestParam @NotBlank(message = "todate is must") String todate

	)

	{
		return opertorService.getDistributorReport(role, username, distributorid, operatorid, fromdate, todate);
	}

	@GetMapping("/getDynamicSpinList")
	public ResponseEntity<?> getDynamicSpinList(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype)

	{
		return opertorService.getDynamicSpinList(role, username, operatorid, reporttype);
	}

	@PostMapping("/lcoRazorpayInitialRequest")
	public ResponseEntity<?> lcorazorpayinitialrequest(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "amount is must") Double amount,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotBlank(message = "androidid") String android_id,
			@RequestParam @NotBlank(message = "deviceid is must") String device_id,
			@RequestParam @NotNull(message = "type is must") Integer type, HttpServletRequest request) {

		return opertorService.lcoRazorPayInitialRequest(amount, operatorid, android_id, device_id, role, type, request);

	}

	@PostMapping("/getlcoRazorPayFailureOrSuccess")
	public ResponseEntity<?> getlcoRazorPayFailureOrSuccess(
			@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotBlank(message = "orderid is must") String orderid,
			@RequestParam @NotBlank(message = "rsmsorderid is must") String rsmsorderid,
			@RequestParam @NotBlank(message = "signature is must") String signature,
			@RequestParam @NotBlank(message = "paymentid is must") String paymentid,
			@RequestParam @NotNull(message = "staus is must") Boolean status,
			@RequestParam @NotBlank(message = "androidid") String android_id,
			@RequestParam @NotBlank(message = "deviceid is must") String device_id,
			@RequestParam @NotNull(message = "type is must") Integer type, HttpServletRequest request) {

		return opertorService.getlcoRazorPayFailureOrSuccess(operatorid, orderid, rsmsorderid, signature, paymentid,
				status, role, android_id, device_id, type, request);

	}

	@PostMapping("/lcoAgriPayInitialRequest")
	public ResponseEntity<?> lcoAgriPayInitialRequest(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "amount is must") Double amount,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotBlank(message = "androidid") String android_id,
			@RequestParam @NotBlank(message = "deviceid is must") String device_id,
			@RequestParam @NotNull(message = "type is must") Integer type, HttpServletRequest request) {

		return opertorService.lcoAgriPayInitialRequest(amount, operatorid, android_id, device_id, type, role, request);

	}

	@PostMapping("/lcoAgripaySuccessOrFailure")
	public ResponseEntity<?> lcoAgripaySuccessOrFailure(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotBlank(message = "response is must") String response,
			@RequestParam @NotBlank(message = "androidid") String android_id,
			@RequestParam @NotBlank(message = "deviceid is must") String device_id,
			@RequestParam @NotNull(message = "type is must") Integer type, HttpServletRequest request) {

		return opertorService.lcoAgripaySuccessOrFailure(operatorid, response, android_id, device_id, role, type,
				request);

	}

	@GetMapping("/getActiveDeactivePackageCountByOpid")
	public ResponseEntity<?> getActiveDeactivePackageCountByOpid(
			@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid)

	{
		return opertorService.getActiveDeactivePackageCountByOpid(role, username, operatorid);
	}

	@GetMapping("/getActiveORDeactiveSubListByPackageOpid")
	public ResponseEntity<?> getActiveORDeactiveSubListByPackageOpid(
			@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "referenceid is must") Integer referenceid,
			@RequestParam @NotNull(message = "status is must") Integer status)

	{
		return opertorService.getActiveORDeactiveSubListByPackageOpid(role, username, operatorid, referenceid, status);
	}

	@PostMapping("getPayoutDetails")
	public ResponseEntity<?> getPayoutDetails(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "payoutdate is must") String date) {
		return opertorService.payoutApi(role, username, date);

	}

	@GetMapping("/getDistributorDashboardCount")
	public ResponseEntity<?> getDistributorDashboardCount(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username) {
		return opertorService.getDistributorDashboardCount(role, username);
	}

	
//	@PostMapping("/getlcoInventoryAllocation")
//	public ResponseEntity<?> getlcoInventoryAllocation(
//			@RequestParam @NotBlank(message = "role is must") String role,
//			@NotBlank(message = "username is must") String username,
//			@NotNull(message = "operatorid is must") Integer operatorid,
//			@NotNull(message="areaid is must") Integer areaid,
//			@NotNull(message = "streetid is must")Integer streetid,
//			@NotBlank(message = "firrstname is must")String firstname,
//			@NotNull(message="smartcardlist is must") List<String> smartcard,
//			@NotNull(message = "plantype") Integer plantype,
//			@NotNull(message = "type is must") Integer type,
//			@NotBlank(message = "plantype") Integer plan,
//			@NotNull(message = "retailer id is must") Integer retailerid) {
//		return opertorService.getlcoInventoryAllocation(role, username,retailerid);
//	}

}
