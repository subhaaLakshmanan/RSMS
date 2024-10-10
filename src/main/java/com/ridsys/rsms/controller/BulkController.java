package com.ridsys.rsms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.ridsys.rsms.DTO.RecurringSubscriberDTO;
import com.ridsys.rsms.DTO.SubscriberDetails;
import com.ridsys.rsms.request.BulkIsRecurringRequest;
import com.ridsys.rsms.request.BulkPackageUpdationRequest;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.BulkService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/bulk/")
@Validated
public class BulkController {
	@Autowired
	BulkService bulkService;

	// this api will be same for bulk reactivation,bulk addon,bulk addon remove,bulk alacarte remove data,subscription extend but remarks will be differ
	@GetMapping("/getBulkOperationListByDate")
	public ResponseEntity<?> getfirsttimeactivationlist(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotEmpty(message = "remarks is must") String remarks,
			@RequestParam @NotEmpty(message = "date is must") String date,
			@RequestParam @NotNull(message = "operation type is must") Integer optype) {
		if (role == null || role.isEmpty() || username.isEmpty() || username == null || remarks == null
				|| remarks.isEmpty() || date == null || date.isEmpty() || optype==null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please Check your input"));
		} else {
			return bulkService.getBulkOperationFilterlist(remarks, date,optype);
		}

	}

	// this api will be same for bulk reactivation,bulk addon add refresh data but remarks will be differ
	
	@GetMapping("/getBulkOperationRefreshList")
	public ResponseEntity<?> getfirsttimerefresh(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotEmpty(message = "remarks is must") String remarks,
			@RequestParam @NotNull(message = "opertion type is must") Integer optype) {
		if (role == null || role.isEmpty() || username.isEmpty() || username == null || remarks == null
				|| remarks.isEmpty() || optype==null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please Check your input"));
		} else {
			return bulkService.getBulkOperationRefreshList(remarks,optype);
		}

	}
//get base list for firsttime activation type will be 1
	@GetMapping("/getPackageListForFirstTimeActivation")
	public ResponseEntity<?> getpackagelistforfirsttimeActivatin(
			@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotNull(message = "type is must") int type) {
		if (role == null || role.isEmpty() || username.isEmpty() || username == null || type == 0) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please Check your input"));
		} else {
			return bulkService.getPackageListForFirstTimeActivation(type);
		}

	}

	@PostMapping("/uploadFirsttimeActivation")
	public ResponseEntity<?> uploadfirsttimeactivation(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotNull(message = "file is must") MultipartFile file,
			@RequestParam @NotNull(message = "packageid is must") int packageid,
			@RequestParam @NotNull(message = "type is must") int type,
			@RequestParam @NotNull(message = "plan type is must") int plantype,
			@RequestParam @NotEmpty(message = "plan is must") String plan, HttpServletRequest httprequest) {
		// type is 1 is activation 2 is deactivation // plan type is plan,date to
		// date,date // plan is based on plan type value
		if (role == null || role.isEmpty() || username.isEmpty() || username == null || packageid == 0 || type == 0
				|| file == null || file.isEmpty() || plantype == 0 || plan == null || plan.isEmpty()) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please Check your input"));
		} else {
			return bulkService.uploadFirsttimeActivation(file, packageid, type, plantype, role, plan, httprequest);
		}

	}

//	@GetMapping("/getDeactivationFilterlist")
//	public ResponseEntity<?> getDeactivationFilterlist(@RequestParam @NotEmpty(message = "role is must") String role,
//			@RequestParam @NotEmpty(message = "username is must") String username,
//			@RequestParam @NotEmpty(message = "remarks is must") String remarks,
//			@RequestParam @NotEmpty(message = "date is must") String date) {
//		if (role == null || role.isEmpty() || username.isEmpty() || username == null || remarks == null
//				|| remarks.isEmpty() || date == null || date.isEmpty()) {
//			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please Check your input"));
//		} else {
//			return bulkService.getDeactivationFilterlist(remarks, date);
//		}
//
//	}
//
//	@GetMapping("/getDeactivationRefresh")
//	public ResponseEntity<?> getDeactivationRefresh(@RequestParam @NotEmpty(message = "role is must") String role,
//			@RequestParam @NotEmpty(message = "username is must") String username,
//			@RequestParam @NotEmpty(message = "remarks is must") String remarks) {
//		if (role == null || role.isEmpty() || username.isEmpty() || username == null || remarks == null
//				|| remarks.isEmpty()) {
//			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please Check your input"));
//		} else {
//			return bulkService.getDeactivationRefresh(remarks);
//		}
//
//	}

	@PostMapping("/uploadFileforDeactivation")
	public ResponseEntity<?> uploadFileforDeactivation(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotNull(message = "file is must") MultipartFile file,
			@RequestParam @NotEmpty(message = "reason is must") String reason,
			@RequestParam @NotNull(message = "type is must") int type, HttpServletRequest httprequest) {

		if (role == null || role.isEmpty() || username.isEmpty() || username == null || reason == null || type == 0
				|| file == null || file.isEmpty()) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please Check your input"));
		} else {
			return bulkService.uploadFileforDeactivation(file, type, reason, role, httprequest);
		}

	}
	// getting expiry smartcard list
	@GetMapping("getExpirySubscriberDetailsByDatePackAndOperatorId")
	public ResponseEntity<?> getexpirysubscriberdetailsbyDatePackAndOpid(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotEmpty(message = "from date is must") String fromdate,
			@RequestParam @NotNull(message = "todate is must") String todate,
			@RequestParam @NotNull(message = "package id is must") Integer packageid,
			@RequestParam @NotNull(message = "operator id is must") Integer operatorid
			) {

		if (role == null || role.isEmpty() || username.isEmpty() || username == null || fromdate == null || todate == null
				|| packageid == null || operatorid==null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please Check your input"));
		} else {
			return bulkService.getExpirySubscriberDetailsByDatePackAndOperatorId(fromdate,todate, packageid, operatorid);
		}

	}
	
		
	@PostMapping("/bulkPackageUpdaionConfirmation")
	public ResponseEntity<?> bulkpackageupdationconfirmation(@Valid @RequestBody BulkPackageUpdationRequest bulkreq) {

		if (bulkreq.getRole() == null || bulkreq.getRole().isEmpty() || bulkreq.getUsername().isEmpty() || bulkreq.getUsername() == null 
				|| bulkreq.getPlantype() == null || bulkreq.getPackageid()==null || bulkreq.getOperatorid()==null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please Check your input"));
		} else {
			return bulkService.bulkPackageUpdaionConfirmation(bulkreq.getExpiredsubscriberlist(), bulkreq.getPlantype(),bulkreq.getPackageid(),bulkreq.getOperatorid());
		}

	}
	
	@PostMapping("/bulkPackageUpdation")
	public ResponseEntity<?> bulkPackageUpdation(@Valid @RequestBody BulkPackageUpdationRequest bulkreq) {

		if (bulkreq.getRole() == null || bulkreq.getRole().isEmpty() || bulkreq.getUsername().isEmpty() || bulkreq.getUsername() == null 
				|| bulkreq.getPlantype() == null || bulkreq.getPackageid()==null || bulkreq.getOperatorid()==null || bulkreq.getIsallpack()==null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please Check your input"));
		} else {
			
			return bulkService.bulkPackageUpdation(bulkreq.getExpiredsubscriberlist(),bulkreq.getPackageid(),bulkreq.getRole(), bulkreq.getIsallpack(),bulkreq.getOperatorid(),bulkreq.getPlantype());
		}

	}
	
	
	
	// this api is same for getting pending list also but status always will be 0

	@GetMapping("/getAllBulkPackageListByOperatoridAndStatus")
	public ResponseEntity<?> getpackagelistbyoperatoridandstatus(
			@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotNull(message = "operator id is must") Integer operatorid,
			@RequestParam @NotNull(message = "status is must") Integer status) {

		if (role == null || role.isEmpty() || operatorid == null || status == null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please Check your input"));
		} else {
			return bulkService.getAllBulkPackageListByOperatoridAndStatus(operatorid, status);
		}
	}

	// this api is same for getting pending list also but status always will be 0
	@GetMapping("/getAllBulkPackageListByFromdateTodateAndStatus")
	public ResponseEntity<?> getallbulkpackagelistbyfromdatetodatestatus(
			@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotEmpty(message = "fromdate  is must") String fromdate,
			@RequestParam @NotEmpty(message = "todate  is must") String todate,
			@RequestParam @NotNull(message = "status is must") Integer status) {

		if (role == null || role.isEmpty() || status == null || fromdate == null || todate == null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please Check your input"));
		} else {
			return bulkService.getAllBulkPackageListByFromdateTodateAndStatus(fromdate, todate, status);
		}
	}
	

	// this api is same for getting pending list also but status always will be 0
	@GetMapping("/getAllBulkPackageListBySearchnameAndStatus")
	public ResponseEntity<?> getallbulkpackagelistbysearchnamestatus(
			@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotEmpty(message = "searchname  is must") String searchname,
			@RequestParam @NotNull(message = "status is must") Integer status) {

		if (role == null || role.isEmpty() || username==null || status == null || searchname == null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please Check your input"));
		} else {
			return bulkService.getAllBulkPackageListBySearchnameAndStatus(searchname, status);
		}
	}

	@PostMapping("/BulkReactivationByOperatorId")
	public ResponseEntity<?> bulkreactivationbyoperatorid(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotNull(message = "Operatorid  is must") Integer operatorid,
			@RequestParam @NotNull(message = "retailerid is must") Integer retailerid,
			@RequestParam @NotNull(message = "type is must") Integer type,
			@RequestParam @NotNull(message = "status is must") Boolean status,
			HttpServletRequest httprequest
			) {

		if (role == null || role.isEmpty() || username == null || operatorid == null || retailerid==null || type==null || status==null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please Check your input"));
		} else {
			return bulkService.BulkReactivationByOperatorid(operatorid, retailerid,type,status,role,httprequest);
		}
	}

	@GetMapping("/getRecurringListByOperatorIdSearchnameAndIsrecurring")
	public ResponseEntity<?> getrecurringlistbysearchname(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotNull(message = "Operatorid  is must") Integer operatorid,
			@RequestParam  String searchname,
			@RequestParam @NotNull(message = "type  is must") Integer type
					
			) {

		if (role == null || role.isEmpty() || username == null || operatorid == null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please Check your input"));
		} else {
			return bulkService.RecurringlistByOperatorIdSearchname(operatorid, searchname,type);
		}
	}
	@PostMapping("/BulkIsRecurring")
	public ResponseEntity<?> bulkisrecurring(@Valid @RequestBody BulkIsRecurringRequest bulkrequest
									
			) {

		if (bulkrequest.getRole() == null || bulkrequest.getRole().isEmpty() || bulkrequest.getUsername() == null || bulkrequest.getRecurringlist() == null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please Check your input"));
		} else {
			return bulkService.BulkIsRecurring(bulkrequest.getRecurringlist());
		}
	}
	@GetMapping("/getAddonlistByCasType")
	public ResponseEntity<?> getactivecaslist(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "castype is must") Integer castype) {
		if (role != null && username != null && castype!=null) {
			return bulkService.getAddonlistByCastype(castype);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}
	@GetMapping("/getAlacartelistByCasType")
	public ResponseEntity<?> getAlacartelistByCasType(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "castype is must") Integer castype) {
		if (role != null && username != null && castype!=null) {
			return bulkService.getAlacartelistByCasType(castype);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}
	//this api is same for bulk addon,alacarte add and bulk addon remove and alacarte remove
	@PostMapping("/uploadFileForAddonAndAlacarteActivation")
	public ResponseEntity<?> uploadFileForAddonActivation(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotNull(message = "file is must") MultipartFile file,
			@RequestParam @NotNull(message = "castype is must") Integer castype,
			@RequestParam @NotNull(message = "type is must")Integer type,
			@RequestParam @NotNull(message = "iscollected is must") Boolean iscollected,
			@RequestParam @NotNull(message = "retailerid is must") Integer retailerid,
			@RequestParam @NotNull(message = "optype is must") Integer optype,
			@RequestParam @NotEmpty(message = "selected list is must") List<String> selectedlist, HttpServletRequest httprequest) {

		if (role == null || role.isEmpty() || username.isEmpty() || username == null || castype == null || selectedlist == null || type==null || iscollected==null || retailerid==null
				|| file == null || file.isEmpty() || optype==null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please Check your input"));
		} else {
			return bulkService.uploadFileForAddonAndAlacarteActivation(file, castype, selectedlist, role,type,iscollected,retailerid,optype,httprequest);
		}

	}
	@PostMapping("/uploadFileForSubscriptionExtend")
	public ResponseEntity<?> uploadFileForSubscriptionExtend(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotNull(message = "file is must") MultipartFile file,
			@RequestParam @NotNull(message = "days is must") Integer days,
			@RequestParam @NotNull(message = "type is must")Integer type,
			@RequestParam @NotNull(message = "optype is must") Integer optype,
			@RequestParam @NotNull(message = "iscollected is must") Boolean iscollected,
			@RequestParam @NotNull(message = "retailerid is must") Integer retailerid,
			 HttpServletRequest httprequest) {

		if (role == null || role.isEmpty() || username.isEmpty() || username == null 
				|| file == null || file.isEmpty() || days==null || type==null || optype==null || iscollected==null|| retailerid==null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please Check your input"));
		} else {
			return bulkService.uploadFileForSubscriptionExtend(file,role,days,type,optype,iscollected,retailerid,httprequest);
		}

	}
	@PostMapping("/uploadFileForBaseChange")
	public ResponseEntity<?> uploadFileForBaseChange(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotNull(message = "file is must") MultipartFile file,
			@RequestParam @NotNull(message = "days is must") Integer packageid,
			@RequestParam @NotNull(message = "type is must")Integer type,
			@RequestParam @NotNull(message = "optype is must") Integer optype,
			@RequestParam @NotNull(message = "billtype is must") Integer billtype,
			@RequestParam @NotNull(message = "retailerid is must") Integer retailerid,
			@RequestParam @NotNull(message = "paid amount is must")Double paidamount,
			@RequestParam @NotNull(message = "dueamount is must")Double dueamount,
			 HttpServletRequest httprequest) {

		if (role == null || role.isEmpty() || username.isEmpty() || username == null 
				|| file == null || file.isEmpty() || packageid==null || type==null || optype==null || billtype==null|| retailerid==null || paidamount==null || dueamount==null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please Check your input"));
		} else {
			return bulkService.uploadFileForBaseChange(file,role,packageid,type,optype,billtype,retailerid,paidamount,dueamount,httprequest);
		}

	}
	
}
