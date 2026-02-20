package com.ridsys.rsms.service.Impl;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.PosixFileAttributeView;
import java.nio.file.attribute.PosixFilePermission;
import java.nio.file.attribute.PosixFilePermissions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.ridsys.rsms.DTO.SmartDTO;
import com.ridsys.rsms.DTO.SmartcardDTO;
import com.ridsys.rsms.DTO.UserData;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.models.AreaMst;
import com.ridsys.rsms.models.Master;
import com.ridsys.rsms.models.Operator;
import com.ridsys.rsms.models.PermissionMaster;
import com.ridsys.rsms.models.RetailerMaster;
import com.ridsys.rsms.models.SubscriberMst;
import com.ridsys.rsms.models.User;
import com.ridsys.rsms.repository.AreaMstRepository;
import com.ridsys.rsms.repository.MsoMasterRepository;
import com.ridsys.rsms.repository.OperatorRepository;
import com.ridsys.rsms.repository.PaymentGatewayMasterRepository;
import com.ridsys.rsms.repository.PermissionMasterRepository;
import com.ridsys.rsms.repository.RetailerMasterRepository;
import com.ridsys.rsms.repository.RoleRepository;
import com.ridsys.rsms.repository.StreetMstRepository;
import com.ridsys.rsms.repository.SubscriberAccountsRepository;
import com.ridsys.rsms.repository.SubscriberMstRepository;
import com.ridsys.rsms.repository.UserRepository;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.HybridService;
import com.ridsys.rsms.service.IsactiveService;

@Service
public class HybridServiceImpl implements HybridService {
	@Autowired
	private IsactiveService is;
	@Autowired
	private OperatorRepository opRepository;
	@Autowired
	private MsoMasterRepository msomasterRepository;

	@Autowired
	private SubscriberMstRepository submstRepository;

	@Autowired
	private PaymentGatewayMasterRepository pytgatRepository;
	@Autowired
	private SubscriberServiceImpl subserviceimpl;
	@Autowired
	private SubscriberMstRepository subscribermstRepository;

	@Autowired
	private RetailerMasterRepository retailermasterRepository;

	@Autowired
	private PermissionMasterRepository permissionmasterRepository;

	@Autowired
	private AreaMstRepository areamstRepository;

	@Autowired
	private StreetMstRepository streetmstRepository;

	@Autowired
	private PaymentGatewayMasterRepository paymentgatewayRepository;

	@Autowired
	private CommonClass c;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private SubscriberAccountsRepository subaccountsRepository;

	@Autowired
	private PasswordEncoder encoder;

	@Autowired
	private RoleRepository roleRepository;

	public Map<String, Object> getHybridInfo(Long hybridId, String role) {
		Map<String, Object> response = new HashMap<>();

		if (hybridId == 0) {
			response.put("status", "Hybrid id not available");
			return response;
		}
		int useragent = c.getUseragentByRole(role);
		if (is.operator.equalsIgnoreCase(role)) {
			return getOperatorInfo(hybridId);
		} else if (is.sublco.equalsIgnoreCase(role)) {
			return getRetailerInfo(hybridId);
		} else {
			return getSubscriberInfo(hybridId, useragent);
		}
	}

	private Map<String, Object> getOperatorInfo(Long hybridid) {
		Map<String, Object> response = new HashMap<>();
		Master m = c.getmaster();
		String ip = is.http + m.getSmsIp();
		Operator op = opRepository.getOperatorByHybridId(hybridid);

		if (op == null) {
			response.put("status", "Operator not available");
			return response;
		}

		int days = 0;
		int iscancel = opRepository.getCancelDaysByopid(op.getOperatorid());

		if (iscancel == 1) {
			days = 360;
		} else {
			days = msomasterRepository.getMsoCancelDays();

		}

		String gatewayname = pytgatRepository.getGatewaynameById(op.getPaymentid());
		Map<String, Object> mso = msomasterRepository.getMsoEmiChipManCalRepDetails();

		if (op.isIssuspend() == true) {
			response.put("suspend", true);
			response.put("resume", true);
		} else {
			response.put("suspend", false);
			response.put("resume", false);
		}

		String photo = op.getLcophoto() != null ? op.getLcophoto() : "";
		response.put("chip_id_force", String.valueOf(mso.get("chipid_force")));

		response.put("managepack", mso.get("managepack").toString()); // for chipid dialog show or not
		response.put("operator_id", op.getOperatorid());
		response.put("operator_name", op.getOperatorname());
		response.put("area", op.getArea());
		response.put("state", op.getState());
		response.put("address", op.getAddress());
		response.put("mail_id", op.getMail());
		response.put("contact_number", op.getContactnumber1());
		response.put("pincode", op.getPincode());
		response.put("status", "1"); // for mobile app maintain
		response.put("balance", op.getBalance());
		response.put("credit_limit", op.getCreditLimit());
		response.put("lco_photo", op.getLcophoto());
		response.put("is_mso", op.isMso());
		response.put("is_bulk", op.isIsbulk());
		response.put("is_recuring", op.isIsrecurring());
		response.put("is_date_adjust", op.isIsdate());
		response.put("is_chat", op.isIschat());
		response.put("is_remote", op.isIsremote());
		response.put("is_collection", op.isIscollection());
		response.put("is_cancel_days", days);// limitation for cancel subscription
		response.put("is_dashboard", op.isIsdashboard());
		response.put("is_local", op.isIslocal());
		response.put("is_cheque", false);
		response.put("is_payment", op.isIsonlinepayment());
		response.put("is_cancel", op.isIscancel());
		response.put("is_live_tv", op.isIslivetv());
		response.put("is_wallet_share", op.isIswalletshare());
		response.put("is_discount", op.isIsdiscount());
		response.put("sublco_recharge", op.isSublcorecharge());
		response.put("amount", false);
		response.put("plan", op.isIsplan());
		response.put("date", op.isIsdate());
		response.put("datetodate", op.isIsdatetodate());
		response.put("online_registration", false);
//		System.out.println("photpath:" + ip + photo);
		response.put("operator_photo", ip + photo);
		response.put("enable_force", op.isEnableforce()); // send message force

		response.put("gateway_name", gatewayname);

		response.put("sublco_discount", op.getSubdiscounttype());

		response.put("sub_discount_selection", op.getSubdiscounttype());// 0- all area, 1 - selected area wise,
																		// 2 - smartcard wise, 3-package wise

		response.put("isdistributor", op.isIsdistributor());
		response.put("calendar_recharge", mso.get("calendarrecharge").toString());
		
		boolean is_shiva = Boolean.parseBoolean(mso.get("report_status").toString());
		response.put("retailerid", 0);// mobile app
		if (is_shiva) {
			response.put("report_status", false);
			response.put("packagelist", true);
		} else {
			response.put("report_status", true);
			response.put("packagelist", true);
		}

		return response;
	}

	private Map<String, Object> getRetailerInfo(Long hybridid) {
		Map<String, Object> response = new HashMap<>();
		RetailerMaster rm = retailermasterRepository.getRetailerByHybridid(hybridid);
		if (rm == null) {
			response.put("status", "0");
			return response;
		}
		int days = 0;
		int iscancel = opRepository.getCancelDaysByopid(rm.getOperatorId());

		if (iscancel == 1) {
			days = 360;
		} else {
			days = msomasterRepository.getMsoCancelDays();

		}
		String areaListStr = Optional.ofNullable(rm.getAreaId()).orElse("0").replaceAll(",$", "");
		System.out.println("areaListStr:" + areaListStr + "dbareaid:" + rm.getAreaId());
//		List<Integer> intAreaList = Arrays.stream(areaListStr.split(",")).map(Integer::parseInt)
//				.collect(Collectors.toList());
//		
		List<Integer> intAreaList = Arrays.stream(areaListStr.split(",")).map(String::trim).filter(s->!s.isEmpty()) // remove spaces
				.map(Integer::parseInt) // then parse
				.collect(Collectors.toList());

		String opname = c.getoperatorname(rm.getOperatorId());
		Operator op = opRepository.getOperatorByOperatorId(rm.getOperatorId());
		String gatewayname = paymentgatewayRepository.getGatewaynameById(op.getPaymentid());

//		String permissionListStr = Optional.ofNullable(rm.getPermission()).orElse("0").replaceAll(",$", "");
		String permissionListStr = Optional.ofNullable(rm.getPermission()).map(s -> s.equalsIgnoreCase("null") ? "" : s) // treat
																															// "Null"
																															// as
																															// empty
				.orElse("").replaceAll(",$", "").trim();

		System.out.println("permissionListStr:" + permissionListStr + "dabpermission:" + rm.getPermission());
		List<Integer> intPermList = Arrays.stream(permissionListStr.split(",")).map(String::trim)
				.filter(s -> !s.isEmpty()).map(Integer::parseInt).collect(Collectors.toList());
		List<PermissionMaster> permissionname = new ArrayList<>();
		if (!intPermList.isEmpty()) {
			permissionname = permissionmasterRepository.getAvailablePermissionNamesByPermissionList(intPermList);
		}

		Map<String, Boolean> permissionmap = new HashMap<>();
		Map<String, Integer> areamap = new HashMap<>();
		if (!permissionname.isEmpty()) {
			for (PermissionMaster p : permissionname) {

				permissionmap.put(p.getNickName(), p.isIsactive());

			}
		}
		List<AreaMst> arel = areamstRepository.getAreaListById(intAreaList);
		if (!arel.isEmpty()) {
			for (AreaMst a : arel) {
				areamap.put(a.getName(), a.getId());

			}
		}
		for (Map.Entry<String, Boolean> entry : permissionmap.entrySet()) {
			response.put(entry.getKey(), entry.getValue());
		}

		response.put("status", "1");
		response.put("retailerid", rm.getRetailerId());
		response.put("retailername", rm.getRetailerName());
		response.put("balance", rm.getBalance());
		response.put("contactnumber", rm.getContactNo());
		response.put("address", rm.getAddress());
		response.put("username", rm.getUsername());
		response.put("password", rm.getPassword());
		response.put("operator_id", rm.getOperatorId());
		response.put("permission", rm.getPermission());
//					response.put("permissionlist", permissionmap);
		response.put("areaid", rm.getAreaId());
		response.put("sublcodiscount", rm.getSublcoDiscount());
		response.put("areaname", areamap);
		response.put("operatorname", opname);
		response.put("hybridid", hybridid);
		response.put("gateway_name", gatewayname);
		response.put("is_cancel_days", days);// limitation for cancel subscription
		return response;
	}

	private Map<String, Object> getSubscriberInfo(Long hybridid, int useragent) {
		Map<String, Object> response = new HashMap<>();
		SubscriberMst sub = submstRepository.getSubByHybridId(hybridid);
		Master m = c.getmaster();
		String ip = is.http + m.getSmsIp();
		if (sub == null) {
			response.put("status", "0");
			return response;
		}
		String photo = sub.getPhoto() != null ? sub.getPhoto() : "";
		System.out.println("photo:" + ip + photo);
		response.put("status", "1");
		response.put("subscribername", sub.getCustomername());
		response.put("mobileno", sub.getMobileno());
		response.put("address", sub.getAddress());
		response.put("subid", sub.getId());
		response.put("area", sub.getAreaname());
		response.put("username", sub.getUsername());
		response.put("password", sub.getPassword());
		response.put("hybridid", hybridid);
		response.put("subscriber", sub);
		response.put("opcontact", sub.getOperatorcontact());
		response.put("operatorid", sub.getOperatorid());
		response.put("areaid", sub.getAreaid());
		response.put("streetid", sub.getStreetid());
		response.put("balance", sub.getBalance());
		response.put("email", sub.getEmail());
		response.put("opcontact", sub.getOperatorcontact());
		String gatewayname = paymentgatewayRepository.activePayment(sub.getOperatorid()).getGatewayname();
		response.put("gateway_name", gatewayname);
		Boolean onlinepayment = c.getMsoMaster().isPaymentEnable();
		response.put("online_recharge", onlinepayment);
		response.put("month", true);
		response.put("datetodate", false);
		response.put("date", false);
		response.put("is_base", false);
		response.put("live_tv", sub.isIslivetv());
		response.put("product_remove", true);
		response.put("subscription_access", !sub.isIslock());
		response.put("areaname", areamstRepository.getAreanameByid(sub.getAreaid()));
		response.put("streetname", streetmstRepository.getStreetNameByid(sub.getStreetid()));
		response.put("operatorname", opRepository.getOpertornameByOpid(sub.getOperatorid()));
		response.put("subphoto", ip + photo);
//		
		List<SmartcardDTO> smartcardList = c.getSmartcardListBySubid(sub.getId(), useragent, hybridid);// for mobile
																										// application
																										// send hyrbidid

//		List<SmartDTO>smartcardList=subaccountsRepository.getSmartListBySubid(sub.getId());

		response.put("smartcardlist", smartcardList);

		return response;
	}

	@Override
	public ResponseEntity<?> updatehybridid(Long hybridid, String mobileno, String role, String username) {
		try {
			if (hybridid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Check your hybrid id"));
			}
			boolean isoperator = is.operator.equalsIgnoreCase(role);
			if (isoperator) {
				Operator op = opRepository.getByMobileno(Long.parseLong(mobileno));
				if (op == null) {
					return checkbyusername(role, mobileno, username, hybridid);
//					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//							.body(new MessageResponse("Operator not available"));
				}
				op.setHybridid(hybridid);
				opRepository.save(op);
				return ResponseEntity.status(HttpStatus.OK)
						.body(new MessageResponse("Operator Hybridid Updated Successfully"));
			} else {
				SubscriberMst sub = submstRepository.getSubscriberByMobileno(mobileno);
				if (sub == null) {

					return checkbyusername(role, mobileno, username, hybridid);
//					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//							.body(new MessageResponse("Subscriber not available"));
				}
				sub.setHybridid(hybridid);
				submstRepository.save(sub);
				return ResponseEntity.status(HttpStatus.OK)
						.body(new MessageResponse("Subscriber Hybridid Updated Successfully"));

			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	private ResponseEntity<?> checkbyusername(String role, String mobileno, String username, Long hybridid) {
		try {

			boolean isoperator = is.operator.equalsIgnoreCase(role);
			if (isoperator) {
				Operator op = opRepository.getOperatorByUserid(username);
				if (op == null) {
					checkbyusername(role, mobileno, username, hybridid);
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Operator not available"));
				}
				op.setHybridid(hybridid);
				op.setContactnumber1(mobileno);
				opRepository.save(op);
				return ResponseEntity.status(HttpStatus.OK)
						.body(new MessageResponse("Operator Hybridid Updated Successfully"));
			} else {
				SubscriberMst sub = submstRepository.getSubscriberByUsername(username);
				if (sub == null) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Subscriber not available"));
				}
				sub.setHybridid(hybridid);
				sub.setMobileno(mobileno);
				submstRepository.save(sub);
				return ResponseEntity.status(HttpStatus.OK)
						.body(new MessageResponse("Subscriber Hybridid Updated Successfully"));

			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> uploadPhoto(MultipartFile file, Long hybrid, String role, String username, int type) {
		String result = "";
		try {
			String path = "";
			System.out.println("file:" + file + "filecontenttype:" + file.getContentType());
			if (hybrid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Give Hybrid User or Operator not Available"));
			}
			if (file != null && c.isImageFile(file)) {

				if (type == 2) {
					path = is.subscriberphoto;
				} else {
					path = is.operatorphoto;
				}
				File dirchecking = new File(path);
				if (!dirchecking.exists()) {
					System.out.println("directory created");
					dirchecking.mkdirs();
				} else {
					System.out.println("Already Created");
				}
				// validate file type
				System.out.println("contenttype:" + file.getContentType());
				String contentType = file.getContentType();
				if ((contentType != null && contentType.startsWith("image/")) || c.isImageFile(file)) {

					System.out.println("savefilestart****");

					result = uploadLogo(file, path, hybrid, type);

				} else {
					System.out.println("else file:" + file.getOriginalFilename());
					result = "Please select a valid file";
				}

			} else {
				result = "Please select a valid file";

			}
			System.out.println("result:" + result);
		} catch (Exception e) {
			result = e.getMessage();
			System.out.println("Exception:" + e.getMessage());
		}
		if (result.contains("Success")) {

			return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
		}
	}

	private String uploadLogo(MultipartFile file, String uploadDir, Long hybrid, int type) {
		String result = "";
		try {
			int id = 0;
			if (type == 2) {
				SubscriberMst sub = subscribermstRepository.getSubByHybridId(hybrid);
				if (sub == null) {
					return result = "Given Subscriber is not Found";
				}
				id = sub.getId();
			} else {
				Operator op = opRepository.getOperatorByHybridId(hybrid);
				if (op == null) {
					return result = "Given Operator is not found";
				}
				id = op.getOperatorid();
			}

			String fileName = file.getOriginalFilename() + "_" + id;

			String filepath = uploadDir + "/" + fileName;
			if (type == 2) {
				SubscriberMst sub = subscribermstRepository.getSubscriberById(id);
				sub.setPhoto(filepath);
				subscribermstRepository.save(sub);
			} else {
				Operator op = opRepository.getByOperatorid(id);
				op.setLcophoto(filepath);
				opRepository.save(op);
			}

			result = saveOPFile(uploadDir, fileName, file);
//			if (result.contains("Success")) {
//				String photo = "";
//				if (type == 2) {
//					photo = subscribermstRepository.getSubByHybridId(hybrid).getPhoto();
//
//				} else {
//					photo = opRepository.getOperatorByHybridId(hybrid).getLcophoto();
//				}
//				String filename = photo.substring(photo.lastIndexOf('/') + 1);
//
//				System.out.println("filepath:" + filename);
//				result = result + ":" + filename;
//			}
			System.out.println("upload result:" + result);
		} catch (IOException e) {
			result = e.getMessage();
			System.out.println("Exception:" + e.getMessage());
		}
		return result;
	}

	private static String saveOPFile(String uploadDir, String fileName, MultipartFile multipartFile)
			throws IOException {
		Path uploadPath = Paths.get(uploadDir);
		System.out.println("path: " + uploadPath);

		boolean uploadSuccess = false;
		String resultMessage = "";

		// Ensure the upload directory exists
		if (!Files.exists(uploadPath)) {
			Files.createDirectories(uploadPath);
		}

		try (InputStream inputStream = multipartFile.getInputStream()) {
			Path filePath = uploadPath.resolve(fileName);
			Files.copy(inputStream, filePath, StandardCopyOption.REPLACE_EXISTING);

			// Try to set POSIX permissions if supported
			try {
				if (Files.getFileStore(uploadPath).supportsFileAttributeView(PosixFileAttributeView.class)) {
					Set<PosixFilePermission> permissions = PosixFilePermissions.fromString("rwxrwxrwx");
					Files.setPosixFilePermissions(uploadPath, permissions); // directory
					Files.setPosixFilePermissions(filePath, permissions); // file
					System.out.println("POSIX permissions set successfully.");
				} else {
					System.out.println("Skipping permission setting: POSIX not supported.");
				}
			} catch (IOException e) {
				System.err.println("Failed to set permissions: " + e.getMessage());
				// Don't fail the upload because of permission setting error
			}

			uploadSuccess = true;

		} catch (IOException ioe) {
			throw new IOException("Could not save image file: " + fileName, ioe);
		}

		// Return final message
		resultMessage = uploadSuccess ? "File uploaded Successfully" : "File upload failed";
		return resultMessage;
	}

	@Override
	public ResponseEntity<?> updatepassword(String role, Long hybridid, String password) {
		try {
			boolean isoperator = role.equalsIgnoreCase(is.operator);
			boolean issub = role.equalsIgnoreCase(is.subscriber);
			if (isoperator) {

				Operator op = opRepository.getOperatorByHybridId(hybridid);
				if (op == null) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Given Operator is Not Found"));
				}
				op.setPassword(password);
				opRepository.save(op);
				User u = userRepository.getLoginByUsername(op.getUserid());
				u.setPassword(encoder.encode(password));
				u.setUpdateddate(Dateformat.getCurrentDatetime());
				userRepository.save(u);
				return ResponseEntity.status(HttpStatus.OK)
						.body(new MessageResponse("Operator Password Updated Successfully"));

			} else if (issub) {
				SubscriberMst sub = subscribermstRepository.getSubByHybridId(hybridid);
				if (sub == null) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Given Subscriber is Not Found"));
				}
				sub.setPassword(password);
				sub.setUpdateddate(Dateformat.getcurrentdatetime());
				subscribermstRepository.save(sub);

				User u = userRepository.getLoginByUsername(sub.getUsername());
				u.setPassword(encoder.encode(password));
				u.setUpdateddate(Dateformat.getCurrentDatetime());
				userRepository.save(u);

				return ResponseEntity.status(HttpStatus.OK)
						.body(new MessageResponse("Subscriber Password Updated Successfully"));

			} else {
				RetailerMaster rm = retailermasterRepository.getRetailerByHybridid(hybridid);
				if (rm == null) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Retailer  Not Found"));
				}
				rm.setPassword(password);
				rm.setUpdatedDate(Dateformat.getcurrentdatetime());
				retailermasterRepository.save(rm);

				User u = userRepository.getLoginByUsername(rm.getUsername());
				u.setPassword(encoder.encode(password));
				u.setUpdateddate(Dateformat.getCurrentDatetime());
				userRepository.save(u);
				return ResponseEntity.status(HttpStatus.OK)
						.body(new MessageResponse("Retailer Password Updated Successfully"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> checkUser(String role, String username, String userid, String mobileno, int id) {
		try {

			boolean issubscriber = role.equalsIgnoreCase(is.subscriber);

			if (issubscriber) {

				SubscriberMst sub = submstRepository.getSubscriberById(id);

				if (sub == null) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Subscriber Not Found"));
				}

				User u = userRepository.getLoginByUsername(sub.getUsername());

				if (u == null) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("User Not Found"));
				}

				if (userRepository.checkUsername(userid, u.getId()) > 0) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Userid Already exists"));
				}
				if (subscribermstRepository.getCountByMobileId(mobileno, id) > 0) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Mobile no  Already exists"));
				}
				if (subscribermstRepository.getCountByUsernameId(userid, id) > 0) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Username Already exists"));
				}

				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Success"));
			} else// operator
			{
				Operator op = opRepository.getOperatorByOperatorId(id);

				if (op == null) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Operator Not Found"));
				}

				User u = userRepository.getLoginByUsername(op.getUserid());

				if (u == null) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("User Not Found"));
				}

				if (opRepository.findIdByUsername1(userid) > 0) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Username Already exists"));
				}
				if (opRepository.getCountByMobileno(Long.parseLong(mobileno)) > 0) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Mobile no  Already exists"));
				}

				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Success"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getSublcoSublist(String role, Long hybridid) {
		List<UserData> sublcosublist = new ArrayList<>();
		try {
			RetailerMaster rm = retailermasterRepository.getRetailerByHybridid(hybridid);

			if (rm == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Given Retailer is Not Found"));
			}
			String areaListStr = Optional.ofNullable(rm.getAreaId()).orElse("0").replaceAll(",$", "");
			System.out.println("areaListStr:" + areaListStr + "dbareaid:" + rm.getAreaId());
			List<Integer> intAreaList = Arrays.stream(areaListStr.split(",")).map(Integer::parseInt)
					.collect(Collectors.toList());

			sublcosublist = subscribermstRepository.getSublcoSubList(intAreaList);
			System.out.println("sublcolist:" + sublcosublist);
			if (sublcosublist.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
			}
			return ResponseEntity.status(HttpStatus.OK).body(sublcosublist);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> updateUsernameHybridId(Long hybridid, String userid, String password, String role, int id,
			String mobileno) {
		try {
			if (hybridid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Check your hybrid id"));
			}
			boolean isoperator = is.operator.equalsIgnoreCase(role);
			boolean issub = role.equalsIgnoreCase(is.subscriber);
			if (isoperator) {
				Operator op = opRepository.getOperatorByOperatorId(id);
				if (op == null) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Operator not available"));
				}
				op.setHybridid(hybridid);
				op.setContactnumber1(mobileno);
				opRepository.save(op);

				User u = userRepository.getLoginByUsername(op.getUserid());
				u.setUsername(userid);
				u.setPassword(encoder.encode(password));
				u.setUpdateddate(Dateformat.getcurrentdatetime());
				userRepository.save(u);

				return ResponseEntity.status(HttpStatus.OK)
						.body(new MessageResponse("Operator Hybridid Updated Successfully"));
			} else if (issub) {
				SubscriberMst sub = submstRepository.getSubscriberById(id);

				System.out.println("username:" + sub.getUsername());
				if (sub == null) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Subscriber not available"));
				}
				String oldusername = sub.getUsername();
				System.out.println("olduername:" + oldusername + "id:" + id);
				sub.setHybridid(hybridid);
				sub.setMobileno(mobileno);
				sub.setUsername(userid);
				sub.setPassword(password);
				submstRepository.save(sub);

				User u = userRepository.getLoginByUsername(oldusername);
				u.setUsername(userid);
				u.setPassword(encoder.encode(password));
				u.setUpdateddate(Dateformat.getcurrentdatetime());
				userRepository.save(u);
				return ResponseEntity.status(HttpStatus.OK)
						.body(new MessageResponse("Subscriber Hybridid Updated Successfully"));

			} else {
				RetailerMaster rm = retailermasterRepository.getRetailerByRetailerid(id);

				if (rm == null) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Retailer not available"));
				}

				String oldusername = rm.getUsername();

				System.out.println("olduername:" + oldusername + "id:" + id);
				rm.setUsername(userid);
				rm.setPassword(password);
				rm.setHybridid(hybridid);
				rm.setContactNo(mobileno);
				rm.setUpdatedDate(Dateformat.getcurrentdatetime());
				retailermasterRepository.save(rm);

				User u = userRepository.getLoginByUsername(oldusername);
				u.setUsername(userid);
				u.setPassword(encoder.encode(password));
				u.setUpdateddate(Dateformat.getcurrentdatetime());
				userRepository.save(u);
				return ResponseEntity.status(HttpStatus.OK)
						.body(new MessageResponse("Retailer Hybridid Updated Successfully"));

			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> subscriberEdit(Long hybridid, int areaid, int streetid, String password,
			String customername, String mobileno) {
		try {
			if (hybridid == 0) {
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
						.body(new MessageResponse("Hybrid Subscriber Not Found"));
			}

			SubscriberMst sub = submstRepository.getSubByHybridId(hybridid);
			String areaname = areamstRepository.getAreanameByid(areaid);
			sub.setCustomername(customername);
			sub.setAreaid(areaid);
			sub.setStreetid(streetid);
			sub.setMobileno(mobileno);
			sub.setPassword(password);
			sub.setUpdateddate(Dateformat.getcurrentdatetime());
			submstRepository.save(sub);

			User u = userRepository.getLoginByUsername(sub.getUsername());
			u.setPassword(encoder.encode(password));
			u.setUpdateddate(Dateformat.getcurrentdatetime());
			userRepository.save(u);

			return ResponseEntity.status(HttpStatus.OK).body(
					new MessageResponse("Subscriber Edited Successfully:" + sub.getId() + ":areaname:" + areaname));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> userCheck(String role, String userid, String mobileno) {
		try {

			boolean issubscriber = role.equalsIgnoreCase(is.subscriber);

			if (issubscriber) {

				if (userRepository.finduseridbyUsername(userid) > 0) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Userid Already exists"));
				}
				if (subscribermstRepository.getCountByMobile(mobileno) > 0) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Mobile no  Already exists"));
				}
				if (subscribermstRepository.getCountByUsername(userid) > 0) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Username Already exists"));
				}

				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Success"));
			} else// operator
			{
				if (userRepository.finduseridbyUsername(userid) > 0) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Userid Already exists"));
				}
				if (opRepository.findIdByUsername1(userid) > 0) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Username Already exists"));
				}
				if (opRepository.getCountByMobileno(Long.parseLong(mobileno)) > 0) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Mobile no  Already exists"));
				}

				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Success"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> updateUsernameMobileHybridId(Long hybridid, String mobileno, String role, String userid,
			String newuserid, String newmobileno,String password,String olduserid) {
		try {
			if (hybridid == 0 || hybridid == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Check your hybrid id"));
			}
			boolean isoperator = is.operator.equalsIgnoreCase(role);
			
			if (isoperator) {
				Operator op = opRepository.getOperatorByUserid(olduserid);
				if (op == null) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Operator Not Found"));

				}
				User u = userRepository.getLoginByUsername(op.getUserid());
				if (u == null) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("User Not Found"));

				}

				op.setHybridid(hybridid);
				op.setUserid(newuserid);
				op.setPassword(password);
				op.setContactnumber1(newmobileno);
				opRepository.save(op);

				u.setUsername(newuserid);
				u.setPassword(encoder.encode(password));
				u.setUpdateddate(Dateformat.getCurrentDatetime());
				userRepository.save(u);

				return ResponseEntity.status(HttpStatus.OK)
						.body(new MessageResponse("Operator Hybridid Updated Successfully"));
			} else {
				SubscriberMst sub = submstRepository.getSubscriberByUsername(olduserid);
				if (sub == null) {

					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Subscriber Not Found"));

				}

				User u = userRepository.getLoginByUsername(sub.getUsername());
				if (u == null) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("User Not Found"));
				}
				sub.setHybridid(hybridid);
				sub.setUsername(newuserid);
				sub.setPassword(password);
				sub.setMobileno(newmobileno);
				sub.setUpdateddate(Dateformat.getCurrentDatetime());
				submstRepository.save(sub);

				u.setUsername(newuserid);
				u.setPassword(encoder.encode(password));
				u.setUpdateddate(Dateformat.getCurrentDatetime());
				userRepository.save(u);

				return ResponseEntity.status(HttpStatus.OK)
						.body(new MessageResponse("Subscriber Hybridid Updated Successfully"));

			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

//	private static String saveOPFile(String uploadDir, String fileName, MultipartFile multipartFile)
//			throws IOException {
//		Path uploadPath = Paths.get(uploadDir);
//		System.out.println("path:" + uploadPath);
//		String result = "";
//
//		if (!Files.exists(uploadPath)) {
//			Files.createDirectories(uploadPath);
//		}
//
//		try (InputStream inputStream = multipartFile.getInputStream()) {
//			Path filePath = uploadPath.resolve(fileName);
//			Files.copy(inputStream, filePath, StandardCopyOption.REPLACE_EXISTING);
//
////			try {
////				// must be 9 digit
////				String perm = "rwxrwxrwx";// in octal = 777
////				Set<PosixFilePermission> permissions = PosixFilePermissions.fromString(perm);
////
////				File filedir = new File(uploadDir);
////				Files.setPosixFilePermissions(filedir.toPath(), permissions);
////
////				filedir = new File(uploadDir + "/" + fileName);
////				Files.setPosixFilePermissions(filedir.toPath(), permissions);
////				result = "File uploaded Successfully";
////			} catch (IOException e) {
////				// logger.warning("Can't set permission '" + perm + "' to " + dir.getPath());
////				e.printStackTrace();
////			}
//			
//			try {
//			    if (Files.getFileStore(uploadPath).supportsFileAttributeView(PosixFileAttributeView.class)) {
//			        Set<PosixFilePermission> permissions = PosixFilePermissions.fromString("rwxrwxrwx");
//
//			        Files.setPosixFilePermissions(uploadPath, permissions);
//			        Files.setPosixFilePermissions(uploadPath.resolve(fileName), permissions);
//			        result = "File uploaded Successfully";
//			    } else {
//			    	result="Skipping permission setting: POSIX not supported";
//			        System.out.println("Skipping permission setting: POSIX not supported.");
//			    }
//			} catch (IOException e) {
//				result=e.getMessage();
//			    System.err.println("Failed to set permissions: " + e.getMessage());
//			}
//
//			
//
//		} catch (IOException ioe) {
//			result = ioe.getMessage();
//			throw new IOException("Could not save image file: " + fileName, ioe);
//
//		}
//		if (result.contains("Success")) {
//			result = "File uploaded Successfully";
//		} else {
//			result = "File upload Failed";
//		}
//		return result;
//	}
//
}
