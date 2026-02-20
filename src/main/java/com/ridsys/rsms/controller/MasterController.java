package com.ridsys.rsms.controller;

import java.io.IOException;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

//import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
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
import org.springframework.web.multipart.MultipartFile;

import com.ridsys.rsms.models.Broadcaster;
import com.ridsys.rsms.models.CategoryMaster;
import com.ridsys.rsms.models.ChannelTypeMaster;
import com.ridsys.rsms.models.DistributorMaster;
import com.ridsys.rsms.request.AddNewUserRequest;
import com.ridsys.rsms.request.TaxMasterCreateRequest;
import com.ridsys.rsms.request.TaxMasterUpdateRequest;
import com.ridsys.rsms.request.UpdateUserRequest;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.MasterService;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/master")
@Validated
public class MasterController {

	@Autowired
	MasterService masterService;

	@PostMapping("/broadcaster")
	public ResponseEntity<?> setBroadcaster(@Valid @RequestBody Broadcaster brodcaster) throws IOException {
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
	public ResponseEntity<?> setCategory(@Valid @RequestBody CategoryMaster category) throws IOException {
		if (category != null && category.getName() != null && !category.getName().equals("")
				&& category.getRole() != null && !category.getRole().equals("") && category.getUsername() != null
				&& !category.getUsername().equals("")) {
			return masterService.createCategory(category);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check Your Input"));
		}
	}

	@PostMapping("/channeltype")
	public ResponseEntity<?> setChanneltype(@Valid @RequestBody ChannelTypeMaster channeltype) throws IOException {
		if (channeltype != null && channeltype.getName() != null && !channeltype.getName().equals("")
				&& channeltype.getRole() != null && !channeltype.getRole().equals("")
				&& channeltype.getUsername() != null && !channeltype.getUsername().equals("")) {
			return masterService.createChannelType(channeltype);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check Your Input"));
		}
	}

	@PostMapping("/distributor")
	public ResponseEntity<?> setDistributor(@Valid @RequestBody DistributorMaster distributor) throws IOException {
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
	public ResponseEntity<?> updateDistributor(@Valid @RequestBody DistributorMaster dis) {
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
	public ResponseEntity<?> updateChanneltype(@Valid @RequestBody ChannelTypeMaster channeltype) {
		if (channeltype != null && channeltype.getName() != null && !channeltype.getName().equals("")
				&& channeltype.getRole() != null && channeltype.getUsername() != null
				&& !channeltype.getRole().equals("") && !channeltype.getUsername().equals("")) {

			return masterService.updateChanneltype(channeltype);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check Your Input"));
		}
	}

	@PostMapping("/updateCategory")
	public ResponseEntity<?> updateCategory(@Valid @RequestBody CategoryMaster category) {
		if (category != null && category.getName() != null && !category.getName().equals("")
				&& category.getRole() != null && category.getUsername() != null && !category.getRole().equals("")
				&& !category.getUsername().equals("")) {

			return masterService.updateCategory(category);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check Your Input"));
		}
	}

	@PostMapping("/updateBroadcaster")
	public ResponseEntity<?> updateBroadcasterdata(@Valid @RequestBody Broadcaster broadcaster) {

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
	public ResponseEntity<?> deletecategory(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "id not empty") @NotEmpty(message = "id is must") List<Integer> id) {

		return masterService.deleteCategory(role, username, id);

	}

	@DeleteMapping("/deleteBroadcaster")
	public ResponseEntity<?> deleteBroadcaster(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "id not empty") @NotEmpty(message = "id is must") List<Integer> id) {

		return masterService.deleteBroadcaster(role, username, id);

	}

	@DeleteMapping("/deleteChannelType")
	public ResponseEntity<?> deleteChannelType(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "id not empty") @NotEmpty(message = "id is must") List<Integer> id) {

		return masterService.deleteChanneltype(role, username, id);

	}

	@DeleteMapping("/deleteDistributor")
	public ResponseEntity<?> deleteDistributor(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "id not empty") @NotEmpty(message = "id is must") List<Integer> id) {

		return masterService.deleteDistributor(role, username, id);

	}

	@PostMapping("/multiselectDistributorActive")
	public ResponseEntity<?> multiselectdistributoractive(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "id not empty") @NotEmpty(message = "id is must") List<Integer> id) {

		return masterService.multiSelectActiveForDistributor(id);

	}

	@PostMapping("/multiselectChanneltypeActive")
	public ResponseEntity<?> multiselectchanneltypeactive(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "id not empty") @NotEmpty(message = "id is must") List<Integer> id) {

		return masterService.multiSelectActiveForChannelType(id);

	}

	@PostMapping("/multiselectBroadcasterActive")
	public ResponseEntity<?> multiselectbroadcasteractive(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "id not empty") @NotEmpty(message = "id is must") List<Integer> id) {

		return masterService.multiSelectActiveForBroadcaster(id);

	}

	@PostMapping("/multiselectCategoryActive")
	public ResponseEntity<?> multiselectcategoryactive(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "id not empty") @NotEmpty(message = "id is must") List<Integer> id) {

		return masterService.multiSelectCategoryActive(id);

	}

	@GetMapping("/broadcasterList")
	public ResponseEntity<?> getbroadcasterlist(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "type is must") Integer type) {

		return masterService.getbroadcasterlist(role, username, type);

	}

	@GetMapping("/categoryList")
	public ResponseEntity<?> getcategorylist(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "type is must") Integer type) {

		return masterService.getcategorylist(role, username, type);

	}

	@GetMapping("/distributorList")
	public ResponseEntity<?> getdistributorlist(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "type is must") Integer type) {

		return masterService.getdistributorlist(role, username, type);

	}

	@GetMapping("/channeltypeList")
	public ResponseEntity<?> getchanneltypelist(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "type is must") Integer type) {

		return masterService.getchanneltypelist(role, username, type);

	}

	@GetMapping("/getAllPackagePlanList")
	public ResponseEntity<?> getAllPackagePlanList(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username) {
		return masterService.getAllPackagePlanList();

	}

	@PostMapping("/createPackagePlan")
	public ResponseEntity<?> createPackagePlan(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "days is must") @Min(1) @Max(12) Integer months) {
		if (months != 0) {
			return masterService.createPackagePlan(months);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Check Your Input"));

		}
	}

	@PostMapping("/updatePackagePlan")
	public ResponseEntity<?> updatePackagePlan(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "days is must") Integer days,
			@RequestParam @NotNull(message = "isactive is must") Boolean isactive,
			@RequestParam @NotNull(message = "id is must") Integer id) {
		if (id != 0) {
			return masterService.updatePackagePlan(days, isactive, id);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Check Your Input"));

		}
	}

	@PostMapping("/activeORDeactivePackagePlan")
	public ResponseEntity<?> activeORDeactivePackagePlan(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "selected packageplanid is must") @NotEmpty(message = "id is must") List<Integer> id,
			@RequestParam @NotNull(message = "type is must") Boolean type) {

		return masterService.activeORDeactivePackagePlan(id, type);

	}

	@GetMapping("/getLocalChannelList")
	public ResponseEntity<?> getLocalChannelList(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username) {

		return masterService.getLocalChannelList();

	}

	@PostMapping("/createLocalChannel")
	public ResponseEntity<?> createLocalChannel(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "channel name is must") String channelname,
			@RequestParam @NotBlank(message = "url is must") String url,
			@RequestParam @NotNull(message = "logo is must") MultipartFile logo,
			@RequestParam @NotNull(message = "categoryid is must") Integer categoryid) {
		if (categoryid != 0) {
			return masterService.createLocalChannel(channelname, url, logo, categoryid);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Check Your Input"));
		}
	}

	@PostMapping("/updateLocalChannel")
	public ResponseEntity<?> updateLocalChannel(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "channel name is must") String channelname,
			@RequestParam @NotBlank(message = "url is must") String url,
			@RequestParam @NotNull(message = "logo is must") MultipartFile logo,
			@RequestParam @NotNull(message = "categoryid is must") Integer categoryid,
			@RequestParam @NotNull(message = "isactive is must") Boolean isactive,
			@RequestParam @NotNull(message = "id is must") Integer id) {
		if (categoryid != 0 && id != 0) {
			return masterService.updateLocalChannel(channelname, url, logo, categoryid, isactive, id);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Check Your Input"));

		}
	}

	@GetMapping("/getAllAdMasterList")
	public ResponseEntity<?> getAllAdMasterList(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username) {

		return masterService.getAllAdMasterList();

	}

	@PostMapping("/createAdMaster")
	public ResponseEntity<?> createAdMaster(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "adname is must") String adname,
			@RequestParam @NotBlank(message = "adurl is must") String adurl,
			@RequestParam @NotBlank(message = "siteurl is must") String siteurl) {

		return masterService.createAdMaster(adname, adurl, siteurl);

	}

	@PostMapping("/updateAdmaster")
	public ResponseEntity<?> updateAdmaster(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "adname is must") String adname,
			@RequestParam @NotBlank(message = "adurl is must") String adurl,
			@RequestParam @NotBlank(message = "siteurl is must") String siteurl,
			@RequestParam @NotNull(message = "isactive is must") Boolean isactive,
			@RequestParam @NotNull(message = "id is must") Integer id) {
		if (id != 0) {
			return masterService.updateAdmaster(adname, adurl, siteurl, isactive, id);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Check Your Input"));

		}
	}

	@GetMapping("/getAllRoles")
	public ResponseEntity<?> getAllRoles(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username) {
		return masterService.getAllRoles();

	}

	@GetMapping("/getAllIdProofList")
	public ResponseEntity<?> getAllIdProofList(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username) {
		return masterService.getAllIdProofList();

	}

	@PostMapping("/createIdProof")
	public ResponseEntity<?> createIdProof(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotBlank(message = "idproofname is must") String idproofname) {
		return masterService.createIdProof(idproofname);

	}

	@PostMapping("/updateIdProof")
	public ResponseEntity<?> updateIdProof(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotBlank(message = "idproofname is must") String idproofname,
			@RequestParam @NotNull(message = "isdelete is must") Boolean isdelete,
			@RequestParam @NotNull(message = "id is must") Integer id) {
		return masterService.updateIdProof(idproofname, isdelete, id);

	}

	@PostMapping("/activeORDeactiveIdProof")
	public ResponseEntity<?> activeORDeactiveIdProof(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotNull(message = "id is must") @NotEmpty(message = "selectedidproof list is must") List<Integer> id,
			@RequestParam @NotNull(message = "type is must") Boolean type) {
		return masterService.activeORDeactiveIdProof(id, type);

	}

	@GetMapping("/getAllAddressProofList")
	public ResponseEntity<?> getAllAddressProofList(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username) {
		return masterService.getAllAddressProofList();

	}

	@PostMapping("/createAddressProof")
	public ResponseEntity<?> createAddressProof(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotBlank(message = "addressproofname is must") String addressproofname) {
		return masterService.createAddressProof(addressproofname);

	}

	@PostMapping("/updateAddressProof")
	public ResponseEntity<?> updateAddressProof(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotBlank(message = "addressproofname is must") String addressproofname,
			@RequestParam @NotNull(message = "isdelete is must") Boolean isdelete,
			@RequestParam @NotNull(message = "id is must") Integer id) {
		return masterService.updateAddressProof(addressproofname, isdelete, id);

	}

	@PostMapping("/activeORDeactiveAddressProof")
	public ResponseEntity<?> activeORDeactiveAddressProof(
			@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotNull(message = "id is must") @NotEmpty(message = "selectedaddressproof list is must") List<Integer> id,
			@RequestParam @NotNull(message = "type is must") Boolean type) {
		return masterService.activeORDeactiveAddressProof(id, type);

	}

	@GetMapping("/getAllTaxList")
	public ResponseEntity<?> getAllTaxList(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username) {
		return masterService.getAllTaxList();

	}

	@PostMapping("/createTax")
	public ResponseEntity<?> createTax(@Valid @RequestBody TaxMasterCreateRequest tq) {
		return masterService.createTax(tq);
	}

	@PostMapping("/updateTax")
	public ResponseEntity<?> updateTax(@Valid @RequestBody TaxMasterUpdateRequest tq) {
		return masterService.updateTax(tq);
	}

	@PostMapping("/activeORDeactiveTax")
	public ResponseEntity<?> activeORDeactiveTax(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotNull(message = "id is must") @NotEmpty(message = "selectedaddressproof list is must") List<Integer> id,
			@RequestParam @NotNull(message = "type is must") Boolean type) {
		return masterService.activeORDeactiveTax(id, type);

	}

	@GetMapping("/getAllLoginList")
	public ResponseEntity<?> getAllLoginList(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username) {
		return masterService.getAllLoginList();

	}

	@PostMapping("/addNewUser")
	public ResponseEntity<?> addNewUser(@Valid @RequestBody AddNewUserRequest ar) {
		return masterService.addNewUser(ar);
	}

	@PostMapping("/updateUser")
	public ResponseEntity<?> updateUser(@Valid @RequestBody UpdateUserRequest ur) {
		return masterService.updateUser(ur);
	}
	
	@GetMapping("/getLoginList")
	public ResponseEntity<?> getLoginList(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username) {
		return masterService.getLoginList();

	}
	@PostMapping("/updateLicense")
	public ResponseEntity<?> updateLiscense(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotBlank(message = "date is required") String date) {
		return masterService.updateLiscense(date);
	}
	@GetMapping("/getallNavigationList")
	public ResponseEntity<?> getallNavigationList(@RequestParam @NotBlank(message = "role can't be empty") String role,
			@RequestParam @NotBlank(message = "username is not empty") String username,
			@RequestParam @NotNull(message = "id is not null") Integer loginid) {
		if (role != null && username != null && loginid != null) {
			System.out.println("username:" + username);
			return masterService.getallNavigationList(loginid);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@PostMapping("/loginUpdatePermission")
	public ResponseEntity<?> loginUpdatePermission(
			@RequestParam @NotBlank(message = "role can't be empty") String role,
			@RequestParam @NotBlank(message = "username is not empty") String username,
			@RequestParam @NotNull(message = "retailerid is not null") Integer loginid,
			@RequestParam @NotBlank(message = "permission list is must") String navigationlist) {
		if (role != null && username != null && loginid != null && navigationlist != null) {
			System.out.println("username:" + username);
			return masterService.loginUpdatePermission(loginid, navigationlist);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}
	
	@PostMapping("/CreateStream")
	public ResponseEntity<?> createStream(@RequestParam String streamurl,@RequestParam String servername) throws IOException {
		if (streamurl != null && servername != null) {
			return masterService.createStreamUrl(streamurl,servername);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check Your Input"));
		}
	}
	
	@PostMapping("/updateStreamUrl")
	public ResponseEntity<?> updateStreamUrl(@RequestParam String streamurl,@RequestParam String servername,@RequestParam int streamid) {

		if (streamurl != null && servername != null) {

			return masterService.UpdateStreamUrl(streamurl,servername,streamid);

		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please Check Your Inputs"));
		}

	}
	
	@GetMapping("/StreamUrlList")
	public ResponseEntity<?> getStreamUrlList() {

		return masterService.StreamUrlList();

	}
	
}
