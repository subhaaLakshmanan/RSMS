package com.ridsys.rsms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.ridsys.rsms.models.SmartcardAllocation;
import com.ridsys.rsms.request.AllocateSmartToSubscriberRequest;
import com.ridsys.rsms.request.SetDefectiveSmartcardRequest;
import com.ridsys.rsms.request.SmartcardAllocateToOperatorRequest;
import com.ridsys.rsms.request.SmartcardAllocationInventoryRequest;
import com.ridsys.rsms.request.SmartcardDeallocationRequest;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.IsactiveService;
import com.ridsys.rsms.service.SmartcardAllocationService;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/allocation")
@Validated
public class SmartcardAllocationController {
	@Autowired
	SmartcardAllocationService smartcardallocationService;
	@Autowired
	IsactiveService is;

	@GetMapping("/getNotAllocatedList")
	public ResponseEntity<?> getnotallocatedsmartcard(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username) {

		if (role != null && username != null && !role.equals("") && !username.equals("")) {
			return smartcardallocationService.getnotallocatedsmartcardlist(role);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check your input"));
		}
	}

	@GetMapping("/getallocatedSmartcardList")
	public ResponseEntity<?> getallocatedsmartcardlist(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username) {
		if (role != null && username != null && !role.equals("") && !username.equals("")) {
			return smartcardallocationService.getallocatedsmartcardlist(role);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check your input"));
		}
	}

	@GetMapping("/getNotAllocationSmartDetails")
	public ResponseEntity<?> getsmartallocationsmartdetails(
			@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username, @RequestParam int id) {
		if (role != null && username != null && !role.equals("") && !username.equals("") && id != 0) {
			return smartcardallocationService.getNotallocatedsmartcarddetails(id);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check your input"));
		}
	}

	@PostMapping("/allocateSmartcardToOperator")
	public ResponseEntity<?> allocatesmartcard(@Validated @RequestBody SmartcardAllocateToOperatorRequest smart) {
		System.out.println("testing**" + smart.getSmartcardlist().size());
		if (!smart.getSmartcardlist().isEmpty() && smart.getOperatorid() != 0) {

			return smartcardallocationService.allocatesmartcard(smart.getSmartcardlist(), smart.getIsemi(),
					smart.getTotalamount(), smart.getOperatorid());
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check your input"));
		}
	}

	@PostMapping("/updateNotallocatedsmartcard")
	public ResponseEntity<?> updateNotallocatedsmartcard(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotNull(message = "id is must") Integer id,
			@RequestParam @NotEmpty(message = "smartcard is must") String smartcard,
			@RequestParam @NotEmpty(message = "boxid is must") String boxid)

	{
		if (role != null && !role.isEmpty() && username != null && !username.isEmpty() && smartcard != null
				&& !smartcard.isEmpty() && boxid != null && !boxid.isEmpty()) {

			return smartcardallocationService.updateNotAllocatedSmartcard(id, smartcard, boxid);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}

	}

	@PostMapping("/uploadInventoryfile")
	public ResponseEntity<?> uploadinventoryfile(@RequestParam @NotNull(message = "file is must") MultipartFile file,
			@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotNull(message = "isupload is must") Boolean isupload,
			@RequestParam @NotNull(message = "castype is must") Integer castype,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid) {

		if (role != null && !role.isEmpty() && username != null && !username.isEmpty() && castype != 0) {
			// this used for anther upload file so used for type

			return smartcardallocationService.uploadsmartcardallocation(operatorid, castype, isupload, file,
					is.true_isactive);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}
	}

	@PostMapping("/createNewSmartcardAllocation")
	public ResponseEntity<?> createnewsmartcardallocation(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotNull(message = "castype is must") Integer castype,
			@RequestParam @NotNull(message = "operator id is must") Integer operatorid,
			@RequestParam @NotEmpty(message = "smartcard is must") String smartcard,
			@RequestParam @NotEmpty(message = "boxid is must") @Size(min = 8, max = 16, message = "box length min is 8 or 16 digits") String boxid) {
		if (role != null && !role.isEmpty() && username != null && !username.isEmpty() && castype != 0
				&& operatorid != 0 && smartcard != null && boxid != null && !smartcard.isEmpty() && !boxid.isEmpty()) {
			return smartcardallocationService.createnewsmartcardallocation(castype, operatorid, smartcard, boxid);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}
	}

	@PostMapping("/getsearchforallocatedSmartcardList")
	public ResponseEntity<?> getsearchforallocatedsmartcard(
			@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotEmpty(message = "searchname is must") String searchname) {
		if (role != null && !role.isEmpty() && username != null && !username.isEmpty() && searchname != null
				&& !searchname.isEmpty() && operatorid != null) {
			return smartcardallocationService.getallocatedSmartcardSearchDetails(searchname, operatorid, role);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getDeallocatedsmartcardlist")
	public ResponseEntity<?> getdeallocatedsmartcard(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username) {
		if (role != null && !role.isEmpty() && username != null && !username.isEmpty()) {

			return smartcardallocationService.getDeallocatedSmartcardList(role);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}

	}

	@DeleteMapping("/deleteDeallocatedSmartcard")
	public ResponseEntity<?> getdeallocatedsmartcard(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotNull(message = "id is must") Integer id) {
		if (role != null && !role.isEmpty() && username != null && !username.isEmpty() && id != 0) {

			return smartcardallocationService.deleteDeallocatedSmartcard(id);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}

	}
	@PostMapping("/smartcardDeallocation")
	public ResponseEntity<?> smartcarddeallocation(@Validated @RequestBody SmartcardDeallocationRequest sm) {

		return smartcardallocationService.smartcarddeallocation(sm.getId());

	}

//	@PostMapping("/smartcardDeallocation")
//	public ResponseEntity<?> smartcarddeallocation(@RequestParam @NotEmpty(message = "role is must") String role,
//			@RequestParam @NotEmpty(message = "username is must") String username,
//			@RequestParam @NotEmpty(message = "is is must") List<Integer> id) {
//		if (role != null && !role.isEmpty() && username != null && !username.isEmpty() && id != null && !id.isEmpty()) {
//
//			return smartcardallocationService.smartcarddeallocation(id);
//		} else {
//			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
//		}
//
//	}

	@GetMapping("/getsmartcardReallocationlist")
	public ResponseEntity<?> getsmartcardreallocationlist(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username) {
		if (role != null && !role.isEmpty() && username != null && !username.isEmpty()) {

			return smartcardallocationService.getsmartcardreallocationlist(role);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}

	}
	@PostMapping("/reallocateSmartcard")

	public ResponseEntity<?> reallocatesmartcard(@Validated @RequestBody SmartcardAllocateToOperatorRequest smart) {
		return smartcardallocationService.smartcardReallocation(smart.getSmartcardlist(), smart.getOperatorid(),
				smart.getIsemi(), smart.getTotalamount());
	}
//	@PostMapping("/reallocateSmartcard")
//	public ResponseEntity<?> reallocatesmartcard(@RequestParam @NotEmpty(message = "role is must") String role,
//			@RequestParam @NotEmpty(message = "username is must") String username,
//			@RequestParam @NotEmpty(message = "smartcardlist is must") List<String> smartcardlist,
//			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
//			@RequestParam @NotNull(message = "isemi is must") Boolean isemi,
//			@RequestParam @NotNull(message = "totalamount is must") Double totalamount
//
//	) {
//		if (role != null && !role.isEmpty() && username != null && !username.isEmpty() && smartcardlist != null
//				&& !smartcardlist.isEmpty() && operatorid != 0) {
//
//			return smartcardallocationService.smartcardReallocation(smartcardlist, operatorid, isemi, totalamount);
//		} else {
//			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
//		}
//
//	}

	@GetMapping("/getsmartcardallocationSubscriberList")
	public ResponseEntity<?> getSmartallocSubscriberlist(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username) {
		if (role != null && !role.isEmpty() && username != null && !username.isEmpty()) {

			return smartcardallocationService.getsmartcardallocsubscriberlist();
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}

	}

	@GetMapping("/getOperatorWiseSubscriberList")
	public ResponseEntity<?> getSmartallocSubscriberlist(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid) {
		if (role != null && !role.isEmpty() && username != null && !username.isEmpty() && operatorid != 0) {

			return smartcardallocationService.getOperatorwiseSublist(operatorid);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}

	}

	@GetMapping("/getsubscriberlist")
	public ResponseEntity<?> getSubscriberlist(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is msut") Integer operatorid) {
		if (role != null && !role.isEmpty() && username != null && !username.isEmpty() && operatorid != 0) {

			return smartcardallocationService.getsubscriberlist(operatorid);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}

	}
	@PostMapping("/allocateSmartcardToSubscriber")
	public ResponseEntity<?> getSmartallocSubscriberlist(@Validated @RequestBody AllocateSmartToSubscriberRequest sm) {

		return smartcardallocationService.allocateSmartcardtoSubcriber(sm.getSubid(), sm.getId(), sm.getOperatorid());

	}

//	@PostMapping("/allocateSmartcardToSubscriber")
//	public ResponseEntity<?> getSmartallocSubscriberlist(@RequestParam @NotEmpty(message = "role is must") String role,
//			@RequestParam @NotEmpty(message = "username is must") String username,
//			@RequestParam @NotNull(message = "subid is must") Integer subid,
//			@RequestParam @NotEmpty(message = "id is must") List<Integer> id,
//			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid) {
//		if (role != null && !role.isEmpty() && username != null && !username.isEmpty() && subid != 0 && id != null
//				&& !id.isEmpty() && operatorid != 0 && operatorid != null) {
//
//			return smartcardallocationService.allocateSmartcardtoSubcriber(subid, id, operatorid);
//		} else {
//			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
//		}
//
//	}

	@GetMapping("/getAllSmartcardForSetDefectiveSmartcardlist")
	public ResponseEntity<?> getdefectivesmartcardlist(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username) {
		if (role != null && !role.isEmpty() && username != null && !username.isEmpty()) {

			return smartcardallocationService.getAllsmartcardForSetDefectivesmartcard();
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}

	}
	@PostMapping("/setDefectiveSmartcard")
	public ResponseEntity<?> setdefectivesmartcard(@Validated @RequestBody SetDefectiveSmartcardRequest sm) {
		
			return smartcardallocationService.setdefectivesmartcard(sm.getId(), sm.getRemarks());
		
	}

//	@PostMapping("/setDefectiveSmartcard")
//	public ResponseEntity<?> setdefectivesmartcard(@RequestParam @NotEmpty(message = "role is must") String role,
//			@RequestParam @NotEmpty(message = "username is must") String username,
//			@RequestParam @NotEmpty(message = "id is must") List<Integer> id,
//			@RequestParam @NotEmpty(message = "remarks is must") String remarks) {
//		if (role != null && !role.isEmpty() && username != null && !username.isEmpty() && id != null && !id.isEmpty()) {
//
//			return smartcardallocationService.setdefectivesmartcard(id, remarks);
//		} else {
//			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
//		}
//
//	}

	@PostMapping("/setReplaceSmartcardBoxid")
	public ResponseEntity<?> setreplacesmartcardboxid(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotNull(message = "id is must") Integer id,
			@RequestParam @NotEmpty(message = "smartcard is must") String smartcard,
			@RequestParam @NotEmpty(message = "boxid is must") String boxid) {
		if (role != null && !role.isEmpty() && username != null && !username.isEmpty() && id != 0 && smartcard != null
				&& boxid != null && !smartcard.isEmpty() && !boxid.isEmpty()) {

			return smartcardallocationService.replacesmartcard(id, smartcard, boxid);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}

	}

	@PostMapping("/UploadUnpairSmartcardBoxId")
	public ResponseEntity<?> uploadunpairsmartcard(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotNull(message = "optype is must") Boolean optype,
			@RequestParam @NotNull(message = "uploadtype is must") Boolean uploadtype,
			@RequestParam @NotNull(message = "file is must") MultipartFile file,
			@RequestParam @NotNull(message = "castype is must") Integer castype,
			@RequestParam @NotEmpty(message = "id is must") String id) {
		// Validate mandatory parameters
		if (role == null || role.isEmpty() || username == null || username.isEmpty() || castype == 0) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

		try {
			// Check if the operation type and upload type are valid
			if ((optype || !optype) && uploadtype && file != null && !file.isEmpty()) {
				// Handle file upload
				return smartcardallocationService.uploadUnpairSmartCard(file, optype, castype);
			}

			// Handle manual unpairing based on operation type
			if (optype && !uploadtype) {
				if (id != null && !id.isEmpty()) {

					return smartcardallocationService.unpairSmartCard(id, castype);

				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("ID is required for manual unpairing"));
				}
			} else if (!optype && !uploadtype) {
				if (id != null && !id.isEmpty()) {

					return smartcardallocationService.unpairBoxId(id, castype);

				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("ID is required for manual unpairing"));
				}
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Invalid operation or upload type"));
			}
		} catch (Exception e) {
			// Log exception and return a server error response
			System.err.println("Exception: " + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("An error occurred: " + e.getMessage()));
		}
	}

	@GetMapping("/getCastypeforUnPair")
	public ResponseEntity<?> getcastypeforunpair(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username) {
		if (role != null && username != null && !role.isEmpty() && !username.isEmpty()) {
			return smartcardallocationService.getcasListforUnpair();
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getAllocationMsoSmartcardListByCastype")
	public ResponseEntity<?> getAllocationMsoSmartcardListByCastype(
			@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotNull(message = "castype is required") Integer castype) {

		return smartcardallocationService.getAllocationMsoSmartcardListByCastype(castype);

	}

	@PostMapping("/cartonBoxUpload")
	public ResponseEntity<?> cartonBoxUpload(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "file is must") MultipartFile file) {

		return smartcardallocationService.cartonBoxUpload(file);

	}

	@GetMapping("/getCartonBoxList")
	public ResponseEntity<?> getCottonBoxList(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "operatorid is must") String model) {

		return smartcardallocationService.getCottonBoxList(model, role, username);

	}

	@GetMapping("/getCartonBoxDetails")
	public ResponseEntity<?> getCartonBoxDetails(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "operatorid is must") String model,
			@RequestParam @NotNull(message = "cottonbox list is must") List<String> cartonbox) {

		return smartcardallocationService.getCartonBoxDetails(model, cartonbox, role, username);

	}

	@PostMapping("/uploadCartonBox")
	public ResponseEntity<?> UploadCartonBox(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must") int operatorid,
			@RequestParam @NotNull(message = "isemi is must") Boolean isemi,
			@RequestParam @NotNull(message = "duamount is must") Double dueamount,
			@RequestParam @NotNull(message = "type is must") Integer type,
			@RequestParam @NotNull(message = "areaid is must") Integer areaid,
			@RequestParam @NotNull(message = "streetid is must") Integer streetid,
			@RequestParam @NotNull(message = "packageid is must") Integer packageid,
			@RequestParam @NotNull(message = "days is must") Integer days,
			@RequestParam @NotBlank(message = "subscribername is must") String subscribername,
			@RequestParam @NotNull(message = "selectedlist is must") List<String> smartcardlist,
			@RequestParam @NotNull(message = "plantype is must") Integer plantype,
			@RequestParam @NotBlank(message = "days is must") String plan, HttpServletRequest httprequest) {

		return smartcardallocationService.UploadCartonBox(isemi, dueamount, operatorid, type, subscribername, areaid,
				streetid, packageid, days, smartcardlist, role, username, plantype, plan, httprequest);

	}

	@GetMapping("/getAllCartonBoxList")
	public ResponseEntity<?> getAllCartonBoxList(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username) {

		return smartcardallocationService.getAllCartonBoxList();

	}

	@GetMapping("/getEmiDetails")
	public ResponseEntity<?> getEmiDetails(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username) {

		return smartcardallocationService.getEmiDetails();

	}

	@GetMapping("/getStbProblemList")
	public ResponseEntity<?> getStbProblemList(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username) {

		return smartcardallocationService.getStbProblemList();

	}

	@GetMapping("/getHardwardEmployeeList")
	public ResponseEntity<?> getHardwardEmployeeList(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username) {

		return smartcardallocationService.getHardwardEmployeeList(role);

	}

	@GetMapping("/getSmartcardSearch")
	public ResponseEntity<?> getSmartcardSearch(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "searchname is must") String searchname) {

		return smartcardallocationService.getSmartcardSearch(searchname);

	}

	@GetMapping("/getSmartcardDetails")
	public ResponseEntity<?> getSmartcardDetails(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "searchname is must") String searchname) {

		return smartcardallocationService.getSmartcardDetails(searchname);

	}

	@GetMapping("/getNoSmartcardDetails")
	public ResponseEntity<?> getNoSmartcardDetails(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "nosmartcard is must") Boolean nosmartcard) {

		return smartcardallocationService.getNoSmartcardDetails(nosmartcard);

	}

	@GetMapping("/getServiceHistoryDetails")
	public ResponseEntity<?> getServiceHistoryDetails(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotBlank(message = "smartcard is must") String smartcard,
			@RequestParam @NotBlank(message = "fromdate is must") String fromdate,
			@RequestParam @NotBlank(message = "todate is must") String todate) {

		return smartcardallocationService.getServiceHistoryDetails(operatorid, smartcard, fromdate, todate);

	}

	@GetMapping("/getReplaceSmartcardList")
	public ResponseEntity<?> getReplaceSmartcardList(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "smartcard is must") String smartcard) {

		return smartcardallocationService.getReplaceSmartcardList(smartcard);

	}

	@PostMapping("/updateServiceEntry")
	public ResponseEntity<?> updateServiceEntry(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "smartcard is must") String smartcard,
			@RequestParam @NotNull(message = "problemid is must") Integer problemid,
			@RequestParam @NotBlank(message = "remarks") String remarks,
			@RequestParam @NotBlank(message = "tokenno") String tokenno,
			@RequestParam @NotNull(message = "replace") Boolean replace,
			@RequestParam @NotNull(message = "attenderid is must") Integer attenderid,
			@RequestParam @NotNull(message = "boxitype is must") Integer boxtype,
			@RequestParam @NotBlank(message = "replacesmartcard is must") String replacesmartcard,
			@RequestParam @NotNull(message = "amount is must") Double amount,
			@RequestParam @NotNull(message = "id is must") Long id) {

		return smartcardallocationService.updateServiceEntry(smartcard, problemid, remarks, tokenno, replace,
				attenderid, boxtype, replacesmartcard, amount, id, role, username);

	}

	@PostMapping("/serviceBulkDispath")
	public ResponseEntity<?> serviceBulkDispath(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "id is must") List<Integer> id,
			@RequestParam @NotBlank(message = "dispatchremarks") String dispatchremarks
						) {

		return smartcardallocationService.serviceBulkDispath(id, dispatchremarks,username);

	}

	@PostMapping("/updateServiceLog")
	public ResponseEntity<?> updateServiceLog(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "id is must") Long id,
			@RequestParam @NotNull(message = "problemid is must") Integer problemid,
			@RequestParam @NotBlank(message = "dispatchremarks") String dispatchremarks,
			@RequestParam @NotBlank(message = "de") String deliveryremarks,
			@RequestParam @NotNull(message = "amount") Double amount) {

		return smartcardallocationService.updateServiceLog(id, problemid, dispatchremarks, deliveryremarks, amount);

	}

	@GetMapping("/getSmartcardList")
	public ResponseEntity<?> getSmartcardList(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username) {

		return smartcardallocationService.getSmartcardList();

	}

	@GetMapping("/getServiceLogDetails")
	public ResponseEntity<?> getServiceLogDetails(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "id is must") Long id,
			@RequestParam @NotNull(message = "type is must") Integer type) {

		return smartcardallocationService.getServiceLogDetails(id, type);

	}

	@GetMapping("/modelSearch")
	public ResponseEntity<?> modelSearch(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotBlank(message = "searchname is required") String searchname) {

		return smartcardallocationService.modelSearch(searchname);

	}

	@GetMapping("/getModelSearchDetails")
	public ResponseEntity<?> getModelSearchDetails(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotBlank(message = "searchname is required") String searchname) {

		return smartcardallocationService.getModelSearchDetails(searchname);

	}

	@PostMapping("/chipidUpdate")
	public ResponseEntity<?> chipidUpdate(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotBlank(message = "smartcard is required") String smartcard,
			@RequestParam @NotBlank(message = "chipid is must") String chipid,
			@RequestParam @NotNull(message = "model is must") Integer model) {

		return smartcardallocationService.chipidUpdate(smartcard, chipid, model);

	}

	@GetMapping("/getStbModlelList")
	public ResponseEntity<?> getStbModlelList(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username) {

		return smartcardallocationService.getStbModlelList();

	}

	@PostMapping("/createModel")
	public ResponseEntity<?> createModel(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotBlank(message = "modelname is required") String modelname,
			@RequestParam @NotNull(message = "model is must") Integer model,
			@RequestParam @NotNull(message = "mrp is must") Double mrp) {

		return smartcardallocationService.createModel(modelname, model, mrp);

	}

	@PostMapping("/updateModel")
	public ResponseEntity<?> updateModel(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotBlank(message = "modelname is required") String modelname,
			@RequestParam @NotNull(message = "model is must") Integer model,
			@RequestParam @NotNull(message = "status is must") Boolean status,
			@RequestParam @NotNull(message = "id is must") Integer id) {

		return smartcardallocationService.updateModel(modelname, model, status, id);

	}

	@GetMapping("/getOperatorWiseModelList")
	public ResponseEntity<?> getOperatorWiseModelList(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid) {
		return smartcardallocationService.getOperatorWiseModelList(operatorid);

	}

	@PostMapping("/updateModelForOperator")
	public ResponseEntity<?> updateModelForOperator(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotBlank(message = "selected model list") String selectedlist) {
		return smartcardallocationService.updateModelForOperator(operatorid, selectedlist);

	}

	@GetMapping("/getOperatorWiseChipidForceList")
	public ResponseEntity<?> getOperatorWiseChipidForceList(
			@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid) {
		return smartcardallocationService.getOperatorWiseChipidForceList(operatorid);

	}

	@PostMapping("/updateChipidForce")
	public ResponseEntity<?> updateChipidForce(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "force status is must") Boolean force) {
		return smartcardallocationService.updateChipidForce(operatorid, force);

	}

	@PostMapping("/updateChipidForceDate")
	public ResponseEntity<?> updateChipidForceDate(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "date is must") String date) {
		return smartcardallocationService.updateChipidForceDate(operatorid, date);

	}

//	@GetMapping("/getCartonListByOpidModel")
//	public ResponseEntity<?> getCartonListByOpidModel(@RequestParam @NotBlank(message = "role is must") String role,
//			@RequestParam @NotBlank(message = "username is must") String username,
//			@RequestParam @NotBlank(message = "operatorid is must") String model,
//			@RequestParam @NotNull(message = "operatorid is must") Integer opid) {
//
//		return smartcardallocationService.getCartonListByOpidModel(model, opid);
//
//	}

	@GetMapping("/getOperatorModelCottonWiseSubscriber")
	public ResponseEntity<?> getOperatorModelCottonWiseSubscriber(
			@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotBlank(message = "model") String model,
			@RequestParam @NotNull(message = "cartonid is must") List<Integer> cartonid) {
		return smartcardallocationService.getOperatorModelCottonWiseSubscriber(operatorid, model, cartonid, role,
				username);

	}

//	@GetMapping("/getOperatorCartonBoxDetails")
//	public ResponseEntity<?> getOperatorCartonBoxDetails(@RequestParam @NotBlank(message = "role is must") String role,
//			@RequestParam @NotBlank(message = "username is must") String username,
//			@RequestParam @NotBlank(message = "operatorid is must") String model,
//			@RequestParam @NotNull(message = "cottonbox list is must") List<String> cartonbox,
//			@RequestParam @NotNull(message = "operatorid is must")Integer operatorid) {
//
//		return smartcardallocationService.getOperatorCartonBoxDetails(model, cartonbox,operatorid);
//
//	}
}
