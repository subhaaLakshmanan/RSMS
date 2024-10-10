package com.ridsys.rsms.controller;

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
import com.ridsys.rsms.request.ManagePackageCalculationRequest;
import com.ridsys.rsms.request.ManagePackageRechargeRequest;
import com.ridsys.rsms.request.RemoveProductRequest;
import com.ridsys.rsms.request.SmartcardMessageRequest;
import com.ridsys.rsms.request.SubscriberCreateRequest;
import com.ridsys.rsms.request.SubscriberEditRequest;
import com.ridsys.rsms.request.SubscriptionActivation;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.SubscriberService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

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
	public ResponseEntity<?> getsubscriberlist(@RequestParam String role, @RequestParam String username,
			@RequestParam int status) {

		if (role != null && username != null && !role.equals("") && !username.equals("")) {
			return subscriberService.getsubscriberlist(role, status);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check  your input"));
		}

	}

	@GetMapping("/getExpirySubscriberByOperator")
	public ResponseEntity<?> getExpirySubscriberList(@RequestParam String role, @RequestParam String username,
			@RequestParam int operatorid, @RequestParam String fromdate, @RequestParam String todate,
			@RequestParam int format) {

		if (role != null && username != null && !role.equals("") && !username.equals("") && format != 0
				&& fromdate != null && todate != null && !fromdate.equals("") && !todate.equals("")) {
			return subscriberService.getexpirysubscriberlist(operatorid, fromdate, todate, format, role);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check  your input"));
		}

	}

	@GetMapping("/getOperatorListforSubInsert")
	public ResponseEntity<?> getoperatorlist(@RequestParam String role, @RequestParam String username) {

		if (role != null && username != null && !role.equals("") && !username.equals("")) {
			return subscriberService.getoperatorlist(role);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check  your input"));
		}

	}

	@GetMapping("/getAreaListByOperatorid")
	public ResponseEntity<?> getarealistbyopid(@RequestParam String role, @RequestParam String username,
			@RequestParam int operatorid) {

		if (role != null && username != null && !role.equals("") && !username.equals("") && operatorid != 0) {
			return subscriberService.getarealistbyOperatorid(operatorid);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check  your input"));
		}

	}

	@GetMapping("/getStreetListByAreaid")
	public ResponseEntity<?> getstreetlistbyareaid(@RequestParam String role, @RequestParam String username,
			@RequestParam int areaid) {

		if (role != null && username != null && !role.equals("") && !username.equals("") && areaid != 0) {
			return subscriberService.getstreetlistbyAreaid(areaid);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check  your input"));
		}

	}

	@GetMapping("/getAddresProofList")
	public ResponseEntity<?> getaddressprooflist(@RequestParam String role, @RequestParam String username) {

		if (role != null && username != null && !role.equals("") && !username.equals("")) {
			return subscriberService.getAddressprooflist();
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check  your input"));
		}

	}

	@GetMapping("/getIdProofList")
	public ResponseEntity<?> getidprooflist(@RequestParam String role, @RequestParam String username) {

		if (role != null && username != null && !role.equals("") && !username.equals("")) {
			return subscriberService.getIdprooflist();
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check  your input"));
		}

	}

	@PostMapping("/bulkSubscriberInsert")
	public ResponseEntity<?> bulksubscriberinsert(@RequestParam String role, @RequestParam String username,
			@RequestParam MultipartFile file, @RequestParam int operatorid, @RequestParam boolean isinsert) {
		if (role != null && username != null && !role.equals("") && !username.equals("") && file != null
				&& operatorid != 0 && !file.isEmpty()) {
			return subscriberService.BulkSubscriberInsert(file, operatorid, isinsert);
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
			return subscriberService.getActiveCasList();
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getSubDetailsBySubId")
	public ResponseEntity<?> getsubdetailsbysubid(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "subid is required") Integer subid) {
		if (role != null && username != null && subid != 0) {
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
			return subscriberService.getSmartcardListBySubId(subid);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getSearchDetails")
	public ResponseEntity<?> getsmartcardlistbysubid(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotEmpty(message = "searchname is required") String searchname) {
		if (role != null && username != null && searchname != null) {
			return subscriberService.getSearchDetails(searchname, role);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/GetNewsubscriberDetails")
	public ResponseEntity<?> getnewsubscriberdetials(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "subid is required") Integer subid) {
		if (role != null && username != null && subid != 0) {
			return subscriberService.getNewSubscriberDetails(subid);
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
			@RequestParam @NotNull(message = "type is must") Integer type, HttpServletRequest httprequest) {
		if (role != null && username != null && operatorid != null && areaid != null && streetid != null
				&& subid != null) {
			return subscriberService.transferLcoToSmartcard(operatorid, areaid, streetid, subid, withsubscription, role,
					retailerid, type, httprequest);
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
			return subscriberService.UpdateLoginDetails(subid, islock, password);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getQuickOperationDetailsBySearchname")
	public ResponseEntity<?> getquickoperationdetails(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotEmpty(message = "searchname is required") String searchname) {
		if (role != null && username != null && searchname != null) {
			return subscriberService.getQuickOperationDetailsBySearchName(searchname, role);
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
			return subscriberService.getQuickOperationDetailsBySmartcard(smartcard, role);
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
			return subscriberService.getAllBaselistbyOperatorIdCastypeAndType(operatorid, castype, type);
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
			@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "packageid is must") Integer packageid,
			@RequestParam @NotNull(message = "plantype") Integer plantype,
			@RequestParam @NotEmpty(message = "plan") String plan,
			@RequestParam @NotEmpty(message = "smartcard is must") String smartcard,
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
		if (sub.getRole() != null && sub.getUsername() != null && sub.getPackageid() != null
				&& sub.getPlantype() != null && sub.getPlan() != null && sub.getSmartcard() != null
				&& sub.getType() != null) {
			return subscriberService.FirstTimeActivationOfCard(sub.getPackageid(), sub.getPlantype(), sub.getPlan(),
					sub.getSmartcard(), sub.getRole(), sub.getUsername(), sub.getBilltype(), sub.getPaidamt(),
					sub.getDueamt(), sub.getType(), httprequest);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/RefreshSmartcard")
	public ResponseEntity<?> refreshsmartcard(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotEmpty(message = "smartcard is must") String smartcard,
			@RequestParam @NotNull(message = "retailerid is must") Integer retailerid,
			@RequestParam @NotNull(message = "type is must") Integer type, HttpServletRequest httprequest) {
		if (role != null && username != null && smartcard != null && retailerid != null && type != null) {
			return subscriberService.RefreshSmartcard(smartcard, role, retailerid, type, httprequest);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@PostMapping("/DeactivationofSmartcard")
	public ResponseEntity<?> deactivation(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotEmpty(message = "smartcard is must") String smartcard,
			@RequestParam @NotNull(message = "type is must") Integer type, HttpServletRequest httprequest) {
		if (role != null && username != null && smartcard != null && type != null) {
			return subscriberService.DeactivationSmartcard(smartcard, role, username, type, httprequest);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@PostMapping("/BlockSmartcard")
	public ResponseEntity<?> BlockSmartcard(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotEmpty(message = "smartcard is must") String smartcard,
			@RequestParam @NotNull(message = "type is must") Integer type,
			@RequestParam @NotEmpty(message = "reason is required") String reason, HttpServletRequest httprequest) {
		if (role != null && username != null && smartcard != null && type != null && reason != null) {
			return subscriberService.BlockSmartcard(smartcard, role, username, type, reason, httprequest);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@PostMapping("/CancelSubscriptionOfSmartcardDetails")
	public ResponseEntity<?> cancelsubscriptionofsmartcarddetails(
			@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotEmpty(message = "smartcard is must") String smartcard) {
		if (role != null && username != null && smartcard != null) {
			return subscriberService.CancelSubscriptionSmartcardDetails(smartcard, role);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

	@PostMapping("/CancelSmartcard")
	public ResponseEntity<?> cancelsmartcard(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotEmpty(message = "smartcard is must") String smartcard,
			@RequestParam @NotNull(message = "type is must") Integer type,
			@RequestParam @NotNull(message = "retailerid is must") Integer retailerid, HttpServletRequest httprequest) {
		if (role != null && username != null && smartcard != null && type != null && retailerid != null) {
			return subscriberService.CancelSmartcard(smartcard, role, username, type, retailerid, httprequest);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

	@PostMapping("/Pinchange")
	public ResponseEntity<?> pinchange(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotEmpty(message = "smartcard is must") String smartcard,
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
	public ResponseEntity<?> pvrchange(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotEmpty(message = "smartcard is must") String smartcard,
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
	public ResponseEntity<?> deleteforcemessage(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotEmpty(message = "smartcard is must") String smartcard) {
		if (role != null && username != null && smartcard != null) {
			return subscriberService.DeleteForceMessage(smartcard, role);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

	@PostMapping("/ForceTuning")
	public ResponseEntity<?> forcetuning(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotEmpty(message = "smartcard is must") String smartcard) {
		if (role != null && username != null && smartcard != null) {
			return subscriberService.ForceTuning(smartcard);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

	@PostMapping("/checkLoginCredenticals")
	public ResponseEntity<?> checklogincredenticals(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "type is must") Integer type,
			@RequestParam @NotEmpty(message = "userid is must") String userid,
			@RequestParam @NotEmpty(message = "password is must") String password) {
		if (role != null && username != null && type != null && userid != null && password != null) {
			return subscriberService.checkLoginCredentials(userid, password, type);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

	@GetMapping("/getSubscriberIdListByOperatorid")
	public ResponseEntity<?> getsubscriberlistbyoperatorid(
			@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid) {
		if (role != null && username != null && operatorid != null) {
			return subscriberService.GetSubscriberIdListByOperatorId(operatorid);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

	@PostMapping("/lcotransferSinglesmartcard")
	public ResponseEntity<?> lcotransfersmartcard(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "old subid is must") Integer oldsubid,
			@RequestParam @NotNull(message = "sub id must") Integer newsubid,
			@RequestParam @NotNull(message = "with subscription is must") Boolean withsubscription,
			@RequestParam @NotEmpty(message = "smartcard is must") String smartcard,
			@RequestParam @NotNull(message = "type is must") Integer type,
			@RequestParam @NotNull(message = "retailerid is must") Integer retailerid, HttpServletRequest httprequest) {
		if (role != null && username != null && operatorid != null && smartcard != null && oldsubid != null
				&& newsubid != null && withsubscription != null && retailerid != null && type != null) {
			return subscriberService.LcoTransferSmartcard(role, operatorid, newsubid, oldsubid, withsubscription,
					smartcard, retailerid, type, httprequest);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

	@PostMapping("/BoxIdChange")
	public ResponseEntity<?> boxidchange(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotEmpty(message = "smartcard is must") String smartcard,
			@RequestParam @NotEmpty(message = "boxid is must") String boxid,
			@RequestParam @NotNull(message = "retailer id must") Integer retailerid,
			@RequestParam @NotNull(message = "type is must") Integer type, HttpServletRequest httprequest) {
		if (role != null && username != null && smartcard != null) {
			return subscriberService.BoxidChange(smartcard, boxid, role, retailerid, type, httprequest);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

	@PostMapping("/SmartcardSuspend")
	public ResponseEntity<?> smartcardsuspend(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotEmpty(message = "smartcard is must") String smartcard,
			@RequestParam @NotNull(message = "retailerid is must") Integer retailerid,
			@RequestParam @NotNull(message = "type is must") Integer type,
			@RequestParam @NotEmpty(message = "reason is must") String reason, HttpServletRequest httprequest) {
		if (role != null && username != null && smartcard != null && retailerid != null && type != null
				&& reason != null) {
			return subscriberService.SmartcardSuspend(smartcard, role, retailerid, type, reason, username, httprequest);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

	@PostMapping("/SmartcardResume")
	public ResponseEntity<?> smartcardresume(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotEmpty(message = "smartcard is must") String smartcard,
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
		if (sub.getRole() != null && sub.getUsername() != null && sub.getPackageid() != null
				&& sub.getPlantype() != null && sub.getPlan() != null && sub.getSmartcard() != null
				&& sub.getType() != null) {
			return subscriberService.ActivationOfCard(sub.getPackageid(), sub.getPlantype(), sub.getPlan(),
					sub.getSmartcard(), sub.getRole(), sub.getUsername(), sub.getBilltype(), sub.getPaidamt(),
					sub.getDueamt(), sub.getType(), httprequest);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@PostMapping("/ReactivationofSmartcard")
	public ResponseEntity<?> reactivationofsmartcard(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotEmpty(message = "smartcard is must") String smartcard,
			@RequestParam @NotNull(message = "retailerid is must") Integer retailerid,
			@RequestParam @NotNull(message = "type is must") Integer type, HttpServletRequest httprequest) {
		if (role != null && username != null && smartcard != null && retailerid != null && type != null) {
			return subscriberService.ReactivationofSmartcard(smartcard, role, retailerid, type, username, httprequest);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

	@GetMapping("/getChannellistByPackageIdAndProductType")
	public ResponseEntity<?> getchannellistbypackageidandtype(
			@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "package id is must") Integer packageid,
			@RequestParam @NotNull(message = "product type is must") Integer producttype) {
		if (role != null && username != null && packageid != null && producttype != null) {
			return subscriberService.getChannellistByPackageIdAndProductType(packageid, producttype);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

	@GetMapping("/getPdfBillReport")
	public ResponseEntity<?> getPdfBillReport(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "sub id is must") Integer subid,
			@RequestParam @NotEmpty(message = "smartcard is must") String smartcard, HttpServletResponse httpresponse) {
		if (role != null && username != null && subid != null && smartcard != null) {
			return subscriberService.getPdfBillReport(smartcard, subid, role, httpresponse);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

	@GetMapping("/getPdfSmartcardRechargeReport")
	public ResponseEntity<?> getsmartcardRechargeReport(
			@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotEmpty(message = "smartcard is must") String smartcard, HttpServletResponse httpresponse) {
		if (role != null && username != null && smartcard != null) {
			return subscriberService.getPdfSmartcardRechargeReport(smartcard, httpresponse);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

	@GetMapping("/getPdfSubscriberRechargeDetails")
	public ResponseEntity<?> getlcorechargereportbysubscriber(
			@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "subid is must") Integer subid,
			@RequestParam @NotEmpty(message = "input is must") String input, HttpServletResponse httpresponse) {
		if (role != null && username != null && subid != null && input != null) {
			return subscriberService.SubscriberRechargeDetails(subid, input, httpresponse);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

	@GetMapping("/getPdfCasformReport")
	public ResponseEntity<?> getpdcasformreport(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "subid is must") Integer subid, HttpServletResponse httpresponse) {
		if (role != null && username != null && subid != null) {
			return subscriberService.getCasformReport(subid, httpresponse);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

	@PostMapping("/UnpairSmartcardOrBoxId")
	public ResponseEntity<?> unpairsmartcardorboxid(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "is check is must") Boolean ischeck,
			@RequestParam @NotEmpty(message = "smartcard is must") String smartcard,
			@RequestParam @NotNull(message = "retailer id is must") Integer retailerid,
			@RequestParam @NotNull(message = "type is must") Integer type, HttpServletRequest httprequest

	) {
		if (role != null && username != null && ischeck != null && smartcard != null && retailerid != null
				&& type != null) {
			return subscriberService.UnpairdSmartcardOrBoxId(smartcard, ischeck, role, retailerid, type, httprequest);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}

	@PostMapping("/PairSmartcardOrBoxid")
	public ResponseEntity<?> pairSmartcardOrBoxid(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "is check is must") Boolean ischeck,
			@RequestParam @NotEmpty(message = "smartcard is must") String smartcard,
			@RequestParam @NotEmpty(message = "Boxid is must") String boxid,
			@RequestParam @NotNull(message = "retailer id is must") Integer retailerid,
			@RequestParam @NotNull(message = "type is must") Integer type, HttpServletRequest httprequest

	) {
		if (role != null && username != null && ischeck != null) {
			return subscriberService.PairSmartcardOrBoxid(smartcard, boxid, ischeck, role, retailerid, type,
					httprequest);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/ManagePackageCalculation")
	public ResponseEntity<?> managepackagecalculation(@Valid @RequestBody ManagePackageCalculationRequest manpack,
			HttpServletRequest httprequest

	) {
		if (manpack.getRole() != null && manpack.getUsername() != null && manpack.getPlantype() != null
				&& manpack.getPlan() != null && manpack.getType() != null && manpack.getRetailerid() != null
				&& manpack.getSmartcard() != null && manpack.getManagepacklist() != null
				&& manpack.getSelectedpacklist() != null) {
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
					manpack.getUsername(), httprequest);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getBaseChangeConfirmation")
	public ResponseEntity<?> baseChangeConfirmation(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotNull(message = "packageid is must") Integer packageid,
			@RequestParam @NotNull(message = "plantype") Integer plantype,
			@RequestParam @NotEmpty(message = "plan") String plan,
			@RequestParam @NotEmpty(message = "smartcard is must") String smartcard,
			@RequestParam @NotNull(message = "type is must") Integer type,
			@RequestParam @NotNull(message = "retailerid is must") Integer retailerid, HttpServletRequest httprequest) {
		if (role != null && username != null && packageid != null && plantype != null && plan != null
				&& smartcard != null && type != null && retailerid != null) {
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
				&& sub.getType() != null) {
			return subscriberService.baseChangeofSmartcardPackage(sub.getPackageid(), sub.getPlantype(), sub.getPlan(),
					sub.getSmartcard(), sub.getRole(), sub.getUsername(), sub.getBilltype(), sub.getPaidamt(),
					sub.getDueamt(), sub.getType(), sub.getRetailerid(), sub.getIscollected(), httprequest);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getAddonpackageDetails")
	public ResponseEntity<?> getaddonpackagedetails(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotEmpty(message = "smartcard is must") String smartcard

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
				&& chanreq.getSmartcard() != null && chanreq.getType() != null && chanreq.getRetailerid() != null) {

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
				&& sub.getRetailerid() != null && sub.getSmartcard() != null) {

			return subscriberService.addAdonForSmartcard(sub.getSmartcard(), sub.getRole(), sub.getUsername(),
					sub.getType(), sub.getIscollected(), sub.getRetailerid(), sub.getAddonlist(), httprequest);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getAlacarteDetails")
	public ResponseEntity<?> getAlacarteDetails(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotEmpty(message = "smartcard is must") String smartcard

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
				&& chanreq.getSmartcard() != null && chanreq.getType() != null && chanreq.getRetailerid() != null) {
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
				&& sub.getRetailerid() != null && sub.getSmartcard() != null) {
			return subscriberService.addAlacarteForSmartcard(sub.getSmartcard(), sub.getRole(), sub.getUsername(),
					sub.getType(), sub.getIscollected(), sub.getRetailerid(), sub.getAlacartelist(), httprequest);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}
	@GetMapping("/removeProductDetails")
	public ResponseEntity<?> removeProductDetails(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotEmpty(message = "smartcard is must") String smartcard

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
				&& chanreq.getSmartcard() != null && chanreq.getType() != null && chanreq.getRetailerid() != null) {
						
			return subscriberService.removeProductConfirmation(chanreq.getSmartcard(),chanreq.getRole(),chanreq.getType(), chanreq.getRemoveproductlist(),httprequest);
		}
		else
		{
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}
	@PostMapping("/removeProductForSmartcard")
	public ResponseEntity<?> removeProductForSmartcard(@Valid @RequestBody RemoveProductRequest sub,
			HttpServletRequest httprequest) {
		if (sub.getRole() != null && sub.getUsername() != null && sub.getRemoveproductlist() != null && sub.getType() != null
				&& sub.getRetailerid() != null && sub.getSmartcard() != null) {
			
			return subscriberService.removeProductForSmartcard(sub.getSmartcard(), sub.getRole(), sub.getUsername(),
					sub.getType(),sub.getRetailerid(),  sub.getIscollected(), sub.getRemoveproductlist(), httprequest);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}
	
	@GetMapping("/getDashboardBoxPieChart")
	public ResponseEntity<?> getDashboardBoxPieChart(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username
			
	) {
		if (role != null && username != null) {
			return subscriberService.getDashboardBoxPieChart(role);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}
	
	@GetMapping("/getDashboardStbBarChart")
	public ResponseEntity<?> getDashboardStbBarChart(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username
			
	) {
		if (role != null && username != null) {
			return subscriberService.getDashboardStbBarChart(role);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}
	
	@GetMapping("/getDashboardProductDetails")
	public ResponseEntity<?> getDashboardProductDetails(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username
			
	) {
		if (role != null && username != null) {
			return subscriberService.getDashboardProductDetails();
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}
	
	@GetMapping("/getDashboardSubscribtionBarChartDetails")
	public ResponseEntity<?> getDashboardSubscribtionBarChartDetails(@RequestParam @NotEmpty(message = "role is required") String role,
			@RequestParam @NotEmpty(message = "username is required") String username,
			@RequestParam @NotEmpty(message = "date is must") String date
			
	) {
		if (role != null && username != null) {
			return subscriberService.getDashboardSubscribtionBarChartDetails(role,date);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}
}
