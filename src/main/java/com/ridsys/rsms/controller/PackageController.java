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
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.ridsys.rsms.DTO.ChannelDTO;
import com.ridsys.rsms.DTO.PackageMasterDTO;
import com.ridsys.rsms.models.Fingerprint;
import com.ridsys.rsms.models.channel;
import com.ridsys.rsms.request.AddonRequest;
import com.ridsys.rsms.request.ReferenceRequest;
import com.ridsys.rsms.request.ChannelRequest;
import com.ridsys.rsms.request.ChannelUpdateRequest;
import com.ridsys.rsms.request.FileRequest;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.ExcelService;
import com.ridsys.rsms.service.PackService;
import com.ridsys.rsms.service.PackageService;
import com.ridsys.rsms.service.ProductTypeService;

import io.jsonwebtoken.io.IOException;
import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/package")
@Validated
public class PackageController {

	@Autowired
	PackageService packageService;
	@Autowired
	ExcelService excelService;
	@Autowired
	PackService packService;
	@Autowired
	ProductTypeService pt;

	@PostMapping("/createPackage")
	public ResponseEntity<?> createPackage(
			@RequestParam("package_name") @NotBlank(message = "package name is must") String package_name,
			@RequestParam("package_desc") @NotBlank(message = "package description is must") String package_desc,
			@RequestParam("package_rate") @NotNull(message = "package rate is must") Double package_rate,
			@RequestParam(value = "package_logo", required = false) MultipartFile file,
			@RequestParam("order_id") @NotNull(message = "order id is must") Integer order_id,
			@RequestParam("tax_amount") @NotNull(message = "tax amount is must") Double tax_amount,
			@RequestParam("commission") @NotNull(message = "commission amount is must") Double commission,
			@RequestParam("customer_amount") @NotNull(message = "customer amount is must") Double customer_amount,
			@RequestParam("mso_amount") @NotNull(message = "mso amount is must") Double mso_amount,
			@RequestParam("ispercentage") @NotNull(message = "ispercentage is must") Boolean ispercentage,
			@RequestParam("role") @NotBlank(message = "role is must") String role,
			@RequestParam("username") @NotBlank(message = "username is must") String username) {
		try {

			System.out.println("file:" + file + "pacakgename" + package_name);
			if (role != null && username != null && !role.equals("") && !username.equals("") && package_name != null
					&& !package_name.isEmpty() && package_desc != null && !package_desc.isEmpty() && order_id != 0) {

				return packService.createpackageservice(package_name, package_desc, package_rate, file, order_id,
						tax_amount, commission, customer_amount, mso_amount, ispercentage, role, username);
			}

			else {
				return ResponseEntity.badRequest().body(new MessageResponse("Check your Input"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@GetMapping("/getBasePackDetailsByPackageId")
	public ResponseEntity<?> getbasepackdetailsbypackageid(
			@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotNull(message = "packageid is must") Integer packageid) {
		if (role == null || role.isEmpty() || username == null || username.isEmpty()) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		} else {
			return packService.getBasePackageByPackageId(packageid);
		}

	}

	@GetMapping("/getAddonPackDetailsByAddonId")
	public ResponseEntity<?> getAddonPackDetailsByAddonId(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotNull(message = "packageid is must") Integer packageid) {
		if (role == null || role.isEmpty() || username == null || username.isEmpty() || packageid == null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		} else {
			return packService.getAddonPackDetailsByAddonId(packageid);
		}

	}

	@PostMapping("/updatePackages")
	public ResponseEntity<?> updatepackages(
			@RequestParam @NotEmpty(message = "package name is must") String package_name,
			@RequestParam @NotEmpty(message = "package description is must") String package_desc,
			@RequestParam @NotNull(message = "package rate is must") Double package_rate,
			@RequestParam @NotNull(message = "packageid is must") Integer package_id,
			@RequestParam @NotNull(message = "commission is must") Double commission,
			@RequestParam @NotNull(message = "ispercentage is must") Boolean ispercentage,
			@RequestParam @NotNull(message = "orderid is must") Integer order_id,
			@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username) {
		if (role != null && !role.equals("") && username != null && !username.equals("") && package_name != null
				&& !package_name.equals("") && package_desc != null && !package_desc.equals("") && package_id != 0
				&& order_id != 0) {
			return packService.updatepackages(package_name, package_desc, package_rate, commission, package_id,
					ispercentage, order_id);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Check your Input"));
		}

	}

	@GetMapping("/managePackages")
	public ResponseEntity<?> managepackages(@RequestParam @NotNull(message = "packageid is must") Integer packageid,
			@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username) {
		if (role != null && username != null && !role.equals("") && !username.equals("") && packageid != 0) {

			return packService.managepackages(packageid);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}

	}

	@PostMapping("/clonePackages")
	public ResponseEntity<?> createclone(@RequestParam @NotNull(message = "packageid is must") Integer packageid,
			@RequestParam("packagename") @NotEmpty(message = "packagename is must") String packagename,
			@RequestParam @NotEmpty(message = "package description is must") String package_desc,
			@RequestParam @NotNull(message = "package rate is must") Double package_rate,
			@RequestParam @NotNull(message = "orderid is must") Integer order_id,
			@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username) {
		if (role != null && username != null && packagename != null && package_desc != null && !role.equals("")
				&& !username.equals("") && !package_desc.equals("") && order_id != 0) {
			return packService.createclonepackage(packageid, packagename, package_desc, package_rate, order_id, role);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Check your Input"));
		}

	}

	@GetMapping("/getChannelistbyPackageView")
	public ResponseEntity<?> getchannellistviewbypackage(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotNull(message = "packageis is must") Integer packageid,
			@RequestParam @NotEmpty(message = "type is must") String type) {
		if (role != null && username != null && !role.equals("") && !username.equals("") && packageid != null
				&& type != null) {
			return packService.getchannellistbyPackage(packageid, type);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Check Your input"));
		}
	}

	@GetMapping("/getChannellistByAddonpackageView")
	public ResponseEntity<?> getchannelistbyaddonpacakge(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotNull(message = "packageid is must") Integer packageid) {
		if (role != null && username != null && !role.equals("") && !username.equals("") && packageid != 0
				&& packageid != null) {

			return packService.getchannelistbyAddonpackage(packageid);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Check Your input"));
		}

	}

	// getting addon package list by packages - id
	@GetMapping("/getaddonlistpackage")
	public ResponseEntity<?> getaddonlistbypackage(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotNull(message = "packageid is must") Integer packageid,
			@RequestParam @NotNull(message = "type is must") Integer type) {
		if (role != null && username != null && !role.equals("") && !username.equals("") && packageid != 0
				&& type != null) {
			return packService.getaddonlistByPackage(packageid, type);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}

	}

	@GetMapping("/getverifyRcasChanlistPackage")
	public ResponseEntity<?> getrcaschanlist(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotNull(message = "packageid is must") Integer packageid,
			@RequestParam @NotNull(message = "type is must") Integer type) {
		if (role != null && username != null && !role.equals("") && !username.equals("") && packageid != 0 && type != 0
				&& type != null) {
			return packService.getrcaschannelist(packageid, type);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}

	}

	// adding alacarte channel list
	@PostMapping("/AddingAlacarteToPackage")
	public ResponseEntity<?> getaddedalacartelist(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "packageid is must") Integer packageid,
			@RequestParam @NotBlank(message = "channel list is must") String selectedchannellist,
			@RequestParam @NotNull(message = "modified is must") Boolean modified) {
		if (role != null && username != null && packageid != 0 && selectedchannellist != null && !role.equals("")
				&& !username.equals("") && modified != null) {

			return packService.AddingdAlacarteToPackage(packageid, selectedchannellist, modified);

		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}

	}

	@PostMapping("AddingAlacarteToAddonpackage")
	public ResponseEntity<?> addingalacartetoAddonpack(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "packageid is must") Integer packageid,
			@RequestParam @NotBlank(message = "selectedchannellist is must") String selectedchannellist,
			@RequestParam @NotNull(message = "modified is must") Boolean modified) {

		if (role != null && username != null && packageid != 0 && selectedchannellist != null && !role.equals("")
				&& !username.equals("") && packageid != null && modified != null) {

			return packService.AddingdAlacarteToAddonPackage(packageid, selectedchannellist, modified);

		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}

	}

	@PostMapping("/AddingBouquetToPackage")
	public ResponseEntity<?> getaddonlist(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "packageid is must") Integer packageid,
			@RequestParam @NotBlank(message = "selectedbouquetlist is must") String selectedbouquetlist,
			@RequestParam @NotNull(message = "Modified is must") Boolean modified,
			@RequestParam @NotBlank(message = "removedchannellist is must") String removedchannellist) {
		if (role != null && username != null && packageid != 0 && selectedbouquetlist != null && !role.equals("")
				&& !username.equals("") && !selectedbouquetlist.equals("") && modified != null) {

			return packService.AddingBouquetToPackage(packageid, selectedbouquetlist, modified, removedchannellist);

		}

		else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}

	}

	@PostMapping("/AddingBouquetToAddonPackage")
	public ResponseEntity<?> addonbouquettoaddonpack(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "packageid is must") Integer packageid,
			@RequestParam @NotBlank(message = "selectedbouquetlist is must") String selectedbouquetlist,
			@RequestParam @NotNull(message = "Modified is must") Boolean modified,
			@RequestParam @NotBlank(message = "removedchannellist is must") String removedchannellist) {
		if (role != null && username != null && packageid != 0 && selectedbouquetlist != null && !role.equals("")
				&& !username.equals("") && !selectedbouquetlist.equals("") && modified != null) {

			return packService.AddingBouquetToAddonPackage(packageid, selectedbouquetlist, modified,
					removedchannellist);

		}

		else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}

	}

	@PostMapping("/targetaddingalacartelistbypackage")
	public ResponseEntity<?> gettingtargetalacartelist(
			@RequestParam @NotNull(message = "packageid is must") Integer packageid,
			@RequestParam @NotEmpty(message = "selectedchanlist is must") String selectedchanlist,
			@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username) {
		if (role != null && username != null && packageid != 0 && selectedchanlist != null && !role.equals("")
				&& !username.equals("") && !selectedchanlist.equals("") && packageid != null) {

			return packService.targetaddingalacartelistbypackage(packageid, selectedchanlist);

		}

		else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}

	}

	@PostMapping("/targetaddingbouquetlistbypackage")
	public ResponseEntity<?> gettingtargetbouquetlist(
			@RequestParam @NotNull(message = "packageid is must") Integer packageid,
			@RequestParam @NotEmpty(message = "selectedbouquetlist is must") String selectedbouquetlist,
			@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username) {
		if (role != null && username != null && packageid != 0 && selectedbouquetlist != null && !role.equals("")
				&& !username.equals("") && !selectedbouquetlist.equals("") && packageid != null) {

			return packService.targetaddingbouquetlistbypackage(packageid, selectedbouquetlist);

		}

		else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}

	}

	@PostMapping("/targetaddingalacartelistbyAddonpackage")
	public ResponseEntity<?> gettingtargetalacartelistAddonpackage(
			@RequestParam @NotNull(message = "id is must") Integer id,
			@RequestParam @NotEmpty(message = "selectedchanlist is must") String selectedchanlist,
			@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username) {
		if (role != null && username != null && id != 0 && selectedchanlist != null && !role.equals("")
				&& !username.equals("") && !selectedchanlist.equals("") && id != null) {

			return packService.targetaddingalacartelistbyAddonpackage(id, selectedchanlist);

		}

		else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}

	}

	@PostMapping("/targetaddingbouquetlistbyAddonpackage")
	public ResponseEntity<?> gettingtargetbouquetlistAddonpackage(
			@RequestParam @NotNull(message = "packageid is must") Integer packageid,
			@RequestParam @NotEmpty(message = "selectedbouquetlist is must") String selectedbouquetlist,
			@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username) {
		if (role != null && username != null && packageid != 0 && selectedbouquetlist != null && !role.equals("")
				&& !username.equals("") && !selectedbouquetlist.equals("") && packageid != null) {

			return packService.targetaddingbouquetlistbyAddonpackage(packageid, selectedbouquetlist);

		}

		else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}

	}

	@GetMapping("/gettaxdetailsbyRate")
	public ResponseEntity<?> getpackagerates(@RequestParam("rate") @NotNull(message = "rate is must") Double rate,
			@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username) {
		if (role != null && rate != 0 && !role.equals("") && username != null && !username.equals("") && rate != null) {
			return packService.gettaxdetails(rate);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Check your Input"));
		}
	}

	@GetMapping("/getCommissionvalue")
	public ResponseEntity<?> getcommissionvalue(
			@RequestParam @NotNull(message = "commission is must") Double commission,
			@RequestParam @NotNull(message = "customer amount is must") Double customer_amount,
			@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username) {
		if (role != null && !role.equals("") && username != null && !username.equals("") && commission != 0
				&& customer_amount != 0 && commission != null && customer_amount != null) {
			return packService.getcommissionvalue(commission, customer_amount);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Check your Input"));
		}
	}

	@GetMapping("/getpercentageValue")
	public ResponseEntity<?> getpercentage(@RequestParam @NotNull(message = "commission is must") Double commission,
			@RequestParam @NotNull(message = "ispercentage is must") Boolean ispercentage,
			@RequestParam @NotNull(message = "customer amount is must") Double customer_amount,
			@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username) {
		if (role != null && !role.equals("") && username != null && !username.equals("") && commission != 0
				&& commission != null && customer_amount != null && ispercentage != null) {
			return packService.getpercentagevalue(commission, ispercentage, customer_amount);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Check your Input"));
		}
	}

	@PostMapping("/createAddonpackage")
	public ResponseEntity<?> createAddonpacakge(@Valid @RequestBody AddonRequest addonreq) {

		if (addonreq.getRole() != null && addonreq.getUsername() != null && addonreq.getAddon_package_name() != null
				&& addonreq.getAddon_package_description() != null && addonreq.getOrder_id() != 0
				&& !addonreq.getRole().isEmpty() && !addonreq.getUsername().isEmpty()
				&& !addonreq.getAddon_package_description().isEmpty()) {

			return packService.createaddonpackservice(addonreq);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Check your Input"));
		}

	}

	@PostMapping("/updateAddonpack")
	public ResponseEntity<?> updateaddonpackage(@Valid @RequestBody AddonRequest addonreq) {
		if (addonreq.getRole() != null && addonreq.getUsername() != null
				&& addonreq.getAddon_package_description() != null && addonreq.getAddon_package_name() != null
				&& !addonreq.getRole().equals("") && !addonreq.getUsername().equals("")
				&& !addonreq.getAddon_package_description().equals("") && !addonreq.getAddon_package_name().equals("")
				&& addonreq.getOrder_id() != 0) {
			return packService.updateaddonservice(addonreq);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Check your Inputs"));
		}

	}

	@GetMapping("/manageAddonpackage")
	public ResponseEntity<?> addonpackagemanage(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotNull(message = "id is must") Integer id) {
		if (role != null && username != null && !role.equals("") && !username.equals("") && id != 0 && id != null) {
			return packService.manageaddonpackage(id);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Check your Input"));
		}

	}

	@PostMapping("/createChannel")
//	public ResponseEntity<?> createchannel(@Validated @RequestParam String channelname,@RequestParam MultipartFile file,@RequestParam String channeldesc,@RequestParam double channelfreq,
//			@RequestParam int tsid,@RequestParam int serviceid,@RequestParam int broadcasterrate,@RequestParam int broadcasterid,@RequestParam int categoryid,@RequestParam int distributorid,@RequestParam int channeltypeid,@RequestParam double inramt,@RequestParam boolean ispaid,@RequestParam boolean ispercentage,
//			@RequestParam int productid,@RequestParam double customeramount,@RequestParam String role,@RequestParam String username)
	public ResponseEntity<?> createchannel(@Valid ChannelRequest chanreq) {

//		if(role!=null && username!=null && channelname!=null && file!=null && channeldesc!=null && channelfreq!=0 && tsid!=0 && serviceid!=0 &&
//				broadcasterrate!=0 && broadcasterid!=0 && categoryid!=0 && channeltypeid!=0 && distributorid!=0 && inramt!=0 && 
//				productid!=0 && !role.equals("") && !username.equals("") && !channelname.equals("") && !channeldesc.equals("") && !file.equals(""))
		if (chanreq.getChannel_name() != null && !chanreq.getChannel_name().isEmpty()
				&& chanreq.getChannel_desc() != null && !chanreq.getChannel_desc().isEmpty()
				&& chanreq.getChannel_freq() != 0 && chanreq.getTs_id() != 0 && chanreq.getService_id() != 0
				&& chanreq.getBroadcaster_id() != 0 && chanreq.getCategory_id() != 0 && chanreq.getDistributor_id() != 0
				&& chanreq.getChannel_type_id() != 0 && chanreq.getProduct_id() != 0 && chanreq.getRole() != null
				&& !chanreq.getRole().isEmpty()) {
//			return packService.createchannelservice(channelname,file,channeldesc,channelfreq,tsid,serviceid,broadcasterrate,broadcasterid,categoryid,distributorid,channeltypeid,
//					inramt,ispaid,ispercentage,productid,customeramount,role);
			return packService.createchannelservice(chanreq);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Check your Input"));
		}
	}

	@PutMapping("/updateChannel")
	public ResponseEntity<?> updatechannel(@Valid @RequestBody ChannelUpdateRequest chanreq)
//	public ResponseEntity<?> updatechannel(@Validated @RequestParam String channelname,@RequestParam double inramt,@RequestParam int broadcasterid,@RequestParam int serviceid,
//			@RequestParam int categoryid,@RequestParam int channeltypeid,@RequestParam boolean isactive,@RequestParam int productid,@RequestParam boolean ispercentage,
//			@RequestParam double customeramount,@RequestParam int channelid,@RequestParam String role,@RequestParam String username)
	{
//		if(channelname!=null && !channelname.equals("") && inramt!=0 && broadcasterid!=0 && serviceid!=0 && categoryid!=0 && channeltypeid!=0 && productid!=0 && role!=null && !role.equals("")
//				)
		if (chanreq != null && !chanreq.equals("") && chanreq.getRole() != null && chanreq.getUsername() != null
				&& !chanreq.getRole().equals("") && !chanreq.getUsername().equals("")) {
//		return packService.updatechannelservice(channelname,inramt,broadcasterid,serviceid,categoryid,channeltypeid,isactive,productid,ispercentage,customeramount,channelid);
			System.out.println("testing");
			return packService.updatechannelservice(chanreq);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Check your Input"));
		}

	}

	@DeleteMapping("/deleteChannel")
	public ResponseEntity<?> deletechannel(@RequestParam @NotEmpty(message = "ID is must") List<Integer> id,
			@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username) {
		if (role != null && username != null && id != null) {
			return packService.deletechannels(role, username, id);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Check your input"));
		}
	}

	@PostMapping("/multiselectChannelActive")
	public ResponseEntity<?> multiselectchannelactive(@RequestParam @NotEmpty(message = "id is must") List<Integer> id,
			@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username) {
		if (role != null && username != null && id != null && !role.isEmpty() && !username.equals("")
				&& !id.equals("")) {
			return packService.multiSelectChannelActive(id);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Check your input"));
		}
	}

	@GetMapping("/getChannelbyId")
	public ResponseEntity<?> getchanneldetails(@RequestParam @NotNull(message = "chanid is must") Integer chanid,
			@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username) {
		if (role != null && username != null && chanid != 0 && chanid != null) {
			return packService.getchanneldetailsbyChanid(chanid);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Check your input"));
		}

	}

	@PostMapping("/uploadChannellist")
	public ResponseEntity<?> uploadchannellist(@RequestParam @NotNull(message = "file is required") MultipartFile file,
			@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username) {
//	public ResponseEntity<?> uploadchannellist(@Valid @RequestBody FileRequest filereq) {

//		if (filereq.getFile() != null && !filereq.getFile().equals("") && filereq.getRole() != null
//				&& filereq.getUsername() != null && !filereq.getRole().equals("") && !filereq.getUsername().equals(""))
//
//		{

		if (!isValidXlsFile(file)) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new MessageResponse("Invalid file type. Only .xlsx files are allowed"));

		}

		// Validate content type
		if (!isValidContentType(file)) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(
					"Invalid content type. Only application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"));

		}

		if (file != null && !file.equals("") && role != null && username != null && !role.equals("")
				&& !username.equals("")) {
			String filepath = packService.savechannellistfile(file);
			System.out.println("filepath" + filepath);
			try {
//			System.out.println("filecontent:"+excelService.readexcelfile(filepath));
				List<channel> list = excelService.readexcelfile(filepath);
				return new ResponseEntity<List<channel>>(list, HttpStatus.OK);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (java.io.IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

			return ResponseEntity.ok(new MessageResponse("File Uploaded Successfully"));

		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please select valid file"));
		}

	}

	private boolean isValidXlsFile(MultipartFile file) {
		String fileName = file.getOriginalFilename();
		return fileName != null && (fileName.toLowerCase().endsWith(".xlsx") || fileName.toLowerCase().endsWith(".xls")
				|| fileName.toLowerCase().endsWith(".csv"));
	}

	private boolean isValidContentType(MultipartFile file) {
		String contentType = file.getContentType();
		return contentType != null
				&& contentType.equals("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
	}

	@PostMapping("/saveUploadchannellist")
	public ResponseEntity<?> saveuploadchannel(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotEmpty(message = "filepath is must") String filepath) {
		if (role != null && username != null && filepath != null && !role.equals("") && !username.equals("")
				&& !filepath.equals("")) {
			return packService.saveuploadchannelist(filepath);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getallChannellist")
	public ResponseEntity<?> getallchannelist(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotEmpty(message = "type is must") String type) {

		if (role != null && username != null && type != null && !role.equals("") && !username.equals("")
				&& !type.equals("")) {
			return packService.getallchannelist(type, role, username);

		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}

	}

	@GetMapping("/getpackageList")
	public ResponseEntity<?> getpackageList(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username) {
		if (role != null && username != null) {
			return packService.getpackagelist(role, username);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getpackageListforbulk")
	public ResponseEntity<?> getpackageListforbulk(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username) {
		if (role != null && username != null) {
			return packService.getpackageListforbulk(role, username);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getaddonpackageList")
	public ResponseEntity<?> getaddonpackageList(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username) {
		if (role != null && username != null) {
			return packService.getaddonpackagelist(role, username);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getAddonListforbulk")
	public ResponseEntity<?> getAddonListforbulk(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username) {
		if (role != null && username != null) {
			return packService.getAddonListforbulk();
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getAlacarteListforbulk")
	public ResponseEntity<?> getAlacarteListforbulk(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username) {
		if (role != null && username != null) {
			return packService.getAlacarteListforbulk();
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getpackagemasterList")
	public ResponseEntity<?> getpackagemasterlist(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username) {
		if (role != null && username != null) {
			return packService.getpackagemasterdetails(role, username);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getpackagemasterBaseList")
	public ResponseEntity<?> getpackagemasterbaselist(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotNull(message = "type is must") Integer type,
			@RequestParam @NotNull(message = "castype is must") Integer castype) {
		if (role != null && username != null && type != null) {
			if (type == 0) {
//				if(castype==0)
//				{
				return packService.getpackagemasterdetails(role, username);
//				}
//				else
//				{
//					return packService.getPackageMasterDetailsByCastype(castype);
//				}
			} else {
				return packService.getpackagemasterbasedetails(role, username, type, castype);
			}

		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}
	}

	@PostMapping("/updatepackagemaster")
	public ResponseEntity<?> updatepackageMaster(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotEmpty(message = "id is must") List<Integer> id,
			@RequestParam @NotNull(message = "type is must") Boolean type) {

		if (role != null && username != null) {
			return packService.updatePackageMaster(role, username, id, type);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getAllSubscriptionDetails")
	public ResponseEntity<?> getbasesubscriptiondetails(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username) {
		if (role != null && !role.isEmpty() && username != null && !username.isEmpty()) {
			return packService.getAllsubscriptionDetails(role);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/GetcasListforPacakge")
	public ResponseEntity<?> getcaslistforpackage(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username) {

		if (role != null && !role.isEmpty() && username != null && !username.isEmpty()) {
			return packService.getCasListforPackage();
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/GetAllProductReferenceDetails")
	public ResponseEntity<?> getBaseProductReference(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotNull(message = "castype is must") Integer castype,
			@RequestParam @NotNull(message = "type is must") Integer type) {

		if (role != null && !role.isEmpty() && username != null && !username.isEmpty() && castype != 0 && type != 0
				&& type != null && castype != null) {
			if (type == pt.basetype) {
				return packService.getBaseProductReferenceDetails(castype);
			} else if (type == pt.addontype) {
				return packService.getAddonProductReferenceDetails(castype);
			} else {
				return packService.getAlacarteProductReferenceDetails(castype);
			}
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@PostMapping("/saveAllProductReference")
	public ResponseEntity<?> savebaseproductreference(@Valid @RequestBody ReferenceRequest rq) {

		if (rq.getRole() != null && !rq.getRole().isEmpty() && rq.getUsername() != null && !rq.getUsername().isEmpty()
				&& rq.getCastype() != 0 && rq.getType() != 0 && rq.getBaselist() != null && rq.getCastype() != null
				&& rq.getType() != null) {
			return packService.saveReferenceDetails(rq.getBaselist(), rq.getCastype(), rq.getType());
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getProductTypeList")
	public ResponseEntity<?> getProducttypeList(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username) {
		if (role == null || role.isEmpty() || username == null || username.isEmpty()) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please Check your input"));

		} else {
			return packService.getProductTypeList();

		}

	}

	@GetMapping("/getProductListForOperatorByType")
	public ResponseEntity<?> getproductlistforoperatorybytype(
			@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotNull(message = "producttype is must") Integer producttype) {
		if (role == null || role.isEmpty() || username == null || username.isEmpty() || producttype == 0
				|| producttype == null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please Check your input"));

		} else {
			return packService.getProductListforOperator(producttype);

		}

	}

	@PostMapping("/getOperatorProductListByTypeAndProductId")
	public ResponseEntity<?> getoperatorproductlistbytypeandproductid(
			@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotNull(message = "producttype is must") Integer producttype,
			@RequestParam @NotNull(message = "referenceid is must") Integer referenceid) {
		if (role == null || role.isEmpty() || username == null || username.isEmpty() || producttype == 0
				|| producttype == null || referenceid == null || referenceid == 0) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please Check your input"));

		} else {
			return packService.getOperatorProductListByTypeAndProductid(producttype, referenceid);

		}
	}

	@PostMapping("/AddingOperatorForProduct")
	public ResponseEntity<?> targetAddingOperatorlistForProduct(
			@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotNull(message = "producttype is must") Integer producttype,
			@RequestParam @NotNull(message = "referenceid is must") Integer referenceid,
			@RequestParam @NotEmpty(message = "selectedoplist is must") String selectedoplist) {

		if (role == null || role.isEmpty() || username == null || username.isEmpty() || producttype == 0
				|| producttype == null || referenceid == null || referenceid == 0 || selectedoplist == null
				|| selectedoplist.isEmpty()) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please Check your input"));

		} else {
			return packService.addingOperatorListforProduct(producttype, referenceid, selectedoplist);

		}
	}

	@GetMapping("/GetServicelist")
	public ResponseEntity<?> getservicelist(
			@RequestParam @NotNull(message = "role is required") @NotEmpty(message = "role is must") String role,
			@RequestParam @NotNull(message = "username is required") @NotEmpty(message = "username is must") String username) {

		return packService.getServiceList();
	}

	
}
