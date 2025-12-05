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
import com.ridsys.rsms.request.BulkFirsttimeActivationRequest;
import com.ridsys.rsms.request.BulkIsRecurringRequest;
import com.ridsys.rsms.request.BulkPackageUpdationRequest;
import com.ridsys.rsms.request.UpdateAreaChangeRequest;
import com.ridsys.rsms.request.UpdateLcoChangeRequest;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.BulkService;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/bulk/")
@Validated
public class BulkController {
	@Autowired
	private BulkService bulkService;

	// this api will be same for bulk reactivation,bulk addon,bulk addon remove,bulk
	// alacarte remove data,subscription extend,subscription cancel but remarks will
	// be differ
	@GetMapping("/getBulkOperationListByDate")
	public ResponseEntity<?> getfirsttimeactivationlist(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "remarks is must") String remarks,
			@RequestParam @NotBlank(message = "date is must") String date,
			@RequestParam @NotNull(message = "operation type is must") Integer optype) {

		return bulkService.getBulkOperationFilterlist(remarks, date, optype, role, username);

	}

	// this api will be same for bulk reactivation,bulk addon add refresh data but
	// remarks will be differ

	@GetMapping("/getBulkOperationRefreshList")
	public ResponseEntity<?> getfirsttimerefresh(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "remarks is must") String remarks,
			@RequestParam @NotNull(message = "opertion type is must") Integer optype) {

		return bulkService.getBulkOperationRefreshList(remarks, optype);

	}

//get base list for firsttime activation type will be 1
	@GetMapping("/getPackageListForFirstTimeActivation")
	public ResponseEntity<?> getpackagelistforfirsttimeActivatin(
			@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "type is must") Integer type) {

		return bulkService.getPackageListForFirstTimeActivation(type);

	}

	@PostMapping("/uploadFirsttimeActivation")
	public ResponseEntity<?> uploadfirsttimeactivation(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "file is must") MultipartFile file,
			@RequestParam @NotNull(message = "Select packageid") Integer packageid,
			@RequestParam @NotNull(message = "type is must") Integer type,
			@RequestParam @NotNull(message = "plan type is must") Integer plantype,
			@RequestParam @NotBlank(message = "plan is must") String plan,
			@RequestParam @NotNull(message = "retailerid is required") Integer retailerid,
			HttpServletRequest httprequest) {
		// type is 1 is activation 2 is deactivation // plan type is plan,date to
		// date,date // plan is based on plan type value

		return bulkService.uploadFirsttimeActivation(file, packageid, type, plantype, role, plan, retailerid,
				httprequest, username);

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
	public ResponseEntity<?> uploadFileforDeactivation(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotNull(message = "file is must") MultipartFile file,
			@RequestParam @NotBlank(message = "reason is required") String reason,
			@RequestParam @NotNull(message = "type is required") Integer type,
			@RequestParam @NotNull(message = "retailerid is required") Integer retailerid,
			HttpServletRequest httprequest) {

		return bulkService.uploadFileforDeactivation(file, type, reason, role, retailerid, httprequest, username);

	}

	// getting expiry smartcard list
	@GetMapping("getExpirySubscriberDetailsByDatePackAndOperatorId")
	public ResponseEntity<?> getexpirysubscriberdetailsbyDatePackAndOpid(
			@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "from date is must") String fromdate,
			@RequestParam @NotBlank(message = "todate is must") String todate,
			@RequestParam @NotNull(message = "package id is must") Integer packageid,
			@RequestParam @NotNull(message = "operator id is must") Integer operatorid,
			@RequestParam(required = false)  Integer areaid,
			@RequestParam(required = false) Integer streetid
			) {
		if (areaid == null) areaid = 0;
	    if (streetid == null) streetid = 0;
		return bulkService.getExpirySubscriberDetailsByDatePackAndOperatorId(fromdate, todate, packageid, operatorid,
				role, username,areaid,streetid);

	}

	@PostMapping("/bulkPackageUpdaionConfirmation")
	public ResponseEntity<?> bulkpackageupdationconfirmation(@Valid @RequestBody BulkPackageUpdationRequest bulkreq,
			HttpServletRequest request) {

		return bulkService.bulkPackageUpdationConfirmation(bulkreq.getExpiredsubscriberlist(), bulkreq.getPlantype(),
				bulkreq.getPackageid(), bulkreq.getOperatorid(), bulkreq.getRole(), bulkreq.getRetailerid(), request,
				bulkreq.getPlan());

	}

	@PostMapping("/bulkPackageUpdation")
	public ResponseEntity<?> bulkPackageUpdation(@Valid @RequestBody BulkPackageUpdationRequest bulkreq) {

		return bulkService.bulkPackageUpdation(bulkreq.getExpiredsubscriberlist(), bulkreq.getPackageid(),
				bulkreq.getRole(), bulkreq.getOperatorid(), bulkreq.getPlantype(), bulkreq.getPlan(),
				bulkreq.getRetailerid());

	}

	// this api is same for getting pending list also but status always will be 0

	@GetMapping("/getAllBulkPackageListByOperatoridAndStatus")
	public ResponseEntity<?> getpackagelistbyoperatoridandstatus(
			@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "operator id is must") Integer operatorid,
			@RequestParam @NotNull(message = "status is must") Integer status,
			@RequestParam @NotNull(message = "type is must") Integer type) {

		return bulkService.getAllBulkPackageListByOperatoridAndStatus(operatorid, status, type, role, username);

	}

	// this api is same for getting pending list also but status always will be 0
	@GetMapping("/getAllBulkPackageListByFromdateTodateAndStatus")
	public ResponseEntity<?> getallbulkpackagelistbyfromdatetodatestatus(
			@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "fromdate  is must") String fromdate,
			@RequestParam @NotBlank(message = "todate  is must") String todate,
			@RequestParam @NotNull(message = "status is must") Integer status,
			@RequestParam @NotNull(message = "type is must") Integer type) {

		return bulkService.getAllBulkPackageListByFromdateTodateAndStatus(fromdate, todate, status, type, role,
				username);

	}

	// this api is same for getting pending list also but status always will be 0
	@GetMapping("/getAllBulkPackageListBySearchnameAndStatus")
	public ResponseEntity<?> getallbulkpackagelistbysearchnamestatus(
			@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "searchname  is must") String searchname,
			@RequestParam @NotNull(message = "status is must") Integer status,
			@RequestParam @NotNull(message = "type is must") Integer type) {

		return bulkService.getAllBulkPackageListBySearchnameAndStatus(searchname, status, type, role, username);

	}

//bulk reactivation
	@PostMapping("/BulkReactivationByOperatorId")
	public ResponseEntity<?> bulkreactivationbyoperatorid(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "Operatorid  is must") Integer operatorid,
			@RequestParam @NotNull(message = "retailerid is must") Integer retailerid,
			@RequestParam @NotNull(message = "type is must") Integer type,
			@RequestParam @NotNull(message = "status is must") Boolean status, HttpServletRequest httprequest) {

		return bulkService.BulkReactivationByOperatorid(operatorid, retailerid, type, status, role, httprequest);

	}

	@GetMapping("/getRecurringListByOperatorIdSearchnameAndIsrecurring")
	public ResponseEntity<?> getrecurringlistbysearchname(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "Operatorid  is must") Integer operatorid,
			@RequestParam @NotBlank(message = "searchname is must") String searchname,
			@RequestParam @NotNull(message = "type  is must") Integer type

	) {

		return bulkService.RecurringlistByOperatorIdSearchname(operatorid, searchname, type);

	}

	@PostMapping("/BulkIsRecurring")
	public ResponseEntity<?> bulkisrecurring(@Valid @RequestBody BulkIsRecurringRequest bulkrequest

	) {

		return bulkService.BulkIsRecurring(bulkrequest.getRecurringlist(), bulkrequest.getIsrecurring());

	}

	@GetMapping("/getAddonlistByCasType")
	public ResponseEntity<?> getactivecaslist(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotNull(message = "castype is must") Integer castype) {

		return bulkService.getAddonlistByCastype(castype);

	}

	@GetMapping("/getAlacartelistByCasType")
	public ResponseEntity<?> getAlacartelistByCasType(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotNull(message = "castype is must") Integer castype) {

		return bulkService.getAlacartelistByCasType(castype);

	}

	// this api is same for bulk addon,alacarte add and bulk addon remove and
	// alacarte remove
	@PostMapping("/uploadFileForAddonAndAlacarteActivation")
	public ResponseEntity<?> uploadFileForAddonActivation(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "file is must") MultipartFile file,
//			@RequestParam @NotNull(message = "castype is must") Integer castype,
			@RequestParam @NotNull(message = "type is must") Integer type,
			@RequestParam @NotNull(message = "iscollected is must") Boolean iscollected,
			@RequestParam @NotNull(message = "retailerid is must") Integer retailerid,
			@RequestParam @NotNull(message = "optype is must") Integer optype,
			@RequestParam @NotEmpty(message = "selected list is must") List<String> selectedlist,
			@RequestParam @NotNull(message = "dueamount is must") Double dueamount,
			@RequestParam @NotNull(message = "paidamount is must") Double paidamount,
			@RequestParam @NotBlank(message = "androidid is must") String android_id,
			@RequestParam @NotBlank(message = "deviceid is must") String device_id,
			@RequestParam @NotNull(message = "uitype is must") Integer ui_type,
			@RequestParam @NotBlank(message = "comments is must") String comments,
			@RequestParam @NotNull(message = "billtype is must") Integer billtype,

			HttpServletRequest httprequest) {

		return bulkService.uploadFileForAddonAndAlacarteActivation(file, selectedlist, role, type, iscollected,
				retailerid, optype, dueamount, paidamount, android_id, device_id, ui_type, comments, billtype,
				httprequest);

	}

	@PostMapping("/uploadFileForSubscriptionExtend")
	public ResponseEntity<?> uploadFileForSubscriptionExtend(
			@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "file is must") MultipartFile file,
			@RequestParam @NotNull(message = "days is must") Integer days,
			@RequestParam @NotNull(message = "type is must") Integer type,
			@RequestParam @NotNull(message = "optype is must") Integer optype,
			@RequestParam @NotNull(message = "iscollected is must") Boolean iscollected,
			@RequestParam @NotNull(message = "retailerid is must") Integer retailerid,
			@RequestParam @NotBlank(message = "comments is must") String comments,
			@RequestParam @NotNull(message = "dueamount is must") Double dueamount,
			@RequestParam @NotNull(message = "paidamount is must") Double paidamount,
			@RequestParam @NotNull(message = "billtype is must") Integer bill_type,
			@RequestParam @NotBlank(message = "androidid is must") String android_id,
			@RequestParam @NotBlank(message = "deviceid is must") String device_id,
			@RequestParam @NotNull(message = "uitype is must") Integer ui_type, HttpServletRequest httprequest) {

		return bulkService.uploadFileForSubscriptionExtend(file, role, days, type, optype, iscollected, retailerid,
				comments, dueamount, paidamount, bill_type, android_id, device_id, ui_type, username, httprequest);

	}

	@PostMapping("/uploadFileForBaseChange")
	public ResponseEntity<?> uploadFileForBaseChange(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "file is must") MultipartFile file,
			@RequestParam @NotNull(message = "days is must") Integer packageid,
			@RequestParam @NotNull(message = "type is must") Integer type,
			@RequestParam @NotNull(message = "optype is must") Integer optype,
			@RequestParam @NotNull(message = "billtype is must") Integer billtype,
			@RequestParam @NotNull(message = "retailerid is must") Integer retailerid,
			@RequestParam @NotNull(message = "paid amount is must") Double paidamount,
			@RequestParam @NotNull(message = "dueamount is must") Double dueamount,
			@RequestParam @NotBlank(message = "comments is must") String comments,
			@RequestParam @NotBlank(message = "androidid is must") String android_id,
			@RequestParam @NotBlank(message = "deviceid is must") String device_id,
			@RequestParam @NotNull(message = "uitype is must") Integer ui_type,
			@RequestParam @NotNull(message = "iscollected is must") Boolean iscollected,

			HttpServletRequest httprequest) {

		return bulkService.uploadFileForBaseChange(file, role, packageid, type, optype, billtype, retailerid,
				paidamount, dueamount, comments, android_id, device_id, ui_type, iscollected, httprequest);

	}

	@GetMapping("/getBulkPackageServiceStatus")
	public ResponseEntity<?> getAlacartelistByCasType(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username) {

		return bulkService.getBulkPackageServiceStatus();

	}

	@PostMapping("/StartOrStopBulkPackageService")
	public ResponseEntity<?> StartOrStopBulkPackageService(
			@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotNull(message = "type is must") Boolean type) {

		return bulkService.StartOrStopBulkPackageService(type);

	}

	@GetMapping("/getLcochangeSubscriberList")
	public ResponseEntity<?> getLcochangeSubscriberList(
			@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotNull(message = "type is must") Integer operatorid,
			@RequestParam @NotNull(message = "areaid is must") Integer areaid,
			@RequestParam @NotNull(message = "street id must") Integer streetid,
			@RequestParam(required = false)String model,
			@RequestParam(required = false)List<String>cartonbox) {
		return bulkService.getLcochangeSubscriberList(operatorid, areaid, streetid, role, username,model,cartonbox);

	}

	@PostMapping("/updateLcoChangeSubscriber")
	public ResponseEntity<?> updateLcoChangeSubscriber(@Valid @RequestBody UpdateLcoChangeRequest lc,
			HttpServletRequest httprequest) {
		return bulkService.updateLcoChangeSubscriber(lc, httprequest);
	}

	@GetMapping("/getAreaChangeSubscriberList")
	public ResponseEntity<?> getAreaChangeSubscriberList(
			@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotNull(message = "type is must") Integer operatorid) {
		return bulkService.getAreaChangeSubscriberList(operatorid, role, username);

	}

	@PostMapping("/updateAreaChangeSubscriber")
	public ResponseEntity<?> updateAreaChangeSubscriber(@Valid @RequestBody UpdateAreaChangeRequest lc) {
		return bulkService.updateAreaChangeSubscriber(lc);
	}

	@PostMapping("/uploadFileForSubscriptionCancel")
	public ResponseEntity<?> uploadFileForSubscriptionCancel(
			@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "file is must") MultipartFile file,
			@RequestParam @NotNull(message = "type is must") Integer type,
			@RequestParam @NotNull(message = "optype is must") Integer optype,
			@RequestParam @NotNull(message = "retailerid is must") Integer retailerid,
			@RequestParam @NotBlank(message = "comments is must") String comments,
			@RequestParam @NotBlank(message = "androidid is must") String android_id,
			@RequestParam @NotBlank(message = "deviceis is must") String device_id,
			@RequestParam @NotNull(message = "uitype is must") Integer ui_type,

			HttpServletRequest httprequest) {

		return bulkService.uploadFileForSubscriptionCancel(file, role, type, retailerid, optype, comments, android_id,
				device_id, ui_type, httprequest,username);

	}

	@PostMapping("/uploadFileForBulkLcoTransfer")
	public ResponseEntity<?> uploadFileForBulkLcoTransfer(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "file is must") MultipartFile file,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "areaid is must") Integer areaid,
			@RequestParam @NotNull(message = "streetid is must") Integer streetid,
			@RequestParam @NotNull(message = "type is must") Integer type,
			@RequestParam @NotNull(message = "optype is must") Integer optype,
			@RequestParam @NotNull(message = "retailerid is must") Integer retailerid, HttpServletRequest httprequest) {

		return bulkService.uploadFileForBulkLcoTransfer(file, operatorid, areaid, streetid, role, type, retailerid,
				optype, username, httprequest);

	}

	@GetMapping("/getPackageListBulkPackageUpdation")
	public ResponseEntity<?> getPackageListBulkPackageUpdation(
			@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "castype is must") Integer castype) {

		return bulkService.getPackageListBulkPackageUpdation(castype);

	}

	@PostMapping("/uploadFileforPackageUpdation")
	public ResponseEntity<?> uploadFileforPackageUpdation(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotNull(message = "file is must") MultipartFile file,
			@RequestParam @NotNull(message = "type is required") Integer type,
			@RequestParam @NotNull(message = "planid is must") Integer planid,
			@RequestParam @NotBlank(message = "plan") String plan,
			@RequestParam @NotNull(message = "retailerid is required") Integer retailerid,
			HttpServletRequest httprequest) {

		return bulkService.uploadFileforPackageUpdation(file, type, role, username, planid, plan, retailerid,
				httprequest);

	}

	@PostMapping("/uploadFileforSmartcardRefresh")
	public ResponseEntity<?> uploadFileforSmartcardRefresh(
			@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotNull(message = "file is must") MultipartFile file,
			@RequestParam @NotNull(message = "retailerid is must") Integer retailerid,
			@RequestParam @NotNull(message = "upload type is must") Integer uploadtype,
			HttpServletRequest httprequest) {

		return bulkService.uploadFileforSmartcardRefresh(file, retailerid, role, uploadtype, httprequest);
	}

	@PostMapping("/uploadFileBulkOperatorCreation")
	public ResponseEntity<?> uploadFileBulkOperatorCreation(
			@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotNull(message = "file is must") MultipartFile file, HttpServletRequest httprequest) {

		return bulkService.uploadFileBulkOperatorCreation(file, role, username, httprequest);
	}

	@PostMapping("/bulkFirsttimeActivation")
	public ResponseEntity<?> bulkFirsttimeActivation(@Validated @RequestBody BulkFirsttimeActivationRequest bulk,
			HttpServletRequest httprequest) {
		// type is 1 is activation 2 is deactivation
		return bulkService.bulkFirsttimeActivation(bulk.getSmartcardlist(), bulk.getPackageid(), bulk.getType(),
				bulk.getPlantype(), bulk.getRole(), bulk.getPlan(), bulk.getRetailerid(), httprequest,
				bulk.getUsername());

	}

	@GetMapping("/getBulkQRDownload")
	public void getBulkQRDownload(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "castype is must") Integer castype,
			@RequestParam @NotNull(message = "status is must") Integer status,
			@RequestParam @NotNull(message = "retailerid is must") Integer retailerid,

			HttpServletResponse response) {

		bulkService.getBulkQRDownload(operatorid, castype, status, retailerid, response);

	}

	@GetMapping("/getCurrentProductList")
	public ResponseEntity<?> getCurrentProductlist(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@NotBlank(message = "smartcard is must") String smartcard,
			@NotNull(message = "operatorid is must") Integer operatorid) {
		return bulkService.getCurrentProductList(role, username, smartcard, operatorid);
	}
}
