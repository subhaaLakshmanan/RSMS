package com.ridsys.rsms.service.Impl;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.PosixFilePermission;
import java.nio.file.attribute.PosixFilePermissions;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.Set;
import java.util.regex.Pattern;

import org.apache.poi.ss.usermodel.CellValue;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.lowagie.text.Cell;
import com.ridsys.rsms.DTO.ChannelDTO;
import com.ridsys.rsms.DTO.PackageDate;
import com.ridsys.rsms.DTO.PackageInformation;
import com.ridsys.rsms.DTO.PackageMasterDTO;
import com.ridsys.rsms.DTO.RechargeLogDTO;
import com.ridsys.rsms.DTO.SmartcardAllocationDTO;
import com.ridsys.rsms.DTO.SmartcardDTO;
import com.ridsys.rsms.DTO.SmartcardDetails;
import com.ridsys.rsms.DTO.SubscriberAccountsDTO;
import com.ridsys.rsms.DTO.SubscriberDetails;
import com.ridsys.rsms.DTO.SubscriberInfo;
import com.ridsys.rsms.RCAS.CASAPI;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.RCAS.RSMSAPI;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.comm.PdfFileGenerator;
import com.ridsys.rsms.models.AddressProofTypeMst;
import com.ridsys.rsms.models.AmountCalculationByPlan;
import com.ridsys.rsms.models.AreaMst;
import com.ridsys.rsms.models.Authentication;
import com.ridsys.rsms.models.CasMaster;
import com.ridsys.rsms.models.IdProofTypeMst;
import com.ridsys.rsms.models.Login;
import com.ridsys.rsms.models.Master;
import com.ridsys.rsms.models.MessageHistory;
import com.ridsys.rsms.models.MsoMaster;
import com.ridsys.rsms.models.Operator;
import com.ridsys.rsms.models.PackageMaster;
import com.ridsys.rsms.models.PackagePlan;
import com.ridsys.rsms.models.QuickOperationDetails;
import com.ridsys.rsms.models.SmartcardAllocation;
import com.ridsys.rsms.models.SmartcardPackage;
import com.ridsys.rsms.models.StreetMst;
import com.ridsys.rsms.models.SubscriberAccounts;
import com.ridsys.rsms.models.SubscriberMst;
import com.ridsys.rsms.models.SubscriberPvrInfo;
import com.ridsys.rsms.models.User;
import com.ridsys.rsms.models.UserRole;
import com.ridsys.rsms.models.channel;
import com.ridsys.rsms.models.smartcardRecharge;
import com.ridsys.rsms.repository.AddressProofTypeMstRepository;
import com.ridsys.rsms.repository.AreaMstRepository;
import com.ridsys.rsms.repository.AuthenticationRepository;
import com.ridsys.rsms.repository.CasMasterRepository;
import com.ridsys.rsms.repository.ChannelRepository;
import com.ridsys.rsms.repository.IdProofTypeMstRepository;
import com.ridsys.rsms.repository.LoginRepository;
import com.ridsys.rsms.repository.OperatorRepository;
import com.ridsys.rsms.repository.PackageMasterRepository;
import com.ridsys.rsms.repository.PackagePlanRepository;
import com.ridsys.rsms.repository.PackagesRepository;
import com.ridsys.rsms.repository.PairHistoryRepository;
import com.ridsys.rsms.repository.RechargeLogRepository;
import com.ridsys.rsms.repository.RoleRepository;
import com.ridsys.rsms.repository.SmartcardAllocationRepository;
import com.ridsys.rsms.repository.SmartcardPackageRepository;
import com.ridsys.rsms.repository.SmartcardRechargeRepository;
import com.ridsys.rsms.repository.StreetMstRepository;
import com.ridsys.rsms.repository.SubscriberAccountsRepository;
import com.ridsys.rsms.repository.SubscriberMstRepository;
import com.ridsys.rsms.repository.UserRepository;
import com.ridsys.rsms.repository.UserRoleRepository;
import com.ridsys.rsms.repository.addonpackageRepository;
import com.ridsys.rsms.request.SubscriberCreateRequest;
import com.ridsys.rsms.request.SubscriberEditRequest;
import com.ridsys.rsms.request.SubscriptionActivation;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.IsactiveService;
import com.ridsys.rsms.service.ProductTypeService;
import com.ridsys.rsms.service.SubscriberService;
import com.ridsys.rsms.service.UsernamePassword;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Service
public class SubscriberServiceImpl implements SubscriberService {
	@Autowired
	private SubscriberMstRepository subscribermstRepository;
	@Autowired
	private SmartcardPackageRepository smartcardpackageRepository;
	@Autowired
	private OperatorRepository operatorRepository;
	@Autowired
	private CommonClass c;
	@Autowired
	private RSMSAPI a;
	@Autowired
	private ProductTypeService pt;
	@Autowired
	private IsactiveService is;
	@Autowired
	private SmartcardAllocationRepository smartcardalloctionRepository;
	@Autowired
	private AreaMstRepository areamstRepository;
	@Autowired
	private StreetMstRepository streetmstRepository;
	@Autowired
	private IdProofTypeMstRepository idprooftypemstRepository;
	@Autowired
	private AddressProofTypeMstRepository addressprooftypemstRepository;
	@Autowired
	private PackagePlanRepository packageplanRepository;
	@Autowired
	private CasMasterRepository casmasterRepository;
	@Autowired
	private SubscriberAccountsRepository subscriberaccountsRepository;
	@Autowired
	private PairHistoryRepository pairhistoryRepository;
	@Autowired
	private SmartcardRechargeRepository smartcardrechargeRepository;
	@Autowired
	private PackageManage pm;
	@Autowired
	private PackageMasterRepository packagemasterRepository;

	@Autowired
	private CASAPI casapi;
	@Autowired
	private RechargeLogRepository rechargelogRepository;

	@Autowired
	private PackagesRepository packagesRepository;

	@Autowired
	private AuthenticationRepository authenticationRepository;

	@Autowired
	private addonpackageRepository addonpackageRepository;

	@Autowired
	private ChannelRepository channelRepository;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private UsernamePassword namecheck;
	@Autowired
	private RoleRepository roleRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private AddressProofTypeMstRepository addressproofRepository;

	@Autowired
	private IdProofTypeMstRepository idproofRepository;

	@Autowired
	private UserRoleRepository userroleRepository;
	
	@Autowired
	private LoginRepository loginRepository;
	DecimalFormat df2 = new DecimalFormat(".##");
	DecimalFormat df3 = new DecimalFormat(".###");

	private Logger logger = LoggerFactory.getLogger(SubscriberServiceImpl.class);

	@Override
	public ResponseEntity<?> createSubscriber(SubscriberCreateRequest subscriber) {
		Boolean result = false;
		try {
			if (subscriber.getCustomername() == null || subscriber.getCustomername().isEmpty()
					|| subscriber.getCustomernamelast().isEmpty() || subscriber.getCustomernamelast() == null
					|| subscriber.getFathername() == null || subscriber.getFathername().isEmpty()
					|| subscriber.getDateofbirth() == null || subscriber.getDateofbirth().equals("")
					|| subscriber.getEmail() == null || subscriber.getEmail().isEmpty()
					|| subscriber.getAddress() == null || subscriber.getAddress().isEmpty()
					|| subscriber.getInstalladdress() == null || subscriber.getInstalladdress().isEmpty()
					|| subscriber.getMobileno() == null || subscriber.getMobileno().isEmpty()
					|| subscriber.getIdproof() == null || subscriber.getIdproof().isEmpty()
					|| subscriber.getIdprooftypeid() == 0 || subscriber.getAddressprooftypeid() == 0
					|| subscriber.getAddressproof() == null || subscriber.getAddressproof().isEmpty()
//					|| subscriber.getCasformid() == null || subscriber.getCasformid().isEmpty()
					|| subscriber.getAreaid() == 0 || subscriber.getOperatorid() == 0 || subscriber.getStreetid() == 0
					|| subscriber.getFormsubmissiondate() == null || subscriber.getFormsubmissiondate().equals("")) {

				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));

			} else {

//				String aproofname=addressproofRepository.getAddressProofMasterById(subscriber.getAddressprooftypeid()).getAddressname();
//				String idproofname=idprooftypemstRepository.getIdProofTypeById(subscriber.getIdprooftypeid()).getProofname();
//				
//				if(!checkProofs(aproofname, subscriber.getAddressproof()))
//				{
//					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//							.body(new MessageResponse("Please check Address proof number not matched"));
//				}
//				if(!checkProofs(idproofname, subscriber.getIdproof()))
//				{
//					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//							.body(new MessageResponse("Please check Id proof number not matched"));
//				}

				IsactiveService is = new IsactiveService();

				int ecount = subscribermstRepository.getCountByEmail(subscriber.getEmail());
				if (subscriber.getEmail() == null || subscriber.getEmail().equals("null")) {
					ecount = 0;
					String email = generateemail(subscriber.getCustomername(), subscriber.getCustomernamelast(),
							"gmail.com");
					System.out.println("email:" + email);
					subscriber.setEmail(email);
				}
				int mcount = subscribermstRepository.getCountByMobile(subscriber.getMobileno());
				int addressproof = subscribermstRepository.getCountByAddressProof(subscriber.getAddressproof());
				int idproof = subscribermstRepository.getCountByIdProof(subscriber.getIdproof());
				int uemailcount = userRepository.existsByEmail(subscriber.getEmail()) ? 1 : 0;
				if (uemailcount == 1) {
					String email = generateemail(subscriber.getCustomername(), subscriber.getCustomernamelast(),
							"gmail.com");
					System.out.println("email:" + email);
					subscriber.setEmail(email);
				}
//				if (subscriber.getCasformid().equals("null") || subscriber.getCasformid().isEmpty()) {
//
//					subscriber.setCasformid(String.valueOf(subscribermstRepository.getMaxSubId() + 1));
//				}

				String casformid = "";
				System.out.println("casformidbefore:" + subscriber.getCasformid());
				if (subscriber.getCasformid() == null || subscriber.getCasformid().equals("null")
						|| subscriber.getCasformid().isEmpty()) {
					casformid = generateCasformid();
					System.out.println("casformid:" + casformid);
					subscriber.setCasformid(casformid);

				}
				int casformcount = subscribermstRepository.getCountByCasform(subscriber.getCasformid());
				ecount = subscribermstRepository.getCountByEmail(subscriber.getEmail());
				System.out.println("ecount:" + ecount + "mcount:" + mcount + "addproof" + addressproof + "idproof"
						+ idproof + "casformcount" + casformcount);

				checkConditions(mcount, ecount, addressproof, idproof, casformcount);

				if (ecount != 1 && mcount != 1 && addressproof != 1 && idproof != 1 && casformcount != 1) {

					String dob = Dateformat.formatdatetoymd(subscriber.getDateofbirth());

					SubscriberMst sub = new SubscriberMst(subscriber.getCasformid(), subscriber.getCustomername(),
							subscriber.getCustomernamelast(), subscriber.getFathername(), dob, subscriber.getAreaid(),
							subscriber.getStreetid(), subscriber.getAddress(), subscriber.getMobileno(),
							subscriber.getIdproof(), subscriber.getIdprooftypeid(), subscriber.getAddressprooftypeid(),
							Dateformat.getcurrentdatetime(), is.initial_double_value, is.initial_integer_value,
							is.false_isdelete, is.true_isactive, subscriber.getAddressproof(),
							subscriber.getInstalladdress(), subscriber.getLandlineno(), subscriber.getEmail(),
							subscriber.getOperatorid(), subscriber.getFormsubmissiondate(), is.initial_double_value);
					subscribermstRepository.save(sub);

					if (subscriber != null) {
						int subid = subscribermstRepository.getMaxSubId();
						String userid = String.valueOf(subscriber.getOperatorid()).concat(String.valueOf(subid));
						String password = generatePassword();
						subscribermstRepository.updateUsernamePassword(userid, password, subid);

						User u = new User();
						u.setUsername(userid);
						u.setPassword(passwordEncoder.encode(password));
						u.setEmail(subscriber.getEmail());
						u.setCreateddate(Dateformat.getcurrentdatetime());
						u.setIsactive(is.true_isactive);
						u.setCreatedby(subscriber.getUsername());
						userRepository.save(u);

						Long maxid = userRepository.getMaxUserId();
						int roleid = roleRepository.getRoleidByRoleName(namecheck.rolename5);

						UserRole ur = new UserRole();
						ur.setUser_id(maxid);
						ur.setRole_id(roleid);
						userroleRepository.save(ur);

						result = true;

					} else {

						result = false;
					}
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Please check your input"));
				}

			}

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
			return ResponseEntity.badRequest().body(new MessageResponse(e.getMessage()));
		}
		if (result) {
			return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Subscriber Created Successfully"));

		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new MessageResponse("Subscriber Creation Failed"));

		}
	}

	public boolean checkProofs(String type, String proof) {
		boolean result = false;
		try {

			switch (type.toUpperCase()) {
			case "RATION CARD":
				result = isValidRationCard(proof);
				break;

			case "VOTER ID":
				result = isValidVoterID(proof);
				break;

			case "AADHAAR CARD":
				result = isValidAadhaar(proof);
				break;

			case "DRIVING LICENSE":
				result = isValidDrivingLicense(proof);
				break;

			default:
				result = true;
				break;
			}

		} catch (Exception e) {
			System.out.println("Exception in check proofs:" + e.getMessage());
		}
		return result;
	}

	public static boolean isValidAadhaar(String aadhaarNumber) {// 12 digits
		final String AADHAAR_PATTERN = "^[0-9]{12}$";
		if (aadhaarNumber == null) {
			return false;
		}
		return Pattern.matches(AADHAAR_PATTERN, aadhaarNumber);
	}

	public static boolean isValidRationCard(String rationCardNumber) {// 12 digits
		final String RATION_CARD_PATTERN = "^[A-Z]{2}[0-9]{4}[A-Z]{2}[0-9]{4}$";
		return Pattern.matches(RATION_CARD_PATTERN, rationCardNumber);
	}

	public static boolean isValidVoterID(String voterID) {// 10 digits
		final String VOTER_ID_PATTERN = "^[A-Z]{3}[0-9]{7}$";
		return Pattern.matches(VOTER_ID_PATTERN, voterID);
	}

	public static boolean isValidDrivingLicense(String drivingLicense) {// 10
		final String DRIVING_LICENSE_PATTERN = "^[A-Z]{2}[0-9]{2}[A-Z]{2}[0-9]{4}$";
		return Pattern.matches(DRIVING_LICENSE_PATTERN, drivingLicense);
	}

	public static boolean isValidAddressProof(String addressproof) {
		final String Address_proof_PATTERN = "^[A-Z0-9]{10,20}$";// eb bill
		return Pattern.matches(Address_proof_PATTERN, addressproof);
	}

	private static String generatePassword() {

		String number = "0123456789abcdefABCDEF";
		int length = 6;
		Random random = new Random();
		char[] ch = new char[length];
		for (int i = 0; i < length; i++) {
			ch[i] = number.charAt(random.nextInt(number.length()));
		}
		return String.valueOf(ch);

	}

	private static String generateCasformid() {
		String num = "0214357642";
		int length = 8;
		Random random = new Random();
		char[] ch = new char[length];
		for (int i = 0; i < length; i++) {
			ch[i] = num.charAt(random.nextInt(num.length()));
		}
		System.out.println("ch" + String.valueOf(ch));
		return String.valueOf(ch);

	}

	private static String generateemail(String firstname, String lastname, String domain) {
		firstname = firstname.toLowerCase();
		lastname = lastname.toLowerCase();

		// Generate a random number for uniqueness

		String num = "0214357642";
		int length = 4;
		Random random = new Random();
		char[] ch = new char[length];
		for (int i = 0; i < length; i++) {
			ch[i] = num.charAt(random.nextInt(num.length()));
		}
		firstname = firstname.replace(" ", "");

		String email = firstname.trim() + lastname.trim() + String.valueOf(ch) + "@" + domain;
		System.out.println("email*********:" + email);
		// Construct the email

		return email;
	}

	public ResponseEntity<MessageResponse> checkConditions(int mcount, int ecount, int addressproof, int idproof,
			int casformcount) {
		Map<Integer, String> conditions = new HashMap<>();
		conditions.put(mcount, "Mobile Number Already Exists");
		conditions.put(ecount, "Email Id Already Exists");
		conditions.put(addressproof, "Address Proof Number Already Exists");
		conditions.put(idproof, "Id Proof Number Already Exists");
		conditions.put(casformcount, "Cas form Number Already Exists");
//		conditions.put(uemailcount, "Email is already exists in user");

		for (Map.Entry<Integer, String> entry : conditions.entrySet()) {
			if (entry.getKey() == 1) {
				throw new ResourceAlreadyExistsException(entry.getValue());
			}
		}

		return ResponseEntity.ok(new MessageResponse("All checks passed"));
	}

	public class ResourceAlreadyExistsException extends RuntimeException {
		public ResourceAlreadyExistsException(String message) {
			super(message);
		}
	}

	@Override
	public ResponseEntity<?> getsubscriberlist(String role, int status) {
		List<SubscriberMst> list = new ArrayList<>();
		try {
			ProductTypeService pt = new ProductTypeService();
			boolean isreception = role.equals(pt.reception);

			switch (status) {
			case 0:
				if (isreception) {
					list = subscribermstRepository.getNewSubscriberListReception();
				} else {
					System.out.println("role:" + role + "status:" + status);
					list = subscribermstRepository.getNewSubscriberListAll();
					System.out.println("list:" + list.size());
				}
				break;
			case 1:
				if (isreception) {
					list = subscribermstRepository.getActiveSubscriberListReception();

				} else {
					list = subscribermstRepository.getActiveSubscriberListAll();
				}
				break;
			case 2:
				if (isreception) {
					list = subscribermstRepository.getDeactiveSubscriberListReception();

				} else {
					list = subscribermstRepository.getDeactiveSubscriberListAll();
				}
				break;
			case 3:
				if (isreception) {
					list = subscribermstRepository.getSuspendSubscriberListReception();

				} else {
					list = subscribermstRepository.getSuspendSubscriberListAll();
				}
				break;
			case 4:
				if (isreception) {
					list = subscribermstRepository.getBlockSubscriberListReception();

				} else {
					list = subscribermstRepository.getBlockSubscriebrListAll();
				}
				break;
			case 5:

				if (isreception) {
					list = subscribermstRepository.getInactiveSubscriebrListReception();

				} else {
					list = subscribermstRepository.getInactiveSubscriebrListAll();
				}

				break;

			case 6:// all subscriber list

				list = subscribermstRepository.getAllSubscriebrList();
				break;

			default:
				System.out.println("Default block");
				break;

			}

		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Exception:" + e.getMessage());
		}
		if (list.size() > 0) {
			return new ResponseEntity<List<SubscriberMst>>(list, HttpStatus.OK);
		} else {
			System.out.println("list:" + list.size());
			return new ResponseEntity<List<SubscriberMst>>(list, HttpStatus.NO_CONTENT);
		}
	}

	@Override
	public ResponseEntity<?> getexpirysubscriberlist(int operatorid, String fromdate, String todate, int format,
			String role) {

		List<SubscriberDetails> list = new ArrayList<>();
		try {

			boolean isreception = role.equals(pt.reception);
			if (format == is.reportformat) {
				if (operatorid == 0) {
					if (isreception) {
						list = smartcardpackageRepository.getExpirySubscriberListReception(fromdate, todate);
					} else {
						list = smartcardpackageRepository.getExpirySubscriberListAll(fromdate, todate);
					}
				} else {
					if (isreception) {
						list = smartcardpackageRepository.getExpirySubscriberListByOperatorReception(fromdate, todate,
								operatorid);
					} else {
						list = smartcardpackageRepository.getExpirySubscriberListByOperatorAll(fromdate, todate,
								operatorid);
					}

				}

			} else {
				if (operatorid == 0) {
					if (isreception) {
						list = smartcardpackageRepository.getExpirySubscriberListReceptions(fromdate, todate);

					} else {
						list = smartcardpackageRepository.getExpirySubscriberListAlls(fromdate, todate);
					}

				} else {
					if (isreception) {
						list = smartcardpackageRepository.getExpirySubscriberListByOperatorReceptions(fromdate, todate,
								operatorid);

					} else {

						list = smartcardpackageRepository.getExpirySubscriberListByOperatorAlls(fromdate, todate,
								operatorid);
					}
				}

			}

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		if (list.size() > 0) {
			return new ResponseEntity<List<SubscriberDetails>>(list, HttpStatus.OK);
		} else {
			System.out.println("list:" + list.size());
			return new ResponseEntity<List<SubscriberDetails>>(list, HttpStatus.NO_CONTENT);
		}
	}

	@Override
	public ResponseEntity<?> getoperatorlist(String role) {
		Map<String, Integer> map = new LinkedHashMap<>();
		try {
			boolean isreception = false;
			if (role.equals("ROLE_RECEPTION")) {
				isreception = true;
			}

			for (Operator o : isreception ? operatorRepository.getAllFcas() : operatorRepository.getAll()) {
				map.put(o.getOperatorname() + "(" + o.getOperatorid() + ")", o.getOperatorid());
			}

			return ResponseEntity.ok(map);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("An error occurred while fetching operator details: " + e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getarealistbyOperatorid(int operatorid) {
		Map<String, Integer> map = new LinkedHashMap<>();
		try {

			for (AreaMst o : areamstRepository.getAllByOperatorid(operatorid)) {
				map.put(o.getName() + "(" + o.getId() + ")", o.getId());
			}

			return ResponseEntity.ok(map);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("An error occurred while fetching operator details: " + e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getstreetlistbyAreaid(int areaid) {

		Map<String, Integer> map = new LinkedHashMap<>();
		try {

			for (StreetMst o : streetmstRepository.getallByAreaid(areaid)) {
				map.put(o.getName() + "(" + o.getId() + ")", o.getId());
			}

			return ResponseEntity.ok(map);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("An error occurred while fetching operator details: " + e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getIdprooflist() {
		Map<String, Object> responsemap = new HashMap<>();
		try {
			Map<String, Integer> map = new LinkedHashMap<>();
			for (IdProofTypeMst o : idprooftypemstRepository.getAllActiveIdProof()) {
				map.put(o.getProofname() + "(" + o.getId() + ")", o.getId());
			}
			responsemap.put("idprooftypeid", map);

			return ResponseEntity.ok(responsemap);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("An error occurred while fetching operator details: " + e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getAddressprooflist() {
		Map<String, Object> responsemap = new HashMap<>();
		try {
			Map<String, Integer> map = new LinkedHashMap<>();
			for (AddressProofTypeMst o : addressprooftypemstRepository.getAllActiveAddressProof()) {
				map.put(o.getAddressname() + "(" + o.getId() + ")", o.getId());
			}
			responsemap.put("addressprooftypeid", map);

			return ResponseEntity.ok(responsemap);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("An error occurred while fetching operator details: " + e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> BulkSubscriberInsert(MultipartFile file, int operatorid, boolean isinsert, String role) {
		try {
			if (file.isEmpty() || file == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please choose valid file"));
			} else {
				return uploadBulkSubscriber(operatorid, isinsert, file, role);

			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
					new MessageResponse("An error occurred while fetching bulk subscriber insert: " + e.getMessage()));
		}
	}

	public ResponseEntity<?> uploadBulkSubscriber(int opid, boolean isinsert, MultipartFile file, String role) {
		String result = "";
		try {

			String path = "";
			if (file != null) {
				path = "/var/www/html/subscriber_import";
				File dirchecking = new File(path);
				if (!dirchecking.exists()) {
					System.out.println("directory created");
					dirchecking.mkdirs();
				} else {
					System.out.println("Already Created");
				}
				// validate file type
				if (file.getOriginalFilename().endsWith(".xlsx")) {
					if (opid != 0) {
						System.out.println("file.getFileName(): " + file.getName() + ", opid: " + opid + ", opid: "
								+ opid + ", upload: " + isinsert);
						// save file to desired path
						result = upload(file, opid, isinsert, role);

					} else {
						return ResponseEntity.badRequest().body(new MessageResponse("Please select operatorid"));
					}
				} else {
					return ResponseEntity.badRequest().body(new MessageResponse("Please select a valid file"));
				}

			} else {
				return ResponseEntity.badRequest().body(new MessageResponse("Please select a valid file"));
			}

		} catch (Exception e) {
			result = e.getMessage();
			System.out.println("Exception:" + e.getMessage());
		}
		if (result.contains("Success")) {
			return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse(result));
		}

	}

	public String upload(MultipartFile file, int opid, boolean isinsert, String role) {
		String result = "";
		try {
			String fileName = file.getOriginalFilename();
			String uploadDir = "";
			uploadDir = "/var/www/html/subscriber_import";
			String filepath = uploadDir + "/" + fileName;
			saveFile(uploadDir, fileName, file);
			result = readBulkSubscriberData(filepath, opid, isinsert, role);
			System.out.println("upload result:" + result);
		} catch (IOException e) {
			result = e.getMessage();
			System.out.println("Exception:" + e.getMessage());
		}
		return result;
	}

	public static void saveFile(String uploadDir, String fileName, MultipartFile multipartFile) throws IOException {
		Path uploadPath = Paths.get(uploadDir);
		System.out.println("path:" + uploadPath);

		if (!Files.exists(uploadPath)) {
			Files.createDirectories(uploadPath);
		}

		try (InputStream inputStream = multipartFile.getInputStream()) {
			Path filePath = uploadPath.resolve(fileName);
			Files.copy(inputStream, filePath, StandardCopyOption.REPLACE_EXISTING);

			try {
				// must be 9 digit
				String perm = "rwxrwxrwx";// in octal = 777
				Set<PosixFilePermission> permissions = PosixFilePermissions.fromString(perm);

				File filedir = new File(uploadDir);
				Files.setPosixFilePermissions(filedir.toPath(), permissions);

				filedir = new File(uploadDir + "/" + fileName);
				Files.setPosixFilePermissions(filedir.toPath(), permissions);
			} catch (IOException e) {
				// logger.warning("Can't set permission '" + perm + "' to " + dir.getPath());
				e.printStackTrace();
			}

		} catch (IOException ioe) {
			throw new IOException("Could not save  file: " + fileName, ioe);
		}
	}

	public String readBulkSubscriberData(String filepath, int opid, boolean isinsert, String role) {
		String result = "";
		try (InputStream inputStream = new FileInputStream(filepath);
				Workbook workbook = WorkbookFactory.create(inputStream)) {

			Sheet sheet = workbook.getSheetAt(0);
			System.out.println("filepath" + filepath);
			result = processRowsForBulkSubscriber(sheet, opid, isinsert, role);
			System.out.println("process:" + result);

		} catch (IOException e) {
			result = "IO Exception: " + e.getMessage();
			System.err.println("IOException: " + e.getMessage());
		} catch (Exception e) {
			result = "Exception: " + e.getMessage();
			System.err.println("Exception: " + e.getMessage());
		}

		return result;
	}

	private String processRowsForBulkSubscriber(Sheet sheet, int opid, boolean isinsert, String role) {
		String result = "";
		List<String> smartcardList = new ArrayList<>();
		List<SubscriberMst> subscriber_list = new ArrayList<>();
		// Fetch MSO details
		MsoMaster mm = c.getMsoMaster();
		String msoid = mm.getMsoUserid();
		String password = mm.getMsoMasterPassword();
		for (int j = 1; j < sheet.getPhysicalNumberOfRows(); j++) {
			try {
				Row row = sheet.getRow(j);
				DataFormatter dataFormatter = new DataFormatter();
				String casformid = "";
				String f_name = "";
				String l_name = "";
				String Father_name = "";
				String date_of_birth = "1998-03-09";// row.getCell(4).getStringCellValue().trim();
				String area_name = "";
				String street_name = "";
				String address = "";
				String address_proof_no = "";
				String mobileno = "";
				String mailid = "nomail@gmail.com";
				String smartcard = "";
				String box_id = "";

				// MANDATORY
				try {

					if (row.getCell(0) != null) {
						switch (row.getCell(0).getCellType()) {
						case STRING:
							casformid = row.getCell(0).getStringCellValue().trim();
							break;
						case NUMERIC:
							casformid = String.valueOf((long) row.getCell(0).getNumericCellValue());
							break;
						default:
							break;
						}
					}
					System.out.println("mobileno numeric8******8:" + row.getCell(9));
					org.apache.poi.ss.usermodel.Cell cell = row.getCell(9); // Get the cell from column 10 (index 9)
					if (cell != null) {
						switch (cell.getCellType()) {
						case STRING:
							String cellValue = cell.getStringCellValue().trim();
							if (!cellValue.isEmpty() && !cellValue.equalsIgnoreCase("null")) {
								mobileno = cellValue;
							}
							System.out.println("mobileno: " + mobileno);
							break;

						case NUMERIC:

							mobileno = String.valueOf((long) cell.getNumericCellValue());
							System.out.println("mobileno numeric: " + mobileno);
							break;

						default:
							System.out.println("Unknown cell type");
							break;
						}
					} else {
						System.out.println("Cell is null");
					}

					if (mobileno.length() != 10) {
						mobileno = "";
					}
					f_name = row.getCell(1).getStringCellValue().trim();
					address = row.getCell(7).getStringCellValue().trim();
				} catch (Exception e) {
					System.out.println("cellvalue:" + row.getCell(9));
					System.out.println("Exception in get mobileno and caform:" + e.getMessage());
				}
				// NON_MANDATORY
				try {
					if (row.getCell(2) != null) {
						l_name = row.getCell(2).getStringCellValue().trim();
					}
				} catch (Exception e) {
				} finally {
				}
				try {
					if (row.getCell(3) != null) {
						Father_name = row.getCell(3).getStringCellValue().trim();
					}
				} catch (Exception e) {
				} finally {
				}
				try {
					if (row.getCell(5) != null) {
						area_name = row.getCell(5).getStringCellValue().trim();
					}
					if (row.getCell(6) != null) {
						street_name = row.getCell(6).getStringCellValue().trim();
					}
				} catch (Exception e) {
				} finally {
				}
				int address_proof_type = 0;
				try {
					if (row.getCell(8) != null) {
						address_proof_no = String.valueOf((long) row.getCell(8).getNumericCellValue());
					}
					if (address_proof_no.length() == 12) {
						address_proof_type = is.addressproofno;// 5
					} else {
						address_proof_type = is.addressproofdefault;// 2
						address_proof_no = is.initial_value;// 0
					}
				} catch (Exception e) {
					address_proof_type = is.addressproofdefault;// 2
					address_proof_no = is.initial_value;// 0
				} finally {

				}
				if (isinsert) {
					try {

						if (row.getCell(12) != null) {
							switch (row.getCell(12).getCellType()) {
							case STRING:
								smartcard = row.getCell(12).getStringCellValue().trim();
								break;
							case NUMERIC:
								smartcard = String.valueOf((long) row.getCell(12).getNumericCellValue());
								break;
							default:
								break;
							}
						}
						if (row.getCell(13) != null) {
							switch (row.getCell(13).getCellType()) {
							case STRING:
								box_id = row.getCell(13).getStringCellValue().trim();
								break;
							case NUMERIC:
								box_id = String.valueOf((long) row.getCell(13).getNumericCellValue());
								break;
							default:
								break;
							}
						}
					} catch (Exception e) {
					} finally {
					}

					int smartcardlength = smartcard.length();
					System.out.println("smartcard length==:" + smartcardlength);

					smartcard = c.validateSmartcardLength(smartcard);

					System.out.println("smartcard is ----" + smartcard);

					smartcardList.add(smartcard);

					int checkopCount = c.checkisallocatedtoOperator(smartcard);

					if (checkopCount == 1) {
						result = a.operatorSmartcardAllocation(smartcardList, opid, msoid, password,
								is.true_isallocated, is.false_deallocated, is.false_isactive, is.initial_double_value);
					}
					System.out.println("samrtsize:" + smartcardList.size());
					smartcardList = new ArrayList<>();

				}

				int areaid = 0;
				int streetid = 0;
//				int checkmobileno = c.checkMobileno(mobileno);
				System.out.println("CHECK MOBILE NUMBER IS NOT EXIST ");
				System.out.println("CHECK MANDATORY FIELDS ARE AVAILABLE ");
				// CHECK MANDATORY FIELDS ARE AVAILABLE
				System.out.println("casformid " + casformid + "address" + address + "   " + mobileno + "     "
						+ smartcard + "      " + box_id);
				if (!casformid.isEmpty() && !f_name.isEmpty() && !address.isEmpty() && !mobileno.isEmpty()
						&& (isinsert ? (!smartcard.isEmpty() && !box_id.isEmpty()) : true)) {

					SubscriberMst object = new SubscriberMst();
					object.setCasformid(casformid);
					object.setCustomername(f_name);
					object.setCustomernamelast(l_name);
					object.setFathername(Father_name);
					object.setDateofbirth(date_of_birth);
					object.setAreaid(areaid);
					object.setStreetid(streetid);
					object.setOperatorid(opid);
					object.setAddress(address);
					object.setMobileno(mobileno);
					object.setIdprooftypeid(6);
					object.setIdproof(is.initial_value);// 0
					object.setAddressprooftypeid(address_proof_type);
					object.setAddressproof(address_proof_no);
					object.setInstalladdress(address);
					object.setLandlineno(mobileno);
					object.setEmail(mailid);
					object.setAreaname(area_name);
					object.setStreetname(street_name);
					object.setIsinsert(isinsert);// isinert value set islock column
					object.setSmartcard(smartcard);
					object.setBoxid(box_id);
					object.setFormsubmissiondate(Dateformat.getcurrentdatetime());
					object.setRole(role);
					subscriber_list.add(object);

				} else {
					System.out.println("Empty");
				}
				System.out.println("final************");
			} catch (Exception e) {
				result = e.getMessage();
				System.err.println("Exception in row processing: " + e.getMessage());
			}
		}

		if (subscriber_list.size() > 0) {
			result = insertBulkSubscriber(subscriber_list, opid, msoid, password);

		} else {
			result = "Already data is inserted";
		}

		System.out.println("bulk subscriber insert:" + result);
		return result;

	}

	public String insertBulkSubscriber(List<SubscriberMst> subscriberlist, int opid, String msoid, String pswd) {
		String result = "";
		// fetch max count
		int maxcount = c.getMaxSubId();
		System.out.println("opid****:" + opid + "maxid:" + maxcount);
		for (SubscriberMst s : subscriberlist) {
			int areaid = 0, streetid = 0;
			String smartcard = s.getSmartcard();
			String box_id = s.getBoxid();
			System.out.println("****areanem:" + s.getAreaname() + "streetname:" + s.getStreetname());
			if (!s.getAreaname().isEmpty() && !s.getStreetname().isEmpty() && s.getAreaname() != null
					&& s.getStreetname() != null) {

				areaid = c.getAreaIdByareanameopid(s.getAreaname(), s.getOperatorid());
				System.out.println("areaid not empty ===" + areaid);
				streetid = c.getStreetIdByStreetnameAreaid(s.getStreetname(), areaid);
				System.out.println("street id not empty ===" + streetid);

			} else {
				System.out.println("opid****:" + s.getOperatorid());
				StreetMst as = c.getOneStreetbyoperatorid(s.getOperatorid());
				if (as != null) {
					areaid = as.getAreaid();
					streetid = as.getId();
				}

			}
			System.out.println("areaid ---" + areaid);
			System.out.println("streetid ---" + streetid);
			if (areaid == 0 || streetid == 0) {
				areaid = areamstRepository.getAreaId(opid);
				streetid = streetmstRepository.getStreetId(areaid);

			}
			s.setAreaid(areaid);
			s.setStreetid(streetid);
//			String mobileno = s.getMobileno();
			boolean withinsert = s.isIsinsert();// this field for with insert true or false

			if (s.getEmail() == null || s.getEmail().equals("null")) {

				String email = generateemail(s.getCustomername(), s.getCustomernamelast(), "gmail.com");
				System.out.println("email:" + email);
				s.setEmail(email);
			}
			int uemailcount = userRepository.existsByEmail(s.getEmail()) ? 1 : 0;
			if (uemailcount == 1) {
				String email = generateemail(s.getCustomername(), s.getCustomernamelast(), "gmail.com");
				System.out.println("email:" + email);
				s.setEmail(email);
			}
			int ecount = subscribermstRepository.getCountByEmail(s.getEmail());
			int mcount = subscribermstRepository.getCountByMobile(s.getMobileno());
			int addressproof = subscribermstRepository.getCountByAddressProof(s.getAddressproof());
			int idproof = subscribermstRepository.getCountByIdProof(s.getIdproof());
			if (s.getCasformid() == null || s.getCasformid().equals("null") || s.getCasformid().isEmpty()) {
				String casformid = generateCasformid();
				System.out.println("casformid:" + casformid);
				s.setCasformid(casformid);

			}
			int casformcount = subscribermstRepository.getCountByCasform(s.getCasformid());
			if (mcount != 1 && casformcount != 1 && ecount != 1) {
				SubscriberMst sub = new SubscriberMst(s.getCasformid(), s.getCustomername(), s.getCustomernamelast(),
						s.getFathername(), s.getDateofbirth(), s.getAreaid(), s.getStreetid(), s.getAddress(),
						s.getMobileno(), s.getIdproof(), s.getIdprooftypeid(), s.getAddressprooftypeid(),
						Dateformat.getCurrentDatetime(), is.initial_double_value, is.initial_integer_value,
						is.false_isdelete, is.true_isactive, s.getAddressproof(), s.getInstalladdress(),
						s.getLandlineno(), s.getEmail(), s.getOperatorid(), s.getFormsubmissiondate(),
						is.initial_double_value);

				subscribermstRepository.save(sub);// SUBSCRIBER INSERT

				if (sub != null) {
					int subid = c.getMaxSubId();
					String userid = String.valueOf(s.getOperatorid()).concat(String.valueOf(subid));
					String password = generatePassword();
					subscribermstRepository.updateUsernamePassword(userid, password, subid);

					User u = new User();
					u.setUsername(userid);
					u.setPassword(passwordEncoder.encode(password));

					u.setEmail(s.getEmail());
					u.setCreateddate(Dateformat.getcurrentdatetime());
					u.setIsactive(is.true_isactive);
					u.setCreatedby(s.getRole());
					userRepository.save(u);

					Long maxid = userRepository.getMaxUserId();
					int roleid = roleRepository.getRoleidByRoleName(namecheck.rolename5);

					UserRole ur = new UserRole();
					ur.setUser_id(maxid);
					ur.setRole_id(roleid);
					userroleRepository.save(ur);
					System.out.println("withinsert:*****" + withinsert);
					if (withinsert) {

						int checkopCount = c.checkisallocatedtoOperator(smartcard);

						if (checkopCount == 1) {
							result = a.operatorSmartcardAllocationViasub(smartcard, box_id, s.getOperatorid(), msoid,
									pswd, is.true_isallocated, is.false_deallocated);
						}
//						int sub_id = c.getSubIdByMobileno(mobileno);

						if (c.checkisallocatedtosub(smartcard, opid)) {
							SubscriberMst subscriber = subscribermstRepository.getSubById(subid);

							result = a.insert_smartcard(smartcard, box_id, s.getOperatorid(), subid,
									is.true_isallocated, is.false_deallocated, msoid, pswd, subscriber, is.pin,
									is.isblock);
							System.out.println(smartcard + " - Smartcard inserted ::: " + result);
						}
					}
				}

			}

		}
		// check count for file data insertion
		int newcount = c.getMaxSubId();
		System.out.println("opid****:" + opid + "newcount:" + newcount);
		result = newcount > maxcount ? "File is Uploaded Successfully" : "File Uploaded Failed";
		System.out.println("Bulk insert" + result);
		return result;
	}

	@Override
	public ResponseEntity<?> getPackagePlanList() {
		Map<String, Integer> responMap = new LinkedHashMap<>();
		try {
			List<PackagePlan> list = packageplanRepository.getActivePackagePlanList();
			if (list.size() > 0) {
				for (PackagePlan p : list) {
					responMap.put(p.getPlanname() + "(" + p.getId() + ")", p.getId());
				}

				return ResponseEntity.ok(responMap);
			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getActiveCasList() {
		Map<String, Integer> responseMap = new LinkedHashMap<>();
		try {
			List<CasMaster> list = casmasterRepository.findallisactive();
			if (list.size() > 0) {
				for (CasMaster c : list) {
					responseMap.put(c.getCasname() + "(" + c.getId() + ")", c.getId());
				}

				return ResponseEntity.ok(responseMap);
			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getSubDetailsBySubId(int subid) {
		SubscriberMst subdetails = new SubscriberMst();
		try {
			if (subid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Given subscriber is not found"));
			}

			subdetails = subscribermstRepository.getSubscriberDetails(subid);
			if (subdetails == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Given subscriber details not available"));
			}
			return ResponseEntity.ok(subdetails);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getSmartcardListBySubId(int subid) {
		List<SmartcardDTO> list = new ArrayList<>();
		try {
			if (subid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Given subscriber is not found"));

			}
			list = c.getSmartcardListBySubid(subid);

			List<String> smartcardlist = c.getPairdSmartcardOrBoxidlist(pt.unpairsmartcard);// type 1 for smartcard pair
																							// list

			List<String> boxidlist = c.getPairdSmartcardOrBoxidlist(pt.unpairboxid);// type 2 for boxid pair list
			pairhistoryRepository.getBoxidList();
			if (list.isEmpty() || smartcardlist.isEmpty() || boxidlist.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
			}
			return ResponseEntity.ok(boxidlist);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getSearchDetails(String searchname, String role) {

		if (searchname == null || searchname.trim().isEmpty()) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new MessageResponse("Invalid input: searchname is required"));
		}

		List<SubscriberAccountsDTO> list;
		boolean isReception = role.equals(pt.reception);

		try {

			System.out.println("searchname:" + searchname);
			if (isReception) {
				list = subscriberaccountsRepository.getSearchDetailsForAll1("%" + searchname + "%");
			} else {
				list = subscriberaccountsRepository.getSearchDetailsForReception1("%" + searchname + "%");
			}

			if (list.isEmpty()) {

				if (isReception) {
					list = subscriberaccountsRepository.getSearchDetailsForReception("%" + searchname + "%");// showing
																												// all
																												// data
																												// and
																												// fcas
																												// data
				} else {
					// Call the appropriate repository method based on the role
					// Assuming there's a different method for non-reception roles
					list = subscriberaccountsRepository.getSearchDetailsForAll("%" + searchname + "%");// not showing
																										// fcas
																										// data
				}

			}
			if (list.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content found"));
			}

			Map<String, String> responseMap = new HashMap<>();
			for (SubscriberAccountsDTO sub : list) {
				String key = String.format("%s**%s**%s**%s**%s", sub.getSmartcard(), sub.getBoxid(), sub.getCusname(),
						sub.getMobile(), sub.getCasformid());
				String value = String.format("%s**%s", sub.getSmartcard(), sub.getBoxid());
				responseMap.put(key, value);
			}

			return ResponseEntity.ok(responseMap);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getQuickOperationDetailsBySearchName(String searchname, String role) {
		Map<String, Object> responseMap = new HashMap<>();
		try {

//			boolean isReception = role.equals(pt.reception);
			// Split searchname
			System.out.println("searchname:" + searchname);
			String[] searchdetail = searchname.split("\\*\\*");
			if (searchdetail.length < 2) {
				return ResponseEntity.badRequest().body(new MessageResponse("Invalid searchname format"));
			}

			String smartcard = searchdetail[0];
			String boxid = searchdetail[1];
			int subid = 0;
			System.out.println("smartcard" + smartcard + "boxid" + boxid);
			if (smartcard.equalsIgnoreCase("null") || smartcard.equalsIgnoreCase(null) || smartcard == null) {
				System.out.println("11111111111111111");
				subid = c.getSubIdByBoxid(boxid);
				System.out.println("sub--" + subid);
				responseMap = showQuieckoperationdetails(boxid, subid, role);

			} else {
				subid = c.getSubIdBySmartcard(smartcard);
				responseMap = showQuieckoperationdetails(smartcard, subid, role);
			}
			if (responseMap.isEmpty()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("No data Available"));
			} else {
				return ResponseEntity.ok(responseMap);
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	private Map<String, Object> showQuieckoperationdetails(String smartcard, int subid, String role) {

		Map<String, Object> responseMap = new HashMap<>();

		try {
			// check the given input is smartcard or boxid,common name used smartcard
			int type = 0;
			int scount = c.getCountBySmartcard(smartcard);
			int bcount = c.getCountByBoxId(smartcard);
			if (scount == 1) {
				type = 1;

			}
			if (bcount == 1) {
				type = 2;
			}

			if (type == 2) {
				if (!subscriberaccountsRepository.checkIsblockBoxId(smartcard)) {
					responseMap = ShowBoxDetails(smartcard, subid, role);
				}

			} else {
				if (!subscriberaccountsRepository.checkIsblockSmartcard(smartcard)) {
					System.out.println("smartcard:" + smartcard);
					responseMap = ShowSmartcardDetails(smartcard, subid, role);
				} else {
					responseMap = ShowBlockSmartcardDetails(smartcard, subid, role);
				}

			}

		} catch (Exception e) {
			System.out.println("Exception in get show quick operation in subsciber service impl" + e.getMessage());
		}
		return responseMap;

	}

	private Map<String, Object> ShowSmartcardDetails(String smartcard, int subid, String role) {
		Map<String, Object> responseMap = new HashMap<>();

		try {
			System.out.println("smartcard search start:**********************" + subid);
			List<SmartcardDTO> smartcardList = c.getSmartcardListBySubid(subid);

			List<String> pairsmartcardlist = c.getPairdSmartcardOrBoxidlist(pt.unpairsmartcard);// type 1 is smartcard
																								// pair list

			List<String> pairboxidlist = c.getPairdSmartcardOrBoxidlist(pt.unpairboxid);// type 2 is boxid pair list

			boolean isEmi = smartcardalloctionRepository.checkEmibySmartcard(smartcard);
			SubscriberAccounts subdetails = c.getSubAccountsDetailsBySmartcard(smartcard);
			System.out.println("status:" + subdetails.getStatus());

			System.out.println("smartcardlistsize:" + smartcardList.size());
			if (subdetails != null) {

				// check isemi
				if (isEmi) {

					String expiryDate = c.getExpiryByRechargeLogSmartcard(smartcard);
					System.out.println("expiryDate:" + expiryDate);
					java.util.Date currentDate = new java.util.Date();

					SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
					String check_date = dateFormat.format(currentDate);
					int status = c.getStatusBySmartcard(smartcard);

					if (status == 0) {
						c.updateEmiStatus(smartcard, is.true_isactive);// true isactive means emi status is ture

					} else {

						if (expiryDate != null && !expiryDate.equals("")) {

							if (expiryDate.compareTo(check_date) > 0) {
								c.updateEmiStatus(smartcard, is.true_isactive);// true isactive means emi status is ture

							}

						} else {
							c.updateEmiStatus(smartcard, is.false_isactive);// false isactive means emi status is
																			// false
						}
					}
				}
				int userAgent = c.getUseragentByRole(role);
				System.out.println("useragent:" + userAgent);
				SmartcardDetails smartDet = new SmartcardDetails();
				// getting smartcard recharge information
				smartcardRecharge smartInfo = c.getSmartcardInfo(smartcard, userAgent);
				System.out.println("smartInfo**:" + smartInfo);
				SmartcardPackage sp = c.getSmartcardPackage(smartcard);
				double sum_lco_amount = 0.00;
				PackageMaster packObj = new PackageMaster();
				// getting smartcard package information

//				System.out.println("packobje:" + packDateObj);
//				System.out.println("subid:" + packDateObj.getLogdate()+"updateddate:"+packDateObj.getUpdateddate());
				smartcardRecharge sm = c.getSmartcardInfo(smartcard, userAgent);
				SubscriberMst sub = c.getSubscriberMstDetailsbySubId(subid);
				System.out.println("sub:" + sub);
				String boxid = subscriberaccountsRepository.getBySmartcard(smartcard).getBoxid();

				int smartcount = c.getCountBySmartcard(smartcard);
				int boxcount = c.getCountByBoxId(boxid);

				System.out.println("smartcount**********:" + smartcount + "boxcount:" + boxcount);
				String smarts = subdetails.getSmartcard();

				if (smartInfo.getNewBase() == null || smartInfo.getNewExpiryDate() == null) {
					smartInfo.setNewBase(0);
					smartInfo.setNewExpiryDate(Dateformat.getCurrentDatetime());
				}

				int base = smartInfo.getNewBase();
				System.out.println("base:" + base);
				smartDet.setNewpackageid(smartInfo.getNewBase());

				boolean baseplan = false;
				int days = c.getRemainingCardDays(smartcard);
				String productlist = "0";

				if (base == 0) {
					baseplan = false;
					productlist = c.GetCardoldChannellist(smartcard);
				} else {
					baseplan = true;
					productlist = c.GetCardCurrentChannellist(smartcard, userAgent);

				}
				List<PackageMasterDTO> managepacklist_notexp = c.getProductSubscriptionDetails(productlist, days);

				List<SmartcardPackage> cancel_product = new ArrayList<>();

				boolean expired = !c.is_not_expired(smartInfo.getNewExpiryDate());
				sum_lco_amount = !expired ? Double.valueOf(df2.format(sum_lco_amount)) : sum_lco_amount;
				baseplan = !expired ? false : true;
				cancel_product = !expired ? cancel_product : new ArrayList<>();

				int castype = subdetails.getCastype();
				boolean castypedis = false;

				MessageHistory msg = c.getLastForceMessageBySmartcard(smartcard);
				SubscriberPvrInfo pvrinfo = c.getpvrinfo(smartcard);

				boolean pvr = false;
				if (pvrinfo != null) {
					pvr = pvrinfo.isPvrsupport();
					subdetails.setPvrstatus(pvr);
				}

				String pvrdisplay = "";
				if (pvr) {

					pvrdisplay = "Enable";
				} else {

					pvrdisplay = "Disable";
				}

				SubscriberAccounts dummydetails = c.getDummyareaDetailsBySmartcard(smartcard);
				System.out.println("dummydetails:" + dummydetails); // set the value

				QuickOperationDetails qc = new QuickOperationDetails();
				if (smarts.contains("null")) {
					qc.setSmartcard("No Smartcard");
				} else {
					qc.setSmartcard(smartcard);
				}
				System.out.println("testingquickoperation1****");
				qc.setCustomername(sub.getCustomername());
				System.out.println("testingquickoperation2****");
				qc.setCasformid(sub.getCasformid());
				qc.setCustomernamelast(sub.getCustomernamelast());
				qc.setFathername(sub.getFathername());
				qc.setDateofbirth(sub.getDateofbirth());

				qc.setMobileno(sub.getMobileno());
				qc.setUsername(sub.getUsername());
				qc.setPassword(sub.getPassword());
				qc.setBalance(sub.getBalance());
				qc.setIslock(sub.isIslock());
				qc.setAddress(sub.getAddress());
				qc.setLandlineno(sub.getLandlineno());
				qc.setEmail(sub.getEmail());
				qc.setIdproof(sub.getIdproof());
				qc.setAreaid(sub.getAreaid());
				qc.setStreetid(sub.getStreetid());
				qc.setFormsubmissiondate(sub.getFormsubmissiondate());
				qc.setVerificationstatus(sub.getVerificationstatus());
				qc.setAddressproof(sub.getAddressproof());
				qc.setAddressprooftypeid(sub.getAddressprooftypeid());
				qc.setIdprooftypeid(sub.getIdprooftypeid());
				qc.setIslivetv(sub.isIslivetv());
				qc.setAreaname(sub.getAreaname());
				qc.setStreetname(sub.getStreetname());
				qc.setOperatorname(sub.getOperatorname());
				qc.setOperatorid(sub.getOperatorid());
				System.out.println("testingquickoperation****");
				qc.setOpbalance(c.getOperatorBalance(sub.getOperatorid()));
				qc.setAddressproofname(sub.getProoftypename());
				qc.setIdproofname(sub.getAddresstypename());
				System.out.println("testingquickoperation****1");
				qc.setInstalladdress(sub.getInstalladdress());
				if (dummydetails != null) {
					qc.setIscollected(dummydetails.isIscollected());
					qc.setDummyarea(dummydetails.getDummyarea());
					qc.setCustomerno(dummydetails.getCustomerno());
				} else {
					qc.setIscollected(false);
					qc.setDummyarea(0);
					qc.setCustomerno(0);
				}
				qc.setCastype(subdetails.getCastype());
				qc.setSubid(sub.getId());
				qc.setOperatorcontact(c.getOperator(sub.getOperatorid()).getContactnumber1());

				PackageMaster pack = c.getPackageMasterByBase(base);
				if (pack != null) {
					qc.setPackageid(pack.getId());
					qc.setSmartpackagename(pack.getProductname());

				} else {
					qc.setPackageid(0);
					qc.setSmartpackagename("0");
				}

				packObj.setId(base);

				int noOfDays = 0;
				PackageDate packDateObj = c.getSmartcardPackData(smartcard);
				System.out.println("packDateObj*****" + packDateObj.getLogdate());
				if (packDateObj != null) {
					noOfDays = Dateformat.get_No_Of_Days(packDateObj.getExpirydate(), Dateformat.getTodayDate());
					qc.setNoofdays(noOfDays);
					qc.setMonthupstr(Dateformat.getmonth1(packDateObj.getMonthup()));
					qc.setMonthexpstr(Dateformat.getmonth1(packDateObj.getMonthexp()));
					System.out.println("lastupdatedate:" + packDateObj.getUpdateddate());
//					 qc.setPackageupdateddate(
//						        (packDateObj.getUpdateddate() == null || packDateObj.getUpdateddate().equals("")) ? packDateObj.getLogdate()
//						        : packDateObj.getUpdateddate()
//						    );
					if (subdetails.getStatus() == 0) {
						qc.setPackageupdateddate("");
					} else {
						qc.setPackageupdateddate(packDateObj.getLogdate());
					}
					qc.setDayup(packDateObj.getDayup());
					qc.setYearup(packDateObj.getYearup());
					qc.setDayexp(packDateObj.getDayexp());
					qc.setYearexp(packDateObj.getYearexp());

				} else {
					System.out.println("latupdatedelse********");
					qc.setNoofdays(0);
					qc.setMonthupstr("0");
					qc.setMonthexpstr("0");
					qc.setPackageupdateddate("-");
					qc.setDayup(0);
					qc.setYearup(0);
					qc.setDayexp(0);
					qc.setYearexp(0);
				}

				qc.setStatus(subdetails.getStatus());
				qc.setBoxid(subdetails.getBoxid());
				qc.setIsboxblock(subdetails.getIsblockbox());

				String product_list = c.getAvailableProductByTypeOperatorid(pt.addontype, sub.getOperatorid());
				System.out.println("availableaddonproductlist:" + product_list + "base:" + base);
				List<PackageMaster> addonlist = packagemasterRepository.getallAddonPackageUI(castype, smartcard, base,
						product_list, pt.basetype, pt.basetype);
				System.out.println("addonlist:" + addonlist.size());
				Integer totaladdon = packagemasterRepository.getTotalAddon(smartcard);
//				int acount = c.getAddonCountBySmartcardStatus(smartcard, pt.activestatus);// active count
//				int dcount = c.getAddonCountBySmartcardStatus(smartcard, pt.expirystatus);// deactive count

				Integer acount = packagemasterRepository.getNotExpiryAddonCount(smartcard);
				Integer dcount = packagemasterRepository.getExpiryAddonCount(smartcard);

				qc.setTcount(totaladdon != null ? totaladdon : 0);// addon total count
				qc.setAcount(acount != null ? acount : 0);// addon active count
				qc.setDcount(dcount != null ? dcount : 0);// addon deactive count
				Integer totalalacarte = packagemasterRepository.getTotalAlacartes(smartcard);
				System.out.println("alacartelist size:" + totalalacarte);
//				List<PackageMasterDTO> expiry_alacartelist = packagemasterRepository
//						.getExpiryAlacartedetailsBySmartcard(smartcard);
				qc.setTotalchannels(totalalacarte != null ? totalalacarte : 0);// alacarte total channels
				Integer alAcount = packagemasterRepository.getTotalAlacarteNotExpiry(smartcard, castype);
				System.out.println("notexpiryalacartecount:" + alAcount);
				Integer alDcount = packagemasterRepository.getTotalAlacarteExpiry(smartcard, castype);
				qc.setAchannels(alAcount != null ? alAcount : 0); // alacartye expiry channels
				qc.setDchannels(alDcount != null ? alDcount : 0);// alacarte not expiry paychannels
				qc.setActivationdate(subdetails.getActivationdate());
//				qc.setPackageupdateddate(packDateObj.getLogdate());
				if (subdetails.getStatus() == 0) {
					qc.setExpirydate("");
				} else {
					qc.setExpirydate(smartInfo.getNewExpiryDate());
				}

				qc.setPinnumber(subdetails.getPin());
				qc.setPvrdisplay(pvrdisplay);
				qc.setPvrsupport(subdetails.isPvrstatus());
				qc.setStatusdisplay(subdetails.getStatusdisplay());
				qc.setBoxstatus(subdetails.getIsblockbox());
				qc.setCardbalance(c.getcardbalance(smartcard, userAgent));
				if (sp != null) {
					qc.setIsrecuring(sp.isIsrecuring());
				} else {
					qc.setIsrecuring(is.false_isactive);
				}
				qc.setBaseplan(baseplan);
				System.out.println("balancebefore");
				qc.setCardbalance(c.getcardbalance(smartcard, userAgent));
				qc.setSumlcoamount(sum_lco_amount);
//				qc.setSuspendstatus(subdetails.getSuspendstate()); /// for int
				Integer bulkstatus = c.getBulkStatus(sub.getOperatorid());
				System.out.println("bulkstatus****:" + bulkstatus);
				if (bulkstatus == 1) {
					qc.setStatusSus(is.true_isactive);
				} else {
					qc.setStatusSus(is.false_isactive);
				}
				qc.setShowPairUnpair(is.false_isactive);
				if (smartcount == 1 && boxcount == 1) {
					System.out.println("showpairunpair********");
					qc.setShowPairUnpair(is.true_isactive);
					System.out.println("showunpairstatus;" + qc.getShowPairUnpair());
					qc.setFirstTimeActivationDisable(1);
				}

				qc.setSuspendstatus(subdetails.getSuspendstate());
				qc.setPackage_status(expired ? "Expired" : "Not Expired");

				if (qc.getPackage_status().equals("Expired") && qc.getStatus() != 0) {
					SmartcardPackage s = smartcardpackageRepository.getBySmartcard(smartcard);
					PackageMaster packs = c.getPackageMasterByBase(s.getPackageid());
					qc.setPackageid(s.getPackageid());
					qc.setSmartpackagename(packs.getProductname());
				}
				if ((castype == pt.abvastype) || (castype == pt.enscurity) || (castype == pt.gocastype)) {
					castypedis = is.true_isactive;// true
					qc.setCastypedisplay(castypedis);
				} else {
					castypedis = is.false_isactive;// false
					qc.setCastypedisplay(castypedis);
				}

				qc.setSmartcardlist(pairsmartcardlist);
				qc.setBoxidlist(pairboxidlist);
				responseMap.put("subscriberdetails", qc);
				responseMap.put("managepacklist_notexp", managepacklist_notexp);
				responseMap.put("smartcardlist", smartcardList);
				responseMap.put("pairedsmartcard", pairsmartcardlist);
				responseMap.put("pairedboxid", pairboxidlist);
				responseMap.put("message", msg);
				responseMap.put("cancelproduct", cancel_product);

			} else {
				responseMap.put("subscriberdetails", "");
				responseMap.put("managepacklist_notexp", "");
				responseMap.put("smartcardlist", "");
				responseMap.put("pairedsmartcard", "");
				responseMap.put("pairedboxid", "");
				responseMap.put("message", "");
				responseMap.put("cancelproduct", "");

			}

		} catch (Exception e) {
			System.out.println(
					"Exception in get quick opertion smartcard details in subsciber service impl:" + e.getMessage());
		}
		return responseMap;
	}

	private Map<String, Object> ShowBoxDetails(String boxid, int subid, String role) {
		Map<String, Object> responseMap = new HashMap<>();
		try {
			System.out.println("searchstartbasedonboxid:*************" + boxid);
			List<SmartcardDTO> smartList = c.getSmartcardListBySubid(subid);
			List<String> smartcardlist = c.getPairdSmartcardOrBoxidlist(pt.unpairsmartcard);// type 1 is smartcard pair
																							// list

			List<String> boxidlist = c.getPairdSmartcardOrBoxidlist(pt.unpairboxid);// type 2 is boxid pair list
			QuickOperationDetails qc = new QuickOperationDetails();

			SubscriberMst sub = c.getSubscriberMstDetailsbySubId(subid);
			SubscriberAccounts subdetails = c.getSubAccountsDetailsByBoxid(boxid);

			int smartcount = subdetails != null ? c.getCountBySmartcard(subdetails.getSmartcard())
					: c.getCountBySmartcard(boxid);
			int boxcount = c.getCountByBoxId(boxid);
			System.out.println("smartcount***:" + smartcount + "boxcount:" + boxcount);
			qc.setShowPairUnpair(is.false_isactive);// false isactive means false for show pair and unpari
			if (smartcount == 1 && boxcount == 1) {
				System.out.println("smartcount**111*:" + smartcount + "boxcount:" + boxcount);
				qc.setFirstTimeActivationDisable(1);
				qc.setShowPairUnpair(is.true_isactive);// true isactive means ture for show pair and unpair
			}
			System.out.println("subdetails****:" + subdetails);
			String smarts = subdetails.getSmartcard();
			System.out.println("smarts****:" + smarts);
			qc.setPinnumber(subdetails.getPin());

			qc.setOpbalance(c.getOperatorBalance(sub.getOperatorid()));

			qc.setStatus(subdetails.getStatus());
			System.out.println("testingbox 0:");
			qc.setStatusdisplay(subdetails.getStatusdisplay());
			int castype = subdetails.getCastype();
			boolean castypedis = false;
			if ((castype == pt.abvastype) || (castype == pt.enscurity) || (castype == pt.gocastype)) {
				castypedis = true;
				qc.setCastypedisplay(castypedis);
			} else {
				castypedis = false;
				qc.setCastypedisplay(castypedis);
			}

			qc.setSuspendstatus(subdetails.getSuspendstate()); // for integer status
			qc.setBoxstatus(subdetails.getIsblockbox());
			qc.setCastype(subdetails.getCastype());
			if (subdetails.getStatus() == 0) {
				qc.setExpirydate("");
			} else {
				qc.setExpirydate(subdetails.getExpirydate());
			}
			qc.setBoxid(subdetails.getBoxid());
			qc.setSmartcardlist(smartcardlist);
			qc.setBoxidlist(boxidlist);

			qc.setActivationdate(subdetails.getActivationdate()); // box activation_date
			System.out.println("testingbox****:");
			if (smarts == null || smarts.equals("null")) {
				System.out.println("smartcardnull****:");
				qc.setSmartcard("No Smartcard");
			} else {
				qc.setSmartcard(subdetails.getSmartcard());
			}
//subscriber details
			qc.setCustomername(sub.getCustomername());
			System.out.println("testingquickoperation2****");
			qc.setCasformid(sub.getCasformid());
			qc.setCustomernamelast(sub.getCustomernamelast());
			qc.setFathername(sub.getFathername());
			qc.setDateofbirth(sub.getDateofbirth());

			qc.setMobileno(sub.getMobileno());
			qc.setUsername(sub.getUsername());
			qc.setPassword(sub.getPassword());
			qc.setBalance(sub.getBalance());
			qc.setIslock(sub.isIslock());
			qc.setAddress(sub.getAddress());
			qc.setLandlineno(sub.getLandlineno());
			qc.setEmail(sub.getEmail());
			qc.setIdproof(sub.getIdproof());
			qc.setAreaid(sub.getAreaid());
			qc.setStreetid(sub.getStreetid());
			qc.setFormsubmissiondate(sub.getFormsubmissiondate());
			qc.setVerificationstatus(sub.getVerificationstatus());
			qc.setAddressproof(sub.getAddressproof());
			qc.setAddressprooftypeid(sub.getAddressprooftypeid());
			qc.setIdprooftypeid(sub.getIdprooftypeid());
			qc.setIslivetv(sub.isIslivetv());
			qc.setAreaname(sub.getAreaname());
			qc.setStreetname(sub.getStreetname());
			qc.setOperatorname(sub.getOperatorname());
			qc.setOperatorid(sub.getOperatorid());
			System.out.println("testingquickoperation****");
			qc.setOpbalance(c.getOperatorBalance(sub.getOperatorid()));
			qc.setAddressproofname(sub.getProoftypename());
			qc.setIdproofname(sub.getAddresstypename());
			System.out.println("testingquickoperation****1");
			qc.setInstalladdress(sub.getInstalladdress());

//			String product_list = c.getAvailableProductByTypeOperatorid(pt.addontype, sub.getOperatorid());
//			List<PackageMaster> addonlist = packagemasterRepository.getallAddonPackageUI(castype, subdetails.getSmartcard(), base,
//					product_list, pt.basetype, pt.basetype);
//
//			int acount = c.getAddonCountBySmartcardStatus(subdetails.getSmartcard(), pt.activestatus);// active count
//			int dcount = c.getAddonCountBySmartcardStatus(subdetails.getSmartcard(), pt.expirystatus);// deactive count

			System.out.println("testingbox****1:");
			responseMap.put("subscriberdetails", qc);
			responseMap.put("smartdetail", qc);
			responseMap.put("pairedsmartcard", smartcardlist);
			responseMap.put("pairedboxid", boxidlist);
			responseMap.put("smartcardlist", smartList);
		} catch (Exception e) {
			System.out.println(
					"Exception in get quick opertion boxid details in subsciber service impl" + e.getMessage());
			return responseMap;
		}

		return responseMap;

	}

	private Map<String, Object> ShowBlockSmartcardDetails(String smartcard, int subid, String role) {
		Map<String, Object> responseMap = new HashMap<>();

		try {
			// Handle blocked smartcard scenario

			List<PackageMaster> addonpackagelist = new ArrayList<>();
			List<channel> alacartedetails = new ArrayList<>();
			List<channel> expiry_alacartedetils = new ArrayList<>();
			List<PackageMasterDTO> managepacklist_notexp = new ArrayList<>();
			List<String> pairsmartcardlist = new ArrayList<>();
			List<String> pairboxidlist = new ArrayList<>();
			MessageHistory msg = new MessageHistory();
			List<SmartcardDTO> smartcardList = c.getSmartcardListBySubid(subid);
			double sum_lco_amount = 0.00;
			List<SmartcardPackage> cancel_product = new ArrayList<>();

			int userAgent = c.getUseragentByRole(role);
			// getting smartcard recharge information
			smartcardRecharge smartInfo = c.getSmartcardInfo(smartcard, userAgent);

			QuickOperationDetails qc = new QuickOperationDetails();
			SubscriberAccounts subdetails = c.getSubAccountsDetailsBySmartcard(smartcard);
			SubscriberAccounts dummydetails = c.getDummyareaDetailsBySmartcard(smartcard);
			SubscriberMst sub = c.getSubscriberMstDetailsbySubId(subid);
			int base = smartInfo.getNewBase();
			qc.setPackageid(smartInfo.getNewBase());
			PackageMaster pack = c.getPackageMasterByBase(base);
			qc.setCustomername(sub.getCustomername());
			qc.setCasformid(sub.getCasformid());
			qc.setCustomernamelast(sub.getCustomernamelast());
			qc.setFathername(sub.getFathername());
			qc.setDateofbirth(sub.getDateofbirth());
			qc.setMobileno(sub.getMobileno());
			qc.setUsername(sub.getUsername());
			qc.setPassword(sub.getPassword());
			qc.setBalance(sub.getBalance());
			qc.setIslock(sub.isIslock());
			qc.setAddress(sub.getAddress());
			qc.setLandlineno(sub.getLandlineno());
			qc.setEmail(sub.getEmail());
			qc.setIdproof(sub.getIdproof());
			qc.setAreaid(sub.getAreaid());
			qc.setStreetid(sub.getStreetid());
			qc.setFormsubmissiondate(sub.getFormsubmissiondate());
			qc.setVerificationstatus(sub.getVerificationstatus());
			qc.setAddressproof(sub.getAddressproof());
			qc.setAddressprooftypeid(sub.getAddressprooftypeid());
			qc.setIdprooftypeid(sub.getIdprooftypeid());
			qc.setIslivetv(sub.isIslivetv());
			qc.setAreaname(sub.getAreaname());
			qc.setStreetname(sub.getStreetname());
			qc.setOperatorname(sub.getOperatorname());
			qc.setOperatorid(sub.getOperatorid());
			qc.setOpbalance(c.getOperatorBalance(sub.getOperatorid()));
			qc.setAddressproofname(sub.getProoftypename());
			qc.setIdproofname(sub.getAddresstypename());
			qc.setInstalladdress(sub.getInstalladdress());
			if (dummydetails != null) {
				qc.setIscollected(dummydetails.isIscollected());
				qc.setDummyarea(dummydetails.getDummyarea());
				qc.setCustomerno(dummydetails.getCustomerno());
			} else {
				qc.setIscollected(false);
				qc.setDummyarea(0);
				qc.setCustomerno(0);
			}

			qc.setCastype(subdetails.getCastype());
			qc.setSubid(sub.getId());
			qc.setOperatorcontact(c.getOperator(sub.getOperatorid()).getContactnumber1());
			qc.setSmartpackagename(pack.getProductname());
			qc.setExpirydate(smartInfo.getNewExpiryDate());
			qc.setActivationdate(subdetails.getActivationdate()); // box activation_date
			qc.setPackageupdateddate(smartInfo.getLogDate()); // package_last_updated_date
			qc.setPinnumber(subdetails.getPin());
			qc.setBoxid(subdetails.getBoxid());
			qc.setStatus(subdetails.getStatus());
			qc.setStatusdisplay(subdetails.getStatusdisplay());
			qc.setCardbalance(c.getcardbalance(smartcard, userAgent));
			qc.setPackage_status("Expired");
			qc.setBoxstatus(subdetails.getIsblockbox());

			SubscriberPvrInfo pvrinfo = c.getpvrinfo(smartcard);
			boolean pvr = false;
			if (pvrinfo != null) {
				pvr = pvrinfo.isPvrsupport();
			}

			String pvrdisplay = "";
			if (pvr) {
				subdetails.setPvrstatus(pvr);
				pvrdisplay = "Enable";
			} else {
				subdetails.setPvrstatus(pvr);
				pvrdisplay = "Disable";
			}

			qc.setPvrsupport(subdetails.isPvrstatus());
			qc.setStatusdisplay(subdetails.getStatusdisplay());
			qc.setPvrdisplay(pvrdisplay);
			qc.setSuspendstatus(subdetails.getSuspendstate()); /// for int

			qc.setTcount(addonpackagelist.size()); // total addon count
			qc.setAcount(c.getAddonCountBySmartcardStatus(smartcard, pt.activestatus)); // active addon
																						// count
			qc.setDcount(c.getAddonCountBySmartcardStatus(smartcard, pt.expirystatus)); // expiry addon
																						// count
			qc.setTotalchannels(alacartedetails.size() + expiry_alacartedetils.size());// total alacarte
			qc.setAchannels(alacartedetails.size());// fta alacarte expiry count
			qc.setDchannels(expiry_alacartedetils.size());// pay alacarte expiry count
			qc.setSumlcoamount(sum_lco_amount);
			qc.setSmartcardlist(pairsmartcardlist);
			qc.setBoxidlist(pairboxidlist);
			qc.setCardbalance(c.getcardbalance(smartcard, userAgent));
			responseMap.put("subscriberdetails", qc);
			responseMap.put("managepacklist_notexp", managepacklist_notexp);
			responseMap.put("pairedsmartcard", pairsmartcardlist);
			responseMap.put("pairedboxid", pairboxidlist);
			responseMap.put("message", msg);
			responseMap.put("cancelproduct", cancel_product);
			responseMap.put("smartcardlist", smartcardList);

		} catch (Exception e) {
			System.out.println("Exception in block smartcard details in subscriber service impl:" + e.getMessage());
		}
		return responseMap;

	}

	@Override
	public ResponseEntity<?> getQuickOperationDetailsBySmartcard(String smartcard, String role) {
		Map<String, Object> responseMap = new HashMap<>();
		try {
			SubscriberAccounts subdetails = subscriberaccountsRepository.getBySmartcard(smartcard);

			if (subdetails != null) {

				System.out.println("subidinquickoperationdetailsbysmartcard:" + subdetails.getSubid());

				responseMap = showQuieckoperationdetails(smartcard, subdetails.getSubid(), role);
				return ResponseEntity.ok(responseMap);

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Given smartcard is not available"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));

		}
	}

	@Override
	public ResponseEntity<?> getNewSubscriberDetails(int subid) {
		Map<String, Object> responseMap = new HashMap<>();
		try {
			if (subid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Given subscriber is not found"));
			}

			SubscriberMst subdetails = subscribermstRepository.getSubscriberDetails(subid);
			String opcontact = c.getOperator(subdetails.getOperatorid()).getContactnumber1();
			subdetails.setOperatorcontact(opcontact);

			List<SmartcardDTO> list = c.getSmartcardListBySubid(subid);

			responseMap.put("subscriberdetails", subdetails);
			responseMap.put("smartcardlist", list);
//			responseMap.put("opcontact", opcontact);
			return ResponseEntity.ok(responseMap);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> UpdateSubscriberDetails(SubscriberEditRequest subreq) {
		try {

			if (subreq.getCustomername() == null || subreq.getCustomerlastname() == null || subreq.getId() == null
					|| subreq.getId() == 0 || subreq.getAddress() == null || subreq.getAddressproof() == null
					|| subreq.getIdproof() == null || subreq.getAddressprooftypeid() == null
					|| subreq.getIdprooftypeid() == null || subreq.getDateofbirth() == null
					|| subreq.getLandlineno() == null || subreq.getFathername() == null || subreq.getMobileno() == null
					|| subreq.getInstalladdress() == null || subreq.getEmail() == null || subreq.getIdprooftypeid() == 0
					|| subreq.getAddressprooftypeid() == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

			// Retrieve the subscriber by ID
			SubscriberMst sub = subscribermstRepository.findById(subreq.getId())
					.orElseThrow(() -> new RuntimeException("Subscriber not found"));

			// Check for duplicate mobile number
			Integer mobileCount = subscribermstRepository.existsByMobileAndIdNot(subreq.getMobileno(), subreq.getId());
			boolean mobileExists = mobileCount > 0;
			if (mobileExists) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Mobile number already exists"));
			}

			// Check for duplicate Casform ID
			Integer casformCount = 0;
			if (subreq.getCasformid() != null) {
				casformCount = subscribermstRepository.existsByCasformIdAndIdNot(subreq.getCasformid(), subreq.getId());
			}
			boolean casformExists = casformCount > 0;
			if (casformExists || subreq.getCasformid() == null || subreq.getCasformid().equals("")) {

				String casform = generateCasformid();
				subreq.setCasformid(casform);

//				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//						.body(new MessageResponse("Casform ID already exists"));
			}

			Integer emailcount = subscribermstRepository.getCountByEmailAndId(subreq.getEmail(), subreq.getId());
			if (emailcount > 0 && emailcount != null) {
				String email = generateemail(subreq.getCustomername(), subreq.getCustomerlastname(), "gmail.com");
				subreq.setEmail(email);
			}
			if (userRepository.existsByEmail(subreq.getEmail())) {
				String email = generateemail(subreq.getCustomername(), subreq.getCustomerlastname(), "gmail.com");
				subreq.setEmail(email);
			}

//			userRepository.findByUsername(sub.getUsername()).ifPresent(user -> {
//				System.out.println("useremailchange:**********");
//				user.setEmail(subreq.getEmail());
//				user.setUpdateddate(Dateformat.getcurrentdatetime());
//				userRepository.save(user);
//			});
			Optional<User> userOptional = userRepository.findByUsername(sub.getUsername());

			if (userOptional.isPresent()) {
				User user = userOptional.get();
				System.out.println("useremailchange:**********");
				user.setEmail(subreq.getEmail());
				user.setUpdateddate(Dateformat.getcurrentdatetime());
				userRepository.save(user);
			} else {
				// Handle the case where the user does not exist
				System.out.println("User not found: " + sub.getUsername());
				User u = new User();
				u.setUsername(sub.getUsername());
				u.setPassword(passwordEncoder.encode(sub.getPassword()));
				u.setEmail(subreq.getEmail());
				u.setCreateddate(Dateformat.getcurrentdatetime());
				u.setIsactive(is.true_isactive);
				u.setCreatedby(subreq.getRole());
				userRepository.save(u);

				Long maxid = userRepository.getMaxUserId();
				int roleid = roleRepository.getRoleidByRoleName(namecheck.rolename5);

				UserRole ur = new UserRole();
				ur.setUser_id(maxid);
				ur.setRole_id(roleid);
				userroleRepository.save(ur);

			}

			// Update subscriber details
			sub.setCustomername(subreq.getCustomername());
			sub.setCustomernamelast(subreq.getCustomerlastname());
			sub.setCasformid(subreq.getCasformid());
			sub.setAddressproof(subreq.getAddressproof());
			sub.setIdproof(subreq.getIdproof());
			sub.setIdprooftypeid(subreq.getIdprooftypeid());
			sub.setAddressprooftypeid(subreq.getAddressprooftypeid());
			sub.setDateofbirth(subreq.getDateofbirth());
			sub.setAddress(subreq.getAddress());
			sub.setLandlineno(subreq.getLandlineno());
			sub.setFathername(subreq.getFathername());
			sub.setMobileno(subreq.getMobileno());
			sub.setInstalladdress(subreq.getInstalladdress());
			sub.setEmail(subreq.getEmail());
			sub.setIslivetv(subreq.getIslivetv());

			// Save updated subscriber
			SubscriberMst updatedSub = subscribermstRepository.save(sub);
			if (updatedSub != null) {
				return ResponseEntity.status(HttpStatus.OK)
						.body(new MessageResponse("Subscriber personal information updated successfully"));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Failed to update subscriber personal information"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));

		}

	}

	@Override
	public ResponseEntity<?> getNotallocatedSmartcardListByOpidAndCastype(int operatorid, int castype) {
		Map<String, Integer> responseMap = new HashMap<>();
		try {
			if (operatorid == 0 || castype == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

			List<SmartcardAllocationDTO> list = smartcardalloctionRepository
					.getAllSmartcardByOperatorCasTypeIsNotAllocated(operatorid, castype);

			if (list.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No data available"));
			}
			for (SmartcardAllocationDTO s : list) {
				responseMap.put(s.getSmartcard(), s.getId());

			}
			return ResponseEntity.ok(responseMap);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getBoxidBySmartcard(String smartcard) {

		Map<String, String> response = new HashMap<>();
		try {
			// Check if smartcard is null or empty
			if (smartcard == null || smartcard.trim().isEmpty()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Smartcard cannot be null or empty"));
			}

			// Retrieve the box ID based on the smartcard
			String boxid = smartcardalloctionRepository.findBySmartcard(smartcard).map(SmartcardAllocation::getBoxid)
					.orElse(null);
			// .map(SmartcardAllocation::getBoxid) // Assuming SmartcardAllocation has
			// getBoxid method
//	                .orElse(null);

			response.put("boxid", boxid);
			if (boxid == null) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new MessageResponse("Smartcard not found"));
			}

			return ResponseEntity.ok(response);

//			PackageDate pack=c.getSmartcardPackData(smartcard);
//			return ResponseEntity.ok(pack);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> addSmartcardToSubscriber(int operatorid, int castype, String smartcard, String boxid,
			int subscriberid) {

		try {
			if (operatorid <= 0 || castype <= 0 || smartcard == null || smartcard.trim().isEmpty() || boxid == null
					|| boxid.trim().isEmpty()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Invalid input parameters"));
			}
			System.out.println("subscriberid:************" + subscriberid);
			// Retrieve MSO master details
			MsoMaster msoMaster = c.getMsoMaster();
			if (msoMaster == null) {
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
						.body(new MessageResponse("MSO Master not found"));
			}
			String msoId = msoMaster.getMsoUserid();
			String password = msoMaster.getMsoMasterPassword();

			// Retrieve subscriber details
			SubscriberMst subscriber = subscribermstRepository.getSubscriberDetails(subscriberid);
			if (subscriber == null) {
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
						.body(new MessageResponse("Subscriber not found"));
			}

			// Call method to insert smartcard
			String result = a.insert_smartcard(smartcard, boxid, operatorid, subscriberid, is.true_isallocated,
					is.false_deallocated, msoId, password, subscriber, is.pin, is.isblock);

			// Check the result and respond accordingly
			if (result.contains("Success")) {
				return ResponseEntity.status(HttpStatus.OK)
						.body(new MessageResponse("Smartcard added successfully***" + smartcard));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> transferLcoToSubscriber(int operatorId, int areaId, int streetId, int subId,
			boolean withSubscription, String role, int retailerid, int type,
			javax.servlet.http.HttpServletRequest httprequest) {
		try {

			System.out.println("withSubscription:" + withSubscription);
			// Validate input parameters
			if (operatorId == 0 || areaId == 0 || streetId == 0 || subId == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Invalid input parameters. Please check your input."));
			}

			// Get subscriber details
			SubscriberMst subDetails = subscribermstRepository.getSubscriberDetails(subId);
			if (subDetails == null) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new MessageResponse("Subscriber not found."));
			}

			int oldOpId = subDetails.getOperatorid();
			int userAgent = c.getUseragentByRole(role);

			// Get MSO master details
			MsoMaster msoMaster = c.getMsoMaster();
			if (msoMaster == null) {
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
						.body(new MessageResponse("MSO Master not found."));
			}
			String msoId = msoMaster.getMsoUserid();
			String password = msoMaster.getMsoMasterPassword();
			String remarks = role + httprequest.getRemoteAddr();
			// Get smartcard list
			List<SubscriberAccounts> smartcardList = subscriberaccountsRepository.getallSmartcardBySubId(subId);
			if (!smartcardList.isEmpty()) {
				String result = "";
				System.out.println("smartcardlistsizse********" + smartcardList.size());
				for (SubscriberAccounts s : smartcardList) {
					int oldsubid = c.getSubscriberAccount(s.getSmartcard()).getSubid();
					String smartcard = s.getSmartcard();
					String intendTo = is.intendto; // Ensure this is defined correctly
					SubscriberInfo subinfo = pm.getSubscriberInfo(smartcard, role, retailerid, type,
							httprequest.getRemoteAddr(), remarks);
					if (smartcardrechargeRepository.checkSmartcardExpiryStatus(smartcard) > 0 && withSubscription) {
						int packid = c.getexistingpackage_id(smartcard);
//						double amount = packagemasterRepository.getCustomerAmount(String.valueOf(packid));
//						smartcardRecharge smartinfo = c.getSmartcardInfo(smartcard, userAgent);
//						double dayperview = smartinfo.getNewDayPerView();
//						int viewableDays = (int) Math.round(amount / dayperview);
						boolean isEmi = c.checkEmiStatus(smartcard);

						result = casapi.cancelSubscription(smartcard, packid, subinfo, userAgent,
								is.lcotransfercancelremarks, retailerid, isEmi);
						if (result.contains("Success")) {
							result = "Ok";// for without subscription
						}

					} else {
						result = "Ok";
					}

					if (result.contains("Ok")) {
						System.out.println("changeapi:************" + oldsubid + "newsubid" + subId);
						result = a.changeLco(smartcard, areaId, streetId, intendTo, operatorId, oldOpId, subId,
								oldsubid, userAgent, msoId, password, subinfo, is.false_isactive);// type false means
																									// update subscriber
																									// mst table for lco
																									// transfer all
																									// smartcard

					}
				}
				if (result.contains("Success")) {
					return ResponseEntity.status(HttpStatus.OK)
							.body(new MessageResponse("LCO transferred successfully."));
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Failed to transfer LCO: " + result));
				}
			} else {
				// Update subscriber and insert history
				System.out.println("testing1" + "operatorid:" + operatorId + "areaid:" + areaId + "streetId" + streetId
						+ "subid:" + subId);
				c.updateSubMstChangeLco(operatorId, areaId, streetId, subId);
				System.out.println("testing2");
				c.insertOperatorUpdateHistory(is.lcotransfersmartcard, oldOpId, operatorId, subId, areaId, streetId,
						subId);
				System.out.println("testing3");

				if (c.updateSmartcardAllocationOpSub(is.lcotransfersmartcard, subId, operatorId, oldOpId)) {
					return ResponseEntity.status(HttpStatus.OK)
							.body(new MessageResponse("LCO transferred successfully."));
				} else {
					return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
							.body(new MessageResponse("Failed to transfer LCO."));
				}
			}
		} catch (Exception e) {
			// Log the exception and return a server error response
			logger.error("Exception in transferLcoToSmartcard: " + e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("An error occurred while transferring LCO: " + e.getMessage()));
		}

	}

	public ResponseEntity<?> getNotInOperatorList(int operatorid) {
		Map<String, Integer> responseMap = new LinkedHashMap<>();
		try {
			if (operatorid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}
			responseMap = c.getOperatorlistNotinOpid(operatorid);

			return ResponseEntity.ok(responseMap);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> UpdateLoginDetails(int subid, boolean islock, String password, String username) {
		try {
			if (subid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}
			SubscriberMst sub = subscribermstRepository.getSubscriberDetails(subid);
			sub.setPassword(password);
			sub.setIslock(islock);
			subscribermstRepository.save(sub);

			if (sub != null) {
//if exists user to update password
				if (userRepository.existsByUsername(sub.getUsername())) {

					User ur = userRepository.getLoginDetails(sub.getUsername());

					ur.setPassword(passwordEncoder.encode(password));
					ur.setUpdateddate(Dateformat.getCurrentDatetime());
					userRepository.save(ur);

				} else {

					// if user not exits add the user
					User u = new User();
					u.setUsername(sub.getUsername());
					u.setPassword(passwordEncoder.encode(password));
					String email = "";
					boolean isemaildub = false;
					if (userRepository.existsByEmail(sub.getEmail())) {
						email = generateemail(sub.getCustomername(), sub.getCustomernamelast(), "gmail.com");
						isemaildub = true;
					} else {
						email = sub.getEmail();
					}
					u.setEmail(email);
					u.setCreateddate(Dateformat.getcurrentdatetime());
					u.setIsactive(is.true_isactive);
					u.setCreatedby(username);
					userRepository.save(u);

					if (isemaildub) {
						sub.setEmail(email);
						subscribermstRepository.save(sub);
					}
					Long maxid = userRepository.getMaxUserId();
					int roleid = roleRepository.getRoleidByRoleName(namecheck.rolename5);

					UserRole ur = new UserRole();
					ur.setUser_id(maxid);
					ur.setRole_id(roleid);
					userroleRepository.save(ur);
				}

				return ResponseEntity.status(HttpStatus.OK)
						.body(new MessageResponse("Login details updated successfully"));
			} else {
				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Login details updation Failed"));

			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

//getting base package details
	public ResponseEntity<?> getAllBaselistbyOperatorIdCastypeAndType(int operatorid, int castype, int type,
			String role) {
		Map<String, Integer> responseMap = new LinkedHashMap<>();
		try {
			if (operatorid == 0 || castype == 0 || type == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}
			if (role.equals(pt.admin)) {

				for (PackageMasterDTO p : packagemasterRepository.getBaseListAdminByTypeCastype(type, castype)) {
					responseMap.put(p.getProductname() + "(" + p.getReferenceid() + ")", p.getPackageid());
				}

			} else {

				for (PackageMaster p : c.getallBaseChannelsByCastypeOperatorid(castype, operatorid, type)) {
					responseMap.put(p.getProductname() + "(" + p.getReferenceid() + ")", p.getId());
				}
			}
			if (responseMap.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No data available"));
			}
			return ResponseEntity.ok(responseMap);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getPlanTypeList() {
		Map<String, Integer> responseMap = new LinkedHashMap<>();
		try {
			responseMap = c.getPlanTypeList();
			System.out.println("responsemapres:" + responseMap);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
		return ResponseEntity.ok(responseMap);
	}

	@Override
	public ResponseEntity<?> getFirstTimeActivationConfirmation(int packageid, int plantype, String plan,
			String smartcard, String role, int type, int retailerid, HttpServletRequest httprequest) {
		SubscriberInfo subinfo = new SubscriberInfo();
		try {
			System.out.println("plan:" + plan);
			if (packageid == 0 || plantype == 0 || plan == null || plan.isEmpty()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));

			}

			SubscriberAccounts subdetails = c.getSubAccountsDetailsBySmartcard(smartcard);

			String remarks = role + httprequest.getRemoteAddr();

//			PackageMaster packObj = new PackageMaster();
//			packObj.setId(packageid);

			subinfo = pm.getSubscriberInfoFirsttimeActivation(smartcard, role, retailerid, type,
					httprequest.getRemoteAddr(), remarks, plantype, plan, packageid);

			System.out.println("firsttimeactivationconfirmationexpirydate:" + subinfo.getExpiryDate() + "msoamount:"
					+ subinfo.getMsoAmount());
			// id
			boolean isEmi = c.checkEmiStatus(smartcard);
			System.out.println("isEmi:" + isEmi);
			double emi_amount = 0.0;
			if (isEmi) {
				double emi_amt = 0;

				String EMIAmt = df3.format(c.getPerDayEMIAmt(smartcard) * subinfo.getDays());
				emi_amt = Double.valueOf(EMIAmt);
				emi_amount = subinfo.getMsoAmount() + emi_amt;
				subinfo.setMsoAmount(emi_amount);
			}
			double dayperview = c.getPerdayCustomerAmount(String.valueOf(packageid));
			System.out.println("&&&&&&&&&&&msoamount" + subinfo.getMsoAmount() + "daypervierw" + dayperview);
			boolean result = c.checkOperatorBalanceForUpdation(subinfo.getOpId(), subinfo.getMsoAmount());

			double minimamount = c.getmaster(subdetails.getCastype()).getMinimumRecharge().doubleValue();
			System.out.println("*******msoamount" + subinfo.getMsoAmount() + "daypervierw" + dayperview + "result:"
					+ result + "minimumrecharge:" + minimamount);
			if (dayperview != 0 && result) {
				subinfo.setIsvisible(true);
				return ResponseEntity.ok(subinfo);
			} else if (dayperview == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Day per view invalid"));
			} else if (!result) {
				subinfo.setIsvisible(false);
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Opertor have insufficient balance please recharge"));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please Choose plan atleast Rs." + String.valueOf(minimamount)));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> FirstTimeActivationOfCard(int packageid, int plantype, String plan, String smartcard,
			String role, String username, int billtype, double paidamount, double dueamount, int type, int retailerid,
			HttpServletRequest httprequest) {
		String result = "";
		try {

			SubscriptionActivation sub = new SubscriptionActivation();
			String remarks = role + ":::" + httprequest.getRemoteAddr() + ":::" + username;
			sub.setBilltype(billtype);
			sub.setPaidamt(paidamount);
			sub.setDueamt(dueamount);
			sub.setPackageid(packageid);
			sub.setPlan(plan);
			sub.setPlantype(plantype);
			sub.setSmartcard(smartcard);
			sub.setRole(role);
			sub.setUsername(username);
			sub.setType(type);
			sub.setUseragentremarks(remarks);
			sub.setRetailerid(retailerid);
			List<SubscriptionActivation> list = Collections.singletonList(sub);// this is common for bulk activation so
																				// format to list

			int useragent = c.getUseragentByRole(role);

			List<Integer> packlist = new ArrayList<>();
			AmountCalculationByPlan amounc = c.getAmountCalculationByPlan(plantype, String.valueOf(packageid), plan,
					type, "", smartcard);
			SubscriberInfo subinfo = pm.firsttimeactivation(smartcard, packageid, amounc.getAmount(), useragent,
					retailerid, type, amounc.getViewabledays(), amounc.getDayperview(), httprequest.getRemoteAddr(),
					remarks, packlist, plantype);

			boolean checkbal = c.checkUseragentBalance(useragent, smartcard, packageid, retailerid, subinfo);
			System.out.println("checkbal*************:" + checkbal);
			result = checkbal ? casapi.FirsttimeActivation(list, httprequest.getRemoteAddr()) : "Please Recharge";

			System.out.println("subscriberserviceresult*************:" + result);
			if (result.contains("Success")) {
				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
			} else {
				System.out.println("else*************:" + result);
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));

			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> RefreshSmartcard(String smartcard, String role, Integer retailerid, Integer type,
			HttpServletRequest httprequest) {
		String result = "";

		try {
			if (smartcard == null || role == null || retailerid == null || type == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}
			String remarks = role + ":::" + httprequest.getRemoteAddr();
			result = casapi.Smartcard_Refresh(smartcard, retailerid, type, role, httprequest.getRemoteAddr(), remarks);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
		if (result.contains("Success")) {
			return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
		}

	}

	@Override
	public ResponseEntity<?> DeactivationSmartcard(String smartcard, String role, String username, int type,
			HttpServletRequest httprequest) {
		String result = "";
		try {
			int force_status = 0;
			int userAgent = c.getUseragentByRole(role);
			String remarks = role + httprequest.getRemoteAddr() + ":::" + username;
			result = casapi.deactivation(smartcard, userAgent, remarks, force_status, type, httprequest.getRemoteAddr(),
					remarks);
			if (result.contains("Success")) {
				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> BlockSmartcard(String smartcard, String role, String username, int type, String reason,
			HttpServletRequest httprequest) {
		String result = "";
		try {
			String intend_to = "cardonly";
			int force_status = 10; // Block
			int userAgent = c.getUseragentByRole(role);
			String remarks = httprequest.getRemoteAddr() + ":" + username + ":" + reason;
			String expiry_date = Dateformat.getcurrentdates();
			result = casapi.blockSmartcard(smartcard, intend_to, expiry_date, force_status, remarks, type, userAgent,
					httprequest.getRemoteAddr());
			if (result.contains("Success")) {
				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> CancelSubscriptionSmartcardDetails(String smartcard, String role) {
		Map<String, Object> responseMap = new HashMap<>();

		try {
			int userAgent = c.getUseragentByRole(role);
			smartcardRecharge sr = c.getSmartcardInfo(smartcard, userAgent);
			SubscriberAccounts sa = c.getSubAccountsDetailsBySmartcard(smartcard);
			SubscriberMst sm = c.getSubscriberMstDetailsbySubId(sa.getSubid());
			if (c.is_not_expired(sr.getNewExpiryDate())) {
				String productlist = c.GetCardCurrentChannellist(smartcard, userAgent);
				System.out.println("productlistcurrent:" + productlist);
				int days = c.getRemainingCardDays(smartcard);
				System.out.println("remainingcarddays:" + days);
				if (c.checkIsFullRefund(sm.getOperatorid())) {
					days++;
				}
				System.out.println("afterremainingdays:" + days);
				SmartcardAllocation sl = c.getSmartcardAllocationBySmartcard(smartcard);
				List<PackageInformation> cancelproduct = c.CancelCalculation(days, sa.getCastype(), productlist,
						smartcard);
				List<PackageInformation> removeproductlist = c.RemoveProductListBySmartcard(smartcard, days,
						productlist);
				double sum_lco_amount = 0.00;
				for (PackageInformation cl : cancelproduct) {
					if (cl.getProducttype() == 1) {
						boolean isEmi = c.checkEmiStatus(smartcard);

						if (isEmi) {
							double emi_amt = 0;
							String EMIAmt = df3.format(c.getPerDayEMIAmt(smartcard) * days);
							emi_amt = Double.valueOf(EMIAmt);
							String emi_amount = df3.format(cl.getRefundproductrate() + emi_amt);
							cl.setRefundproductrate(Double.parseDouble(emi_amount));
						}
					}
					System.out.println("refundproductrate***********:" + cl.getRefundproductrate());
					sum_lco_amount += cl.getRefundproductrate();
//					cl.setRefundproductrate(Double.parseDouble(df2.format(cl.getRefundproductrate())));
					System.out.println("sum_lco_amount***********:" + sum_lco_amount);
				}
				System.out.println("sum_lco_amount:" + sum_lco_amount);
				sum_lco_amount = Double.valueOf(df2.format(sum_lco_amount));
				System.out.println("sum_lco_amount****:" + sum_lco_amount);
				responseMap.put("cancelproduct", cancelproduct);
				responseMap.put("removeproduct", removeproductlist);
				responseMap.put("totallcoamount", sum_lco_amount);

				System.out.println("sublcoamount:" + sum_lco_amount);
				return ResponseEntity.ok(responseMap);
			} else {
				responseMap.put("cancelproduct", new ArrayList<>());
				responseMap.put("removeproduct", new ArrayList<>());
				responseMap.put("totallcoamount", 0.00);
				return ResponseEntity.ok(responseMap);
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> CancelSmartcard(String smartcard, String role, String username, int type, int retailerid,
			HttpServletRequest httprequest) {
		String result = "";
		try {
			String remarks = role + ":::" + httprequest.getRemoteAddr() + username;
			int userAgent = c.getUseragentByRole(role);
			int packid = c.getexistingpackage_id(smartcard);
			boolean isEmi = c.checkEmiStatus(smartcard);

			SubscriberInfo subinfo = pm.getSubscriberInfo(smartcard, role, retailerid, type,
					httprequest.getRemoteAddr(), remarks);
			System.out.println("cancel subinfo:" + subinfo);
			System.out.println("cancel remove packageinfo***************:" + subinfo.getRemovePackageInfo());
			System.out.println("cancel subinfo msoincomes:" + subinfo.getMsoIncomes() + "userAgent:" + userAgent);

			result = casapi.cancelSubscription(smartcard, packid, subinfo, userAgent, remarks, retailerid, isEmi);
			System.out.println("cancel result*********:" + result);
			if (result.contains("Success")) {
				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> PinChange(String smartcard, String role, int type, int retailerid, int pinnumber,
			HttpServletRequest httprequest) {
		String result = "";
		try {
			SubscriberAccounts sa = c.getSubAccountsDetailsBySmartcard(smartcard);
			String intendto = is.intendto;
			String remarks = role + ":::" + httprequest.getRemoteAddr();
			result = casapi.pinchange(smartcard, String.valueOf(pinnumber), intendto, sa.getCastype(), sa.getSubid(),
					type, retailerid, role, httprequest.getRemoteAddr(), remarks);
			if (result.contains("Success")) {
				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> PvrChange(String smartcard, String role, int type, int retailerid, boolean pvrstatus,
			HttpServletRequest httprequest) {
		String result = "";
		try {
			String remarks = role + httprequest.getRemoteAddr();
			result = casapi.pvrupdate(smartcard, pvrstatus, role, retailerid, type, httprequest.getRemoteAddr(),
					remarks);
			if (result.contains("Success")) {
				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
			} else {
				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> SendMessage(String smartcard, String role, String duration, String timegap,
			String repeatfor, String message, boolean forcemessage) {
		String result = "";
		try {
			MsoMaster m = c.getMsoMaster();
			String msoid = m.getMsoUserid();
			String pswd = m.getMsoMasterPassword();
			String nooftime = "";
			String time_gap = "";

			if (forcemessage) { // is force true
				nooftime = "0";
				duration = "0";
				time_gap = "0";
			} else {
				nooftime = repeatfor;
				duration = duration;
				time_gap = timegap;
			}
			int intend_to = is.intendtocard;
			int castype = c.getSubAccountsDetailsBySmartcard(smartcard).getCastype();

			result = a.sendOSDBySmartcard(castype, intend_to, smartcard, duration, nooftime, time_gap, "0", "0", "0",
					"0", message, forcemessage, false, false, 0, msoid, pswd);
			if (result.contains("Success")) {
				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> DeleteForceMessage(String smartcard, String role) {
		String result = "";
		try {
			MsoMaster m = c.getMsoMaster();
			String msoid = m.getMsoUserid();
			String pswd = m.getMsoMasterPassword();
			MessageHistory message = c.getLastForceMessageBySmartcard(smartcard);
			String intend_id = "";
			String intend_to = "";
			if (message.getIntendto().contains("mso")) {
				intend_id = "1";
				intend_to = "mso";
				message.setIntendto("1");

			} else if (message.getIntendto().contains("lco")) {
				intend_id = String.valueOf(message.getIntendid());
				intend_to = "lco";
				message.setIntendto("3");
			} else {
				intend_id = message.getIntendid();
				intend_to = "cardonly";
				message.setIntendto("2");
			}

			result = a.stop_force_osd(message.getCastype(), Integer.parseInt(message.getIntendto()), intend_id,
					message.getDuration(), message.getRepeatfor(), message.getTimegap(), message.getFontsize(),
					message.getBgcolor(), message.getFontcolor(), message.getTransparency(), message.getMsgcontent(),
					false, true, false, message.getId(), msoid, pswd);
			if (result.contains("Success")) {
				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> ForceTuning(String smartcard) {
		String result = "";
		try

		{
			MsoMaster m = c.getMsoMaster();
			String msoid = m.getMsoUserid();
			String pswd = m.getMsoMasterPassword();
			String intend_to = "cardonly";
			result = a.forcetuning(smartcard, intend_to, msoid, pswd);
			if (result.contains("Success")) {
				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
//	public ResponseEntity<?> checkLoginCredentials(String userid, String password, int type) {
//
//		try {
//			// Check if the mso userid exists and the password matches
////			Authentication au = authenticationRepository.getByUsernameAndPassword(userid, password, type);
//		Login au=new Login();
//			
//			System.out.println("type:" + type+"userid:"+userid+"password:"+password);
//			switch (type) {
//			case 1:// msoadmin
//				 au=loginRepository.checkusernameAndPassword(userid,password,is.mso);
//				break;
//			case 2:// lcoadmin
//				 au=loginRepository.checkusernameAndPassword(userid,password,is.lco);
//				break;
//			case 3:// inventory
//				 au=loginRepository.checkusernameAndPassword(userid,password,is.inventory);
//				break;
//			case 4:// dashboard
//				au=new Login();
//				break;
//			case 5://inventory upload
//				au=new Login();
//				break;
//			case 6://license extend
//				au=new Login();
//				break;
//			default:
//				break;
//			}
//System.out.println("au:"+au);
//			if (au != null && au.getId()!=0) {
//				System.out.println("type:" + type);
//				if (type == pt.packageauthenticationtype) {
//					return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Login details matched"));
//
//				} 
//				
//				else if (type == pt.packageauthenticationtypelco) {
//					return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Login details matched"));
//				}
//				
//				else {
//					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//							.body(new MessageResponse("Type is mismatched"));
//				}
//			} 
//			else if(au==null && type==4)
//			{
//				System.out.println("tesing:*************");
//				if(userid.equals(is.dashboardusername) && password.equals(is.dashboardpassword)) {
//					return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Login details matched"));
//				}
//				else
//				{
//					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//							.body(new MessageResponse("Type is mismatched"));
//				}
//			}
//			else if(au==null && type==5)
//			{
//				System.out.println("tesing:*************");
//				if(userid.equals(is.inventoryusername) && password.equals(is.inventorypassword)) {
//					return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Login details matched"));
//				}
//				else
//				{
//					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//							.body(new MessageResponse("Type is mismatched"));
//				}
//			}
//			else if(au==null && type==6)
//			{
//				System.out.println("tesing:************6*");
//				if(userid.equals(is.licenseusername) && password.equals(is.licensepassword)) {
//					return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Login details matched"));
//				}
//				else
//				{
//					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//							.body(new MessageResponse("Type is mismatched"));
//				}
//			}
//			
//			else {
//				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//						.body(new MessageResponse("Login details mismatched"));
//			}
//
//		} catch (Exception e) {
//			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
//		}
//
//	}
	public ResponseEntity<?> checkLoginCredentials(String userid, String password, int type) {
	    try {
	        Login au = null;

	        // Check if the mso userid exists and the password matches
//	        System.out.println("type:" + type + " userid:" + userid + " password:" + password);
	        
	        switch (type) {
	            case 1: // msoadmin
	                au = loginRepository.checkusernameAndPassword(userid, password, is.mso);
	                break;
	            case 2: // lcoadmin
	                au = loginRepository.checkusernameAndPassword(userid, password, is.lco);
	                break;
	            case 3: // inventory
	                au = loginRepository.checkusernameAndPassword(userid, password, is.inventory);
	                break;
	            case 4: // dashboard
	            case 5: // inventory upload
	            case 6: // license extend
	                // Handle dashboard, inventory upload, and license extend logic
	                au = new Login(); // Setting default empty Login for these types
	                break;
	            default:
	                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
	                        .body(new MessageResponse("Invalid type"));
	        }

	        if (au != null && au.getId() != 0) {
	            System.out.println("Authenticated user: " + au);

	            // Matching authentication types for pt
	            if (type == pt.packageauthenticationtype || type == pt.packageauthenticationtypelco) {
	                return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Login details matched"));
	            } else {
	                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
	                        .body(new MessageResponse("Type is mismatched"));
	            }
	        }
	        System.out.println("Authenticated user: " + au);
	        // Handle specific cases when au is null for types 4, 5, 6
	        if (au.getId()==0 && au.getRole()==null) {
	            boolean credentialsMatched = false;
	          
	            switch (type) {
	                case 4:
	                    credentialsMatched = userid.equals(is.dashboardusername) && password.equals(is.dashboardpassword);
	                    break;
	                case 5:
	                    credentialsMatched = userid.equals(is.inventoryusername) && password.equals(is.inventorypassword);
	                    break;
	                case 6:
	                	System.out.println("type6"+userid+"password:"+password);
	                    credentialsMatched = userid.equals(is.licenseusername) && password.equals(is.licensepassword);
	                    break;
	                default:
	                    return ResponseEntity.status(HttpStatus.BAD_REQUEST)
	                            .body(new MessageResponse("Invalid type for null user"));
	            }

	            if (credentialsMatched) {
	                return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Login details matched"));
	            } else {
	                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
	                        .body(new MessageResponse("Invalid credentials for this type"));
	            }
	        }

	        // If no matching conditions were found, return login mismatch
	        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
	                .body(new MessageResponse("Login details mismatched"));

	    } catch (Exception e) {
	        // Catch specific exceptions instead of general Exception
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
	    }
	}

	@Override
	public ResponseEntity<?> GetSubscriberIdListByOperatorId(int operatorid) {
		Map<String, Integer> responseMap = new LinkedHashMap<>();
		try {
			if (operatorid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}
			List<SubscriberMst> list = subscribermstRepository.getSubscribermstByOperatorid(operatorid);
			if (list.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No data available"));
			}
			for (SubscriberMst s : list) {
				responseMap.put(s.getCustomername() + "(" + s.getId() + ")", s.getId());
			}

			return ResponseEntity.ok(responseMap);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> LcoTransferSmartcard(String role, int operatorid, int newsubid, boolean withsubscription,
			String smartcard, int retailerid, int type, HttpServletRequest httprequest) {
		String result = "";
		try {

			if (operatorid != 0 && newsubid != 0 && type != 0) {
				int userAgent = c.getUseragentByRole(role);
				System.out.println("withsubscription:" + withsubscription);
				SubscriberAccounts sa = c.getSubAccountsDetailsBySmartcard(smartcard);
				int oldsubid = sa.getSubid();
				System.out.println("newsubid********:" + newsubid + "oldsubid:" + oldsubid + "type:" + type);
				SubscriberMst sub = c.getSubscriberMstDetailsbySubId(newsubid);
				SubscriberMst oldsub = c.getSubscriberMstDetailsbySubId(oldsubid);
				System.out.println("newopertorid********:" + operatorid + "oldoperatorid:" + oldsub.getOperatorid());
				// Get MSO master details
				MsoMaster msoMaster = c.getMsoMaster();
				if (msoMaster == null) {
					return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
							.body(new MessageResponse("MSO Master not found."));
				}
				String msoId = msoMaster.getMsoUserid();
				String password = msoMaster.getMsoMasterPassword();
				String remarks = role + httprequest.getRemoteAddr();
				SubscriberInfo subinfo = pm.getSubscriberInfo(smartcard, role, retailerid, type,
						httprequest.getRemoteAddr(), remarks);
				if (smartcardrechargeRepository.checkSmartcardExpiryStatus(smartcard) > 0 && withsubscription) {
					boolean isEmi = c.checkEmiStatus(smartcard);
					System.out.println("checksmartcard************");
					int packid = c.getexistingpackage_id(smartcard);
					result = casapi.cancelSubscription(smartcard, packid, subinfo, userAgent,
							is.lcotransfercancelremarks, retailerid, isEmi);
					if (result.contains("Success")) {
						result = "ok";// for put ok for without subscription
					}

				} else {
					result = "ok";//// for put ok for without subscription

				}
				if (result.contains("ok")) {
					result = a.changeLco(smartcard, sub.getAreaid(), sub.getStreetid(), is.intendto, operatorid,
							oldsub.getOperatorid(), newsubid, oldsubid, userAgent, msoId, password, subinfo,
							is.true_isactive);// change api for lco transfer and single smartcard transfer so does not
												// update subscriber mst table so use that type value

					if (result.contains("Success")) {
						return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
					} else {
						return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
					}
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
				}
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}

	}

	@Override
	public ResponseEntity<?> BoxidChange(String smartcard, String newboxid, String role, Integer retailerid,
			Integer type, HttpServletRequest httprequest) {
		String result = "";
		try {
			String remarks = role + ":::" + httprequest.getRemoteAddr();
			if (smartcard != null && newboxid != null && retailerid != null && type != null && type != 0) {

				int count = smartcardalloctionRepository.getBoxCount(newboxid);

				if (count > 0) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Given Boxid is already exists"));

				}

				result = casapi.change_Box_to_lco(smartcard, newboxid, role, retailerid, type,
						httprequest.getRemoteAddr(), remarks);
				System.out.println("result:" + result);
				if (result.contains("Success")) {
					return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
				}

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}

	@Override
	public ResponseEntity<?> SmartcardSuspend(String smartcard, String role, int retailerid, int type, String reason,
			String username, HttpServletRequest httprequest) {
		String result = "";
		try {
			boolean islog = is.true_isactive;// islog true
			int userAgent = c.getUseragentByRole(role);

			if (smartcard != null && type != 0 && reason != null) {
				String remarks = role + ":::" + reason + ":::" + username;
				result = casapi.Suspend(smartcard, role, userAgent, remarks, retailerid, httprequest.getRemoteAddr(),
						islog, type);
				if (result.contains("Success")) {
					return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
				}
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}

	@Override
	public ResponseEntity<?> SmartcardResume(String smartcard, String role, int retailerid, int type, String username,
			HttpServletRequest httprequest) {
		String result = "";

		try

		{
			if (type != 0 && smartcard != null && role != null) {
				String remarks = role + ":::" + httprequest.getRemoteAddr() + ":::" + username;
				int userAgent = c.getUseragentByRole(role);

				result = casapi.Smartcard_Resume(smartcard, role, userAgent, remarks, retailerid, type,
						httprequest.getRemoteAddr());
				if (result.contains("Success")) {
					return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
				}
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}

	@Override
	public ResponseEntity<?> ActivationOfCard(int packageid, int plantype, String plan, String smartcard, String role,
			String username, int billtype, double paidamount, double dueamount, int type,
			HttpServletRequest httprequest) {
		String result = "";
		try {
			if (packageid != 0 && plantype != 0 && plan != null && smartcard != null && role != null && username != null
					&& type != 0) {
				String remarks = role + ":::" + httprequest.getRemoteAddr() + ":::" + username;
				SubscriptionActivation sub = new SubscriptionActivation();
				sub.setBilltype(billtype);
				sub.setPaidamt(paidamount);
				sub.setDueamt(dueamount);
				sub.setPackageid(packageid);
				sub.setPlan(plan);
				sub.setPlantype(plantype);
				sub.setSmartcard(smartcard);
				sub.setRole(role);
				sub.setUsername(username);
				sub.setType(type);
				sub.setUseragentremarks(remarks);
				List<SubscriptionActivation> list = Collections.singletonList(sub);// this is common for bulk activation
																					// so
																					// format to list

				result = casapi.ReActivation(list, httprequest);
				System.out.println("subscriberserviceresult:" + result);
				if (result.contains("Success")) {
					return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));

				}
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> ReactivationofSmartcard(String smartcard, String role, int retailerid, int type,
			String username, HttpServletRequest httprequest) {
		String result = "";
		try {

			if (smartcard != null && role != null && type != 0 && username != null) {
				String remarks = role + ":::" + httprequest.getRemoteAddr() + ":::" + username;
				result = casapi.SmartcardReactivation(smartcard, role, retailerid, type, httprequest.getRemoteAddr(),
						remarks);
				if (result.contains("Success")) {
					return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
				}
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getChannellistByPackageIdAndProductType(int packageid, int producttype) {
		Map<String, Object> responseMap = new HashMap<>();
		try {
			if (packageid != 0 && producttype != 0) {

				if (producttype == pt.basetype) {
					String channellist = c.getchannellistbypackageid(packageid);
					List<ChannelDTO> list = c.getChannelDetailsByChannelList(channellist);
					int size = list.size();
					String packname = packagemasterRepository.getById(packageid).getProductname();
					responseMap.put("packagename", packname);
					responseMap.put("count", size);
					responseMap.put("channeldetails", list);
					return ResponseEntity.ok(responseMap);
				} else {
					String addonchannellist = c.getchannellistbyAddonpackageid(packageid);
					List<ChannelDTO> addonlist = c.getChannelDetailsByChannelList(addonchannellist);
					int size = addonlist.size();
					String addonName = packagemasterRepository.getById(packageid).getProductname();
					responseMap.put("packagename", addonName);
					responseMap.put("count", size);
					responseMap.put("channeldetails", addonlist);
					return ResponseEntity.ok(responseMap);

				}
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<InputStreamResource> getPdfBillReport(String smartcard, int subid, String role,
			HttpServletResponse response) {

		try {
			if (smartcard != null && subid != 0 && role != null) {

				response.setContentType("subscriberbill/pdf");
				DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:hh:mm:ss");
				String currentDateTime = dateFormatter.format(new java.util.Date());
				String headerkey = "Content-disposition";
				String headerValue = "attachment; Request_History Report" + currentDateTime + ".pdf";
				response.setHeader(headerkey, headerValue);
				int userAgent = c.getUseragentByRole(role);
				SubscriberMst subscriberObject = c.getSubscriberMstDetailsbySubId(subid);
				SubscriberAccounts subdetails = c.getSubAccountsDetailsBySmartcard(smartcard);
				Operator operatorObject = c.getOperator(subscriberObject.getOperatorid());
				MsoMaster msoobj = c.getMsoMaster();
				String productlist = c.GetCardCurrentChannellist(smartcard, userAgent);
				List<RechargeLogDTO> rechargelist = rechargelogRepository
						.getRechargeLogBySmartcardProductList(smartcard, productlist);
				List<PackageInformation> currentpackages = packagemasterRepository.getCurrentPackages(productlist);
				PdfFileGenerator exporter = new PdfFileGenerator(rechargelist, currentpackages, packagesRepository,
						addonpackageRepository, channelRepository, packagemasterRepository, c,
						smartcardpackageRepository);
				exporter.export(subscriberObject, subdetails, operatorObject, msoobj, response);
			} else {
				return null;
			}

		} catch (Exception e) {
			System.out.println("Exception in pdf report" + e.getMessage());

		}
		return null;
	}

	@Override
	public ResponseEntity<InputStreamResource> getPdfSmartcardRechargeReport(String smartcard,
			HttpServletResponse response) {
		try {

			response.setContentType("smartcard_recharge_report/pdf");
			DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:hh:mm:ss");
			String currentDateTime = dateFormatter.format(new java.util.Date());
			String headerkey = "Content-disposition";
			String headerValue = "attachment; Request_History Report" + currentDateTime + ".pdf";
			MsoMaster msoobj = c.getMsoMaster();
			response.setHeader(headerkey, headerValue);
			List<smartcardRecharge> content = c.getsmartcardRechargeDetails(smartcard);

			List<RechargeLogDTO> rechargelist = new ArrayList<>();
			List<PackageInformation> currentpackages = new ArrayList<>();

			PdfFileGenerator exporter = new PdfFileGenerator(rechargelist, currentpackages, packagesRepository,
					addonpackageRepository, channelRepository, packagemasterRepository, c, smartcardpackageRepository);
			exporter.smartcardrechargeexport(msoobj, smartcard, response, content);

		} catch (Exception e) {
			System.out.println("Exception in pdf smartcard recharge report" + e.getMessage());
		}
		return null;
	}

	@Override
	public ResponseEntity<?> SubscriberRechargeDetails(int subid, String input, HttpServletResponse response) {
		try {
			if (subid != 0) {

				MsoMaster msoobj = c.getMsoMaster();
				List<String> smartcards = subscriberaccountsRepository.getSmartcardlistBySubid(subid);
				SubscriberMst subscriberObject = c.getSubscriberMstDetailsbySubId(subid);
				Operator operatorObject = c.getOperator(subscriberObject.getOperatorid());
				String s[] = input.split("-");
				int month = Integer.parseInt(s[1]);
				int year = Integer.parseInt(s[0]);

				List<RechargeLogDTO> rechargelist = new ArrayList<>();
				List<PackageInformation> currentpackages = new ArrayList<>();

				PdfFileGenerator exporter = new PdfFileGenerator(rechargelist, currentpackages, packagesRepository,
						addonpackageRepository, channelRepository, packagemasterRepository, c,
						smartcardpackageRepository);

				exporter.SubscriberRechargeDetails(msoobj, operatorObject, subscriberObject, smartcards, month, year,
						response);
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}
		} catch (Exception e) {
			System.out.println("Exception in pdf get lco recharge report by subscriber" + e.getMessage());
		}
		return null;
	}

	@Override
	public ResponseEntity<?> getCasformReport(int subid, HttpServletResponse response) {
		try {
			if (subid != 0) {

				MsoMaster msoobj = c.getMsoMaster();
//				Integer castype = subscriberaccountsRepository.getCastypeBysubId(subid);
//				castype=castype!=null?castype:0;
//				System.out.println("castype:"+castype);
				Master m = c.getmaster();
				String ip = m != null ? m.getServerIp() : "";
				System.out.println("ip:" + ip);
				SubscriberMst subscriberObject = c.getSubscriberMstDetailsbySubId(subid);
				System.out.println("subscriberobject:" + subscriberObject);
				List<RechargeLogDTO> rechargelist = new ArrayList<>();
				List<PackageInformation> currentpackages = new ArrayList<>();
				List<String> smartcards = subscriberaccountsRepository.getSmartcardlistBySubid(subid);
				List<SubscriberAccounts> subscriberaccounts = subscriberaccountsRepository
						.getSubaccountsDetailsBySubid(subid);
				PdfFileGenerator exporter = new PdfFileGenerator(rechargelist, currentpackages, packagesRepository,
						addonpackageRepository, channelRepository, packagemasterRepository, c,
						smartcardpackageRepository);
				exporter.CasformExport(subscriberObject, msoobj, ip, subscriberaccounts, smartcards, response);
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}
		} catch (Exception e) {
			System.out.println("Exception in pdf get casform report:" + e.getMessage());
		}
		return null;
	}

	@Override
	public ResponseEntity<?> UnpairdSmartcardOrBoxId(String smartcard, Boolean ischeck, String role, int retailerid,
			int type, HttpServletRequest httprequest) {
		String result = "";
		try {
			if (type != 0) {

				int userAgent = c.getUseragentByRole(role);

				SubscriberInfo subinfo = pm.getSubscriberInfo(smartcard, role, retailerid, type,
						httprequest.getRemoteAddr(), is.unpairremarks);
				int remainingDays = c.getRemainingCardDays(smartcard);

				String old_channellist = "0";
				int packId = 0;
				if (remainingDays >= 0) {
					old_channellist = c.GetCardCurrentChannellist(smartcard, userAgent);

					packId = c.getBasedIdByChannellist(old_channellist, pt.basetype);

				}
				SubscriberAccounts sub = c.getSubAccountsDetailsBySmartcard(smartcard);
				if (c.checkSmartcardExpiryStatus(smartcard)) {
					boolean isEmi = c.checkEmiStatus(smartcard);
					casapi.cancelSubscription(smartcard, packId, subinfo, userAgent, is.unpairremarks, retailerid,
							isEmi);
				} else {
					result = "Success";
				}
				if (result.contains("Success")) {
					if (ischeck) {
						result = casapi.smartcardUnpair(smartcard, sub.getBoxid());
					} else {
						result = casapi.BoxIdUnpair(smartcard, sub.getBoxid());
					}
					if (result.contains("Success")) {
						return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
					} else {
						return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
					}
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
				}
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}
		} catch (Exception e) {
			System.out.println("Exception in unpair smartcard or boxid:" + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> PairSmartcardOrBoxid(String smartcard, String boxid, boolean ischeck, String role,
			int retailerid, int type, HttpServletRequest httprequest) {
		String result = "";
		try {

			if (type != 0) {

				result = ischeck
						? casapi.smartcardPair(smartcard, boxid, role, retailerid, type, httprequest.getRemoteAddr(),
								is.pairremarks)
						: casapi.BoxidPair(smartcard, boxid, role, retailerid, type, httprequest.getRemoteAddr(),
								is.pairremarks);

				if (result.contains("Success")) {
					return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
				}
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}
		} catch (Exception e) {
			System.out.println("Exception in pair smartcard or boxid:" + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> managePackageCalculation(String smartcard, int planType, String plan, int type,
			String role, List<PackageMasterDTO> managePackListNotExp, int retailerId,
			List<PackageMasterDTO> selectedPackList, HttpServletRequest httpRequest) {

		try {

			System.out.println("plantype:" + planType + "plan:" + plan + "type");

			if (planType != 0 && type != 0) {
				double amount = 0.0;
				double dayPerView = 0.0;
				StringBuilder channelList = new StringBuilder();
				int userAgent = c.getUseragentByRole(role);
				SubscriberInfo subscriberInfo = new SubscriberInfo();
				List<Integer> packageList = new ArrayList<>();
				SmartcardAllocation allocation = c.getSmartcardAllocationBySmartcard(smartcard);
				boolean cardStatus = c.checkSmartcardExpiryStatus(smartcard);
				String remarks = role + httpRequest.getRemoteAddr() + is.managepackagecalremarks;

				int baseCount = 0;
				List<PackageMasterDTO> relevantList = cardStatus ? managePackListNotExp : selectedPackList;

				for (PackageMasterDTO pkg : relevantList) {
					packageList.add(pkg.getId());
					channelList.append(pkg.getId()).append(",");
					if (pkg.getType() == pt.basetype) {
						baseCount++;
					}
				}

				String expirydate = planType == 3 || planType == 2
						? smartcardrechargeRepository.getExpiryDateBySmartcard(smartcard)
						: "";

				if (baseCount == 1) {
					AmountCalculationByPlan am = c.getAmountCalculationByPlan(planType, channelList.toString(), plan,
							type, expirydate, smartcard);

					dayPerView = am.getDayperview();
					int viewableDays = am.getViewabledays();
					amount = am.getAmount();
					System.out.println("managepackagecalculationdayperview:********************" + dayPerView
							+ "viewabledays:" + viewableDays + "amount:" + amount + "expirydate:" + expirydate);
					double minimamount = 0.00;
					boolean isLcoGroupStatus = false;

					if (cardStatus) {
						if (allocation.getCastype() == pt.fcastype) {
							allocation.setCastype(pt.rcastype);
						}
						int lcoGroupId = c.getOperator(allocation.getOperatorid()).getLcogroupid();
						String productListUserLcoGroup = c.getPackageIdByLcogroupidAndCastype(lcoGroupId,
								allocation.getCastype());
						productListUserLcoGroup = productListUserLcoGroup == null || productListUserLcoGroup.equals("")
								? "0"
								: productListUserLcoGroup;
						productListUserLcoGroup = productListUserLcoGroup.endsWith(",")
								? productListUserLcoGroup.substring(0, productListUserLcoGroup.length() - 1)
								: productListUserLcoGroup;
						String withoutAlacarte = packagemasterRepository
								.getPackIdWithoutAlacarte(channelList.toString(), pt.channeltype);
						withoutAlacarte = withoutAlacarte == null || withoutAlacarte.equals("") ? "0" : withoutAlacarte;
						withoutAlacarte = withoutAlacarte.endsWith(",")
								? withoutAlacarte.substring(0, withoutAlacarte.length() - 1)
								: withoutAlacarte;
						isLcoGroupStatus = c.checkLCOGroupChange(withoutAlacarte, productListUserLcoGroup);
						System.out.println("lcogroupstatus********:" + isLcoGroupStatus + "withoutAlacarte:"
								+ withoutAlacarte + "productListuserlcogrou:" + productListUserLcoGroup);
						if (isLcoGroupStatus) {
							System.out.println("notexpiry*********");
							subscriberInfo = pm.firsttimeactivation(smartcard, is.initial_integer_value, amount,
									userAgent, retailerId, type, viewableDays, dayPerView, httpRequest.getRemoteAddr(),
									remarks, packageList, planType);

							if (c.checkEmiStatus(smartcard)) {
								double emiAmount = Double
										.valueOf(df3.format(c.getPerDayEMIAmt(smartcard) * subscriberInfo.getDays()));

								subscriberInfo.setMsoAmount(subscriberInfo.getMsoAmount() + emiAmount);
							}
						}
					} else {
						isLcoGroupStatus = is.true_isactive;
						type = pt.managecaltypeforexpiry; // Ensure to set type for expiry status
						subscriberInfo = pm.firsttimeactivation(smartcard, is.initial_integer_value, amount, userAgent,
								retailerId, type, viewableDays, dayPerView, httpRequest.getRemoteAddr(), remarks,
								packageList, planType);

						if (c.checkEmiStatus(smartcard)) {
							double emiAmount = Double
									.valueOf(df3.format(c.getPerDayEMIAmt(smartcard) * subscriberInfo.getDays()));
							subscriberInfo.setMsoAmount(subscriberInfo.getMsoAmount() + emiAmount);
						}
					}

					if (isLcoGroupStatus) {
						System.out.println("mange package msoamount******:" + subscriberInfo.getMsoAmount());
						boolean result = c.checkOperatorBalanceForUpdation(allocation.getOperatorid(),
								subscriberInfo.getMsoAmount());
						System.out.println("result:" + result);
						if (amount >= minimamount && dayPerView != 0 && result) { // Use constant for 100
							subscriberInfo.setIsvisible(is.true_isactive);
							return ResponseEntity.ok(subscriberInfo);
						} else if (dayPerView == 0) {
							return ResponseEntity.badRequest().body(new MessageResponse("Day per view invalid!"));
						} else if (!result) {
							return ResponseEntity.badRequest()
									.body(new MessageResponse("Operator has insufficient balance Please recharge!"));
						} else {
							return ResponseEntity.badRequest()
									.body(new MessageResponse("Please enter minimum amount 100."));
						}
					} else {
						return ResponseEntity.badRequest()
								.body(new MessageResponse("Given LCO membership was recently changed by MSO."));
					}
				} else {
					return ResponseEntity.badRequest()
							.body(new MessageResponse("You can't recharge without select base package."));
				}
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}
		} catch (Exception e) {
			// Log the exception here
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> managePackageRecharge(String smartcard, int plantype, String plan, int type, String role,
			List<PackageMasterDTO> managepacklistNotExp, int retailerId, List<PackageMasterDTO> selectedPackList,
			boolean isCollected, String username, HttpServletRequest httpRequest) {

		try {
			if (type != 0 && plantype != 0) {

				int userAgent = c.getUseragentByRole(role);
				String remarks = role + httpRequest.getRemoteAddr() + ":::" + username;
				smartcardRecharge pm = c.getSmartcardInfo(smartcard, userAgent);
				StringBuilder channelList = new StringBuilder();
				int baseCount = 0;
				List<Integer> packageList = new ArrayList<>();
				boolean cardStatus = c.checkSmartcardExpiryStatus(smartcard);

				if (cardStatus) {
					for (PackageMasterDTO p : managepacklistNotExp) {
						packageList.add(p.getId());
						channelList.append(p.getId()).append(",");
						if (p.getType() == pt.basetype) {
							baseCount++;
						}
					}
				} else {
					type = pt.managecaltypeforexpiry;
					for (PackageMasterDTO as : selectedPackList) {
						packageList.add(as.getId());
						channelList.append(as.getId()).append(",");
						if (as.getType() == pt.basetype) {
							baseCount++;
						}
					}
				}
				String expirydate = plantype == 3 || plantype == 2
						? smartcardrechargeRepository.getExpiryDateBySmartcard(smartcard)
						: "";
				System.out.println("expirydate:" + pm.getNewExpiryDate() + "expirydate:" + expirydate);
				if (baseCount == 1) {
					AmountCalculationByPlan am = c.getAmountCalculationByPlan(plantype, channelList.toString(), plan,
							type, expirydate, smartcard);

					String result = cardStatus
							? casapi.NotExpiryManagagePackageUpdation(smartcard, packageList, am.getAmount(), userAgent,
									remarks, retailerId, type, isCollected, httpRequest.getRemoteAddr(),
									am.getDayperview(), am.getViewabledays())
							: casapi.ExpiryManagePackageUpdation(smartcard, packageList, am.getAmount(), userAgent,
									remarks, retailerId, isCollected, type, httpRequest.getRemoteAddr(),
									am.getViewabledays(), am.getDayperview());

					if (result.contains("Success")) {
						return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
					} else {
						return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
					}

				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("You can't recharge without selecting a base package."));
				}
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}
		} catch (Exception e) {
			// Consider logging the exception here
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> getAddonPackageDetails(String smartcard, String role) {
		try {
			SubscriberAccounts sa = c.getSubAccountsDetailsBySmartcard(smartcard);
			if (sa != null) {

				int opid = role.equals("ROLE_ADMIN") ? 0 : c.getoperatorid(smartcard);

				smartcardRecharge smartcardinfo = c.getSmartcardInfo(smartcard, c.getUseragentByRole(role));
				System.out.println("opid:" + c.getoperatorid(smartcard));
				String productid = c.getAvailableProductByTypeOperatorid(pt.addontype, opid);// for
																								// web
																								// portal
																								// operator
																								// id
				productid = productid.replace(",$", "");

				System.out.println("productid:**************" + productid + "smartcardinfonewbase:"
						+ smartcardinfo.getNewBase() + "castype:" + sa.getCastype()); // will be zero
				List<PackageMaster> addonpackagelist = packagemasterRepository.getallAddonPackageUI(sa.getCastype(),
						smartcard, smartcardinfo.getNewBase(), productid, pt.basepackagetype, pt.addonprodutype);
				System.out.println("addonlistsize**********:" + addonpackagelist.size());
				if (addonpackagelist.size() > 0) {
					return ResponseEntity.ok(addonpackagelist);
				} else {
					return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content."));
				}
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Smartcard Not Found."));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	public ResponseEntity<?> baseChangeConfirmation(String smartcard, String role, int type, int plantype, String plan,
			int packageid, int retailerid, HttpServletRequest httprequest) {
		SubscriberInfo subinfo = new SubscriberInfo();
		try {

			int userAgent = c.getUseragentByRole(role);
			String remarks = role + ":::" + httprequest.getRemoteAddr();
			smartcardRecharge smart_info = c.getSmartcardInfo(smartcard, userAgent);
			List<Integer> list = new ArrayList<>();
			System.out.println(
					"base change confirmation plantype:***" + plantype + "plan:" + plan + "packageid:" + packageid);

			if (c.is_not_expired(smart_info.getNewExpiryDate())) {

				subinfo = pm.firsttimeactivation(smartcard, packageid, is.initial_double_value, userAgent, retailerid,
						type, is.initial_integer_value, is.initialdayperviewvalue, httprequest.getRemoteAddr(), remarks,
						list, plantype);

				boolean isEmi = c.checkEmiStatus(smartcard);

				if (isEmi) {
					double emi_amt = 0;
					String EMIAmt = df3.format(c.getPerDayEMIAmt(smartcard) * subinfo.getDays());
					emi_amt = Double.valueOf(EMIAmt);
					double emi_amount = subinfo.getMsoAmount() + emi_amt;
					subinfo.setMsoAmount(emi_amount);
				}
				subinfo.setIsvisible(is.true_isactive);
			} else {

				if (type != 0 && plantype != 0) {
					AmountCalculationByPlan ac = c.getAmountCalculationByPlan(plantype, String.valueOf(packageid), plan,
							type, "", smartcard);

					System.out.println("testingbasechange***" + ac.getAmount());
					type = pt.managechangebasetypeexpiry;// to expiry set type to 9 for getting subscriber info

					subinfo = pm.firsttimeactivation(smartcard, packageid, ac.getAmount(), userAgent, retailerid, type,
							ac.getViewabledays(), ac.getDayperview(), httprequest.getRemoteAddr(), remarks, list,
							plantype);
					boolean isEmi = c.checkEmiStatus(smartcard);

					if (isEmi) {
						double emi_amt = 0;
						String EMIAmt = df3.format(c.getPerDayEMIAmt(smartcard) * subinfo.getDays());
						emi_amt = Double.valueOf(EMIAmt);
						double emi_amount = subinfo.getMsoAmount() + emi_amt;
						subinfo.setMsoAmount(emi_amount);
					}

					subinfo.setIsvisible(is.true_isactive);

				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Please check plantype value"));
				}

			}

			return ResponseEntity.ok(subinfo);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> baseChangeofSmartcardPackage(int packageid, int plantype, String plan, String smartcard,
			String role, String username, int billtype, double paidamount, double dueamount, int type, int retailerid,
			boolean iscollected, HttpServletRequest httprequest) {
		String result = "";
		try {

			int userAgent = c.getUseragentByRole(role);
			String remarks = role + ":::" + httprequest.getRemoteAddr();

			paidamount = iscollected ? paidamount : is.initial_double_value;
			SmartcardAllocation object = c.getSmartcardAllocationBySmartcard(smartcard);
			smartcardRecharge smart_info = c.getSmartcardInfo(smartcard, userAgent);
			if (c.is_not_expired(Dateformat.ymdhmss(smart_info.getNewExpiryDate()))) { // change base for active card

				result = casapi.changeBaseNotExpiry(smartcard, packageid, userAgent, remarks, retailerid, paidamount,
						dueamount, billtype, httprequest.getRemoteAddr(), type);

			} else {

				if (plantype == 0 || type == 0) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Please check you plantype and type value"));
				}

				AmountCalculationByPlan ac = c.getAmountCalculationByPlan(plantype, String.valueOf(packageid), plan,
						type, "", smartcard);
				type = pt.managechangebasetypeexpiry;// to expiry set type to 9 for getting subscriber info

				List<PackageMasterDTO> sl = c.getAllActivePackageInfoBySmartcardCastype(smartcard, object.getCastype());

				for (PackageMasterDTO sr : sl) {
					String curdate = Dateformat.getcurrentdates();

					if (sr.getType() == pt.addontype) {
						casapi.addonlog(smartcard, curdate, sr.getPackageid(), sr.getCastype());

					} else if (sr.getType() == pt.channeltype) {
						casapi.alacartelog(smartcard, curdate, sr.getPackageid(), sr.getCastype());

					}

				}
				System.out.println("base change expiry plantype*****:" + plantype + "packageid:" + packageid + "type:"
						+ type + "billtype:" + billtype + "amount:" + ac.getAmount());
				result = casapi.changeBaseExpiry(smartcard, packageid, userAgent, remarks, retailerid, type,
						httprequest, ac.getAmount(), paidamount, dueamount, billtype, plantype, plan);
				System.out.println("result base change****:" + result);
			}

			if (result.contains("Success")) {
				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	public ResponseEntity<?> addAddonConfirmation(String smartcard, List<PackageMaster> selectedaddonlist, String role,
			int retailerid, int type, HttpServletRequest httprequest) {
		try {
			List<Integer> prdlist = new ArrayList<>();
			int userAgent = c.getUseragentByRole(role);
			String newproductList = "";
//		String remarks=role+":::"+httprequest.getRemoteAddr();
			SubscriberInfo subinfo = new SubscriberInfo();
			if (selectedaddonlist.size() > 0) {
				for (PackageMaster pm : selectedaddonlist) {
					newproductList += String.valueOf(pm.getId()) + ",";
					prdlist.add(pm.getId());

				}
				newproductList = newproductList == null ? "0" : newproductList;
				newproductList = newproductList.endsWith(",") ? newproductList.substring(0, newproductList.length() - 1)
						: newproductList;
				int days = c.getRemainingCardDays(smartcard);
				double amount = packagemasterRepository.findSumCustomerAmount(newproductList) * days;

				if (c.checkSmartcardExpiryStatus(smartcard)) {

					subinfo = pm.Product_Add_Active_status(smartcard, prdlist, amount, userAgent, retailerid, type,
							httprequest.getRemoteAddr());

				} else {

					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Please recharge Base package..."));
					// only active card only update addon package not for expiry addon
				}
				System.out.println("amount:" + subinfo.getMsoAmount() + "opid:" + subinfo.getOpId());
				boolean result = c.checkOperatorBalanceForUpdation(subinfo.getOpId(), subinfo.getMsoAmount());
				if (result) {
					subinfo.setIsvisible(true);
					return ResponseEntity.ok(subinfo);
				} else {
					subinfo.setIsvisible(false);
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Operator Have Insufficient balance Please recharge..."));

				}
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Atleast select one product"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	public ResponseEntity<?> addAdonForSmartcard(String smartcard, String role, String username, int type,
			boolean iscollected, int retailerid, List<PackageMaster> selectedaddonlist,
			HttpServletRequest httprequest) {
		String result = "";
		try {
			System.out.println("type addon add:" + type + "smartcard:" + smartcard);
			int userAgent = c.getUseragentByRole(role);
			if (!selectedaddonlist.isEmpty()) {
				String remarks = role + ":::" + httprequest.getRemoteAddr() + ":::" + username;
				List<Integer> addonlist = new ArrayList<>();
				String newproductList = "";
				for (PackageMaster p : selectedaddonlist) {
					newproductList += String.valueOf(p.getId()) + ",";

					addonlist.add(p.getId());
				}

				int days = c.getRemainingCardDays(smartcard);

				double amount = c.getPerdayCustomerAmount(newproductList) * days;

				result = casapi.product_add_activestatus(smartcard, addonlist, amount, userAgent, remarks, retailerid,
						iscollected, httprequest.getRemoteAddr(), type);
				System.out.println("result" + result);
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Atleast select one product"));
			}
			if (result.contains("Success")) {
				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> getAlacarteDetails(String smartcard, String role) {

		try {
			SubscriberAccounts sa = c.getSubAccountsDetailsBySmartcard(smartcard);
			if (sa != null) {

				int opid = c.getoperatorid(smartcard);

				List<ChannelDTO> alacartelist = c.getNotInChannelListBySubscriber(opid, sa.getCastype(), smartcard);

				if (alacartelist.size() > 0) {
					return ResponseEntity.ok(alacartelist);
				} else {
					return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
				}
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Smartcard Not Found"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	public ResponseEntity<?> addAlacarteConfirmation(String smartcard, List<ChannelDTO> selectedalacartelist,
			String role, int retailerid, int type, HttpServletRequest httprequest) {
		try {
			List<Integer> prdlist = new ArrayList<>();
			int userAgent = c.getUseragentByRole(role);
			String newproductList = "";
			SubscriberInfo subinfo = new SubscriberInfo();
			if (selectedalacartelist.size() > 0) {
				for (ChannelDTO pm : selectedalacartelist) {
					newproductList += String.valueOf(pm.getPid()) + ",";
					prdlist.add(pm.getPid());

				}
				int days = c.getRemainingCardDays(smartcard);
				double amount = packagemasterRepository.findSumCustomerAmount(newproductList) * days;

				newproductList = newproductList.endsWith(",") ? newproductList.substring(0, newproductList.length() - 1)
						: newproductList;
				if (c.checkSmartcardExpiryStatus(smartcard)) {

					subinfo = pm.Product_Add_Active_status(smartcard, prdlist, amount, userAgent, retailerid, type,
							httprequest.getRemoteAddr());

				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Please recharge Base package..."));
					// only active card only update addon package not for expiry addon
				}
				System.out.println("amount:" + subinfo.getMsoAmount() + "opid:" + subinfo.getOpId());
				boolean result = c.checkOperatorBalanceForUpdation(subinfo.getOpId(), subinfo.getMsoAmount());
				if (result) {
					subinfo.setIsvisible(true);
					return ResponseEntity.ok(subinfo);
				} else {
					subinfo.setIsvisible(false);
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Operator Have Insufficient balance Please recharge..."));

				}
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Atleast select one product"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	public ResponseEntity<?> addAlacarteForSmartcard(String smartcard, String role, String username, int type,
			boolean iscollected, int retailerid, List<ChannelDTO> selectedalacartelist,
			HttpServletRequest httprequest) {
		String result = "";
		try {
			int userAgent = c.getUseragentByRole(role);
			if (!selectedalacartelist.isEmpty()) {
				String remarks = role + ":::" + httprequest.getRemoteAddr() + ":::" + username;
				List<Integer> alacartelist = new ArrayList<>();
				String newproductList = "";
				for (ChannelDTO p : selectedalacartelist) {
					newproductList += String.valueOf(p.getPid()) + ",";

					alacartelist.add(p.getPid());
				}

				int days = c.getRemainingCardDays(smartcard);

				double amount = c.getPerdayCustomerAmount(newproductList) * days;

				result = casapi.product_add_activestatus(smartcard, alacartelist, amount, userAgent, remarks,
						retailerid, iscollected, httprequest.getRemoteAddr(), type);
				System.out.println("result" + result);
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Atleast select one product"));
			}
			if (result.contains("Success")) {
				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> removeProductDetails(String smartcard, String role) {
		List<PackageInformation> list = new ArrayList<>();
		try {
			int userAgent = c.getUseragentByRole(role);
			SubscriberAccounts sa = c.getSubAccountsDetailsBySmartcard(smartcard);
			int opid = c.getSubscriberMstDetailsbySubId(sa.getSubid()).getOperatorid();
			list = c.getRemoveProductDetails(smartcard, userAgent, opid, sa.getCastype());
			if (!list.isEmpty()) {
				return ResponseEntity.ok(list);
			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));

			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	public ResponseEntity<?> removeProductConfirmation(String smartcard, String role, int type,
			List<PackageInformation> selectedproductlist, HttpServletRequest httprequest) {
		try {
			List<Integer> prdlist = new ArrayList<>();
			int userAgent = c.getUseragentByRole(role);
			if (!selectedproductlist.isEmpty()) {
				for (PackageInformation p : selectedproductlist) {

					prdlist.add(p.getPackageid());//
				}

				SubscriberInfo subinfo = pm.Product_Remove(smartcard, prdlist, userAgent, type,
						httprequest.getRemoteAddr());
				System.out.println("remove subinfo:**********" + subinfo);
				subinfo.setIsvisible(is.true_isactive);
				return ResponseEntity.ok(subinfo);
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Atleast select one product"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> removeProductForSmartcard(String smartcard, String role, String username, int type,
			int retailerid, boolean iscollected, List<PackageInformation> removeproductlist,
			HttpServletRequest httprequest) {
		String result = "";
		try {
			String remarks = role + ":::" + httprequest.getRemoteAddr() + ":::" + username;
			int userAgent = c.getUseragentByRole(role);
			List<Integer> removelist = new ArrayList<>();
			if (!removeproductlist.isEmpty()) {

				for (PackageInformation p : removeproductlist) {
					removelist.add(p.getPackageid());

				}
				result = casapi.productremove(smartcard, removelist, userAgent, remarks, retailerid, iscollected,
						httprequest.getRemoteAddr(), type);
				if (result.contains("Success")) {
					return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
				}

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Atleast select one product"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	public ResponseEntity<?> getDashboardBoxPieChart(String role) {
		Map<String, Integer> responseMap = new HashMap<>();
		try {
			boolean isreception = role.equals("ROLE_RECEPTION") ? true : false;
			int msocount = isreception ? smartcardalloctionRepository.getTotalMsoCountByReception()
					: smartcardalloctionRepository.getTotalMsoCountByAll();
			int lcocount = isreception ? smartcardalloctionRepository.getTotalLcoCountByReception()
					: smartcardalloctionRepository.getTotalLcoCountByAll();
			int newcount = isreception ? smartcardalloctionRepository.getTotalNewCountByReception()
					: smartcardalloctionRepository.getTotalNewCountByAll();

			responseMap.put("New box in MSO Hand", msocount);
			responseMap.put("New box in LCO End", lcocount);
			responseMap.put("New in Customer End", newcount);
			if (responseMap.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
			} else {
				return ResponseEntity.ok(responseMap);

			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> getDashboardStbBarChart(String role) {
		Map<String, Integer> responseMap = new HashMap<>();
		try {
			boolean isreception = role.equals("ROLE_RECEPTION") ? true : false;
			int newcount = isreception ? smartcardalloctionRepository.getTotalNewCountByReception()
					: smartcardalloctionRepository.getTotalNewCountByAll();
			int deactivecount = isreception ? smartcardalloctionRepository.getTotalDeactiveCountReception()
					: smartcardalloctionRepository.getTotalDeactiveCountAll();
			int blockcount = isreception ? smartcardalloctionRepository.getTotalBlockCountReception()
					: smartcardalloctionRepository.getTotalBlockCountAll();
			int subnotexpirycount = isreception
					? smartcardalloctionRepository.getTotalCountBySubscribtionNotExpiryReception()
					: smartcardalloctionRepository.getTotalCountBySubscriptionNotExpiryAll();

			int subexpirycount = isreception ? smartcardalloctionRepository.getTotalCountBySubscribtionExpiryReception()
					: smartcardalloctionRepository.getTotalCountBySubscribtionExpiryAll();

			int activecount = isreception ? smartcardalloctionRepository.getTotalActiveCountReception()
					: smartcardalloctionRepository.getTotalActiveCountAll();

			responseMap.put("NOT ACTIVE STB's", newcount);
			responseMap.put("ACTIVE STB's", activecount);
			responseMap.put("DEACTIVE STB's", deactivecount);
			responseMap.put("BLOCKED STB's", blockcount);
			responseMap.put("ACTIVE SUBSCRIPTION", subnotexpirycount);
			responseMap.put("EXPIRED SUBSCRIPTION", subexpirycount);

			if (responseMap.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
			} else {
				return ResponseEntity.ok(responseMap);

			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> getDashboardSubscribtionBarChartDetails(String role, String date) {
		try {
			boolean isreception = role.equals("ROLE_RECEPTION") ? true : false;
			Map<String, Integer> result = new LinkedHashMap<>();
			result = c.getSubscription7daysDetails(is.dashboardsubscribtiondays, isreception, date);
			return ResponseEntity.ok(result);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> getDashboardProductDetails() {
		Map<String, Integer> responseMap = new HashMap<>();
		try {
			int basecount = packagemasterRepository.getAllBaseCount();
			int addoncount = packagemasterRepository.getAllAddonCount();
			int paycount = channelRepository.getAllPayChannelCount();
			int ftacount = channelRepository.getAllFtaChannelCount();

			responseMap.put("Base Package", basecount);
			responseMap.put("Addon Package", addoncount);
			responseMap.put("Pay Channels", paycount);
			responseMap.put("FTA Channels", ftacount);

			if (responseMap.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
			} else {
				return ResponseEntity.ok(responseMap);

			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> getAllBaselistByExceptPackId(int operatorid, int castype, int type, int packageid,
			String role) {
		Map<String, Integer> responseMap = new LinkedHashMap<>();
		try {
			if (operatorid == 0 || castype == 0 || type == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

			if (role.equals(pt.admin)) {

				for (PackageMasterDTO p : packagemasterRepository.getBaseListAdminByTypeCastypeExceptPackid(type,
						castype, packageid)) {
					responseMap.put(p.getProductname() + "(" + p.getPackageid() + ")", p.getPackageid());
				}

			} else {
				for (PackageMaster p : c.getallBaseChannelsByCastypeOperatoridPackid(castype, operatorid, type,
						packageid)) {
					responseMap.put(p.getProductname() + "(" + p.getReferenceid() + ")", p.getId());
				}
			}
			if (responseMap.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No data available"));
			}
			return ResponseEntity.ok(responseMap);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getSearchSmartcard(String searchname) {
		List<String> smartcardlist = new ArrayList<>();
		try {
			if (searchname != null) {
				smartcardlist = subscribermstRepository.getSearchSmartcard("%" + searchname + "%");
				if (smartcardlist.isEmpty()) {
					return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));

				}
				return ResponseEntity.ok(smartcardlist);
			}

			return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("Please check your input"));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	public ResponseEntity<?> getCasFormActivationReport(String role, String searchname, int reporttype,
			HttpServletResponse response) {

		try {

//			boolean isReception = role.equals(pt.reception);
			// Split searchname
			System.out.println("searchname:" + searchname);
			String[] searchdetail = searchname.split("\\*\\*");
			if (searchdetail.length < 2) {
				return ResponseEntity.badRequest().body(new MessageResponse("Invalid searchname format"));
			}

			String smartcard = searchdetail[0];
			String boxid = searchdetail[1];

			System.out.println("smartcard" + smartcard + "boxid" + boxid);
			if (smartcard.equalsIgnoreCase("null") || smartcard.equalsIgnoreCase(null) || smartcard == null) {
				System.out.println("11111111111111111");
				return ResponseEntity.badRequest().body(new MessageResponse("Invalid searchname name"));

			}
			int subid = c.getSubIdBySmartcard(smartcard);
			return getCasformReport(subid, response);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

}
