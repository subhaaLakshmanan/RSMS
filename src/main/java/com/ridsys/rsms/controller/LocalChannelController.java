package com.ridsys.rsms.controller;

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

import com.ridsys.rsms.request.LocalChannelCreateRequest;
import com.ridsys.rsms.request.MessageRequest;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.LocalChannelService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/localchannel")
@Validated
public class LocalChannelController {
	@Autowired
	private LocalChannelService localchannelService;

	@GetMapping("/getAllLocalChannelList")
	public ResponseEntity<?> getAllLocalChannelList(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username) {
		if (role != null && username != null) {
			return localchannelService.getAllLocalChannelList();
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getLocalChannelList")
	public ResponseEntity<?> getLocalChannelList(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username) {
		if (role != null && username != null) {
			return localchannelService.getLocalChannelList();
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getLocalChannelOperatorList")
	public ResponseEntity<?> getLocalChannelOperatorList(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username) {
		if (role != null && username != null) {
			return localchannelService.getLocalChannelOperatorlist();
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getLocalCreationAmountDetails")
	public ResponseEntity<?> getLocalCreationAmountDetails(
			@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotNull(message = "channelrate is must") Double channelrate,
			@RequestParam @NotNull(message = "istax is must") Boolean istax) {
		if (role != null && username != null) {
			return localchannelService.getLocalCreationAmountDetails(channelrate, istax);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@PostMapping("/createLocalChannel")
	public ResponseEntity<?> createLocalChannel(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotNull(message = "channelid is must") Integer channelid,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "tax is must") Double tax,
			@RequestParam @NotNull(message = "lcoprice is must") Double lcoprice,
			@RequestParam @NotNull(message = "lcn is must") Integer lcn,
			@RequestParam @NotNull(message = "channelrate is must") Double channelrate,
			@RequestParam @NotNull(message = "istax is must") Boolean istax) {
		if (role != null && username != null && channelid != null && operatorid != null && tax != null
				&& lcoprice != null && lcn != null && channelrate != null && istax != null) {

			return localchannelService.createLocalChannel(channelid, operatorid, tax, lcoprice, istax, channelrate,
					lcn);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@PostMapping("/updateLocalChannel")
	public ResponseEntity<?> updateLocalChannel(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotNull(message = "channelid is must") Integer channelid,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "tax is must") Double tax,
			@RequestParam @NotNull(message = "lcoprice is must") Double lcoprice,
			@RequestParam @NotNull(message = "lcn is must") Integer lcn,
			@RequestParam @NotNull(message = "channelrate is must") Double channelrate,
			@RequestParam @NotNull(message = "istax is must") Boolean istax,
			@RequestParam @NotNull(message = "id is must") Long id,
			@RequestParam @NotNull(message = "isactive is must") Boolean isactive) {

		if (role != null && username != null && id != null && channelid != null && isactive != null
				&& operatorid != null && tax != null && lcoprice != null && lcn != null && channelrate != null
				&& istax != null) {
			return localchannelService.updateLocalChannel(id, channelid, operatorid, tax, lcoprice, istax, channelrate,
					lcn, isactive);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getLocalChannelByServiceid")
	public ResponseEntity<?> getLocalChannelByServiceid(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotNull(message = "serviceid is must") Integer serviceid) {
		if (role != null && username != null && serviceid != null) {
			return localchannelService.getLocalChannelByServiceid(serviceid);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}
	
	@GetMapping("/getLocalChannelPayConfirmation")
	public ResponseEntity<?> getLocalChannelPayConfirmation(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotNull(message = "serviceid is must") Integer serviceid,
			@RequestParam @NotNull(message = "paidamount is must") Double paidamount,
			@RequestParam @NotNull(message = "iscredit is must") Boolean iscredit) {
		if (role != null && username != null && serviceid != null && paidamount!=null && iscredit!=null) {
			return localchannelService.getLocalChannelPayConfirmation(paidamount,serviceid,iscredit);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}
@PostMapping("/payLocalChannel")
public ResponseEntity<?> payLocalChannel(@RequestParam @NotEmpty(message = "role is must") String role,
		@RequestParam @NotEmpty(message = "username is must") String username,
		@RequestParam @NotNull(message = "serviceid is must") Integer serviceid,
		@RequestParam @NotNull(message = "paidamount is must") Double paidamount,
		@RequestParam @NotNull(message = "iscredit is must") Boolean iscredit,
		@RequestParam @NotNull(message = "days is must") Integer days,
		@RequestParam @NotEmpty(message = "expirydate is must") String expirydate
		) {
	
	if (role != null && username != null && serviceid != null && paidamount!=null && iscredit!=null && days!=null && expirydate!=null) {
		return localchannelService.payLocalChannel(paidamount,iscredit,serviceid,role,days,expirydate);
	} else {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
	}
}

@RequestMapping("/getAllLocalChannelBroadcasterList")
public ResponseEntity<?> getAllLocalChannelBroadcasterList(@RequestParam @NotEmpty(message = "role is must") String role,
		@RequestParam @NotEmpty(message = "username is must") String username) {
	if (role != null && username != null) {
		return localchannelService.getAllLocalChannelBroadcasterList();
	} else {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
	}
}

	@PostMapping("/createLocalChannelLTB")
	public ResponseEntity<?> createLocalChannelLTB(@Valid @RequestBody LocalChannelCreateRequest lc) {
		if (lc.getRole() != null && lc.getUsername() != null && lc.getOperatorname() != null
				&& lc.getNameheader() != null && lc.getMobileno() != null && lc.getAddress() != null
				&& lc.getArea() != null && lc.getState() != null && lc.getPincode() != null && lc.getUserid() != null
				&& lc.getPassword() != null) {
			return localchannelService.createLocalChannelLTB(lc);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

	}
}
