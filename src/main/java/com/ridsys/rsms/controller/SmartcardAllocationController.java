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

import com.ridsys.rsms.request.SmartcardAllocationInventoryRequest;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.IsactiveService;
import com.ridsys.rsms.service.SmartcardAllocationService;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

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
	public ResponseEntity<?> getnotallocatedsmartcard(@RequestParam String role, @RequestParam String username) {

		if (role != null && username != null && !role.equals("") && !username.equals("")) {
			return smartcardallocationService.getnotallocatedsmartcardlist(role);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check your input"));
		}
	}

	@GetMapping("/getallocatedSmartcardList")
	public ResponseEntity<?> getallocatedsmartcardlist(@RequestParam String role, @RequestParam String username) {
		if (role != null && username != null && !role.equals("") && !username.equals("")) {
			return smartcardallocationService.getallocatedsmartcardlist(role);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check your input"));
		}
	}

	@GetMapping("/getNotAllocationSmartDetails")
	public ResponseEntity<?> getsmartallocationsmartdetails(@RequestParam String role, @RequestParam String username,
			@RequestParam int id) {
		if (role != null && username != null && !role.equals("") && !username.equals("") && id != 0) {
			return smartcardallocationService.getNotallocatedsmartcarddetails(id);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check your input"));
		}
	}

	@PostMapping("/allocateSmartcardToOperator")
	public ResponseEntity<?> allocatesmartcard(@Validated @RequestParam List<String> smartcardlist,
			@RequestParam String role, @RequestParam String username, @RequestParam boolean isemi,
			@RequestParam double totalamount, @RequestParam int operatorid) {
		System.out.println("testing**" + smartcardlist.size());
		if (role != null && username != null && !role.equals("") && !username.equals("") && smartcardlist != null
				&& !smartcardlist.isEmpty() && operatorid != 0) {

			return smartcardallocationService.allocatesmartcard(smartcardlist, isemi, totalamount, operatorid);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check your input"));
		}
	}

	@PostMapping("/updateNotallocatedsmartcard")
	public ResponseEntity<?> updateNotallocatedsmartcard(@RequestParam String role, @RequestParam String username,
			@RequestParam int id, @RequestParam String smartcard, @RequestParam String boxid)

	{
		if (role != null && !role.isEmpty() && username != null && !username.isEmpty() && smartcard != null
				&& !smartcard.isEmpty() && boxid != null && !boxid.isEmpty()) {

			return smartcardallocationService.updateNotAllocatedSmartcard(id, smartcard, boxid);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}

	}

	@PostMapping("/uploadInventoryfile")
//	public ResponseEntity<?>uploadinve?ntoryfile(@Validated @RequestBody SmartcardAllocationInventoryRequest sq)
	public ResponseEntity<?> uploadinventoryfile(@Validated @RequestParam MultipartFile file, @RequestParam String role,
			@RequestParam String username, @RequestParam boolean isupload, @RequestParam int castype,
			@RequestParam int operatorid) {
//		System.out.println("sq:***"+sq);
//		if(sq!=null)
//		{
//			return smartcardallocationService.uploadsmartcardallocation(sq);
//		}
		if (role != null && !role.isEmpty() && username != null && !username.isEmpty() && castype != 0
				) {
			return smartcardallocationService.uploadsmartcardallocation(operatorid, castype, isupload, file);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}
	}
	

	@PostMapping("/createNewSmartcardAllocation")
	public ResponseEntity<?> createnewsmartcardallocation(@RequestParam String role, @RequestParam String username,
			@RequestParam int castype, @RequestParam @NotNull(message ="operator id is must") Integer operatorid, @RequestParam String smartcard,
			@RequestParam @Size(min = 8,max = 16,message = "box length min is 8 or 16 digits") String boxid) {
		if (role != null && !role.isEmpty() && username != null && !username.isEmpty() && castype != 0
				&& operatorid != 0 && smartcard != null && boxid != null && !smartcard.isEmpty() && !boxid.isEmpty()) {
			return smartcardallocationService.createnewsmartcardallocation(castype, operatorid, smartcard, boxid);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}
	}

	@PostMapping("/getsearchforallocatedSmartcardList")
	public ResponseEntity<?> getsearchforallocatedsmartcard(@RequestParam String role, @RequestParam String username,
			@RequestParam int operatorid, @RequestParam String searchname) {
		if (role != null && !role.isEmpty() && username != null && !username.isEmpty() && searchname != null
				&& !searchname.isEmpty()) {
			return smartcardallocationService.getallocatedSmartcardSearchDetails(searchname, operatorid, role);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getDeallocatedsmartcardlist")
	public ResponseEntity<?> getdeallocatedsmartcard(@RequestParam String role, @RequestParam String username) {
		if (role != null && !role.isEmpty() && username != null && !username.isEmpty()) {

			return smartcardallocationService.getDeallocatedSmartcardList(role);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}

	}

	@DeleteMapping("/deleteDeallocatedSmartcard")
	public ResponseEntity<?> getdeallocatedsmartcard(@RequestParam String role, @RequestParam String username,
			@RequestParam int id) {
		if (role != null && !role.isEmpty() && username != null && !username.isEmpty() && id != 0) {

			return smartcardallocationService.deleteDeallocatedSmartcard(id);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}

	}

	@PostMapping("/smartcardDeallocation")
	public ResponseEntity<?> smartcarddeallocation(@RequestParam String role, @RequestParam String username,
			@RequestParam List<Integer> id) {
		if (role != null && !role.isEmpty() && username != null && !username.isEmpty() && id != null && !id.isEmpty()) {

			return smartcardallocationService.smartcarddeallocation(id);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}

	}

	@GetMapping("/getsmartcardReallocationlist")
	public ResponseEntity<?> getsmartcardreallocationlist(@RequestParam String role, @RequestParam String username) {
		if (role != null && !role.isEmpty() && username != null && !username.isEmpty()) {

			return smartcardallocationService.getsmartcardreallocationlist(role);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}

	}

	@PostMapping("/reallocateSmartcard")
	public ResponseEntity<?> reallocatesmartcard(@RequestParam String role, @RequestParam String username,
			@RequestParam List<String> smartcardlist, @RequestParam int operatorid) {
		if (role != null && !role.isEmpty() && username != null && !username.isEmpty() && smartcardlist != null
				&& !smartcardlist.isEmpty() && operatorid != 0) {

			return smartcardallocationService.smartcardReallocation(smartcardlist, operatorid);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}

	}

	@GetMapping("/getsmartcardallocationSubscriberList")
	public ResponseEntity<?> getSmartallocSubscriberlist(@RequestParam String role, @RequestParam String username) {
		if (role != null && !role.isEmpty() && username != null && !username.isEmpty()) {

			return smartcardallocationService.getsmartcardallocsubscriberlist();
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}

	}

	@GetMapping("/getOperatorWiseSubscriberList")
	public ResponseEntity<?> getSmartallocSubscriberlist(@RequestParam String role, @RequestParam String username,
			@RequestParam int operatorid) {
		if (role != null && !role.isEmpty() && username != null && !username.isEmpty() && operatorid != 0) {

			return smartcardallocationService.getOperatorwiseSublist(operatorid);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}

	}

	@GetMapping("/getsubscriberlist")
	public ResponseEntity<?> getSubscriberlist(@RequestParam String role, @RequestParam String username,
			@RequestParam int operatorid) {
		if (role != null && !role.isEmpty() && username != null && !username.isEmpty() && operatorid != 0) {

			return smartcardallocationService.getsubscriberlist(operatorid);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}

	}

	@PostMapping("/allocateSmartcardToSubscriber")
	public ResponseEntity<?> getSmartallocSubscriberlist(@RequestParam String role, @RequestParam String username,
			@RequestParam int subid, @RequestParam List<Integer> id, @RequestParam int operatorid) {
		if (role != null && !role.isEmpty() && username != null && !username.isEmpty() && subid != 0 && id != null
				&& !id.isEmpty() && operatorid != 0) {

			return smartcardallocationService.allocateSmartcardtoSubcriber(subid, id, operatorid);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}

	}

	@GetMapping("/getAllSmartcardForSetDefectiveSmartcardlist")
	public ResponseEntity<?> getdefectivesmartcardlist(@RequestParam String role, @RequestParam String username) {
		if (role != null && !role.isEmpty() && username != null && !username.isEmpty()) {

			return smartcardallocationService.getAllsmartcardForSetDefectivesmartcard();
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}

	}

	@PostMapping("/setDefectiveSmartcard")
	public ResponseEntity<?> setdefectivesmartcard(@RequestParam String role, @RequestParam String username,
			@RequestParam List<Integer> id, @RequestParam String remarks) {
		if (role != null && !role.isEmpty() && username != null && !username.isEmpty() && id != null && !id.isEmpty()) {

			return smartcardallocationService.setdefectivesmartcard(id, remarks);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}

	}

	@PostMapping("/setReplaceSmartcardBoxid")
	public ResponseEntity<?> setreplacesmartcardboxid(@RequestParam String role, @RequestParam String username,
			@RequestParam int id, @RequestParam String smartcard, @RequestParam String boxid) {
		if (role != null && !role.isEmpty() && username != null && !username.isEmpty() && id != 0 && smartcard != null
				&& boxid != null && !smartcard.isEmpty() && !boxid.isEmpty()) {

			return smartcardallocationService.replacesmartcard(id, smartcard, boxid);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}

	}

	@PostMapping("/UploadUnpairSmartcardBoxId")
	public ResponseEntity<?> uploadunpairsmartcard(@RequestParam String role, @RequestParam String username,
			@RequestParam boolean optype, @RequestParam boolean uploadtype, @RequestParam MultipartFile file,
			@RequestParam int castype, @RequestParam String id) {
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
	public ResponseEntity<?> getcastypeforunpair(@RequestParam String role, @RequestParam String username) {
		if (role != null && username != null && !role.isEmpty() && !username.isEmpty()) {
			return smartcardallocationService.getcasListforUnpair();
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}
}
