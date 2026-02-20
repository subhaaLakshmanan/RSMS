package com.ridsys.rsms.controller;

import java.io.IOException;
import java.util.List;

import org.apache.logging.log4j.message.Message;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.ridsys.rsms.DTO.ChannelDTO;
import com.ridsys.rsms.DTO.PackageInformation;
import com.ridsys.rsms.DTO.SmartcardPackageDTO;
import com.ridsys.rsms.models.PackageMaster;
import com.ridsys.rsms.request.AddAddonSmartcardRequest;
import com.ridsys.rsms.request.AddAlacarteRequest;
import com.ridsys.rsms.request.CheckLoginCredentialRequest;
import com.ridsys.rsms.request.ManagePackageCalculationRequest;
import com.ridsys.rsms.request.ManagePackageRechargeRequest;
import com.ridsys.rsms.request.RemoveProductRequest;
import com.ridsys.rsms.request.SmartcardMessageRequest;
import com.ridsys.rsms.request.SubscriberCreateRequest;
import com.ridsys.rsms.request.SubscriberEditRequest;
import com.ridsys.rsms.request.SubscriptionActivation;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.responce.OperatorStreamDataResponse;
import com.ridsys.rsms.service.SubscriberService;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import org.springframework.web.bind.annotation.RequestParam;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import org.springframework.web.bind.annotation.GetMapping;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/subscriber")
@Validated
public class SubscriberController {
	@Autowired
	SubscriberService subscriberService;

	@PostMapping("/createSubscriber")
	public ResponseEntity<?> createSubscriber(@Valid @RequestBody SubscriberCreateRequest sq) {
		if (sq != null) {
			return subscriberService.createSubscriber(sq);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check  your input"));
		}
	}

	@GetMapping("/getSubscriberList")
	public ResponseEntity<?> getsubscriberlist(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotNull(message = "status is must") Integer status
//			@RequestParam @NotNull(message = "page is must") Integer page,
//			@RequestParam @NotNull(message = "size is must") Integer size
			
			) {

		if (role != null && username != null && !role.equals("") && !username.equals("")) {
			return subscriberService.getsubscriberlist(role, status);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check  your input"));
		}

	}

	
	@GetMapping("/getExpirySubscriberByOperator")
	public ResponseEntity<?> getExpirySubscriberList(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotBlank(message = "fromdate is must") String fromdate,
			@RequestParam @NotBlank(message = "todate is must") String todate,
			@RequestParam @NotNull(message = "format is must") Integer format,
			@RequestParam(required = false) Integer areaid, @RequestParam(required = false) Integer streetid) {

		if (areaid == null || streetid == null) {
			areaid = 0;
			streetid = 0;
		}

		if (format != 0) {
			return subscriberService.getexpirysubscriberlist(operatorid, fromdate, todate, format, role, username,
					areaid, streetid);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check  your input"));
		}

	}

	@GetMapping("/getOperatorListforSubInsert")
	public ResponseEntity<?> getoperatorlist(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username) {

		if (role != null && username != null && !role.equals("") && !username.equals("")) {
			return subscriberService.getoperatorlist(role);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check  your input"));
		}

	}

	@GetMapping("/getAreaListByOperatorid")
	public ResponseEntity<?> getarealistbyopid(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid) {

		if (role != null && username != null && !role.equals("") && !username.equals("") && operatorid != 0
				&& operatorid != null) {
			return subscriberService.getarealistbyOperatorid(operatorid, role, username);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check  your input"));
		}

	}

	@GetMapping("/getStreetListByAreaid")
	public ResponseEntity<?> getstreetlistbyareaid(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "areaid is must") Integer areaid) {

		if (role != null && username != null && !role.equals("") && !username.equals("") && areaid != 0
				&& areaid != null) {
			return subscriberService.getstreetlistbyAreaid(areaid);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check  your input"));
		}

	}

	@GetMapping("/getAddresProofList")
	public ResponseEntity<?> getaddressprooflist(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username) {

		if (role != null && username != null && !role.equals("") && !username.equals("")) {
			return subscriberService.getAddressprooflist();
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check  your input"));
		}

	}

	@GetMapping("/getIdProofList")
	public ResponseEntity<?> getidprooflist(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username) {

		if (role != null && username != null && !role.equals("") && !username.equals("")) {
			return subscriberService.getIdprooflist();
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check  your input"));
		}

	}

	@PostMapping("/bulkSubscriberInsert")
	public ResponseEntity<?> bulksubscriberinsert(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotNull(message = "file is must") MultipartFile file,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "isinsert") Boolean isinsert) {
		if (role != null && username != null && !role.equals("") && !username.equals("") && file != null
				&& operatorid != 0 && !file.isEmpty() && operatorid != null && isinsert != null) {
			return subscriberService.BulkSubscriberInsert(file, operatorid, isinsert, role);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check  your input"));
		}

	}

	@GetMapping("/getActivePackagePlanList")
	public ResponseEntity<?> getpackageplanlist(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username) {
		if (role != null && username != null) {
			return subscriberService.getPackagePlanList();
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getActiveCasList")
	public ResponseEntity<?> getactivecaslist(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username) {
		if (role != null && username != null) {
			return subscriberService.getActiveCasList(role);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getSubDetailsBySubId")
	public ResponseEntity<?> getsubdetailsbysubid(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "subid is required") Integer subid) {
		if (role != null && username != null && subid != 0 && subid != null) {
			return subscriberService.getSubDetailsBySubId(subid);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getSmartcardListBySubId")
	public ResponseEntity<?> getsmartcardlistbysubid(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "subid is required") Integer subid) {
		if (role != null && username != null && subid != 0) {
			return subscriberService.getSmartcardListBySubId(subid, role);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getSearchDetails")
	public ResponseEntity<?> getsmartcardlistbysubid(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotEmpty(message = "searchname is required") String searchname) {
		if (role != null && username != null && searchname != null) {
			return subscriberService.getSearchDetails(searchname, role, username);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/GetNewsubscriberDetails")
	public ResponseEntity<?> getnewsubscriberdetials(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "subid is required") Integer subid) {
		if (role != null && username != null && subid != 0 && subid != null) {
			return subscriberService.getNewSubscriberDetails(subid, role);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@PostMapping("/UpdateSubscriberDetails")
	public ResponseEntity<?> updatesubscriberdetails(@Valid @RequestBody SubscriberEditRequest subedit) {
		if (subedit != null) {
			return subscriberService.UpdateSubscriberDetails(subedit);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getNotallocatedSmartcardListByCastypeAndOperatorid")
	public ResponseEntity<?> getnotallocatedsmartcardlistbycastypeopid(
			@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "subid is required") Integer operatorid,
			@RequestParam @NotNull(message = "castype is required") Integer castype) {
		if (role != null && username != null && castype != null && operatorid != null) {
			return subscriberService.getNotallocatedSmartcardListByOpidAndCastype(operatorid, castype);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getBoxidBySmartcard")
	public ResponseEntity<?> getboxidbysmartcard(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotEmpty(message = "smartcard is required") String smartcard) {
		if (role != null && username != null && smartcard != null) {
			return subscriberService.getBoxidBySmartcard(smartcard);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@PostMapping("/addSmartcardToSubscriber")
	public ResponseEntity<?> addsmartcardtosubscriber(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "subid is required") Integer operatorid,
			@RequestParam @NotNull(message = "castype is required") Integer castype,
			@RequestParam @NotEmpty(message = "smartcard is must") String smartcard,
			@RequestParam @NotEmpty(message = "boxid is must") String boxid,
			@RequestParam @NotNull(message = "subid is required") Integer subid) {
		if (role != null && username != null && castype != null && operatorid != null && smartcard != null
				&& boxid != null && subid != null) {
			return subscriberService.addSmartcardToSubscriber(operatorid, castype, smartcard, boxid, subid);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@PostMapping("/transferLcoToSmartcard")
	public ResponseEntity<?> transfersmartcard(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "operatorid is required") Integer operatorid,
			@RequestParam @NotNull(message = "areaid is must") Integer areaid,
			@RequestParam @NotNull(message = "streetid is must") Integer streetid,
			@RequestParam @NotNull(message = "subid is required") Integer subid,
			@RequestParam @NotNull(message = "with subscriber is must") Boolean withsubscription,
			@RequestParam @NotNull(message = "retailer is is must") Integer retailerid,
			@RequestParam @NotNull(message = "type is must") Integer type,
			@RequestParam @NotBlank(message = "androidid is must") String android_id,
			@RequestParam @NotBlank(message = "deviceid is must") String device_id,
			@RequestParam @NotNull(message = "uitype is must") Integer ui_type,
			@RequestParam @NotBlank(message = "comments is must") String comments, HttpServletRequest httprequest) {
		if (role != null && username != null && operatorid != null && areaid != null && streetid != null
				&& subid != null) {
			return subscriberService.transferLcoToSubscriber(operatorid, areaid, streetid, subid, withsubscription,
					role, retailerid, type, android_id, device_id, ui_type, comments, username, httprequest);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getNotinOperatorList")
	public ResponseEntity<?> notinoperatorid(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "operatorid is required") Integer operatorid) {
		if (role != null && username != null && operatorid != null) {
			return subscriberService.getNotInOperatorList(operatorid);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@PostMapping("/updatelogindetails")
	public ResponseEntity<?> updatelogindetails(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "operatorid is required") Integer subid,
			@RequestParam @NotNull(message = "islock") Boolean islock,
			@RequestParam @NotEmpty(message = "password is required") String password) {
		if (role != null && username != null && subid != null && islock != null && password != null) {
			return subscriberService.UpdateLoginDetails(subid, islock, password, username, role);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getQuickOperationDetailsBySearchname")
	public ResponseEntity<?> getquickoperationdetails(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotEmpty(message = "searchname is required") String searchname) {
		if (role != null && username != null && searchname != null) {
			return subscriberService.getQuickOperationDetailsBySearchName(searchname, role, username);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getQuickOperationDetailsBySmartcard")
	public ResponseEntity<?> getquickoperationdetailsbysmartcard(
			@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotEmpty(message = "searchname is required") String smartcard) {
		if (role != null && username != null && smartcard != null) {
			return subscriberService.getQuickOperationDetailsBySmartcard(smartcard, role, username);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getAllBaselistbyOperatorIdCastypeType")
	public ResponseEntity<?> getAllBaselistbyOperatorIdCastypeType(
			@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "operatorid is required") Integer operatorid,
			@RequestParam @NotNull(message = "castype is required") Integer castype,
			@RequestParam @NotNull(message = "type is required") Integer type) {
		if (role != null && username != null && operatorid != null && castype != null && type != null) {
			return subscriberService.getAllBaselistbyOperatorIdCastypeAndType(operatorid, castype, type, role);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getPlanTypeList")
	public ResponseEntity<?> getPlanTypelist(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username) {
		if (role != null && username != null) {
			return subscriberService.getPlanTypeList();
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getFirstTimeActivationConfirmation")
	public ResponseEntity<?> getFirstTimeActivationConfirmation(
			@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotNull(message = "packageid is must") Integer packageid,
			@RequestParam @NotNull(message = "plantype") Integer plantype,
			@RequestParam @NotBlank(message = "plan") String plan,
			@RequestParam @NotBlank(message = "smartcard is must") String smartcard,
			@RequestParam @NotNull(message = "type is must") Integer type,
			@RequestParam @NotNull(message = "retailerid is must") Integer retailerid, HttpServletRequest httprequest) {
		if (role != null && username != null && packageid != null && plantype != null && plan != null
				&& smartcard != null && type != null && retailerid != null) {
			System.out.println("role****************:" + role);
			return subscriberService.getFirstTimeActivationConfirmation(packageid, plantype, plan, smartcard, role,
					type, retailerid, httprequest);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@PostMapping("/FirsttimeActivationOfCard")
	public ResponseEntity<?> firsttimeactivation(@Valid @RequestBody SubscriptionActivation sub,
			HttpServletRequest httprequest) {
		if (sub.getRole() != null && sub.getUsername() != null && sub.getPackageid() != null && sub.getPackageid() != 0
				&& sub.getPlantype() != null && sub.getPlan() != null && sub.getSmartcard() != null
				&& sub.getPlantype() != 0 && sub.getType() != null && sub.getType() != 0) {
			return subscriberService.FirstTimeActivationOfCard(sub.getPackageid(), sub.getPlantype(), sub.getPlan(),
					sub.getSmartcard(), sub.getRole(), sub.getUsername(), sub.getBilltype(), sub.getPaidamt(),
					sub.getDueamt(), sub.getType(), sub.getRetailerid(), sub.getComments(), sub.getAndroid_id(),
					sub.getDevice_id(), sub.getUi_type(), sub.getIscollected(), httprequest);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/RefreshSmartcard")
	public ResponseEntity<?> refreshsmartcard(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotBlank(message = "smartcard is must") String smartcard,
			@RequestParam @NotNull(message = "retailerid is must") Integer retailerid,
			@RequestParam @NotNull(message = "type is must") Integer type, HttpServletRequest httprequest) {
		if (role != null && username != null && smartcard != null && retailerid != null && type != null) {
			return subscriberService.RefreshSmartcard(smartcard, role, retailerid, type, httprequest);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@PostMapping("/DeactivationofSmartcard")
	public ResponseEntity<?> deactivation(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotBlank(message = "smartcard is must") String smartcard,
			@RequestParam @NotNull(message = "type is must") Integer type, HttpServletRequest httprequest) {
		if (role != null && username != null && smartcard != null && type != null) {
			return subscriberService.DeactivationSmartcard(smartcard, role, username, type, httprequest);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@PostMapping("/BlockSmartcard")
	public ResponseEntity<?> BlockSmartcard(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotBlank(message = "smartcard is must") String smartcard,
			@RequestParam @NotNull(message = "type is must") Integer type,
			@RequestParam @NotBlank(message = "reason is required") String reason, HttpServletRequest httprequest) {
		if (role != null && username != null && smartcard != null && type != null && reason != null) {
			return subscriberService.BlockSmartcard(smartcard, role, username, type, reason, httprequest);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@PostMapping("/CancelSubscriptionOfSmartcardDetails")
	public ResponseEntity<?> cancelsubscriptionofsmartcarddetails(
			@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotBlank(message = "smartcard is must") String smartcard, HttpServletRequest request) {
		if (role != null && username != null && smartcard != null) {
			int retailerid = 0;// this value need to get from ui
			return subscriberService.CancelSubscriptionSmartcardDetails(smartcard, role, username, retailerid, request);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

	@PostMapping("/CancelSmartcard")
	public ResponseEntity<?> cancelsmartcard(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotBlank(message = "smartcard is must") String smartcard,
			@RequestParam @NotNull(message = "type is must") Integer type,
			@RequestParam @NotNull(message = "retailerid is must") Integer retailerid,
			@RequestParam @NotBlank(message = "androidid is must") String android_id,
			@RequestParam @NotBlank(message = "deviceid is must") String device_id,
			@RequestParam @NotBlank(message = "comments is must") String comments,
			@RequestParam @NotNull(message = "uitype is must") Integer ui_type, HttpServletRequest httprequest) {
		if (role != null && username != null && smartcard != null && type != null && retailerid != null) {
			return subscriberService.CancelSmartcard(smartcard, role, username, type, retailerid, android_id, device_id,
					comments, ui_type, httprequest);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

	@PostMapping("/Pinchange")
	public ResponseEntity<?> pinchange(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotBlank(message = "smartcard is must") String smartcard,
			@RequestParam @NotNull(message = "pin number is must") Integer pinnumber,
			@RequestParam @NotNull(message = "type is must") Integer type,
			@RequestParam @NotNull(message = "retailerid is must") Integer retailerid, HttpServletRequest httprequest) {
		if (role != null && username != null && smartcard != null && type != null && retailerid != null
				&& pinnumber != null) {
			return subscriberService.PinChange(smartcard, role, type, retailerid, pinnumber, httprequest);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

	@PostMapping("/PVRChange")
	public ResponseEntity<?> pvrchange(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotBlank(message = "smartcard is must") String smartcard,
			@RequestParam @NotNull(message = "pvr status is must") Boolean pvrstatus,
			@RequestParam @NotNull(message = "type is must") Integer type,
			@RequestParam @NotNull(message = "retailerid is must") Integer retailerid, HttpServletRequest httprequest) {
		if (role != null && username != null && smartcard != null && type != null && retailerid != null
				&& pvrstatus != null) {
			return subscriberService.PvrChange(smartcard, role, type, retailerid, pvrstatus, httprequest);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

	@PostMapping("/sendMessage")
	public ResponseEntity<?> sendmessage(@Valid @RequestBody SmartcardMessageRequest smr) {
		if (smr.getRole() != null && smr.getUsername() != null && smr.getSmartcard() != null
				&& smr.getForcemessage() != null && smr.getDuration() != null && smr.getRepeatfor() != null
				&& smr.getTimegap() != null && smr.getMessage() != null) {
			return subscriberService.SendMessage(smr.getSmartcard(), smr.getRole(), smr.getDuration(), smr.getTimegap(),
					smr.getRepeatfor(), smr.getMessage(), smr.getForcemessage());
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

	@PostMapping("/deleteForceMessage")
	public ResponseEntity<?> deleteforcemessage(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotBlank(message = "smartcard is must") String smartcard) {
		if (role != null && username != null && smartcard != null) {
			return subscriberService.DeleteForceMessage(smartcard, role);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

	@PostMapping("/ForceTuning")
	public ResponseEntity<?> forcetuning(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotBlank(message = "smartcard is must") String smartcard) {
		if (role != null && username != null && smartcard != null) {
			return subscriberService.ForceTuning(smartcard);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

	@PostMapping("/checkLoginCredenticals")
//	public ResponseEntity<?> checklogincredenticals(@RequestParam @NotEmpty(message = "role is required") String role,
//			@RequestParam @NotBlank(message = "username is required") String username,
//			@RequestParam @NotNull(message = "type is must") Integer type,
//			@RequestParam @NotBlank(message = "userid is must") String userid,
//			@RequestParam @NotBlank(message = "password is must") String password) {
	public ResponseEntity<?> checklogincredenticals(@Validated @RequestBody CheckLoginCredentialRequest rq) {
		if (rq.getRole() != null && rq.getUsername() != null && rq.getType() != 0 && rq.getUserid() != null
				&& rq.getPassword() != null) {
			return subscriberService.checkLoginCredentials(rq.getUserid(), rq.getPassword(), rq.getType());
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

	@GetMapping("/getSubscriberIdListByOperatorid")
	public ResponseEntity<?> getsubscriberlistbyoperatorid(
			@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "subid is must") Integer subid) {
		if (role != null && username != null && operatorid != null) {
			return subscriberService.GetSubscriberIdListByOperatorId(operatorid, subid);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

	@PostMapping("/lcotransferSinglesmartcard")
	public ResponseEntity<?> lcotransfersmartcard(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "sub id must") Integer newsubid,
			@RequestParam @NotNull(message = "with subscription is must") Boolean withsubscription,
			@RequestParam @NotBlank(message = "smartcard is must") String smartcard,
			@RequestParam @NotNull(message = "type is must") Integer type,
			@RequestParam @NotNull(message = "retailerid is must") Integer retailerid,
			@RequestParam @NotBlank(message = "androidid is must") String android_id,
			@RequestParam @NotBlank(message = "device_id is must") String device_id,
			@RequestParam @NotNull(message = "uitype is must") Integer ui_type,
			@RequestParam @NotBlank(message = "comments is must") String comments, HttpServletRequest httprequest) {
		if (role != null && username != null && operatorid != null && smartcard != null && newsubid != null
				&& withsubscription != null && retailerid != null && type != null && type != 0 && operatorid != 0
				&& newsubid != 0) {
			System.out.println("starting *****newsubid:" + newsubid + "operatorid:" + operatorid);
			return subscriberService.LcoTransferSmartcard(role, operatorid, newsubid, withsubscription, smartcard,
					retailerid, type, android_id, device_id, ui_type, comments, httprequest, username);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

	@PostMapping("/BoxIdChange")
	public ResponseEntity<?> boxidchange(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotBlank(message = "smartcard is must") String smartcard,
			@RequestParam @NotBlank(message = "boxid is must") String boxid,
			@RequestParam @NotNull(message = "retailer id must") Integer retailerid,
			@RequestParam @NotNull(message = "type is must") Integer type, HttpServletRequest httprequest) {
		if (role != null && username != null && smartcard != null && retailerid != null && type != null) {
			return subscriberService.BoxidChange(smartcard, boxid, role, retailerid, type, httprequest);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

	@PostMapping("/SmartcardSuspend")
	public ResponseEntity<?> smartcardsuspend(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotBlank(message = "smartcard is must") String smartcard,
			@RequestParam @NotNull(message = "retailerid is must") Integer retailerid,
			@RequestParam @NotNull(message = "type is must") Integer type,
			@RequestParam @NotBlank(message = "reason is must") String reason, HttpServletRequest httprequest) {
		if (role != null && username != null && smartcard != null && retailerid != null && type != null
				&& reason != null) {
			return subscriberService.SmartcardSuspend(smartcard, role, retailerid, type, reason, username, httprequest);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

	@PostMapping("/SmartcardResume")
	public ResponseEntity<?> smartcardresume(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotBlank(message = "smartcard is must") String smartcard,
			@RequestParam @NotNull(message = "retailerid is must") Integer retailerid,
			@RequestParam @NotNull(message = "type is must") Integer type, HttpServletRequest httprequest) {
		if (role != null && username != null && smartcard != null && retailerid != null && type != null) {
			return subscriberService.SmartcardResume(smartcard, role, retailerid, type, username, httprequest);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

	@PostMapping("/ActivationOfCard")
	public ResponseEntity<?> activationofcard(@Valid @RequestBody SubscriptionActivation sub,
			HttpServletRequest httprequest) {
		if (sub.getRole() != null && sub.getUsername() != null && sub.getPackageid() != null && sub.getPackageid() != 0
				&& sub.getPlantype() != null && sub.getPlan() != null && sub.getSmartcard() != null
				&& sub.getPlantype() != 0 && sub.getType() != 0 && sub.getType() != null) {
			return subscriberService.ActivationOfCard(sub.getPackageid(), sub.getPlantype(), sub.getPlan(),
					sub.getSmartcard(), sub.getRole(), sub.getUsername(), sub.getBilltype(), sub.getPaidamt(),
					sub.getDueamt(), sub.getType(), sub.getComments(), sub.getAndroid_id(), sub.getDevice_id(),
					sub.getUi_type(), sub.getIscollected(), sub.getRetailerid(), httprequest);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@PostMapping("/ReactivationofSmartcard")
	public ResponseEntity<?> reactivationofsmartcard(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotBlank(message = "smartcard is must") String smartcard,
			@RequestParam @NotNull(message = "retailerid is must") Integer retailerid,
			@RequestParam @NotNull(message = "type is must") Integer type,

			HttpServletRequest httprequest) {
		if (role != null && username != null && smartcard != null && retailerid != null && type != 0) {
			return subscriberService.ReactivationofSmartcard(smartcard, role, retailerid, type, username, httprequest);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

	@GetMapping("/getChannellistByPackageIdAndProductType")
	public ResponseEntity<?> getchannellistbypackageidandtype(
			@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotNull(message = "package id is must") Integer packageid,
			@RequestParam @NotNull(message = "product type is must") Integer producttype) {
		if (role != null && username != null && packageid != null && producttype != null && packageid != 0) {
			return subscriberService.getChannellistByPackageIdAndProductType(packageid, producttype);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

	@GetMapping("/getPdfBillReport")
	public ResponseEntity<?> getPdfBillReport(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotNull(message = "sub id is must") Integer subid,
			@RequestParam @NotBlank(message = "smartcard is must") String smartcard, HttpServletResponse httpresponse) {
		if (role != null && username != null && subid != null && smartcard != null) {
			return subscriberService.getPdfBillReport(smartcard, subid, role, httpresponse);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

	@GetMapping("/getPdfSmartcardRechargeReport")
	public ResponseEntity<?> getsmartcardRechargeReport(
			@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotBlank(message = "smartcard is must") String smartcard, HttpServletResponse httpresponse) {
		if (role != null && username != null && smartcard != null) {
			return subscriberService.getPdfSmartcardRechargeReport(smartcard, httpresponse);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

	@GetMapping("/getPdfSubscriberRechargeDetails")
	public ResponseEntity<?> getlcorechargereportbysubscriber(
			@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotNull(message = "subid is must") Integer subid,
			@RequestParam @NotBlank(message = "input is must") String input, HttpServletResponse httpresponse) {
		if (role != null && username != null && subid != null && input != null) {
			return subscriberService.SubscriberRechargeDetails(subid, input, httpresponse);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

	@GetMapping("/getPdfCasformReport")
	public ResponseEntity<?> getpdcasformreport(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotNull(message = "subid is must") Integer subid, HttpServletResponse httpresponse) {
		if (role != null && username != null && subid != null) {
			return subscriberService.getCasformReport(subid, httpresponse);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

	@PostMapping("/UnpairSmartcardOrBoxId")
	public ResponseEntity<?> unpairsmartcardorboxid(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotNull(message = "is check is must") Boolean ischeck,
			@RequestParam @NotBlank(message = "smartcard is must") String smartcard,
			@RequestParam @NotNull(message = "retailer id is must") Integer retailerid,
			@RequestParam @NotNull(message = "type is must") Integer type,
			@RequestParam @NotBlank(message = "android_id is must") String android_id,
			@RequestParam @NotBlank(message = "device_id is must") String device_id,
			@RequestParam @NotNull(message = "uitype is must") Integer ui_type,
			@RequestParam @NotBlank(message = "comments is must") String comments,

			HttpServletRequest httprequest

	) {
		if (role != null && username != null && ischeck != null && smartcard != null && retailerid != null
				&& type != null && type != 0) {
			return subscriberService.UnpairdSmartcardOrBoxId(smartcard, ischeck, role, retailerid, type, android_id,
					device_id, ui_type, comments, httprequest);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

	@PostMapping("/PairSmartcardOrBoxid")
	public ResponseEntity<?> pairSmartcardOrBoxid(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotNull(message = "is check is must") Boolean ischeck,
			@RequestParam @NotBlank(message = "smartcard is must") String smartcard,
			@RequestParam @NotBlank(message = "Boxid is must") String boxid,
			@RequestParam @NotNull(message = "retailer id is must") Integer retailerid,
			@RequestParam @NotNull(message = "type is must") Integer type, HttpServletRequest httprequest

	) {
		if (role != null && username != null && ischeck != null && retailerid != null && smartcard != null
				&& boxid != null && type != null && type != 0) {
			return subscriberService.PairSmartcardOrBoxid(smartcard, boxid, ischeck, role, retailerid, type,
					httprequest);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@PostMapping("/ManagePackageCalculation")
	public ResponseEntity<?> managepackagecalculation(@Valid @RequestBody ManagePackageCalculationRequest manpack,
			HttpServletRequest httprequest

	) {
		if (manpack.getRole() != null && manpack.getUsername() != null && manpack.getPlantype() != null
				&& manpack.getPlan() != null && manpack.getType() != null && manpack.getRetailerid() != null
				&& manpack.getSmartcard() != null && manpack.getManagepacklist() != null
				&& manpack.getSelectedpacklist() != null && manpack.getType() != 0 && manpack.getPlantype() != 0) {
			return subscriberService.managePackageCalculation(manpack.getSmartcard(), manpack.getPlantype(),
					manpack.getPlan(), manpack.getType(), manpack.getRole(), manpack.getManagepacklist(),
					manpack.getRetailerid(), manpack.getSelectedpacklist(), httprequest);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@PostMapping("/ManagePackageRecharge")
	public ResponseEntity<?> managepackagerecharge(@Valid @RequestBody ManagePackageRechargeRequest manpack,
			HttpServletRequest httprequest

	) {
		if (manpack.getRole() != null && manpack.getUsername() != null && manpack.getPlantype() != null
				&& manpack.getPlan() != null && manpack.getType() != null && manpack.getRetailerid() != null
				&& manpack.getSmartcard() != null && manpack.getManagepacklist() != null
				&& manpack.getSelectedpacklist() != null && manpack.getIscollected() != null) {
			return subscriberService.managePackageRecharge(manpack.getSmartcard(), manpack.getPlantype(),
					manpack.getPlan(), manpack.getType(), manpack.getRole(), manpack.getManagepacklist(),
					manpack.getRetailerid(), manpack.getSelectedpacklist(), manpack.getIscollected(),
					manpack.getUsername(), manpack.getComment(), manpack.getDueamount(), manpack.getPaidamount(),
					manpack.getAndroid_id(), manpack.getDevice_id(), manpack.getUi_type(), manpack.getBilltype(),
					httprequest);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getBaseChangeConfirmation")
	public ResponseEntity<?> baseChangeConfirmation(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotNull(message = "packageid is must") Integer packageid,
			@RequestParam @NotNull(message = "plantype") Integer plantype,
			@RequestParam @NotBlank(message = "plan") String plan,
			@RequestParam @NotBlank(message = "smartcard is must") String smartcard,
			@RequestParam @NotNull(message = "type is must") Integer type,
			@RequestParam @NotNull(message = "retailerid is must") Integer retailerid, HttpServletRequest httprequest) {
		if (role != null && username != null && packageid != null && plantype != null && plan != null
				&& smartcard != null && type != null && retailerid != null && type != 0) {
			System.out.println("role****************:" + role);
			return subscriberService.baseChangeConfirmation(smartcard, role, type, plantype, plan, packageid,
					retailerid, httprequest);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@PostMapping("/baseChangeofSmartcardPackage")
	public ResponseEntity<?> baseChangeofSmartcardPackage(@Valid @RequestBody SubscriptionActivation sub,
			HttpServletRequest httprequest) {
		if (sub.getRole() != null && sub.getUsername() != null && sub.getPackageid() != null
				&& sub.getPlantype() != null && sub.getPlan() != null && sub.getSmartcard() != null
				&& sub.getType() != null && sub.getIscollected() != null && sub.getType() != 0) {
			return subscriberService.baseChangeofSmartcardPackage(sub.getPackageid(), sub.getPlantype(), sub.getPlan(),
					sub.getSmartcard(), sub.getRole(), sub.getUsername(), sub.getBilltype(), sub.getPaidamt(),
					sub.getDueamt(), sub.getType(), sub.getRetailerid(), sub.getIscollected(), sub.getComments(),
					sub.getAndroid_id(), sub.getDevice_id(), sub.getUi_type(), httprequest);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getAddonpackageDetails")
	public ResponseEntity<?> getaddonpackagedetails(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotBlank(message = "smartcard is must") String smartcard

	) {
		if (role != null && username != null && smartcard != null) {
			return subscriberService.getAddonPackageDetails(smartcard, role);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@PostMapping("/addAddonConfirmation")
	public ResponseEntity<?> addAddonConfirmation(@Valid @RequestBody AddAddonSmartcardRequest chanreq,
			HttpServletRequest httprequest) {
		if (chanreq.getRole() != null && chanreq.getUsername() != null && chanreq.getAddonlist() != null
				&& chanreq.getSmartcard() != null && chanreq.getType() != null && chanreq.getRetailerid() != null
				&& chanreq.getIscollected() != null) {

			return subscriberService.addAddonConfirmation(chanreq.getSmartcard(), chanreq.getAddonlist(),
					chanreq.getRole(), chanreq.getRetailerid(), chanreq.getType(), httprequest);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@PostMapping("/addAddonForSmartcard")
	public ResponseEntity<?> changeAddonforSmartcard(@Valid @RequestBody AddAddonSmartcardRequest sub,
			HttpServletRequest httprequest) {
		if (sub.getRole() != null && sub.getUsername() != null && sub.getAddonlist() != null && sub.getType() != null
				&& sub.getRetailerid() != null && sub.getSmartcard() != null && sub.getIscollected() != null
				&& sub.getType() != 0) {

			return subscriberService.addAdonForSmartcard(sub.getSmartcard(), sub.getRole(), sub.getUsername(),
					sub.getType(), sub.getIscollected(), sub.getRetailerid(), sub.getAddonlist(), sub.getDueamount(),
					sub.getPaidamount(), sub.getAndroid_id(), sub.getDevice_id(), sub.getUi_type(), sub.getComments(),
					sub.getBilltype(), httprequest);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getAlacarteDetails")
	public ResponseEntity<?> getAlacarteDetails(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotBlank(message = "smartcard is must") String smartcard

	) {
		if (role != null && username != null && smartcard != null) {
			return subscriberService.getAlacarteDetails(smartcard, role);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@PostMapping("/addAlacarteConfirmation")
	public ResponseEntity<?> addAlacarteConfirmation(@Valid @RequestBody AddAlacarteRequest chanreq,
			HttpServletRequest httprequest) {
		if (chanreq.getRole() != null && chanreq.getUsername() != null && chanreq.getAlacartelist() != null
				&& chanreq.getSmartcard() != null && chanreq.getType() != null && chanreq.getRetailerid() != null
				&& chanreq.getType() != 0) {
			return subscriberService.addAlacarteConfirmation(chanreq.getSmartcard(), chanreq.getAlacartelist(),
					chanreq.getRole(), chanreq.getRetailerid(), chanreq.getType(), httprequest);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@PostMapping("/addAlacarteForSmartcard")
	public ResponseEntity<?> addAlacarteForSmartcard(@Valid @RequestBody AddAlacarteRequest sub,
			HttpServletRequest httprequest) {
		if (sub.getRole() != null && sub.getUsername() != null && sub.getAlacartelist() != null && sub.getType() != null
				&& sub.getRetailerid() != null && sub.getSmartcard() != null && sub.getIscollected() != null
				&& sub.getType() != 0) {
			return subscriberService.addAlacarteForSmartcard(sub.getSmartcard(), sub.getRole(), sub.getUsername(),
					sub.getType(), sub.getIscollected(), sub.getRetailerid(), sub.getAlacartelist(), sub.getDueamount(),
					sub.getPaidamount(), sub.getAndroid_id(), sub.getDevice_id(), sub.getUi_type(), sub.getComments(),
					sub.getBilltype(), httprequest);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/removeProductDetails")
	public ResponseEntity<?> removeProductDetails(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotBlank(message = "smartcard is must") String smartcard

	) {
		if (role != null && username != null && smartcard != null) {
			return subscriberService.removeProductDetails(smartcard, role);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@PostMapping("/removeProductConfirmation")
	public ResponseEntity<?> removeProductConfirmation(@Valid @RequestBody RemoveProductRequest chanreq,
			HttpServletRequest httprequest) {
		if (chanreq.getRole() != null && chanreq.getUsername() != null && chanreq.getRemoveproductlist() != null
				&& chanreq.getSmartcard() != null && chanreq.getType() != null && chanreq.getRetailerid() != null
				&& chanreq.getType() != 0) {
			int retailerid = 0;// need to get this value form ui side
			return subscriberService.removeProductConfirmation(chanreq.getSmartcard(), chanreq.getRole(),
					chanreq.getType(), chanreq.getRemoveproductlist(), httprequest, retailerid, chanreq.getUsername());
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@PostMapping("/removeProductForSmartcard")
	public ResponseEntity<?> removeProductForSmartcard(@Valid @RequestBody RemoveProductRequest sub,
			HttpServletRequest httprequest) {
		if (sub.getRole() != null && sub.getUsername() != null && sub.getRemoveproductlist() != null
				&& sub.getType() != null && sub.getRetailerid() != null && sub.getSmartcard() != null
				&& sub.getIscollected() != null && sub.getType() != 0) {

			return subscriberService.removeProductForSmartcard(sub.getSmartcard(), sub.getRole(), sub.getUsername(),
					sub.getType(), sub.getRetailerid(), sub.getIscollected(), sub.getRemoveproductlist(),
					sub.getAndroid_id(), sub.getDevice_id(), sub.getUi_type(), sub.getComments(), sub.getBilltype(),
					httprequest);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getDashboardBoxPieChart")
	public ResponseEntity<?> getDashboardBoxPieChart(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username

	) {
		if (role != null && username != null) {
			return subscriberService.getDashboardBoxPieChart(role);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getDashboardStbBarChart")
	public ResponseEntity<?> getDashboardStbBarChart(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username

	) {
		if (role != null && username != null) {
			return subscriberService.getDashboardStbBarChart(role);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getDashboardProductDetails")
	public ResponseEntity<?> getDashboardProductDetails(
			@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username

	) {
		if (role != null && username != null) {
			return subscriberService.getDashboardProductDetails();
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getDashboardSubscribtionBarChartDetails")
	public ResponseEntity<?> getDashboardSubscribtionBarChartDetails(
			@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotBlank(message = "date is must") String date

	) {
		if (role != null && username != null) {
			return subscriberService.getDashboardSubscribtionBarChartDetails(role, date);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getAllBaselistByExceptPackId")
	public ResponseEntity<?> getAllBaselistByExceptPackId(
			@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "operatorid is required") Integer operatorid,
			@RequestParam @NotNull(message = "castype is required") Integer castype,
			@RequestParam @NotNull(message = "type is required") Integer type,
			@RequestParam @NotNull(message = "packageid is required") Integer packageid) {
		if (role != null && username != null && operatorid != null && castype != null && type != null) {
			return subscriberService.getAllBaselistByExceptPackId(operatorid, castype, type, packageid, role);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getSearchSmartcard")
	public ResponseEntity<?> getSearchSmartcard(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotBlank(message = "searchname is required") String searchname) {

		return subscriberService.getSearchSmartcard(searchname);

	}

	@GetMapping("/getCasFormActivationReport")
	public ResponseEntity<?> getCasFormActivationReport(@RequestParam @NotBlank(message = "role is must ") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "searchname is must") String searchname,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype, HttpServletResponse response) {
		return subscriberService.getCasFormActivationReport(role, searchname, reporttype, response);
	}

	@GetMapping("/getDataBysmartcardOrBoxid")
	public ResponseEntity<?> getDataBysmartcardOrBoxid(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "smartcard is must") String smartcard,
			@RequestParam @NotNull(message = "type is must") Integer type, HttpServletResponse response) {
		return subscriberService.getDataBysmartcardOrBoxid(role, username, type, smartcard, response);

	}

	@PostMapping("/SmartcardChange")
	public ResponseEntity<?> SmartcardChange(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotBlank(message = "oldsmartcard is required") String oldsmartcard,
			@RequestParam @NotBlank(message = "newsmartcard is required") String newsmartcard,
			@RequestParam @NotNull(message = "type is required") Integer type,
			@RequestParam @NotBlank(message = "boxid is required") String boxid, HttpServletRequest response) {
		return subscriberService.SmartcardChange(role, username, oldsmartcard, newsmartcard, boxid, type, response);
	}

	@PostMapping("/BoxChange")
	public ResponseEntity<?> BoxChange(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotBlank(message = "oldboxid is required") String oldboxid,
			@RequestParam @NotBlank(message = "newboxid is required") String newboxid,
			@RequestParam @NotBlank(message = "smartcard is required") String smartcard, HttpServletRequest response) {
		return subscriberService.BoxChange(role, username, oldboxid, newboxid, smartcard, response);
	}

	@GetMapping("/getSmartcardBoxidList")
	public ResponseEntity<?> getSmartcardBoxidList(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotNull(message = "type is required") Integer type) {
		return subscriberService.getSmartcardBoxidList(type);

	}

	@PostMapping("/subscriberOnlineInitialRequest")
	public ResponseEntity<?> subscriberOnlineInitialRequest(
			@RequestParam @NotBlank(message = "role is must") String role,
			@NotBlank(message = "username is must") String username, @NotNull(message = "amount is must") Double amount,
			@NotNull(message = "subid is must") Integer subid, HttpServletRequest request) {
		return subscriberService.subscriberOnlineInitialRequest(amount, subid, request);
	}

	@PostMapping("/subscriberOnlineFailurelRecharge")
	public ResponseEntity<?> subscriberOnlineFailurelRecharge(
			@RequestParam @NotBlank(message = "role is must") String role,
			@NotBlank(message = "username is must") String username, @NotNull(message = "amount is must") Double amount,
			@NotNull(message = "subid is must") Integer subid,
			@NotBlank(message = "transactionid is must") String transactionid,
			@NotBlank(message = "paymentstatus is must") String paymentstatus,
			@NotBlank(message = "hash is must") String hash, HttpServletRequest request) {
		return subscriberService.subscriberOnlineFailurelRecharge(amount, subid, transactionid, paymentstatus, hash,
				role, username);
	}

	@GetMapping("/getSubscriberDetails")
	public ResponseEntity<?> getSubscriberDetails(@RequestParam @NotBlank(message = "role is must") String role,
			@NotBlank(message = "username is must") String username) {
		return subscriberService.getSubscriberDetails(role, username);
	}

	@PostMapping("/changeSubscriberPassword")
	public ResponseEntity<?> changeSubscriberPassword(@RequestParam @NotBlank(message = "role is must") String role,
			@NotBlank(message = "username is must") String username,
			@NotBlank(message = "oldpassword is must") String oldpassword,
			@NotBlank(message = "newpassword is must") String newpassword,
			@NotBlank(message = "confirmpassword is must") String confirmpassword,
			@NotNull(message = "subid is must") Integer subid, HttpServletRequest request) {
		return subscriberService.changeSubscriberPassword(oldpassword, newpassword, confirmpassword, subid);
	}

	@PostMapping("/generateQrCode")
	public ResponseEntity<?> generateQrCode(@RequestParam @NotBlank(message = "role is must") String role,
			@NotBlank(message = "username is must") String username,
			@NotBlank(message = "smartcard is must") String smartcard) {
		return subscriberService.generateQrCode(role, username, smartcard);
	}

//	@GetMapping("/downloadQR")
//	public ResponseEntity<?> downloadQR(@RequestParam @NotBlank(message = "role is must") String role,
//			@NotBlank(message = "username is must") String username,
//			@NotBlank(message = "smartcard is must") String smartcard) {
//		return subscriberService.downloadQR(smartcard);
//	}

	@PostMapping("/swapSubscriberSmartcard")
	public ResponseEntity<?> swapSubscriberSmartcard(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "oldsmartcard is must") String oldsmartcard,
			@RequestParam @NotBlank(message = "newsmartcard is must") String newsmartcard,
			@RequestParam @NotNull(message = "type is must") Integer type,
			@RequestParam @NotNull(message = "retailerid is must") Integer retailerid, HttpServletRequest request) {
		return subscriberService.swapSubscriberSmartcard(oldsmartcard, newsmartcard, type, retailerid, role, username,
				request);

	}

	@GetMapping("/getDashboardCaswiseBoxDetails")
	public ResponseEntity<?> getDashboardCaswiseBoxDetails(
			@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username

	) {
		if (role != null && username != null) {
			return subscriberService.getDashboardCaswiseBoxDetails(role);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getDashboardMonthwiseFirstTimeActivationDetails")
	public ResponseEntity<?> getDashboardMonthwiseFirstTimeActivationDetails(
			@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username

	) {
		if (role != null && username != null) {
			return subscriberService.getDashboardMonthwiseFirstTimeActivationDetails(role);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@PostMapping("/createSubscriberConfirmation")
	public ResponseEntity<?> createSubscriberConfirmation(@Valid @RequestBody SubscriberCreateRequest sq) {
		if (sq != null) {
			return subscriberService.createSubscriberConfirmation(sq);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check  your input"));
		}
	}

	@PostMapping("/QRSmartcardMigration")
	public ResponseEntity<?> QRSmartcardMigration(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "smartcard is must") String smartcard,
			@RequestParam @NotNull(message = "opratorid") Integer operatorid,
			@RequestParam @NotNull(message = "subid is must") Integer subid,
			@RequestParam @NotBlank(message = "andoridid is must") String android_id,
			@RequestParam @NotBlank(message = "deviceid is must") String device_id, HttpServletRequest request) {
		return subscriberService.QRSmartcardMigration(role, username, smartcard, operatorid, subid, android_id,
				device_id, request);

	}

	@GetMapping("/updateAccountInformationIcas")
	public ResponseEntity<?> updateAccountInformationIcas(
			@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotBlank(message = "smartcard is must") String smartcard) {

		return subscriberService.updateAccountInformationIcas(smartcard, role, username);
	}

	@GetMapping("/getSmartcardDetails")
	public ResponseEntity<?> getSmartcardDetails(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotBlank(message = "smartcard is must") String smartcard,
			@RequestParam @NotBlank(message = "hybridid is must") String hybridid

	) {

		return subscriberService.getSmartcardDetails(role, username, smartcard, hybridid);

	}

	@GetMapping("/getSmartcardList")
	public ResponseEntity<?> getSmartcardList(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotNull(message = "hybridid is must") Long hybridid

	) {

		return subscriberService.getSmartcardList(role, username, hybridid);

	}
	
	@PostMapping("/SignoutDevice")
	public ResponseEntity<?> SignoutDevice(@Valid @RequestParam String smartcard,
			HttpServletRequest httprequest) {
		if (smartcard!= null) {
			return subscriberService.SignoutDevice(smartcard,httprequest);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}
	
	@GetMapping("/GetOperatorListNotInStream")
	public ResponseEntity<?> GetOperatorListNotInStream() {

		return subscriberService.GetOperatorListNotInStream();

	}
	
	@PostMapping("/CreateOperatorStream")
	public ResponseEntity<?> createStream(@RequestParam String streamurl,@RequestParam int operatorid) throws IOException {
		if (streamurl != null && operatorid !=0) {
			return subscriberService.createOperatorStream(streamurl,operatorid);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check Your Input"));
		}
	}
	
	@PostMapping("/updateOperatorStreamUrl")
	public ResponseEntity<?> updateStreamUrl(@RequestParam String streamurl,@RequestParam int operatorid,@RequestParam int streamid) {

		if (streamurl != null && operatorid != 0) {

			return subscriberService.UpdateOperatorStreamUrl(streamurl,operatorid,streamid);

		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check Your Inputs"));
		}
		
		

	}
	
	  @GetMapping("/GetOpStreamlist")
	    public List<OperatorStreamDataResponse> getOperatorStreamData() {
	        return subscriberService.getOperatorStreamData();
	    }

}
