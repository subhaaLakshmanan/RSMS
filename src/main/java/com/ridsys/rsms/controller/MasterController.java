package com.ridsys.rsms.controller;

import java.io.IOException;
import java.util.List;

//import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ridsys.rsms.models.Broadcaster;
import com.ridsys.rsms.models.CategoryMaster;
import com.ridsys.rsms.models.ChannelTypeMaster;
import com.ridsys.rsms.models.DistributorMaster;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.MasterService;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/master")
public class MasterController {

	@Autowired
	MasterService masterService;

	@PostMapping("/broadcaster")
	public ResponseEntity<?> setBroadcaster( @RequestBody Broadcaster brodcaster) throws IOException {
		System.out.println("broadcastername:" + brodcaster.getBroadcastername());
		if (brodcaster != null && brodcaster.getBroadcastername() != null && !brodcaster.getBroadcastername().equals("")
				&& brodcaster.getRole() != null && !brodcaster.getRole().equals("") && brodcaster.getUsername() != null
				&& !brodcaster.getUsername().equals("")) {
			return masterService.createBroadcaster(brodcaster);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check Your Input"));
		}
	}

	@PostMapping("/category")
	public ResponseEntity<?> setCategory( @RequestBody CategoryMaster category) throws IOException {
		if (category != null && category.getName() != null && !category.getName().equals("")
				&& category.getRole() != null && !category.getRole().equals("") && category.getUsername() != null
				&& !category.getUsername().equals("")) {
			return masterService.createCategory(category);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check Your Input"));
		}
	}

	@PostMapping("/channeltype")
	public ResponseEntity<?> setChanneltype( @RequestBody ChannelTypeMaster channeltype) throws IOException {
		if (channeltype != null && channeltype.getName() != null && !channeltype.getName().equals("")
				&& channeltype.getRole() != null && !channeltype.getRole().equals("")
				&& channeltype.getUsername() != null && !channeltype.getUsername().equals("")) {
			return masterService.createChannelType(channeltype);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check Your Input"));
		}
	}

	@PostMapping("/distributor")
	public ResponseEntity<?> setDistributor( @RequestBody DistributorMaster distributor) throws IOException {
		if (distributor != null && distributor.getName() != null && !distributor.getName().equals("")
				&& distributor.getRole() != null && !distributor.getRole().equals("")
				&& distributor.getUsername() != null && !distributor.getUsername().equals("")
				&& distributor.getAddress() != null && !distributor.getAddress().equals("")
				&& distributor.getContact() != null && !distributor.getContact().equals("")
				&& distributor.getEmail() != null && !distributor.getEmail().equals("")) {
			return masterService.createDistributor(distributor);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check Your Input"));
		}
	}

	@PostMapping("/updateDistributor")
	public ResponseEntity<?> updateDistributor( @RequestBody DistributorMaster dis) {
		if (dis != null && dis.getName() != null && !dis.getName().equals("") && dis.getRole() != null
				&& dis.getUsername() != null && !dis.getRole().equals("") && !dis.getUsername().equals("")
				&& dis.getAddress() != null && !dis.getAddress().equals("") && dis.getContact() != null
				&& !dis.getContact().equals("") && dis.getEmail() != null && !dis.getEmail().equals("")) {

			return masterService.updateDistributor(dis);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check Your Input"));
		}
	}

	@PostMapping("/updateChanneltype")
	public ResponseEntity<?> updateChanneltype( @RequestBody ChannelTypeMaster channeltype) {
		if (channeltype != null && channeltype.getName() != null && !channeltype.getName().equals("")
				&& channeltype.getRole() != null && channeltype.getUsername() != null
				&& !channeltype.getRole().equals("") && !channeltype.getUsername().equals("")) {

			return masterService.updateChanneltype(channeltype);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check Your Input"));
		}
	}

	@PostMapping("/updateCategory")
	public ResponseEntity<?> updateCategory( @RequestBody CategoryMaster category) {
		if (category != null && category.getName() != null && !category.getName().equals("")
				&& category.getRole() != null && category.getUsername() != null && !category.getRole().equals("")
				&& !category.getUsername().equals("")) {

			return masterService.updateCategory(category);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check Your Input"));
		}
	}

	@PostMapping("/updateBroadcaster")
	public ResponseEntity<?> updateBroadcasterdata(@Validated @RequestBody Broadcaster broadcaster) {

		if (broadcaster != null && broadcaster.getBroadcastername() != null
				&& !broadcaster.getBroadcastername().equals("") && broadcaster.getRole() != null
				&& broadcaster.getUsername() != null && !broadcaster.getRole().equals("")
				&& !broadcaster.getUsername().equals("")) {

			return masterService.updateBroadcaster(broadcaster);

		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check Your Inputs"));
		}

	}

	@DeleteMapping("/deleteCategory")
	public ResponseEntity<?> deletecategory(@RequestParam String role, @RequestParam String username,
			@RequestParam List<Integer> id) {
		if (role != null && username != null && id != null && !role.equals("") && !username.equals("")) {
			return masterService.deleteCategory(role, username, id);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Check Your Input"));
		}
	}

	@DeleteMapping("/deleteBroadcaster")
	public ResponseEntity<?> deleteBroadcaster(@RequestParam String role, @RequestParam String username,
			@RequestParam List<Integer> id) {
		if (role != null && username != null && id != null && !role.equals("") && !username.equals("")) {
			return masterService.deleteBroadcaster(role, username, id);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Check Your Input"));
		}
	}

	@DeleteMapping("/deleteChannelType")
	public ResponseEntity<?> deleteChannelType(@RequestParam String role, @RequestParam String username,
			@RequestParam List<Integer> id) {
		if (role != null && username != null && id != null && !role.equals("") && !username.equals("")) {
			return masterService.deleteChanneltype(role, username, id);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Check Your Input"));
		}
	}

	@DeleteMapping("/deleteDistributor")
	public ResponseEntity<?> deleteDistributor(@RequestParam String role, @RequestParam String username,
			@RequestParam List<Integer> id) {
		if (role != null && username != null && id != null && !role.equals("") && !username.equals("")) {
			return masterService.deleteDistributor(role, username, id);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Check Your Input"));

		}
	}

	@PostMapping("/multiselectDistributorActive")
	public ResponseEntity<?> multiselectdistributoractive(@RequestParam String role, @RequestParam String username,
			@RequestParam List<Integer> id) {
		if (role != null && username != null && id != null && !role.equals("") && !username.equals("")
				&& !id.isEmpty()) {
			return masterService.multiSelectActiveForDistributor(id);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Check Your Input"));

		}
	}

	@PostMapping("/multiselectChanneltypeActive")
	public ResponseEntity<?> multiselectchanneltypeactive(@RequestParam String role, @RequestParam String username,
			@RequestParam List<Integer> id) {
		if (role != null && username != null && id != null && !role.equals("") && !username.equals("")
				&& !id.isEmpty()) {
			return masterService.multiSelectActiveForChannelType(id);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Check Your Input"));

		}
	}

	@PostMapping("/multiselectBroadcasterActive")
	public ResponseEntity<?> multiselectbroadcasteractive(@RequestParam String role, @RequestParam String username,
			@RequestParam List<Integer> id) {
		if (role != null && username != null && id != null && !role.equals("") && !username.equals("")
				&& !id.isEmpty()) {
			return masterService.multiSelectActiveForBroadcaster(id);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Check Your Input"));

		}
	}

	@PostMapping("/multiselectCategoryActive")
	public ResponseEntity<?> multiselectcategoryactive(@RequestParam String role, @RequestParam String username,
			@RequestParam List<Integer> id) {
		if (role != null && username != null && id != null && !role.equals("") && !username.equals("")
				&& !id.isEmpty()) {
			return masterService.multiSelectCategoryActive(id);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Check Your Input"));

		}
	}

	@GetMapping("/broadcasterList")
	public ResponseEntity<?> getbroadcasterlist(@RequestParam String role, @RequestParam String username,
			@RequestParam int type) {
		if (role != null && username != null && !role.equals("") && !username.equals("")) {
			return masterService.getbroadcasterlist(role, username, type);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Check Your Input"));
		}
	}

	@GetMapping("/categoryList")
	public ResponseEntity<?> getcategorylist(@RequestParam String role, @RequestParam String username,
			@RequestParam int type) {
		if (role != null && username != null && !role.equals("") && !username.equals("")) {
			return masterService.getcategorylist(role, username, type);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Check Your Input"));

		}
	}

	@GetMapping("/distributorList")
	public ResponseEntity<?> getdistributorlist(@RequestParam String role, @RequestParam String username,
			@RequestParam int type) {
		if (role != null && username != null && !role.equals("") && !username.equals("")) {
			return masterService.getdistributorlist(role, username, type);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Check Your Input"));
		}
	}

	@GetMapping("/channeltypeList")
	public ResponseEntity<?> getchanneltypelist(@RequestParam String role, @RequestParam String username,
			@RequestParam int type) {
		if (role != null && username != null && !role.equals("") && !username.equals("")) {
			return masterService.getchanneltypelist(role, username, type);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Check Your Input"));
		}
	}
}
