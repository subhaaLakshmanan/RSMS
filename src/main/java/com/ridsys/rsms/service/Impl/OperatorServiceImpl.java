package com.ridsys.rsms.service.Impl;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.security.Signature;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjuster;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import org.apache.catalina.connector.Response;
import org.json.JSONObject;
import org.json.simple.parser.JSONParser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.codec.Decoder;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.ridsys.rsms.repository.RoleRepository;
import com.ridsys.rsms.repository.SmartcardAllocationRepository;
import com.ridsys.rsms.repository.SmartcardBillPaymentRepository;
import com.ridsys.rsms.repository.SmartcardPackageRepository;
import com.ridsys.rsms.repository.StreetMstRepository;
import com.ridsys.rsms.repository.SublcoRateRepository;
import com.ridsys.rsms.repository.SublcoRateUpdateHistoryRepository;
import com.ridsys.rsms.repository.SubscriberAccountsRepository;
import com.ridsys.rsms.repository.SubscriberMstRepository;
import com.ridsys.rsms.repository.UserRepository;
import com.ridsys.rsms.repository.UserRoleRepository;
import com.ridsys.rsms.repository.addonpackageRepository;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ridsys.rsms.DTO.AddonPackDTO;
import com.ridsys.rsms.DTO.AddonPackageDTO;
import com.ridsys.rsms.DTO.AllOpDTO;
import com.ridsys.rsms.DTO.AreaMstDTO;
import com.ridsys.rsms.DTO.DynamicReportDTO;
import com.ridsys.rsms.DTO.LcoPayoutResult;
import com.ridsys.rsms.DTO.MonthwiseLcoActivationCountDTO;
import com.ridsys.rsms.DTO.OperatorDTO;
import com.ridsys.rsms.DTO.Operator_permissionDTO;
import com.ridsys.rsms.DTO.Payout;
import com.ridsys.rsms.DTO.PayoutApiResponse;
import com.ridsys.rsms.DTO.PayoutSplitGroup;
import com.ridsys.rsms.DTO.PebTransaction;
import com.ridsys.rsms.DTO.RechargeLogDTO;
import com.ridsys.rsms.DTO.SplitPayout;
import com.ridsys.rsms.DTO.SplitResponse;
import com.ridsys.rsms.DTO.SplitTransaction;
import com.ridsys.rsms.DTO.StreetDTO;
import com.ridsys.rsms.DTO.SubscriberInfo;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.models.AreaMst;
import com.ridsys.rsms.models.Authentication;
import com.ridsys.rsms.models.DiscountMst;
import com.ridsys.rsms.models.DistributorCommission;
import com.ridsys.rsms.models.DistributorCommissionUpdateHistory;
import com.ridsys.rsms.models.Dummy;
import com.ridsys.rsms.models.ERole;
import com.ridsys.rsms.models.LcoBusiness;
import com.ridsys.rsms.models.Login;
import com.ridsys.rsms.models.Master;
import com.ridsys.rsms.models.MessageHistory;
import com.ridsys.rsms.models.MsoMaster;
import com.ridsys.rsms.models.OnlinePaymentLog;
import com.ridsys.rsms.models.Operator;
import com.ridsys.rsms.models.OperatorInvoice;
import com.ridsys.rsms.models.OperatorWalletShare;
import com.ridsys.rsms.models.PackageMaster;
import com.ridsys.rsms.models.PackagePlan;
import com.ridsys.rsms.models.Packages;
import com.ridsys.rsms.models.PaymentGatewayMaster;
import com.ridsys.rsms.models.RechargeLog;
import com.ridsys.rsms.models.RetailerMaster;
import com.ridsys.rsms.models.RetailerRechargeLog;
import com.ridsys.rsms.models.Role;
import com.ridsys.rsms.models.SmartcardAllocation;
import com.ridsys.rsms.models.SmartcardBillPayment;
import com.ridsys.rsms.models.StreetMst;
import com.ridsys.rsms.models.SubLcoRate;
import com.ridsys.rsms.models.SublcoRateUpdateHistory;
import com.ridsys.rsms.models.SubscriberAccounts;
import com.ridsys.rsms.models.SubscriberMst;
import com.ridsys.rsms.models.User;
import com.ridsys.rsms.models.UserRole;
import com.ridsys.rsms.models.smartcardRecharge;
import com.ridsys.rsms.repository.AreaMstRepository;
import com.ridsys.rsms.repository.AuthenticationRepository;
import com.ridsys.rsms.repository.DiscountMstRepository;
import com.ridsys.rsms.repository.DistributorCommissionRepository;
import com.ridsys.rsms.repository.DistributorCommissionUpdateHistoryRepository;
import com.ridsys.rsms.repository.DummyRepository;
import com.ridsys.rsms.repository.LcoBusinessRepository;
import com.ridsys.rsms.repository.LcoGroupMasterRepository;
import com.ridsys.rsms.repository.LoginRepository;
import com.ridsys.rsms.repository.MasterRepository;
import com.ridsys.rsms.repository.MessageHistoryRepository;
import com.ridsys.rsms.repository.MsoMasterRepository;
import com.ridsys.rsms.repository.OnlinePaymentLogRepository;
import com.ridsys.rsms.repository.OperatorInvoiceRepository;
import com.ridsys.rsms.repository.OperatorRepository;
import com.ridsys.rsms.repository.OperatorWalletShareRepository;
import com.ridsys.rsms.repository.PackageMasterRepository;
import com.ridsys.rsms.repository.PackagePlanRepository;
import com.ridsys.rsms.repository.PackagesRepository;
import com.ridsys.rsms.repository.PaymentGatewayMasterRepository;
import com.ridsys.rsms.repository.RechargeLogRepository;
import com.ridsys.rsms.repository.RetailerMasterRepository;
import com.ridsys.rsms.repository.RetailerRechargeLogRepository;
import com.ridsys.rsms.request.AreaRequest;
import com.ridsys.rsms.request.AreaUpdateRequest;
import com.ridsys.rsms.request.CreateOperatorRequest;
import com.ridsys.rsms.request.RechargeRequest;
import com.ridsys.rsms.request.StreetRequest;
import com.ridsys.rsms.request.StreetUpdateRequest;
import com.ridsys.rsms.responce.HybridCheckResult;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.responce.PagedResponse;
import com.ridsys.rsms.service.ClientIP;
import com.ridsys.rsms.service.HybridClient;
import com.ridsys.rsms.service.IsactiveService;
import com.ridsys.rsms.service.LcoLabelView;
import com.ridsys.rsms.service.OperatorService;
import com.ridsys.rsms.service.ProductTypeService;
import com.ridsys.rsms.service.UsernamePassword;
import javax.net.ssl.HttpsURLConnection;
import javax.persistence.ColumnResult;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import javax.validation.Valid;

@Service
public class OperatorServiceImpl implements OperatorService {
	@Autowired
	private OperatorRepository operatorsRepository;
	@Autowired
	private RoleRepository roleRepository;
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private PasswordEncoder encoder;
	@Autowired
	private LcoBusinessRepository businessRepository;
	@Autowired
	private LcoGroupMasterRepository lcogroupmasterRepository;
	@Autowired
	private IsactiveService is;
	@Autowired
	private ProductTypeService pt;
	@Autowired
	private CommonClass c;
	@Autowired
	private PaymentGatewayMasterRepository paymentgatewaymasterRepository;
	@Autowired
	private AreaMstRepository areamstRepository;
	@Autowired
	private StreetMstRepository streetmstRepository;
	@Autowired
	private RechargeLogRepository rechargelogRepository;
	@Autowired
	private PasswordEncoder passwordEncoder;
	@Autowired
	private ClientIP clientIP;

	@Autowired
	private UserRoleRepository userroleRepository;

	@Autowired
	private MsoMasterRepository msomasterRepository;

	@Autowired
	private AuthenticationRepository authenticationRepository;

	@Autowired
	private OperatorInvoiceRepository operatorinvoiceRepository;

	@Autowired
	private SubscriberMstRepository subscribermstRepository;

	@Autowired
	private UsernamePassword namecheck;

	@Autowired
	private LoginRepository loginRepository;

	@Autowired
	private SmartcardAllocationRepository smartallocRepository;

	@Autowired
	private OnlinePaymentLogRepository onlinepaymentlogRepository;

	@Autowired
	private DummyRepository dummyRepository;

	@Autowired
	private PackagesRepository packRepository;

	@Autowired
	private addonpackageRepository addonpackRepository;

	@Autowired
	private DiscountMstRepository discountmstRepository;

	@Autowired
	private DistributorCommissionRepository discommissionRepository;

	@Autowired
	private DistributorCommissionUpdateHistoryRepository discommissionUpdateHisRepository;

	@Autowired
	private MessageHistoryRepository msghisRepository;

	@Autowired
	private OperatorWalletShareRepository opwalletshareRepository;

	@Autowired
	private RetailerMasterRepository retailermasterRepository;

	@Autowired
	private PackagePlanRepository packPlanRepository;

	@Autowired
	private SmartcardBillPaymentRepository smartbillPaymentRepository;

	@Autowired
	private PackageManage pm;

	@Autowired
	private SmartcardPackageRepository smartpackRepository;

	@Autowired
	private SublcoRateRepository sublcoRateRepository;

	@Autowired
	private SublcoRateUpdateHistoryRepository sublcorateupdateHisRepository;

	@Autowired
	private RetailerRechargeLogRepository retailRechargeLogRepository;

	@Autowired
	private SubscriberAccountsRepository subAccountsRepository;

	@Autowired
	private PackageMasterRepository packmasterRepository;

	@Autowired
	private HybridClient hybridClient;

	@Autowired
	private MasterRepository masterRepository;

	private static final String[] MONTHS = { "January", "February", "March", "April", "May", "June", "July", "August",
			"September", "October", "November", "December" };

	// operator creation
	public ResponseEntity<?> createOperators(CreateOperatorRequest reqobj) {
		try {
			System.out.println("req:" + reqobj);
			// Check for empty userid or password
			if (reqobj.getUserid().isEmpty() || reqobj.getPassword().isEmpty()) {
				return ResponseEntity.badRequest().body(new MessageResponse("User ID or password cannot be empty."));
			}

			// Validate userid length
			if (reqobj.getUserid().length() < 5 || reqobj.getUserid().length() > 20) {
				return ResponseEntity.badRequest()
						.body(new MessageResponse("The username length should be between 5 and 20 characters."));
			}

			// Validate password length
			if (reqobj.getPassword().length() < 6 || reqobj.getPassword().length() > 20) {
				return ResponseEntity.badRequest()
						.body(new MessageResponse("The password length should be between 6 and 20 characters."));
			}

			// Check if userid already exists
			if (operatorsRepository.existsByUserid(reqobj.getUserid())) {
				return ResponseEntity.badRequest().body(new MessageResponse("The Userid is already in use."));
			}

			// Check if contact number already exists
			if (operatorsRepository.existsByContactnumber1(reqobj.getContactnumber1())) {
				return ResponseEntity.badRequest().body(new MessageResponse("The mobile number is already in use."));
			}

			// Additional check: Check if the username exists in another user repository
			if (userRepository.existsByUsername(reqobj.getUserid())) {
				return ResponseEntity.badRequest().body(new MessageResponse("Username is already taken."));
			}
			// Additional check:check if email exits in another user repository
			if (userRepository.existsByEmail(reqobj.getMail())) {
				return ResponseEntity.badRequest().body(new MessageResponse("Mail Id is already in use."));
			}

			if (reqobj.getOperatorname() == null || reqobj.getOperatorname().isEmpty() || reqobj.getAddress() == null
					|| reqobj.getAddress().isEmpty() || reqobj.getArea() == null || reqobj.getArea().isEmpty()
					|| reqobj.getContactnumber1() == null || reqobj.getContactnumber1().isEmpty()
					|| reqobj.getLcobusinessid() == null || reqobj.getState() == null || reqobj.getPincode() == null
					|| reqobj.getState().isEmpty() || reqobj.getPincode().isEmpty() || reqobj.getMail() == null
					|| reqobj.getMail().isEmpty() || reqobj.getNameheader() == null || reqobj.getNameheader().isEmpty()
					|| reqobj.getUserid() == null || reqobj.getUserid().isEmpty() || reqobj.getPassword() == null
					|| reqobj.getPassword().isEmpty() || reqobj.getRole() == null || reqobj.getRole().isEmpty()
					|| reqobj.getUsername() == null || reqobj.getUsername().isEmpty()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

			// Proceed with operator creation

			if (operatorCreation(reqobj)) {
				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Operator Created Successfully"));

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Operator Creation Failed"));

			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}

	public boolean operatorCreation(CreateOperatorRequest reqobj) {

		try {
			// Create the Operator object
			MsoMaster msoobj = c.getMsoMaster();
			boolean isopertor = reqobj.getRole().equals(is.operator);
			Operator isdisop = new Operator();
			boolean ischeckdistributor = is.false_isactive;
			if (isopertor) {
				isdisop = operatorsRepository.getOperatorByUserid(reqobj.getUsername());
				ischeckdistributor = operatorsRepository.checkIsDistributor(isdisop.getOperatorid()) > 0;
			}
			if (reqobj.getContactnumber2().isEmpty() || reqobj.getContactnumber2() == null) {
				reqobj.setContactnumber2(reqobj.getContactnumber1());
			} else {
				reqobj.setContactnumber2(reqobj.getContactnumber2());
			}

			HybridCheckResult result = c.checkhybridConfirmation(reqobj.getUserid(), reqobj.getContactnumber1(), msoobj,
					"ROLE_OPERATOR", 0l, reqobj.isIshybrid());
			boolean hybridcheck = false;
			if (result.hasError()) {
				// Handle error response
				ResponseEntity<?> error = result.getErrorResponse();
				System.out.println("Hybrid check failed with status: " + error.getStatusCode());
				System.out.println("Error body: " + error.getBody());

				// You can return this error if in a controller, or log/report it
				return false;
				// You can return this error if in a controller, or log/report it
			} else {
				// Handle success (true/false)
				if (result.getSuccess()) {
					hybridcheck = true;
					System.out.println("Hybrid check passed");
				} else {
					System.out.println("Hybrid check failed (but not due to HTTP error)");
					return false;

				}
			}

//			boolean hybridcheck = c.checkhybridConfirmation(reqobj.getUserid(), reqobj.getPassword(),
//					reqobj.getContactnumber1(), msoobj, reqobj.getRole(), 0l);
			System.out.println("hybridcheck:" + hybridcheck);

			if (hybridcheck) {

				Operator op = new Operator(reqobj.getUserid(), reqobj.getPassword(), reqobj.getOperatorname(),
						reqobj.getArea(), reqobj.getAddress(), reqobj.getState(), reqobj.getPincode(),
						reqobj.getContactnumber1(), reqobj.getContactnumber2(), Dateformat.getcurrentdatetime(),
						reqobj.getUsername(), reqobj.getMail(), lcogroupmasterRepository.getOneGroupId(),
						BigDecimal.valueOf(is.initial_double_value), reqobj.getNameheader(), reqobj.getLcobusinessid(),
						is.issactivetrue);

				// Save the Operator
				operatorsRepository.save(op);

				// Create and save the User object
				Set<Role> roles = new HashSet<>();
				Role operatorRole = roleRepository.findByName(ERole.ROLE_OPERATOR)
						.orElseThrow(() -> new RuntimeException("Error: Role is not found."));
				roles.add(operatorRole);

				User user = new User(reqobj.getUserid(), reqobj.getMail(), encoder.encode(reqobj.getPassword()),
						Dateformat.getcurrentdatetime(), reqobj.getUsername());
				userRepository.save(user);

				// create and save user role object

				// find userid
				Long userid = userRepository.finduseridbyUsername(reqobj.getUserid());
				// fing roleid
				int roleid = roleRepository.getRoleidByRoleName(is.operator);
				UserRole rl = new UserRole(userid, roleid);
				userroleRepository.save(rl);
// this code operator portal create lco if lco under distributor need to update this value
				int maxopid = operatorsRepository.getMaxOpId();
				if (ischeckdistributor) {
					String lcolist = isdisop.getLcolist();
					lcolist = lcolist != null ? lcolist : "0";
					lcolist = lcolist.endsWith(",") ? lcolist.substring(0, lcolist.length() - 1) : lcolist;
					lcolist = lcolist.startsWith(",") ? lcolist.substring(1, lcolist.length()) : lcolist;
					lcolist = lcolist + "," + maxopid;
					operatorsRepository.UpdateLcoList(lcolist, isdisop.getOperatorid());

					int lcogroupid = operatorsRepository.getlcogroupid(isdisop.getOperatorid());
					operatorsRepository.updateLcogroupId(maxopid, lcogroupid);
				}

				Operator opr = operatorsRepository.getOperatorByOperatorId(maxopid);

				// new

				System.out.println("ishybrid:" + reqobj.isIshybrid());
				if (msoobj.isIshybridmso() && !reqobj.isIshybrid()) {
					Long hybridid = c.createhybridoperatorAndUpdatehybridid(opr, "ROLE_OPERATOR", reqobj.getUsername());
					System.out.println("hybridid:" + hybridid);
					opr.setHybridid(hybridid);
					operatorsRepository.save(opr);

				}

				// Return true if both operations succeed
				return true;
			} else {
				return false;
			}

		} catch (Exception e) {

			System.out.println("Exception:" + e.getMessage());
			return false;
		}

	}

	public ResponseEntity<?> EditOperator(OperatorDTO reqobj) {

		// Fetch the operator by ID
		Operator opObj = operatorsRepository.getOperatorByOperatorId(reqobj.getOperatorid());
		MsoMaster msoobj = c.getMsoMaster();
		// Check if the operator exists
		if (opObj == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new MessageResponse("Operator Id not found"));
		}

		// Check if the mobile number or email address is already in use
		if (!reqobj.getContactnumber1().isEmpty()
				&& operatorsRepository.checkMobilenumber(reqobj.getContactnumber1(), opObj.getOperatorid()) > 0) {
			return ResponseEntity.badRequest().body(new MessageResponse("The mobile number is already in use!"));
		}

		if (reqobj.getUserid().length() < 5 || reqobj.getUserid().length() > 20) {
			return ResponseEntity.badRequest()
					.body(new MessageResponse("The username length should be between 5 and 20 characters."));
		}

		// Validate password length
		if (reqobj.getPassword().length() < 6 || reqobj.getPassword().length() > 20) {
			return ResponseEntity.badRequest()
					.body(new MessageResponse("The password length should be between 6 and 20 characters."));
		}
		if (!reqobj.getMail().isEmpty()
				&& operatorsRepository.checkEmailaddress(reqobj.getMail(), opObj.getOperatorid()) > 0) {
			String email = c.generateemail(reqobj.getOperatorname(), "rsr", "gmail.com");
			System.out.println("email*****:" + email);
			reqobj.setMail(email);
//			return ResponseEntity.badRequest().body(new MessageResponse("The email Id is already in use!"));
		}

		if (!reqobj.getUserid().isEmpty()
				&& operatorsRepository.checkUserId(reqobj.getUserid(), opObj.getOperatorid()) > 0) {
			String usid = c.generateUserid(reqobj.getOperatorname());
			System.out.println("userid:***" + usid);
			reqobj.setUserid(usid);
//			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Userid Already Exists"));
		}

		if (reqobj.getOperatorname() == null || reqobj.getOperatorname().isEmpty() || reqobj.getAddress() == null
				|| reqobj.getAddress().isEmpty() || reqobj.getArea() == null || reqobj.getArea().isEmpty()
				|| reqobj.getContactnumber1() == null || reqobj.getContactnumber1().isEmpty()
				|| reqobj.getLcobusinessid() == null || reqobj.getState() == null || reqobj.getPincode() == null
				|| reqobj.getState().isEmpty() || reqobj.getPincode().isEmpty() || reqobj.getMail() == null
				|| reqobj.getMail().isEmpty() || reqobj.getNameheader() == null || reqobj.getNameheader().isEmpty()
				|| reqobj.getUserid() == null || reqobj.getUserid().isEmpty() || reqobj.getPassword() == null
				|| reqobj.getPassword().isEmpty() || reqobj.getRole() == null || reqobj.getRole().isEmpty()
				|| reqobj.getUsername() == null || reqobj.getUsername().isEmpty() || reqobj.getPaymentid() == 0
				|| reqobj.getPaymentid() == null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

//		int roleid=roleRepository.getRoleidByRoleName("ROLE_OPERATOR");

		Long id = userRepository.finduseridbyUsername(opObj.getUserid());

//		Long id = userRepository.finduseridbyUsernameRoleid(opObj.getUserid(),roleid);

		if (!reqobj.getUserid().isEmpty() && userRepository.checkUsername(reqobj.getUserid(), id) > 0) {

			String usid = c.generateUserid(reqobj.getOperatorname());
			System.out.println("userid in users:***" + usid);
			reqobj.setUserid(usid);

//			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//					.body(new MessageResponse("Userid is Already exists in User"));
		}

		// additional check in user Repository
		if (!reqobj.getMail().isEmpty() && userRepository.checkEmail(reqobj.getMail(), id) > 0) {
			String email = c.generateemail(reqobj.getOperatorname(), "rsr", "gmail.com");
			System.out.println("email in users*****:" + email);
			reqobj.setMail(email);
//			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//					.body(new MessageResponse("Mail is already exists in User"));
		}

		// Additional check to user Repository
		if (!opObj.getUserid().isEmpty() && opObj.getUserid() != null) {
			System.out.println("useridold:" + opObj.getUserid());
			id = userRepository.finduseridbyUsername(opObj.getUserid());
			System.out.println("id" + id);

			if (id == null) {

				User u = new User();
				u.setUsername(reqobj.getUserid());
				u.setPassword(encoder.encode(reqobj.getPassword()));
				u.setEmail(reqobj.getMail());
				u.setCreateddate(Dateformat.getcurrentdatetime());
				u.setIsactive(is.true_isactive);
				u.setCreatedby(reqobj.getUsername());
				userRepository.save(u);

				Long maxid = userRepository.getMaxUserId();
				int roleid = roleRepository.getRoleidByRoleName(namecheck.rolename4);
				UserRole ur = new UserRole();
				ur.setUser_id(maxid);
				ur.setRole_id(roleid);
				userroleRepository.save(ur);

//				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//						.body(new MessageResponse("Userid is not exists in User"));
			}
//			else
//			{
//				User usr=userRepository.getUserById(id);
//				usr.setUsername(reqobj.getUserid());
//				userRepository.save(usr);
//			}
		}
		// Update user details if the password or email has changed
		if (!opObj.getPassword().equals(reqobj.getPassword()) || !opObj.getMail().equals(reqobj.getMail())
				|| !opObj.getUserid().equals(reqobj.getUserid())) {
			System.out.println("testingemailchange:******" + "userid:" + opObj.getUserid());
			userRepository.findByUsername(opObj.getUserid()).ifPresent(user -> {
//				System.out.println("useremailchange:**********");
				user.setEmail(reqobj.getMail());
				user.setUsername(reqobj.getUserid());
				user.setUpdateddate(Dateformat.getcurrentdatetime());
				user.setPassword(encoder.encode(reqobj.getPassword()));
				userRepository.save(user);
			});
		}
		//
		HybridCheckResult result = c.checkhybridConfirmation(reqobj.getUserid(), reqobj.getContactnumber1(), msoobj,
				"ROLE_OPERATOR", opObj.getHybridid(), reqobj.isIshybrid());

		boolean hybridcheck = false;
		if (result.hasError()) {
			// Handle error response
			ResponseEntity<?> error = result.getErrorResponse();
			System.out.println("Hybrid check failed with status: " + error.getStatusCode());
			System.out.println("Error body: " + error.getBody());
			Map<String, Object> smsbody = (Map<String, Object>) error.getBody();
			String responsemsg = smsbody.get("message").toString();
			System.out.println("responsemsg:" + responsemsg);
			// You can return this error if in a controller, or log/report it
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(responsemsg));
		} else {
			// Handle success (true/false)
			if (result.getSuccess()) {
				hybridcheck = true;
				System.out.println("Hybrid check passed");
			} else {
				System.out.println("Hybrid check failed (but not due to HTTP error)");
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Hybrid check failed (but not due to HTTP error"));
			}
		}
		System.out.println("hybridcheck:" + hybridcheck);
		if (msoobj.isIshybridmso()) {
			if (opObj.getHybridid() != 0) {
				boolean status = Boolean.parseBoolean(opObj.getIsactive());
				ResponseEntity<?> response = hybridClient.EditUser(reqobj.getRole(), reqobj.getUserid(),
						reqobj.getOperatorname(), reqobj.getContactnumber1(), reqobj.getPassword(), reqobj.getArea(),
						opObj.getHybridid(), status);
				System.out.println("response:" + response);
			}
		}

		if (hybridcheck) {

			// Update operator details
			opObj.setOperatorname(reqobj.getOperatorname());
			opObj.setArea(reqobj.getArea());
			opObj.setAddress(reqobj.getAddress());
			opObj.setContactnumber1(reqobj.getContactnumber1());
			opObj.setMail(reqobj.getMail());
			opObj.setState(reqobj.getState());
			opObj.setPassword(reqobj.getPassword());
			opObj.setPincode(reqobj.getPincode());
			opObj.setNameheader(reqobj.getNameheader());
			opObj.setLcobusinessid(reqobj.getLcobusinessid());
			opObj.setIsactive(String.valueOf(opObj.getIsactive()));
			opObj.setPaymentid(reqobj.getPaymentid());
			opObj.setNameheader(reqobj.getNameheader());
			opObj.setUserid(reqobj.getUserid());

			// Save the updated operator
			Operator updatedop = operatorsRepository.save(opObj);

			return ResponseEntity.status(HttpStatus.OK)
					.body(new MessageResponse("Operator Details Editied Successfully"));

		} else {
			return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Operator Details Editied Failed"));
		}

	}

	// opertor permission edit
	public ResponseEntity<?> EditOperatorPermission(Operator_permissionDTO reqobj) {
		// fetch operator details

		Operator opObj = operatorsRepository.getOperatorByOperatorId(reqobj.getOperatorid());
		// check operator is exists
		if (opObj == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new MessageResponse("Operator Id not found"));
		}
		if (reqobj.getRole() == null || reqobj.getRole().isEmpty() || reqobj.getUsername() == null
				|| reqobj.getUsername().isEmpty() || reqobj.getIslabel() == null
				|| reqobj.getOnlinepaymentstatus() == null || reqobj.getOfflinepaymentsublco() == null
				|| reqobj.getEnableforce() == null || reqobj.getWalletshare() == null || reqobj.getBulk() == null
				|| reqobj.getRecurring() == null || reqobj.getIscancel() == null || reqobj.getFullrefund() == null
				|| reqobj.getIsridpay() == null || reqobj.getPlan() == null || reqobj.getDate() == null
				|| reqobj.getDatetodate() == null || reqobj.getIsactive() == null || reqobj.getSubscriberlock() == null
				|| reqobj.getIsremote() == null || reqobj.getIschat() == null || reqobj.getIsdateadjust() == null
				|| reqobj.getIssuspend() == null || reqobj.getIscollection() == null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
		// update the permission
		opObj.setIslabel(reqobj.getIslabel());
		opObj.setIsonlinepayment(reqobj.getOnlinepaymentstatus());
		opObj.setSublcorecharge(reqobj.getOfflinepaymentsublco());
		opObj.setEnableforce(reqobj.getEnableforce());
		opObj.setIswalletshare(reqobj.getWalletshare());
		opObj.setIsbulk(reqobj.getBulk());
		opObj.setIsrecurring(reqobj.getRecurring());
		opObj.setIscancel(reqobj.getIscancel());
		opObj.setIsfullrefund(reqobj.getFullrefund());
		opObj.setIsridpay(reqobj.getIsridpay());
		opObj.setIsplan(reqobj.getPlan());
		opObj.setIsdate(reqobj.getDate());
		opObj.setIsdatetodate(reqobj.getDatetodate());
		opObj.setIsactive(String.valueOf(reqobj.getIsactive()));
		opObj.setSubscriberlock(reqobj.getSubscriberlock());
		opObj.setIsremote(reqobj.getIsremote());
		opObj.setIschat(reqobj.getIschat());
		opObj.setIsdateadjust(reqobj.getIsdateadjust());
		opObj.setIssuspend(reqobj.getIssuspend());
		opObj.setIscollection(reqobj.getIscollection());
		// save the operator permission
		operatorsRepository.save(opObj);

		subscribermstRepository.updatIslock(reqobj.getSubscriberlock(), reqobj.getOperatorid());
		MsoMaster msoobj = c.getMsoMaster();
		if (msoobj.isIshybridmso()) {
			if (opObj.getHybridid() != 0) {
				boolean status = Boolean.parseBoolean(opObj.getIsactive());
				ResponseEntity<?> response = hybridClient.EditUser(reqobj.getRole(), opObj.getUserid(),
						opObj.getOperatorname(), opObj.getContactnumber1(), opObj.getPassword(), opObj.getArea(),
						opObj.getHybridid(), status);
				System.out.println("response:" + response);
			}
		}

		return ResponseEntity.ok(new MessageResponse("Operator Permission Updated Successfully"));
	}

	public ResponseEntity<?> createLcoBusiness(String name) {

		// check name is empty or null
		if (name == null || name.isEmpty()) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));

		}
		// check name is already exists or not
		if (businessRepository.existsByName(name)) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new MessageResponse("The business name is already exists"));

		}
		// create and save the new lco business
		LcoBusiness lcoobj = new LcoBusiness(name, is.true_isactive, Dateformat.getcurrentdatetime());
		businessRepository.save(lcoobj);
		return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Lco Business name Created Successfully"));

	}

	public ResponseEntity<?> getOperatorList(int type, String role, String username) {
		Map<String, Integer> operatorlist = new HashMap<>();
		try {
//			System.out.println("*****type******" + type);
			boolean isoperator = role.equals(is.operator);
			boolean isactive = type == 1 ? is.true_isactive : is.false_isactive;
			System.out.println("***********" + isactive);
			if (isoperator) {
				Operator op = operatorsRepository.getOperatorByUserid(username);
				if (op == null) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Operator Not found"));

				}
				int opid = op.getOperatorid();
				boolean isdistributor = op.isIsdistributor();
				if (isdistributor) {
					String oplist = op != null ? op.getLcolist() : "0";
					oplist = oplist.endsWith(",") ? oplist.substring(0, oplist.length() - 1) : oplist;
					oplist = oplist + "," + opid;
					List<Integer> intoplist = Arrays.stream(oplist.split(",")).map(String::trim).map(Integer::parseInt)
							.collect(Collectors.toList());
					operatorlist = c.getOperatorlistByDisOperator(intoplist);
					return ResponseEntity.ok(operatorlist);
				} else {
					operatorlist = c.getOperatorlistByOpid(opid);
					return ResponseEntity.ok(operatorlist);
				}
			}
			operatorlist = c.getOperatorlist(isactive);
			return ResponseEntity.ok(operatorlist);

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
		}

	}

	public ResponseEntity<?> gelcoBusinessList() {
		Map<String, Object> responsemap = new HashMap<>();
		try {

			for (LcoBusiness l : businessRepository.getAllActiveLcoBusiness()) {
				String key = l.getName() + "(" + l.getId() + ")";
				responsemap.put(key, l.getId());
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
		if (!responsemap.isEmpty()) {
			return ResponseEntity.ok(responsemap);
		} else {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		}
	}

	public ResponseEntity<?> getPaymentGatewayList() {
		Map<String, Object> responsemap = new HashMap<>();
		try {

			for (PaymentGatewayMaster pg : paymentgatewaymasterRepository.getAllPaymentgatewayList()) {
				responsemap.put(pg.getGatewayname() + "(" + pg.getId() + ")", pg.getId());
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
		if (!responsemap.isEmpty()) {
			return ResponseEntity.ok(responsemap);
		} else {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		}

	}

	public ResponseEntity<?> getOperatorDetails(String role, int operatorid) {

		try {
			// Initialize the list of operators
			List<OperatorDTO> list = new ArrayList<>();

//			// Determine visibility based on the role
//			boolean isVisible = role.equals(pt.lco);
			boolean isReception = role.equals(pt.reception);

			// Fetch the list of operators based on the role and operator ID
			if (operatorid == 0) {

				if (isReception) {
					list = operatorsRepository.getAllOperatorListReception();
				} else {
					list = operatorsRepository.getAllOperatorList();
				}
			} else {
				// Fetch details for a specific operator
				if (isReception) {
					list = operatorsRepository.getOperatorlistByOperatoridReception(operatorid);
				} else {
					list = operatorsRepository.getOperatorlistByOperatorid(operatorid);

				}
				System.out.println("list size:" + list.size());
				if (list.size() == 0) {
					list = operatorsRepository.getOperatorEmptyDataByOperatorid(operatorid);// getting newly added so
																							// package data not exisitng
																							// operator data
				}
			}

			// Return response based on the content of the list
			if (!list.isEmpty()) {
				return ResponseEntity.ok(list);
			} else {
				return ResponseEntity.noContent().build();
			}

		} catch (Exception e) {
			// Return a bad request response with the error message
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getAllOperatorDetails() {
		List<Map<String, Object>> list = new ArrayList<>();
		try {
			List<AllOpDTO> oplist = operatorsRepository.getAllOprList();

			for (AllOpDTO o : oplist) {
				Map<String, Object> responsemap = new HashMap<>();
				responsemap.put("operatorid", o.getOperatorid());
				responsemap.put("operatorname", o.getOperatorname());
				responsemap.put("contactnumber1", o.getContactnumber1());
				list.add(responsemap);
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
		if (list.isEmpty()) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("No content"));
		} else {
			return ResponseEntity.ok(list);
		}

	}

	public ResponseEntity<?> getAreaListByOperatorId(int operatorid) {
		List<AreaMstDTO> list = new ArrayList<>();
		try {
			if (operatorid != 0) {
				list = areamstRepository.getAllAreaListByOperatorId(operatorid);
			}
		} catch (Exception e) {
			System.out.println();
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
		if (list.size() > 0) {
			return ResponseEntity.ok(list);

		} else {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		}
	}

	public ResponseEntity<?> createArea(AreaRequest area) {
		try {
			// check name is empty or null
			if (area.getName() == null || area.getName().isEmpty() || area.getPincode() == 0
					|| area.getPincode() == null || area.getOperatorid() == 0 || area.getOperatorid() == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));

			}
			// check name is already exists or not
			if (areamstRepository.CheckNameByAreaNameOperatorId(area.getName(), area.getOperatorid()) > 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("The Area name is already exists"));

			}

			// create and save the new area mst
			AreaMst am = new AreaMst(area.getName(), area.getPincode(), is.true_isactive, area.getOperatorid(),
					Dateformat.getCurrentDatetime());
			areamstRepository.save(am);
			return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Area name Created Successfully"));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}

	public ResponseEntity<?> UpdateArea(AreaUpdateRequest area) {
		try {
			// check name is empty or null
			if (area.getName() == null || area.getName().isEmpty() || area.getPincode() == 0
					|| area.getPincode() == null || area.getOperatorid() == 0 || area.getOperatorid() == null
					|| area.getId() == 0 || area.getIsdelete() == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));

			}
			AreaMst a = areamstRepository.getById(area.getId());
			// check name is already exists or not
			if (areamstRepository.CheckNameByAreaNameOperatorIdAndId(area.getName(), a.getId(),
					area.getOperatorid()) > 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("The Area name is already exists"));

			}
			System.out.println("isdelete:" + area.getIsdelete());
// Update and save the existing area mst
			a.setName(area.getName());
			a.setPincode(area.getPincode());
			a.setIsdelete(area.getIsdelete());
			a.setOperatorid(area.getOperatorid());
			a.setUpdateddate(Dateformat.getCurrentDatetime());
			areamstRepository.save(a);
			return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Area Updated Successfully"));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	public ResponseEntity<?> getAreaDetailsById(int id) {
		AreaMstDTO area = new AreaMstDTO();
		try {
			// find area details by id
			area = areamstRepository.getAreaById(id);
			// check area is found or not
			if (area != null) {
				return ResponseEntity.ok(area);
			} else {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new MessageResponse("Area Not Found"));
			}
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> getStreetListByAreaId(int areaid) {
		List<StreetDTO> list = new ArrayList<>();
		try {
			// check area is exist or not
			if (areaid != 0) {
				list = streetmstRepository.getAllStreetListByAreaId(areaid);
			}
		} catch (Exception e) {
			System.out.println();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
		if (list.size() > 0) {
			return ResponseEntity.ok(list);

		} else {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		}
	}

	public ResponseEntity<?> createStreet(StreetRequest street) {
		try {
			// check street name is empty or null
			if (street.getStreetname() == null || street.getStreetname().isEmpty() || street.getAreaid() == 0
					|| street.getAreaid() == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));

			}
			// check street name is already exists or not
			if (streetmstRepository.existsByName(street.getStreetname(), street.getAreaid()) > 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("The Street name is already exists"));

			}

			// create and save the new area mst
			StreetMst sm = new StreetMst(street.getStreetname(), street.getAreaid(), is.true_isactive,
					Dateformat.getcurrentdatetime());
			streetmstRepository.save(sm);

			return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Street name Created Successfully"));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> UpdateStreet(StreetUpdateRequest street) {
		try {
			// check name is empty or null
			if (street.getStreetname() == null || street.getStreetname().isEmpty() || street.getAreaid() == 0
					|| street.getAreaid() == null || street.getId() == 0 || street.getIsdelete() == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));

			}
			StreetMst st = streetmstRepository.getById(street.getId());
			// check name is already exists or not
			if (streetmstRepository.checkName(street.getStreetname(), street.getAreaid(), street.getId()) > 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("The Street name is already exists"));

			}
			System.out.println("Streetisdelete:" + street.getIsdelete());
			// Update and save the existing area mst
			st.setName(street.getStreetname());
			st.setAreaid(street.getAreaid());
			st.setIsdelete(street.getIsdelete());
			st.setUpdateddate(Dateformat.getCurrentDatetime());
			streetmstRepository.save(st);
			return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Street Updated Successfully"));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> getStreetDetailsById(int id) {
		StreetDTO st = new StreetDTO();
		try {
			// get street details
			st = streetmstRepository.getStreetById(id);
			// check if street is available or not
			if (st != null) {
				return ResponseEntity.ok(st);
			} else {
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(new MessageResponse("Street details not found"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	public ResponseEntity<?> getrechargeDetailsforPieChart(int packageid, int operatorid) {

		// initialize the response map
		Map<String, Object> responseMap = new HashMap<>();
		// Define month names
		String[] months = { "January", "February", "March", "April", "May", "June", "July", "August", "September",
				"October", "November", "December" };

		// Check if packageid is valid
		if (packageid <= 0) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
//		if(packageid==0)
//		{
//			
//			List<RechargeLogDTO> baselist=rechargelogRepository.getRechargeDetailsForPieChart(pt.addontype, operatorid);//2 is base for transaction group type
//			List<RechargeLogDTO> addonlist=rechargelogRepository.getRechargeDetailsForPieChart(pt.channeltype, operatorid);// 3 is addon for transaction group type
//			List<RechargeLogDTO> alacartelist=rechargelogRepository.getRechargeDetailsForPieChart(pt.userAgent4, operatorid);// 4 id alacarte for transaction group type 
//			
//			
//			
//		}
		try {
			// Retrieve recharge log details
			System.out.println("testing:*****" + "packageid" + packageid + "operatorid" + operatorid);
			List<RechargeLogDTO> list = rechargelogRepository.getRechargeDetailsForPieChart(packageid, operatorid);
//			System.out.println("size:&&&&" + list.size());
			// Process the list to set month names
			for (RechargeLogDTO rl : list) {
				int monthIndex = 0;
				if (rl.getMonth() != null) {
					monthIndex = Integer.parseInt(rl.getMonth());
				}
//				System.out.println("testing:*****" + rl.getMonth());
				// Adjust for zero-based index if necessary
				monthIndex--;

				// Set the month name if valid
				if (monthIndex >= 0 && monthIndex < months.length) {
					String monthName = months[monthIndex];
					rl.setMonthname(monthName);
				}
			}
			// find the first day of year
			LocalDate now = LocalDate.now(); // 2024-09-01
			LocalDate firstDay = now.with(TemporalAdjusters.firstDayOfYear());
			// find the total amount

			double totalamount = rechargelogRepository.getTotalRechargeAmountByOpidAndPackidAndFirstday(packageid,
					operatorid, firstDay.toString());

			// prepare the response map
			responseMap.put("rechargelist", list);
			responseMap.put("totalamount", totalamount);

			// Return response based on list size

			if (!list.isEmpty()) {
				return ResponseEntity.ok(responseMap);
			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
			}

		} catch (Exception e) {
			// Log the exception if possible
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("An error occurred while processing your request"));
		}
	}

	@Override
	public ResponseEntity<?> getrechargeDetailsforBarChart(int operatorid) {
		// initialize the response map
		Map<String, Object> responseMap = new HashMap<>();
		// Define month names

		// Check if packageid is valid
		if (operatorid <= 0) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

		try {
			// Retrieve recharge log details for all package
			List<RechargeLogDTO> baselist = getRechargeDetailsForType(pt.transactionbasetype, operatorid);
			List<RechargeLogDTO> addonlist = getRechargeDetailsForType(pt.transactionaddontype, operatorid);
			List<RechargeLogDTO> alacartelist = getRechargeDetailsForType(pt.transactionalacartetype, operatorid);

			// Prepare data for response

			Map<String, Integer> baseMap = mapRechargeLogDetails(baselist);
			Map<String, Integer> addonMap = mapRechargeLogDetails(addonlist);
			Map<String, Integer> alacarteMap = mapRechargeLogDetails(alacartelist);

			// populate response map
			responseMap.put("baselist", baseMap);
			responseMap.put("addonlist", addonMap);
			responseMap.put("alacartelist", alacarteMap);

			// Return response

			return ResponseEntity.ok(responseMap);

		} catch (Exception e) {
			// Log the exception if possible
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("An error occurred while processing your request"));
		}
	}

	private List<RechargeLogDTO> getRechargeDetailsForType(int transactionType, int operatorid) {
		return rechargelogRepository.getRechargeDetailsforBarchart(transactionType, operatorid);
	}

	private Map<String, Integer> mapRechargeLogDetails(List<RechargeLogDTO> list) {
		Map<String, Integer> map = new HashMap<>();
		for (RechargeLogDTO rl : list) {
			int monthIndex = Integer.parseInt(rl.getMonth()) - 1; // Adjust for zero-based index
			if (monthIndex >= 0 && monthIndex <= MONTHS.length) {
				rl.setMonthname(MONTHS[monthIndex]);
				map.put(rl.getMonthname(), rl.getCount());
			}
		}
		return map;
	}

	@Override
	public ResponseEntity<?> checkRechargeCredentials(String userid, String password, String role, int type) {
		List<RechargeLogDTO> list = new ArrayList<>();
		boolean response = false;
		try {
			// Check if the user exists and the password matches
//			User u = userRepository.getLoginDetails(userid);
			System.out.println("userid:" + userid + "password:" + password + "type:" + type);
			if (type == 1) {
				role = is.lco;
			} else {
				role = is.adminrecharge;
			}
			Login au = loginRepository.checkusernameAndPassword(userid, password, role);
//			Authentication au = authenticationRepository.getByUsernameAndPassword(userid, password, type);
//			System.out.println("dpbassword" + u.getPassword() + "converpassword");
//			if (u != null && passwordEncoder.matches(password, u.getPassword())) {
//				// Check if the role is valid
//				Integer roleid = roleRepository.getRoleidByRoleName(role);

			if (au != null) {
//				System.out.println("role:" + roleid);
//				if (roleid != null && roleid != 0) {
				response = true;
				// Get current date
				String curdate = Dateformat.getcurrentdate_ymd();
				list = rechargelogRepository.getRechargeListByFromdateTodate(curdate, curdate);
//				}
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}

		if (response) {
			if (!list.isEmpty()) {
				return ResponseEntity.status(HttpStatus.OK).body(list);
			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
			}
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Login details mismatched"));
		}
	}

	public ResponseEntity<?> getRechargeDetailsByFromDateTodateOperatorid(String fromdate, String todate,
			int operatorid, String role) {
		List<RechargeLogDTO> list = new ArrayList<>();
		try {
//			boolean isreception = role.equals(pt.reception) ? true : false;
			fromdate = fromdate == null || fromdate.equals("undefined") || fromdate.equals("null")
					? Dateformat.getcurrentdate_ymd()
					: fromdate;
			todate = todate == null || todate.equals("undefined") || todate.equals("null")
					? Dateformat.getcurrentdate_ymd()
					: todate;
			System.out.println("fromdate:" + fromdate + "todate:" + todate + "operatorid:" + operatorid);
			if (operatorid == 0) {
				list = rechargelogRepository.getRechargeListByFromdateTodate(fromdate, todate);
			} else {
				list = rechargelogRepository.getRechargeListByFromdateTodateOpid(fromdate, todate, operatorid);
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
		if (list.size() > 0) {
			return ResponseEntity.status(HttpStatus.OK).body(list);
		} else {

			return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
		}
	}

	public ResponseEntity<?> BulkOperatorRecharge(List<Integer> operatorlist, double amount, String remarks) {
		if (operatorlist.isEmpty()) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}

		boolean result = true;

		try {
			int month = Dateformat.getduemonth();
			int year = Dateformat.getdueyear();

			for (Integer operatorId : operatorlist) {
				// Fetch operator balance
				double opBal = operatorsRepository.getOperatorByOperatorId(operatorId).getBalance().doubleValue();
				long billNo = rechargelogRepository.getMaxBillNo(month, year);

				// Create and populate RechargeLog
				RechargeLog rl = new RechargeLog();
				rl.setTransactionGroupType(pt.rechargetype);// 1 recharge
				rl.setTransactionType(pt.transactiontype);// 0 for transaction type
				rl.setPaymentMode(pt.cashpaymenttype);// 1 for cash
				rl.setBillNo(billNo + 1);
				double curBal = opBal + amount;
				rl.setReferenceId(String.valueOf(operatorId));
				rl.setOldBalance(opBal);
				rl.setCurrentBalance(curBal);
				rl.setOperatorId(operatorId);
				rl.setLcoAmount(amount);
				rl.setTransactionRemarks1(remarks);
				rl.setTransactionDate(Dateformat.getCurrentDatetime());

				// Save RechargeLog
				rechargelogRepository.save(rl);

				// Update operator balance only if the recharge log is saved successfully
				if (operatorsRepository.updateCreditBalance(curBal, operatorId) <= 0) {
					result = false;

				}
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

		if (result) {
			return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Bulk recharge updated successfully"));
		} else {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("Bulk recharge updated failed"));
		}
	}

	public ResponseEntity<?> singleOperatorRecharge(RechargeRequest recharge, HttpServletRequest request) {
		boolean result = false;
		try {
			if (recharge.getOperatorid() != 0 && recharge.getAmount() != 0) {

				int month = Dateformat.getduemonth();
				int year = Dateformat.getdueyear();
				long bill_no = rechargelogRepository.getMaxBillNo(month, year);
				double cur_bal;
				double op_bal = operatorsRepository.getOperatorByOperatorId(recharge.getOperatorid()).getBalance()
						.doubleValue();
				RechargeLog rl = new RechargeLog();
				rl.setTransactionGroupType(1);
				rl.setTransactionType(1);
				cur_bal = op_bal + recharge.getAmount();
				System.out.println(
						"ip" + clientIP.getClientIpAddress(request) + "remoteaddress:" + request.getRemoteAddr());
				rl.setTransactionRemarks2(
						request.getRemoteAddr() + "," + recharge.getRole() + "," + recharge.getUsername());
				rl.setReferenceId(String.valueOf(recharge.getOperatorid()));
				rl.setOldBalance(op_bal);
				rl.setCurrentBalance(cur_bal);
				rl.setBillNo(bill_no + 1);
				rl.setTransactionDate(Dateformat.getCurrentDatetime());
				rl.setTransactionRemarks1(recharge.getRemarks());
				rl.setOperatorId(recharge.getOperatorid());
				rl.setLcoAmount(recharge.getAmount());
				rl.setPaymentMode(recharge.getPaymenttypeid());

				rechargelogRepository.save(rl);
				if (rl != null) {
					if (operatorsRepository.updateCreditBalance(cur_bal, recharge.getOperatorid()) > 0) {
						result = true;
					}
				}

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
		if (result) {
			return ResponseEntity.status(HttpStatus.OK)
					.body(new MessageResponse("Operator amount recharged successfully"));
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Operator recharge failed"));
		}
	}

	public ResponseEntity<?> getRechargeDetailsByDate(String date) {
		Map<String, Object> responseMap = new HashMap<>();
		try {
			if (date == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please provide a valid date"));
			}

			System.out.println("date:" + date + "type:" + pt.rechargetransactiontype);
			// Fetch recharge details and calculate totals
			List<RechargeLogDTO> list = rechargelogRepository
					.getRechargeDetaislByTransactionDateAndTransactionGroupType(date, pt.rechargetransactiontype);
			System.out.println("list:" + list.size());
			double totalAmount = rechargelogRepository
					.getTotalRechargeAmountByTransactionDateAndTransactionGroupType(date, pt.rechargetransactiontype);
			System.out.println("totalAmount:" + totalAmount);
			double deductionAmount = rechargelogRepository
					.getTotalDeductAmountByTransactionDateAndTransactionGroupType(date, pt.deductiontransactiontype);
			double total = totalAmount - deductionAmount;
//			System.out.println("total:" + total);
//			System.out.println("list:" + list.size());
			// Populate response map
			responseMap.put("rechargelist", list);
			responseMap.put("Size", list.size());
			responseMap.put("totalamount", total);

			// Determine response status based on content
			if (responseMap.isEmpty() || list.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT)
						.body(new MessageResponse("No content found for the given date"));
			}

			return ResponseEntity.ok(responseMap);

		} catch (Exception e) {

			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	public ResponseEntity<?> getRechargeDetailsByYearAndMonth(int month, int year) {
		Map<String, Object> responseMap = new HashMap<>();
		try {
			if (year == 0 || month == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please provide a valid month and year"));
			}

			// Fetch recharge details and calculate totals
			List<RechargeLogDTO> list = rechargelogRepository
					.getRechargeDetailsByYearMonthAndTransactionGroupType(month, year, pt.rechargetransactiontype);
			double totalAmount = rechargelogRepository.getTotalRechargeAmountByMonthYearTransactionGrouptype(month,
					year, pt.rechargetransactiontype);
			double deductionAmount = rechargelogRepository.getTotalDeductAmountByMonthYearAndTransactionGroupType(month,
					year, pt.deductiontransactiontype);
			double total = totalAmount - deductionAmount;

			// Populate response map
			responseMap.put("rechargelist", list);
			responseMap.put("Size", list.size());
			responseMap.put("totalamount", total);

			// Determine response status based on content
			if (responseMap.isEmpty() || list.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT)
						.body(new MessageResponse("No content found for the given year and month"));
			}

			return ResponseEntity.ok(responseMap);

		} catch (Exception e) {

			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	public ResponseEntity<?> getRechargeDetailsByYear(int year) {
		Map<String, Object> responseMap = new HashMap<>();
		try {
			if (year == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please provide a valid year"));
			}

			// Fetch recharge details and calculate totals
			List<RechargeLogDTO> list = rechargelogRepository.getRechargeDetailsByYearAndTransactionGroupType(year,
					pt.rechargetransactiontype);
			double totalAmount = rechargelogRepository.getTotalRechargeAmountByYearAndTransactionGroupType(year,
					pt.rechargetransactiontype);
			double deductionAmount = rechargelogRepository.getTotalDeductAmountByYearAndTransactionGroupType(year,
					pt.deductiontransactiontype);
			double total = totalAmount - deductionAmount;

			// Populate response map
			responseMap.put("rechargelist", list);
			responseMap.put("Size", list.size());
			responseMap.put("totalamount", total);

			// Determine response status based on content
			if (responseMap.isEmpty() || list.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT)
						.body(new MessageResponse("No content found for the given Year"));
			}

			return ResponseEntity.ok(responseMap);

		} catch (Exception e) {

			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	public ResponseEntity<?> getRefundDetailsByOperatorId(int operatorid, boolean isenablesmartcard) {
		List<RechargeLogDTO> list = new ArrayList<>();
		try {

			boolean mvclient = msomasterRepository.getMsoMasterDetails().getMsoName().contains(pt.ajkmsoname);
			if (!mvclient) {
//				int refundtype=2;
//				String  header = "Do You Want To Detuct Amount From OPERATOR  Account?";
				// Fetch refund details for the given operator ID and transaction type
				list = rechargelogRepository.getRefundDetailsByTransactionGroupTypeAndOperatorid(operatorid,
						pt.rechargetransactiontype);
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
		if (list.size() > 0) {
			return ResponseEntity.ok(list);
		} else {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content for given input"));
		}

	}

	public ResponseEntity<?> getRefundDetailsByOperatoridSmartcard(int operatorid, String smartcard) {
		List<RechargeLogDTO> list = new ArrayList<>();

		try {
			if (smartcard != null && operatorid != 0) {
//				int refund_type = 1;
//               String header = "Do You Want To Refund Amount To OPERATOR Account ?";
				// Fetch refund details for the given operator ID and transaction type
				list = rechargelogRepository.getRefundDetailsByreferenceIdAndTransactionGroupTypeAndOperatorid(
						smartcard, pt.refundtransactiontype, operatorid);
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
		if (list.size() > 0) {
			return ResponseEntity.ok(list);
		} else {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content for given input"));
		}
	}

	public ResponseEntity<?> getRechargeDetailsById(int id)

	{
		RechargeLog rl = new RechargeLog();
		try {
			if (id != 0) {

				rl = rechargelogRepository.getById(id);

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
		if (rl != null) {
			return ResponseEntity.ok(rl);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("No data for given input"));
		}
	}

	public ResponseEntity<?> checkMsoCredentials(String userid, String password, String role) {

		try {
			// Check if the mso userid exists and the password matches
			MsoMaster mso = msomasterRepository.getMsoMasterDetailsByMsouseridAndMsomasterpassword(userid, password);
			if (mso != null) {
				if (role.equals(pt.refundrole)) {
					return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Login details matched"));

				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Role is mismatched"));
				}
			} else {
				return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
						.body(new MessageResponse("Login details mismatched"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}

	}

	public ResponseEntity<?> RefundAmount(int id, double amount, String remarks, int operatorid,
			boolean isenablesmartcard, HttpServletRequest request) {

		boolean result = false;
		String packname = "";
		System.out.println("isenablesmartcard****:" + isenablesmartcard);
		try {

			if (id != 0 && remarks != null && amount != 0) {

				Operator op = operatorsRepository.getOperatorByOperatorId(operatorid);
				String ip = request.getRemoteAddr();
				String refund_date = Dateformat.getcurrentdates();
				RechargeLog rcl = rechargelogRepository.getById(id);
				String extra3 = rcl.getExtra3() != null ? rcl.getExtra3() : "0";

				packname = c.getPackageMasterByBase(rcl.getPackageId()).getProductname();
				RechargeLog rl = new RechargeLog();
				int transaction_group_type = 0;
				int transaction_type = 0;
				String is_refund_type = "0";
				double balance = 0.0;
				int refund_type = isenablesmartcard ? 1 : 2;
				if (refund_type == 1) {

					if (extra3.equals("4") && rcl.getExtra1() != null) {
						RetailerMaster rm = retailermasterRepository.getByRetailerId(Integer.parseInt(rcl.getExtra1()));
						balance = rm.getBalance().doubleValue() + amount;
						rl.setOldBalance(rm.getBalance().doubleValue());
					} else {

						balance = op.getBalance().doubleValue() + amount;
						rl.setOldBalance(op.getBalance().doubleValue());
					}

					transaction_group_type = 5; // for refund to lco account - credit to lco
					transaction_type = 3;//
					if (rcl.getTransactionGroupType() == 2) {
						is_refund_type = "MSO:::PACKAGE";
					} else if (rcl.getTransactionGroupType() == 3) {
						is_refund_type = "MSO:::ADDON";
					} else if (rcl.getTransactionGroupType() == 4) {
						is_refund_type = "MSO:::ALACARTE";
					}

					rl.setTransactionRemarks1(rcl.getTransactionRemarks1());
					rl.setTransactionRemarks2("RECHARGE_LOG_ID:::" + rcl.getId());

				} else if (refund_type == 2) {
					balance = op.getBalance().doubleValue() - amount;
					transaction_group_type = 6; // for detuction from lco account -debit from lco
					transaction_type = 6;
					is_refund_type = "MSO:::RECHRAGE";
//					rl.setId(rcl.getId());
					rl.setTransactionRemarks2("RECHARGE_LOG_ID:::" + rcl.getId());
					rl.setOldBalance(op.getBalance().doubleValue());
				}

				rl.setLcoAmount(amount);
				rl.setCurrentBalance(balance);
				rl.setPaymentMode(1);// for cash
				rl.setTransactionType(transaction_type);
				rl.setTransactionGroupType(transaction_group_type);
				rl.setRefund(is.true_isactive);// true for refund
				rl.setIsRefundType(is_refund_type);
				rl.setRefundDate(refund_date);
				rl.setIsRefundRemarks(remarks);
				rl.setPackageId(rcl.getPackageId());
				rl.setDays(rcl.getDays());
				rl.setMrp(rcl.getMrp());
				rl.setOperatorId(operatorid);
				rl.setCustomerAmount(rcl.getCustomerAmount());
				rl.setReferenceId(rcl.getReferenceId());
				rl.setIp(ip);
				rl.setTransactionDate(Dateformat.getCurrentDatetime());

				if (rechargelogRepository.UpdateRechargeLogIsRefundAmount(is.true_isactive, is_refund_type, remarks,
						rcl.getId()) > 0) {
					rl.setId(0);// for inserting the recharge log date
//					System.out.println("refund:***********");

					//
					if (extra3.equals("4") && rcl.getExtra1() != null) {

						RefundRetaielrRecharge(rcl, amount, remarks, balance, rl.getOldBalance(), transaction_type,
								transaction_group_type, rl.getTransactionRemarks2());
					}

					//
					else {
						rechargelogRepository.save(rl);
					}
					if (rl != null) {
						if (refund_type == 1) {
//							System.out.println("refund:***********");
//							String expirydate = c.getexistingPackageExpiryDate(rcl.getReferenceId());
							System.out.println("expirydate************:" + rcl.getExpiryDate());
							if (rcl.getExpiryDate() != null && Dateformat.is_not_expierd(rcl.getExpiryDate())) {
								if (operatorsRepository.updateCreditBalance(op.getBalance().doubleValue() + amount,
										operatorid) > 0) {
									result = true;
								}
							} else if (extra3.equals("4") && rcl.getExtra1() != null) {
								if (operatorsRepository.updateCreditBalance(
										op.getBalance().doubleValue() - rcl.getLcoAmount(), operatorid) > 0) {
									result = true;
								}
							}
						} else {
//							System.out.println("refund debit:***********");
							if (operatorsRepository.updateCreditBalance(op.getBalance().doubleValue() - amount,
									operatorid) > 0) {
								result = true;
							}
						}

					}
				}

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
		if (result) {
			return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Amount refunded Successfully"));
		} else {

			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new MessageResponse("Amount refunded failed," + packname + "is already Expired!"));
		}
	}

	private void RefundRetaielrRecharge(RechargeLog rl, double amount, String remarks, double balance,
			double oldbalance, int transactiontype, int transactiongrouptype, String transactionremarks) {
		try {
			boolean s = false;
			RetailerRechargeLog srl = new RetailerRechargeLog();
			SmartcardAllocation sl = smartallocRepository.getBySmartcard(rl.getReferenceId());
			SubscriberAccounts sub = subAccountsRepository.getBySmartcard(rl.getReferenceId());
			PackageMaster pm = packmasterRepository.getByPackageId(rl.getPackageId());
			srl.setRetailerid(Integer.parseInt(rl.getExtra1()));
			srl.setMrp(rl.getMrp());
			srl.setTax(rl.getTax());
			srl.setLcocommission(pm.getLcocommission());
			srl.setNewbalance(balance);
			srl.setOldBalance(oldbalance);
			srl.setLcoamount(amount);
			srl.setExtra1(rl.getTransactionRemarks1());
			srl.setProductid(rl.getPackageId());
			srl.setTransactiontype(transactiontype); // credit
			srl.setProductname(pm.getProductname());
			srl.setProducttype(0);
			srl.setDays(rl.getDays());
			srl.setExpirydate("");
			srl.setTransactiongrouptype(transactiongrouptype);
			srl.setRemarks(remarks);
			srl.setBoxid(sl.getBoxid());
			srl.setSmartcard(sl.getSmartcard());
			srl.setLcoid(sl.getOperatorid());
			srl.setCastype(sub.getCastype());
			srl.setTransactionremark(transactionremarks);
			srl.setExtra2(String.valueOf(0));
			srl.setLogdate(Dateformat.getCurrentDatetime());
			srl.setCustomeramt(rl.getCustomerAmount());
			srl.setIsrefund(true);
			s = retailRechargeLogRepository.save(srl) != null;
			if (s) {
				retailermasterRepository.CreditBalance(srl.getRetailerid(), balance);
			}

		} catch (Exception e) {
			System.out.println("Exception in refundreatilerrecharge:" + e.getMessage());
		}

	}

	@Override
	public ResponseEntity<?> getAllOperatorInvoiceBillByMonthYear(int month, int year) {
		List<OperatorInvoice> list = new ArrayList<>();
		try {

			list = operatorinvoiceRepository.getOperatorInvoiceByMonthAndDate(month, year);
			if (list.size() > 0) {
				return ResponseEntity.ok(list);
			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> generateOperatorInvoiceBill(int month, int year) {
		String result = "";
		try {
			result = c.generateOperatorInvoiceByMonthAndYear(month, year);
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
	public ResponseEntity<?> getAllAreaList() {
		List<AreaMstDTO> list = new ArrayList<>();
		try {
			list = areamstRepository.getAllAreaList();
			if (list.size() > 0) {
				return ResponseEntity.ok(list);
			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> activeORDeactiveArea(List<Integer> id, boolean type) {
		boolean result = true;
		String an = "";
		try {
			boolean isdelete = type ? is.false_isdelete : is.true_isdelete;
			System.out.println();
			if (id.size() > 0) {
				for (int i = 0; i < id.size(); i++) {
					int count = subscribermstRepository.getCountByAreaId(id.get(i));
					if (count == 0) {
						if (areamstRepository.updateIsdelete(isdelete, id.get(i)) > 0) {
							an += " " + id.get(i);
						}
					} else {
						result = false;
						an += " " + id.get(i);
					}
				}
				if (result) {
					return ResponseEntity.status(HttpStatus.OK)
							.body(new MessageResponse("Area Updated successfully" + an));
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Area is Already Assigned to Subscriber " + an));
				}
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please select atleast one area"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getAllStreetList() {
		List<StreetDTO> list = new ArrayList<>();
		try {
			list = streetmstRepository.getAllStreetList();

			if (list.size() > 0) {
				return ResponseEntity.ok(list);
			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> activeORDeactiveStreet(List<Integer> id, boolean type) {
		boolean result = true;
		String sn = "";
		try {

			boolean isdelete = type ? is.false_isdelete : is.true_isdelete;
			if (id.size() > 0) {

				for (int i = 0; i < id.size(); i++) {
					int count = subscribermstRepository.getCountByStreetId(id.get(i));
					if (count == 0) {
						if (streetmstRepository.updateIsdelete(id.get(i), isdelete) > 0) {
							sn += " " + id.get(i);
						}
					} else {
						result = false;
						sn += " " + id.get(i);
					}

				}
				if (result) {
					return ResponseEntity.status(HttpStatus.OK)
							.body(new MessageResponse("Street Updated successfully" + sn));
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Street is Already Assigned to Subscriber " + sn));
				}

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please select atleast one street"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getOpDetails(String role, String username) {
		Map<String, Object> responsemap = new HashMap<>();
		try {
//			boolean issublco = role.equals(is.sublco);
			int operatorid = operatorsRepository.getOperatorIdByUserid(username);
			Operator op = operatorsRepository.getOperatorByOperatorId(operatorid);
			if (op == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Operator not Found!"));
			}
			MsoMaster ma=msomasterRepository.getMsoMasterDetails();
			int distributorid = 0;
			if (op.isIsdistributor()) {
				distributorid = op.getOperatorid();
			} else {
				distributorid = operatorsRepository.getDistributorId(operatorid);
			}

			responsemap.put("operatorid", op.getOperatorid());
			responsemap.put("operatorname", op.getOperatorname());
			responsemap.put("balance", op.getBalance());
			responsemap.put("mail", op.getMail());
			responsemap.put("contactnumber", op.getContactnumber1());
			responsemap.put("pincode", op.getPincode());
			responsemap.put("address", op.getAddress());
			responsemap.put("isdistributor", op.isIsdistributor());
			responsemap.put("discounttype", op.getSubdiscounttype());
			responsemap.put("sublcorecharge", op.isSublcorecharge());
			responsemap.put("isplan", op.isIsplan());
			responsemap.put("isdate", op.isIsdate());
			responsemap.put("isdatetodate", op.isIsdatetodate());
			responsemap.put("enableforce", op.isEnableforce());
			responsemap.put("iswalletshare", op.isIswalletshare());
			responsemap.put("isfullrefund", op.isIsfullrefund());
			responsemap.put("isdistributor", op.isIsdistributor());
			responsemap.put("issuspend", op.isIssuspend());
			responsemap.put("isdashboard", op.isIsdashboard());
			responsemap.put("subdiscounttype", op.getSubdiscounttype());
			responsemap.put("isdiscount", op.isIsdiscount());
			responsemap.put("islivetv", op.isIslivetv());
			responsemap.put("isonlinepayment", op.isIsonlinepayment());
			responsemap.put("iscancel", op.isIscancel());
			responsemap.put("isrecurring", op.isIsrecurring());
			responsemap.put("distributorid", distributorid);
			responsemap.put("iscollected", op.isIscollection());
			responsemap.put("state", op.getState());
			responsemap.put("userid", op.getUserid());
			responsemap.put("password", op.getPassword());
			responsemap.put("msocanceldays", ma.getIsCancelDays());

			if (responsemap.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No Content");
			}
			return ResponseEntity.ok(responsemap);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getOperatorLoginDashboardCount(String role, String username) {
		Map<String, Object> responsemap = new HashMap<>();
		try {
			Integer operatorid = operatorsRepository.getOperatorIdByUserid(username);

			if (operatorid == 0 || operatorid == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Operator Not Found"));

			}

			List<Integer> intoplist = c.getOperatorListByDistributor(operatorid);

			System.out.println("operatorid:" + operatorid + "oplist:" + intoplist);

			int activesubscription = smartpackRepository.getActiveSubscriptionByDistributor(intoplist);
			int deactivesubscription = smartpackRepository.getDeactiveSubscriptionByDistributor(intoplist);
			int todayexpirycount = subscribermstRepository.getExpiryCountByDistributorToDay(intoplist, is.todayexpiry);// 0
																														// is

			int tomorrowexpirycount = subscribermstRepository.getExpiryCountByDistributorToDay(intoplist,
					is.tomorrowexpiry);// 1

			int yesterdayexpirycount = subscribermstRepository.getExpiryCountByDistributorToDay(intoplist,
					is.yesterdayexpiry);// -1

			int suspendcount = subscribermstRepository.getSuspendCountByDistributor(intoplist);
			int activecount = subscribermstRepository.getActiveStatusCountDistributor(intoplist);
			int deactivecount = subscribermstRepository.getDectiveStatusCountDistributor(intoplist);
			int notallocated = smartallocRepository.getNotAllocatedCountByDistributor(intoplist);
			int todayrechargecount = rechargelogRepository.getTodayRechargeCountByDistributor(intoplist,
					is.todayexpiry);// 0 means

			int yesterdayrechargecount = rechargelogRepository.getTodayRechargeCountByDistributor(intoplist,
					is.yesterdayexpiry);// -1

			int areachange = subscribermstRepository.getAreaCountByDistributor(intoplist);
			int newsubscribercount = subscribermstRepository.getNewSubscriberCountByDistributor(intoplist);
			int newsmartcard = subscribermstRepository.getFirsttimeActivationCountByDistributor(intoplist);
			BigDecimal msorechargeamount = rechargelogRepository.getMsoRechargeamountByDistributor(intoplist);
			int totalconnection = subscribermstRepository.getTotalConnectionCountByDistributor(intoplist);

			System.out.println("operatorid:" + operatorid);
//			int activesubscription = smartpackRepository.getActiveSubscriptionByOpid(operatorid);
//			int deactivesubscription = smartpackRepository.getDeactiveSubscriptionByOpid(operatorid);
//			int todayexpirycount = subscribermstRepository.getExpiryCountByOpidDay(operatorid, is.todayexpiry);// 0 is
//
//			int tomorrowexpirycount = subscribermstRepository.getExpiryCountByOpidDay(operatorid, is.tomorrowexpiry);// 1
//
//			int yesterdayexpirycount = subscribermstRepository.getExpiryCountByOpidDay(operatorid, is.yesterdayexpiry);// -1
//
//			int suspendcount = subscribermstRepository.getSuspendCountByOpid(operatorid);
//			int activecount = subscribermstRepository.getActiveStatusCount(operatorid);
//			int deactivecount = subscribermstRepository.getDectiveStatusCount(operatorid);
//			int notallocated = smartallocRepository.getNotAllocatedCountByOpid(operatorid);
//			int todayrechargecount = rechargelogRepository.getTodayRechargeCount(operatorid, is.todayexpiry);// 0 means
//
//			int yesterdayrechargecount = rechargelogRepository.getTodayRechargeCount(operatorid, is.yesterdayexpiry);// -1
//
//			int areachange = subscribermstRepository.getAreaCountByOpid(operatorid);
//			int newsubscribercount = subscribermstRepository.getNewSubscriberCountByOpid(operatorid);
//			int newsmartcard = subscribermstRepository.getFirsttimeActivationCountByOpid(operatorid);
//			BigDecimal msorechargeamount = rechargelogRepository.getMsoRechargeamount(operatorid);
//			int totalconnection = subscribermstRepository.getTotalConnectionCount(operatorid);
//			

			responsemap.put("todayexpirycount", todayexpirycount);
			responsemap.put("tomorrowexpirycount", tomorrowexpirycount);
			responsemap.put("yesterdayexpirycount", yesterdayexpirycount);
			responsemap.put("suspendcount", suspendcount);
			responsemap.put("activecount", activecount);
			responsemap.put("deactivecount", deactivecount);
			responsemap.put("notallocated", notallocated);
			responsemap.put("todayrechargecount", todayrechargecount);
			responsemap.put("yesterdayrechargecount", yesterdayrechargecount);
			responsemap.put("areachange", areachange);
			responsemap.put("newsubscribercount", newsubscribercount);
			responsemap.put("todaymsorechargeamount", msorechargeamount);
			responsemap.put("activesubscription", activesubscription);
			responsemap.put("deactivesubscription", deactivesubscription);
			responsemap.put("newsmartcard", newsmartcard);
			responsemap.put("totalconnection", totalconnection);

			if (responsemap.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No Content");
			}
			return ResponseEntity.ok(responsemap);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getMonthWiseRechargeBarchart(int month, int year, int operatorid) {
		List<Map<String, Object>> list = new ArrayList<>();
		try {

			// Fetch the recharge amount details by date and operator ID
			Map<String, Object> result = rechargelogRepository.getRechargeAmountDetailsByDateOpid(month, year,
					operatorid);

			// Check if the result is empty or null
			if (result == null || result.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
			}

			// Labels for the response data
			String[] labels = { "customeramount", "lcoamount", "lcocommission", "tax", "refundamount",
					"rechargeamount" };

			// Loop over the labels and populate the response list
			for (String label : labels) {
				Map<String, Object> response = new HashMap<>();
				response.put("label", label);

				// Check if the result map contains the key before accessing the value
				if (result.containsKey(label)) {
					response.put("value", result.get(label).toString());
				} else {
					response.put("value", "0"); // Default value if key doesn't exist
				}
				list.add(response);
			}

			return ResponseEntity.ok(list);

		} catch (Exception e) {

			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getMonthWisePackageRechargePiechart(int month, int year, int operatorid) {
		List<Map<String, Object>> list = new ArrayList<>();
		try {

			int basecount = rechargelogRepository.getRechargeCountByOpidDateGroupType(month, year, operatorid,
					pt.transactionbasetype);
			int addoncount = rechargelogRepository.getRechargeCountByOpidDateGroupType(month, year, operatorid,
					pt.transactionaddontype);
			int alacartecount = rechargelogRepository.getRechargeCountByOpidDateGroupType(month, year, operatorid,
					pt.transactionalacartetype);
			Map<String, Object> response = new HashMap<>();
			response.put("label", "basecount");
			response.put("value", basecount);
			list.add(response);
			Map<String, Object> response1 = new HashMap<>();
			response1.put("label", "addoncount");
			response1.put("value", addoncount);
			list.add(response1);
			Map<String, Object> response2 = new HashMap<>();
			response2.put("label", "alacartecount");
			response2.put("value", alacartecount);
			list.add(response2);
			if (list.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
			}
			return ResponseEntity.ok(list);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> lcogetPaymentGatewayDetails(int operatorid) {
		Map<String, Object> response = new HashMap<>();
		try {

			PaymentGatewayMaster pm = paymentgatewaymasterRepository.activePayment(operatorid);
			if (pm == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Gateway Nout Fount"));
			}
			if (pm != null) {
				response.put("id", pm.getId());
				response.put("requesttype", pm.getRequesttype());
				response.put("apikey", pm.getApikey());
				response.put("merchantcode", pm.getMerchantcode());
				response.put("gatewayname", pm.getGatewayname());
				response.put("locatorurl", pm.getLocatorurl());
				response.put("returnurl", pm.getReturnurl());
				response.put("subreturnurl", pm.getSubreturnurl());
				response.put("mode", pm.getRequestdetail());
				return ResponseEntity.ok(response);
			}
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("No content"));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> lcoOnlineInitialRequest(double amount, int operatorid, HttpServletRequest request) {
		List<Map<String, Object>> list = new ArrayList<>();
		try {

			String apiresponse = "";
			if (operatorid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check operatorid"));
			}
			if (amount == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check amount"));
			}
			Master mast = c.getmaster();
			if (amount < mast.getMinimumBalance().doubleValue()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please Enter the amount above: " + mast.getMinimumBalance()));
			}

			PaymentGatewayMaster pm = paymentgatewaymasterRepository.activePayment(operatorid);
			if (pm == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Gateway id not available"));
			}
			String flag = "0";
			flag = paymentgatewaymasterRepository.getPaymentStatus(pm.getId());
			if (!flag.equals("0")) {
				Map<String, Object> responseMap = new HashMap<>();
				responseMap.put("label", "Status");
				responseMap.put("value", 2);
				list.add(responseMap);
				Map<String, Object> responseMap1 = new HashMap<>();
				responseMap1.put("label", "data");
				responseMap1.put("value", "Please try again after 5pm.Due to technical problem");
				list.add(responseMap1);
				return ResponseEntity.ok(list);

			} else {
				Operator op = operatorsRepository.getOperatorByOperatorId(operatorid);
				// start
				HttpSession session = request.getSession();
				System.out.println("session id is----------" + session);
				String requestUrl = request.getRequestURL().toString();
				String path = requestUrl.substring(0, requestUrl.lastIndexOf("/"));
				path = path.substring(0, path.lastIndexOf("/"));
				path = path.substring(0, path.lastIndexOf("/"));
				String surl = pm.getReturnurl();
				String furl = pm.getSubreturnurl();

				String txnid = (String) session.getAttribute("txnid");
				Random rand = new Random();
				String rndm = Integer.toString(rand.nextInt()) + (System.currentTimeMillis() / 1000L);
				txnid = c.hashCal("SHA-256", rndm).substring(0, 20);

				String s1 = pm.getApikey().trim() + "|" + txnid.trim() + "|" + amount + "|lcorecharge|"
						+ op.getOperatorname().trim() + "|" + op.getMail().trim() + "|||||||||||" + pm.getIv().trim();
				System.out.println("HASH S1-------" + s1);

				String hash = c.encryptThisString(s1);

				HashMap<String, String> m = new HashMap<>();
				m.put("key", pm.getApikey());
				m.put("txnid", txnid);
				m.put("amount", String.valueOf(amount));
				m.put("productinfo", "lcorecharge");
				m.put("firstname", op.getOperatorname());
				m.put("phone", String.valueOf(op.getContactnumber1()));
				m.put("email", String.valueOf(op.getMail()));
				m.put("sub_merchant_id", pm.getMerchantcode());
				m.put("surl", surl);
				m.put("furl", furl);
				m.put("hash", hash);
				System.out.println("hash trim ---" + hash);
				System.out.println("m  ---" + m);
				String url_param = c.getDataString(m);
				System.out.println("url_param---" + url_param);
				System.out.println("insert start -------------");
				OnlinePaymentLog opl = new OnlinePaymentLog(is.msoid, operatorid, String.valueOf(operatorid),
						String.valueOf(pt.userAgent2), BigDecimal.valueOf(amount),
						String.valueOf(op.getContactnumber1()), is.created, is.orderinitiated, is.onlineportal,
						pm.getId(), txnid, Dateformat.getcurrentdatetime());
				onlinepaymentlogRepository.save(opl);

				System.out.println("tnxid opl    " + txnid);

				System.out.println(session.getClass());

				String base_url = "https://pay.easebuzz.in/";// <---- for live

				URL url = new URL(base_url + "payment/initiateLink");

				byte[] postData = url_param.getBytes(StandardCharsets.UTF_8);
				int postDataLength = postData.length;

				HttpURLConnection conn = (HttpURLConnection) url.openConnection();
				conn.setDoOutput(true);
				conn.setInstanceFollowRedirects(false);
				conn.setRequestMethod("POST");
				conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
				conn.setRequestProperty("charset", "utf-8");
				conn.setRequestProperty("Content-Length", Integer.toString(postDataLength));
				conn.setUseCaches(false);
				try (DataOutputStream wr = new DataOutputStream(conn.getOutputStream())) {
					wr.write(postData);
				}
//				StringBuilder res = new StringBuilder();

				try (BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream(), "utf-8"))) {
					StringBuilder response1 = new StringBuilder();
					String responseLine = null;
					while ((responseLine = br.readLine()) != null) {
						response1.append(responseLine.trim());
					}
					apiresponse = response1.toString();

				}

				return ResponseEntity.ok(apiresponse);
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> lcoOnlineFailurelRecharge(double amount, int operatorid, String transactionid,
			String payment_status, String hash) {
		try {
			if (payment_status.equalsIgnoreCase("success") || payment_status.equalsIgnoreCase("Transaction Success")
					|| payment_status.equalsIgnoreCase("Transaction successful")) {
				String result = getOnlineSuccessRecharge(amount, operatorid, transactionid, payment_status, hash);
				if (result.contains("Success")) {
					return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
				}
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));

			} else {

				OnlinePaymentLog opl = onlinepaymentlogRepository.getbytxnid(transactionid);
				opl.setStatus(payment_status);
				opl.setRespMsg(is.failedtransaction);
				opl.setErrorMsg(null);
				opl.setResponse(payment_status);
				opl.setExtra1(transactionid);
				opl.setExtra2(hash);
				opl.setTEndTime(Dateformat.getCurrentDatetime());
				opl.setLcoWalletUpdated(is.false_isactive);
				onlinepaymentlogRepository.save(opl);

				if (opl != null) {

				}
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Transaction failed"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}

	private String getOnlineSuccessRecharge(double amount, int operatorid, String transactionid, String payment_status,
			String hash) {
		String result = "";
		try {
			OnlinePaymentLog opl = onlinepaymentlogRepository.getbytxnid(transactionid);
			opl.setStatus(payment_status);
			opl.setRespMsg(is.successtransaction);
			opl.setErrorMsg(null);
			opl.setResponse("");
			opl.setExtra1(transactionid);
			opl.setExtra2(hash);
			opl.setTEndTime(Dateformat.getCurrentDatetime());
			opl.setLcoWalletUpdated(is.false_isactive);
			if (onlinepaymentlogRepository.save(opl) != null)

			{
				c.insertonlinepaymentlog(operatorid, amount, transactionid, "Success|" + amount);
			} else {
				Dummy d = new Dummy("success|captured", operatorid + "|" + transactionid + "|" + amount,
						Dateformat.getcurrentdatetime());
				dummyRepository.save(d);
			}
			result = "Transaction Success";

		} catch (Exception e) {
			result = e.getMessage();
		}
		return result;

	}

	@Override
	public ResponseEntity<?> ChangeLcoPassword(String oldpassword, String newpassword, String confirmpassword,
			int operatorid, String role, String username) {
		try {
			System.out.println("oldpassword: " + oldpassword + ", newpassword: " + newpassword + ", confirmpassword: "
					+ confirmpassword);
			Operator op = operatorsRepository.getOperatorByOperatorId(operatorid);

			MsoMaster mm = c.getMsoMaster();

			// Check if new password is the same as old password
			if (newpassword.equals(oldpassword)) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Password is the same as the old password. Please try again."));
			}
			// Check if the new password and confirm password match
			else if (!confirmpassword.equals(newpassword)) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Confirm password does not match the new password."));
			}
			// Check if the new password matches the allowed pattern
			else if (!newpassword.matches("^[a-zA-Z0-9!@#$%^*]*$")) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("New password accepts only a-zA-Z0-9!@#$%^*"));
			}
			// Check if password length is valid
			else if (newpassword.length() < 6 || newpassword.length() > 12) {
				return ResponseEntity.badRequest()
						.body(new MessageResponse("The password length should be between 6 and 12 characters."));
			}
			// Check if the old password matches the current password
			else if (!oldpassword.equals(op.getPassword())) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Old password does not match. Please try again."));
			} else {
				// If all checks pass, set the new password
				op.setPassword(newpassword);
				operatorsRepository.save(op);

				User u = userRepository.getLoginDetails(op.getUserid());
				u.setPassword(encoder.encode(newpassword));
				userRepository.save(u);

				if (mm.isIshybridmso()) {
					ResponseEntity<?> response = hybridClient.PasswordUpdate("ROLE_OPERATOR", username,
							op.getHybridid(), newpassword, false);
					System.out.println("response:" + response);
				}
				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Password successfully changed."));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getPackageList(int operatorid, int type) {
		List<Map<String, Object>> responselist = new ArrayList<>();
		try {
			String productlist = c.getAvailableProductByTypeOperatorid(type, operatorid);
			System.out.println("productlist:" + productlist);
			if (type == 1) {
				List<Packages> list = packRepository.getOpPackageList(productlist);
				if (list.size() > 0) {
					for (Packages p : list) {
						Map<String, Object> map = new HashMap<>();
						map.put(p.getPackagename(), p.getOrderid());
						responselist.add(map);
					}

					return ResponseEntity.ok(responselist);
				}
			} else {
				List<AddonPackDTO> addlist = addonpackRepository.getAddonPackDetails(productlist);
				if (addlist.size() > 0) {

					for (AddonPackDTO ap : addlist) {

						Map<String, Object> map = new HashMap<>();
						map.put(ap.getAddonpackagename(), ap.getCasproductid());
					}
					return ResponseEntity.ok(responselist);
				}
			}

			return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getOperatorAllStreetList(int operatorid) {
		List<Map<String, Object>> responselist = new ArrayList<>();
		try {
			if (operatorid != 0) {
				responselist = streetmstRepository.getAllStreetByOpid(operatorid);
				if (!responselist.isEmpty()) {
					return ResponseEntity.ok(responselist);
				}
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
			}
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	// getalllco list under distributor or operator
	@Override
	public ResponseEntity<?> getAllLcoList(int operatorid) {
		List<OperatorDTO> responselist = new ArrayList<>();
		try {
			if (operatorid != 0) {

				Operator op = operatorsRepository.getOperatorByOperatorId(operatorid);

				String lcolist = operatorsRepository.getLcoListByOperatorid(operatorid);
				lcolist = lcolist.endsWith(",") ? lcolist.substring(0, lcolist.length() - 1) : lcolist;
				lcolist = lcolist.trim();
				System.out.println("lcolist:" + lcolist);
				List<Integer> intoplist = Arrays.stream(lcolist.split(",")).map(String::trim).map(Integer::parseInt)
						.collect(Collectors.toList());
				responselist = operatorsRepository.getAllLcoListByOpid(intoplist);

				if (!responselist.isEmpty()) {
					return ResponseEntity.ok(responselist);
				}
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
			}

			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getDistributorPackageList(int operatorid, int distributorid) {
		List<Map<String, Object>> responselist = new ArrayList<>();
		try {
			if (operatorid != 0 && distributorid != 0) {
				Operator op = operatorsRepository.getOperatorByOperatorId(operatorid);
				int count = operatorsRepository.checkOpPassword(operatorid, op.getPassword());
				if (count > 0) {
					int lcogroupid = operatorsRepository.getlcogroupid(operatorid);
					responselist = discountmstRepository.getRateBySubMso(operatorid, distributorid, lcogroupid);
					if (!responselist.isEmpty()) {
						return ResponseEntity.ok(responselist);
					}
					return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
				}

			}
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> updatedistributorDiscount(String lcolist, int distributorid, int packageid,
			double msoamount, double oldmsoamount, double newmsoamount) {
		try {

			System.out.println("oldmsoamount:" + oldmsoamount + "msoamount:" + msoamount + "newmsoamount:"
					+ newmsoamount + "packageid:" + packageid);
//			String lcolist = operatorsRepository.getLcoListByOperatorid(operatorid);
			String[] lco = {};
			if (!lcolist.equals("0")) {
				lco = lcolist.split(",");
			}
			boolean result = false;
			for (String id : lco) {
				int opid = Integer.parseInt(id);
				int count = discommissionRepository.checkIsUsed(opid, distributorid, packageid);

				double new_lco_comm_amt = newmsoamount - msoamount;
				System.out.println("newlcocommamt" + new_lco_comm_amt);
				if (count == 0) {
					DistributorCommission dc = new DistributorCommission(opid, packageid, distributorid, pt.msgid,
							new_lco_comm_amt, newmsoamount, Dateformat.getcurrentdatetime());// 1 is type

					result = discommissionRepository.save(dc) != null;
				} else {
					DistributorCommission dtc = discommissionRepository.getDistributorComm(opid, distributorid,
							packageid);
					System.out.println("id:" + dtc.getId());
					dtc.setMsoAmount(newmsoamount);
					dtc.setCommission(new_lco_comm_amt);
					dtc.setUpdatedDate(Dateformat.getcurrentdatetime());
					dtc.setId(dtc.getId());
					result = discommissionRepository.save(dtc) != null;
				}

				double old_lco_comm_amt = discommissionRepository.getDistributorCommission(opid, distributorid,
						packageid);

				DistributorCommissionUpdateHistory dcuh = new DistributorCommissionUpdateHistory(newmsoamount,
						oldmsoamount, new_lco_comm_amt, old_lco_comm_amt, opid, packageid, distributorid,
						Dateformat.getcurrentdatetime());
				discommissionUpdateHisRepository.save(dcuh);

				// update discount

				Packages pk = packRepository.getById(packageid);
				PackageMaster pm = packmasterRepository.getbyReferenceCasAndType(pk.getOrderid(), 1, 1);// type 1
																										// castype 1
				double oldcustomeramount = pm.getCustomeramount().doubleValue();
				System.out.println("operatorid:" + opid + "packageid:" + packageid);
				List<Map<String, Object>> dm = discountmstRepository.getAllDiscountListByOpidPackid(opid, packageid);
				if (!dm.isEmpty()) {
					for (Map<String, Object> map : dm) {

						int dpackid = Integer.parseInt(map.get("package_id").toString());
						double dislcocommission = 0;
						boolean isDistributorUnderLco = operatorsRepository.checkIsDistributorUnderLco(opid) > 0;
						if (isDistributorUnderLco) {
							int distributorId = operatorsRepository.getDistributorId(opid);
							boolean isChecked = discommissionRepository.checkIsUsed(opid, distributorId, dpackid) > 0;

							if (isChecked) {
								dislcocommission = discommissionRepository.getDistributorCommission(opid, distributorId,
										dpackid);
							}
						}

						double commission = Double.parseDouble(map.get("commission").toString());
						int did = Integer.parseInt(map.get("id").toString());

						double newcusamt = newmsoamount + commission + dislcocommission;
						double newdis = oldcustomeramount - newcusamt;
						System.out.println("newcusamount:" + newcusamt + "commission:" + commission + "oldcusamount:"
								+ oldcustomeramount + "newdis:" + newdis);
						DiscountMst d = discountmstRepository.getDiscountById(did);
						d.setDiscountValue(newdis);
						d.setUpdatedDate(Dateformat.getcurrentdatetime());
						discountmstRepository.save(d);

					}
				}

			}
			if (result) {
				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Discount updated Successfully"));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Discount Updation Failed"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> checkLcoForceMessage(int operatorid) {
		try {
			if (operatorid != 0) {
				MessageHistory mh = msghisRepository.getByForceactivelastrecord(String.valueOf(operatorid));
				if (mh != null) {
					return ResponseEntity.ok(mh);
				}
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
			}
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> lcoOfflineWalletShare(int operatorid, int selectedopid, double amount, String remarks) {
		String result = "";
		try {
			if (operatorid != 0 && amount != 0 && selectedopid != 0) {
				double curbal = c.getOperatorBalance(operatorid);
				if (amount <= curbal) {

					Operator fop = operatorsRepository.getOperatorByOperatorId(operatorid);
					Operator top = operatorsRepository.getOperatorByOperatorId(selectedopid);
					double from_operator_balance = fop.getBalance().doubleValue();
					double to_operator_balance = top.getBalance().doubleValue();
					double from_operator_new_balance = from_operator_balance - amount;
					double to_operator_new_balance = to_operator_balance + amount;

//					OperatorWalletShare owls = new OperatorWalletShare(operatorid, selectedopid,
//							BigDecimal.valueOf(amount), BigDecimal.valueOf(from_operator_balance),
//							BigDecimal.valueOf(from_operator_new_balance), BigDecimal.valueOf(to_operator_balance),
//							BigDecimal.valueOf(to_operator_new_balance), Dateformat.getCurrentDatetime(),
//							Dateformat.getcurrentdatetime(), is.false_isactive, remarks);

					if (opwalletshareRepository.saveOperatorWalletShare(operatorid, selectedopid,
							BigDecimal.valueOf(amount), BigDecimal.valueOf(from_operator_balance),
							BigDecimal.valueOf(from_operator_new_balance), BigDecimal.valueOf(to_operator_balance),
							BigDecimal.valueOf(to_operator_new_balance), Dateformat.getCurrentDatetime(),
							Dateformat.getcurrentdatetime(), is.false_isactive, remarks) > 0) {
						top.setBalance(BigDecimal.valueOf(to_operator_new_balance));
						if (operatorsRepository.save(top) != null) {
							fop.setBalance(BigDecimal.valueOf(from_operator_new_balance));
							operatorsRepository.save(fop);
							result = "Success";
						}
					} else {
						result = "Failed";
					}

				} else {
					result = "Insufficient Balance!";
				}
				if (result.contains("Success")) {
					return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
				}
			}
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}

//discount list for all,area,smartcard,package
	@Override
	public ResponseEntity<?> getLcoDiscountListByOpidAreaid(int operatorid, int areaid, int type, boolean ismso,
			int packagetype) {
		List<Map<String, Object>> responselist = new ArrayList<>();
		try {

			// type 1 is all area, type 2 is particular are,type 3 is smartcard type 4 is
			// planwise

			if (!ismso) {
				if (operatorid != 0) {
					Operator op = operatorsRepository.getOperatorByOperatorId(operatorid);
					int count = operatorsRepository.checkOpPassword(operatorid, op.getPassword());
					if (count > 0) {
						String smartcard = "null";
						int lcogroupid = operatorsRepository.getlcogroupid(operatorid);
						int discountype = operatorsRepository.getOperatorByOperatorId(operatorid).getSubdiscounttype();
						System.out.println("discounttype:" + discountype);
						boolean isdistributor = c.checkIsDistributor(operatorid);
						if (type == 1 || type == 2) {
							responselist = c.getDiscountListOpidAreaidSmartcard(operatorid, areaid, smartcard,
									isdistributor, lcogroupid, discountype, packagetype);
						} else if (type == 3) {
							responselist = subscribermstRepository.getDiscountSubscriberListByOpid(operatorid);

						} else {
							responselist = c.getOperatorwisePlanList(operatorid, ismso, packagetype);
						}
						if (responselist.isEmpty()) {
							return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
						}
						return ResponseEntity.ok(responselist);
					}
				}
			} else if (operatorid == 0 && areaid == 0 && ismso && type == 4) {

				responselist = c.getOperatorwisePlanList(operatorid, ismso, packagetype);
				if (responselist.isEmpty()) {
					return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
				}
				return ResponseEntity.ok(responselist);
			}

			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getSmartcardWiseDiscountList(int operatorid, int areaid, String smartcard,
			int packagetype) {
		List<Map<String, Object>> responselist = new ArrayList<>();
		try {
			if (operatorid != 0 && areaid != 0 && smartcard != null && !smartcard.equalsIgnoreCase("null")
					&& !smartcard.isEmpty()) {
				int lcogroupid = operatorsRepository.getlcogroupid(operatorid);
				boolean isdistributor = c.checkIsDistributor(operatorid);
				int discounttype = operatorsRepository.getOperatorByOperatorId(operatorid).getSubdiscounttype();
				responselist = c.getDiscountListOpidAreaidSmartcard(operatorid, areaid, smartcard, isdistributor,
						lcogroupid, discounttype, packagetype);

				if (responselist.isEmpty()) {
					return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
				}
				return ResponseEntity.ok(responselist);

			}

			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getPlanDiscountDetailsByOpidPackageid(int operatorid, int orderid, double customer_amount,
			double lco_commission, boolean ismso, double mso_amount, int packagetype) {
		List<Map<String, Object>> lst = new ArrayList<>();
		try {
			for (PackagePlan p : packPlanRepository.getActivePackagePlanList()) {
				int month = p.getDays() / 30;
				if (month != 0) {
//					int package_id = c.getPackageIdByOrderid(orderid);
					int package_id = c.getPackageIdByOrderidPackagetype(orderid, packagetype);

					System.out.println("month:" + month);
//					Map<String, Object> obj = new HashMap<>(discountmstRepository
//							.getDiscountDetailsByOpidMonthDistype(operatorid, package_id, month, 3, ismso)); // 3
//																												// planwise
					// discount type

					Map<String, Object> obj = new HashMap<>(
							discountmstRepository.getDiscountDetailsByOpidMonthDistypePackageType(operatorid,
									package_id, month, 3, ismso, packagetype)); // 3

					System.out.println("testing:" + obj);
					List<Map<String, Object>> lst1 = new ArrayList<>();
					Map<String, Object> map1 = new HashMap<>();
					Map<String, Object> map = new HashMap<>();
					map.put("plan", p.getPlanname());

					Double discountValue = obj.containsKey("discount_value")
							? Double.parseDouble(obj.get("discount_value").toString())
							: 0.0; // Default to 0 if not found
					if (discountValue > 0) {
						map.put("dicount_amount", Math.round(discountValue));
					} else {
						map.put("dicount_amount", 0.0);
					}
//					map.put("dicount_amount", Math.round(discountValue));
					map.put("customer_amount", Math.round((customer_amount / 30) * p.getDays()));

					// type
					if (ismso) {
//							PackageMaster pm = packmasterRepository.getByReferenceIdCastype(orderid, 1, 1);// castype 1 and
//							System.out.println("msoamount:" + pm.getMsoamount());
//							map.put("mso_amount", Math.round(((pm.getMsoamount().doubleValue() / 30) * p.getDays())));
//							map.put("current_mso_amt",
//									Math.round(((pm.getMsoamount().doubleValue() / 30) * p.getDays()) - discountValue));
						Double commission = obj.containsKey("commission")
								? Double.parseDouble(obj.get("commission").toString())
								: 0.0; // Default to 0 if not found

//							double commission = Double.parseDouble(obj.get("commission").toString());
						System.out.println("mso_amount:" + mso_amount + "commission:" + commission);
						map.put("lco_commission", commission);
						map.put("mso_amount", Math.round(((mso_amount / 30) * p.getDays())));
						map.put("current_mso_amt", Math.round(((mso_amount / 30) * p.getDays()) - discountValue));

					} else {
//						map.put("lco_commission", Math.round(((lco_commission / 30) * p.getDays())));
						double commission = 0.0;
						int id = Integer.parseInt(obj.get("id").toString());
						map.put("mso_amount", Math.round(((mso_amount / 30) * p.getDays())));
						if (id == 0) {
//						commission=	Math.round((lco_commission / 30) * p.getDays());
							commission = 0.0;
							map.put("current_cus_amt", Math.round(((customer_amount) / 30) * p.getDays()));
							System.out.println("id zero customeramount:" + map.get("current_cus_amt").toString()
									+ "commission:" + commission);
						} else {

							commission = obj.containsKey("commission")
									? Double.parseDouble(obj.get("commission").toString())
									: 0.0; // Default to 0 if not found
							map.put("current_cus_amt", Math.round(((mso_amount) / 30) * p.getDays() + commission));
							System.out.println("customeramount:" + map.get("current_cus_amt").toString() + "commission:"
									+ commission);
						}
//							double commission = Double.parseDouble(obj.get("commission").toString());
						System.out.println("mso_amount:" + mso_amount + "commission:" + commission);
//						map.put("lco_commission", Math.round(((commission / 30) * p.getDays())));
						map.put("lco_commission", commission);

						System.out.println("msoamount:" + map.get("mso_amount").toString());
//						map.put("current_cus_amt", Math.round(((customer_amount / 30) * p.getDays()) - discountValue));

					}
					lst1.add(map);
					map1.put("plan", month);
					map1.put("content", lst1);
					lst.add(map1);

				}
			}

			if (!lst.isEmpty()) {
				return ResponseEntity.ok(lst);
			}
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("No Content"));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> updatePlanwiseDiscount(int operatorid, int orderid, String plan_discount, int type,
			int packagetype) {

		try {

			System.out.println("operatorid:" + operatorid + "orderid:" + orderid + "plan_discount:" + plan_discount
					+ "type:" + type);
			boolean ismsodiscount = type != 1;// type 1 for lco discount type 2 for mso discount

			if (!ismsodiscount) {
				if (operatorid == 0) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Please check your input"));
				}
			}

//			int package_id = c.getPackageIdByOrderid(orderid);
			int package_id = c.getPackageIdByOrderidPackagetype(orderid, packagetype);

			String[] discountPairs = plan_discount.split(",");// 1:55:33:44,2:45:22:44,3:67:55:66,4:45:44:33// 1 is
																// plan,55 is new newmsoamount,33 is oldmso amount 44 is
																// old customer amount

			if (ismsodiscount) {

				for (String s : discountPairs) {

					List<String> str = Arrays.asList(s.split(":"));
					if (str.size() == 4) {

						String planIdStr = str.get(0);
						String newmsoamt = str.get(1);
						String oldmsoamount = str.get(2);
						String oldcusamount = str.get(3);
						if (isValidDiscount(newmsoamt)) {
							int planId = Integer.parseInt(planIdStr);
							double new_mso_amount = Double.parseDouble(newmsoamt);// new customer amount
							double msovalue = Double.parseDouble(oldmsoamount);
							double old_cus_amount = Double.parseDouble(oldcusamount);
							double discountValue = 0;
							if (msovalue > new_mso_amount) {

								discountValue = msovalue - new_mso_amount;
							} else {
								discountValue = 0;
							}
							double lcocommission = old_cus_amount - msovalue;
							int count = discountmstRepository.getCountByOperatoridPackAndPlanIsMso(operatorid, 3,
									planId, package_id, ismsodiscount, packagetype);// 3 planwise discount

							if (count == 0) {

								DiscountMst ds = new DiscountMst(package_id, operatorid, is.false_isactive,
										discountValue, Dateformat.getcurrentdatetime(), is.true_isactive,
										is.false_isactive, planId, 3, ismsodiscount, lcocommission, packagetype);

								discountmstRepository.save(ds);

							} else {

								DiscountMst res = discountmstRepository.getDiscountDetailsByOpidMonthDistypePackid(
										operatorid, package_id, planId, 3, ismsodiscount, packagetype);

								res.setDiscountValue(discountValue);
								res.setUpdatedDate(Dateformat.getcurrentdatetime());
								res.setIsmsodiscount(ismsodiscount);
								res.setCommission(lcocommission);
								res.setPackagetype(packagetype);
								discountmstRepository.save(res);

							}
						}

					}

				}
			}

			else {

				for (String s : discountPairs) {
					List<String> str = Arrays.asList(s.split(":"));
					if (str.size() == 4) {
						String planIdStr = str.get(0);
						String newcusamt = str.get(1);
						String msoamount = str.get(2);
						String oldcusamount = str.get(3);
						if (isValidDiscount(newcusamt)) {
							int planId = Integer.parseInt(planIdStr);
							double new_cus_amount = Double.parseDouble(newcusamt);// new customer amount
							double msovalue = Double.parseDouble(msoamount);
							double old_cus_amount = Double.parseDouble(oldcusamount);
							System.out.println("planid:" + planId + "necusamount:" + new_cus_amount + "msovalue:"
									+ msovalue + "olcusamount:" + old_cus_amount);
							double discountValue = 0;
							if (old_cus_amount > new_cus_amount) {

								discountValue = old_cus_amount - new_cus_amount;
							} else {

//							discountValue = 0;
								discountValue = old_cus_amount - new_cus_amount;

							}
							System.out.println("discountvalue:" + discountValue);
							double lcocommission = new_cus_amount - msovalue;
							System.out.println("lcocommission:" + lcocommission);
							int count = discountmstRepository.getCountByOperatoridPackAndPlanIsMso(operatorid, 3,
									planId, package_id, ismsodiscount, packagetype);// 3 planwise discount

							if (count == 0) {

								DiscountMst ds = new DiscountMst(package_id, operatorid, is.false_isactive,
										discountValue, Dateformat.getcurrentdatetime(), is.true_isactive,
										is.false_isactive, planId, 3, ismsodiscount, lcocommission, packagetype);

								discountmstRepository.save(ds);

							} else {

								DiscountMst res = discountmstRepository.getDiscountDetailsByOpidMonthDistypePackid(
										operatorid, package_id, planId, 3, ismsodiscount, packagetype);

								res.setDiscountValue(discountValue);
								res.setUpdatedDate(Dateformat.getcurrentdatetime());
								res.setIsmsodiscount(ismsodiscount);
								res.setCommission(lcocommission);
								res.setPackagetype(packagetype);
								discountmstRepository.save(res);

							}

						}
					}
				}
			}

			return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Success"));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	private boolean isValidDiscount(String discountStr) {
		return discountStr != null && !discountStr.trim().isEmpty() && !"null".equalsIgnoreCase(discountStr)
				&& Double.parseDouble(discountStr) != 0;
	}

	@Override
	public ResponseEntity<?> updateDiscountByArea(int operatorid, int areaid, int packageid, boolean ispercentage,
			double commission, double old_customeramount, double new_customeramount, String smartcard,
			double discount_value, double mso_amount, int packagetype) {
		try {
			if (operatorid != 0) {
				System.out.println("olcustomeramount" + old_customeramount + "newcustamoun:" + new_customeramount
						+ "commission:" + commission + "packageid:" + packageid + "areaid:" + areaid + "operatorid:"
						+ operatorid);

				double old_cus_amount = old_customeramount;
				double new_cus_amount = new_customeramount;
				double lcocommission = 0;
				discount_value = 0;// discount_value passing value not used

				if (old_cus_amount != 0 && discount_value == 0) {

					if (old_cus_amount > new_cus_amount) {

						discount_value = old_cus_amount - new_cus_amount;
					} else {

//						discount_value = 0;
						discount_value = old_cus_amount - new_cus_amount;
					}
					lcocommission = new_cus_amount - mso_amount;

				}
				System.out.println("discountamount:" + discount_value);
				boolean result = false;
				int count = 0;
				int sub_discount_type = 0;
				if (smartcard.isEmpty() || smartcard.equalsIgnoreCase("null")) {
					if (areaid > 0) {
						sub_discount_type = 1;
					}
//					count = discountmstRepository.countByOperatorPackageAreaAndDistype(operatorid, packageid, areaid,
//							sub_discount_type, is.false_isactive);

					count = discountmstRepository.countByOperatorPackageAreaAndDistypePackageType(operatorid, packageid,
							areaid, sub_discount_type, is.false_isactive, packagetype);

				} else if (!smartcard.isEmpty() || !smartcard.equalsIgnoreCase("null")) {
					sub_discount_type = 2;
//					count = discountmstRepository.countByOperatorPackageSmartcardAndDistype(operatorid, packageid,
//							smartcard, sub_discount_type, is.false_isactive);

					count = discountmstRepository.countByOperatorPackageSmartcardAndDistypePackageType(operatorid,
							packageid, smartcard, sub_discount_type, is.false_isactive, packagetype);

				}

//				boolean valid_amount = c.is_valid_amount(commission, discount_value, ispercentage);
				boolean valid_amount = true;
				System.out.println(
						"count:" + count + "valid_amount:" + valid_amount + "subdiscountype:" + sub_discount_type);
				if (count == 0 && valid_amount) {

					if (smartcard != null && !smartcard.isEmpty() && !smartcard.equalsIgnoreCase("null")) {

						DiscountMst ds = new DiscountMst(packageid, operatorid, smartcard, ispercentage, discount_value,
								Dateformat.getcurrentdatetime(), is.true_isactive, is.false_isactive, sub_discount_type,
								lcocommission, packagetype);
						discountmstRepository.save(ds);
						result = ds != null;
					} else {

						DiscountMst ds = new DiscountMst(packageid, operatorid, areaid, ispercentage, discount_value,
								Dateformat.getcurrentdatetime(), is.true_isactive, is.false_isactive, sub_discount_type,
								lcocommission, packagetype);
						discountmstRepository.save(ds);
						result = ds != null;
					}

					if (result) {
						return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Success"));
					} else {
						return ResponseEntity.status(HttpStatus.BAD_REQUEST)
								.body(new MessageResponse("something went wrong please try again"));

					}
				} else if (count == 1 && valid_amount) {

					if (smartcard != null && !smartcard.isEmpty() && !smartcard.equalsIgnoreCase("null")) {
//						DiscountMst dmt = discountmstRepository.getDiscountDetailsByOpidPackidSmartcard(operatorid,
//								packageid, smartcard, sub_discount_type, is.false_isactive);

						DiscountMst dmt = discountmstRepository.getDiscountDetailsByOpidPackidSmartcardPackagetype(
								operatorid, packageid, smartcard, sub_discount_type, is.false_isactive, packagetype);

						dmt.setDiscountValue(discount_value);
						dmt.setIsPercentage(ispercentage);
						dmt.setUpdatedDate(Dateformat.getCurrentDatetime());
						dmt.setCommission(lcocommission);
						result = discountmstRepository.save(dmt) != null;

					} else {
//						DiscountMst dmt = discountmstRepository.getDiscountDetailsByOpidPackidAreaid(operatorid,
//								packageid, areaid, sub_discount_type, is.false_isactive);

						DiscountMst dmt = discountmstRepository.getDiscountDetailsByOpidPackidAreaidPackagetype(
								operatorid, packageid, areaid, sub_discount_type, is.false_isactive, packagetype);

						dmt.setDiscountValue(discount_value);
						dmt.setIsPercentage(ispercentage);
						dmt.setUpdatedDate(Dateformat.getCurrentDatetime());
						dmt.setCommission(lcocommission);
						result = discountmstRepository.save(dmt) != null;
					}

					if (result) {
						return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Success"));
					} else {
						return ResponseEntity.status(HttpStatus.BAD_REQUEST)
								.body(new MessageResponse("something went wrong please try again"));
					}
				} else if (!valid_amount) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Invalid Amount"));

				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Failed"));

				}

			}
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override

	public ResponseEntity<?> updateLcoDiscountBytype(int operatorid, int discounttype, boolean isdiscount) {

		try {
			System.out.println("discounttype:" + discounttype);

			if (operatorid != 0) {
				int res = 0;

				switch (discounttype) {
				case 0:

					res = operatorsRepository.updateOpDiscounttype(operatorid, isdiscount, discounttype);
					// Uncomment and use the appropriate logic if needed
					// List<Map<String, Object>> responselist =
					// discountmstRepository.getDiscountDetailsByOpidLcogroupArea(operatorid,
					// areaid, lcogroupid);
					// return ResponseEntity.ok(responselist);
					break;

				case 1:
					res = operatorsRepository.updateOpDiscounttype(operatorid, isdiscount, discounttype); // Update MSO
																											// discount
					// List<Map<String, Object>> responselist =
					// discountmstRepository.getDiscountDetailsByOpidLcogroupArea(operatorid,
					// areaid, lcogroupid);
					// return ResponseEntity.ok(responselist);
					break;

				case 2:
					res = operatorsRepository.updateOpDiscounttype(operatorid, isdiscount, discounttype); // Update
																											// SmartCard
																											// discount
//	                    List<Map<String, Object>> responselist = discountmstRepository.getOperatorWiseDisctounDetails(operatorid);
//	                    return ResponseEntity.ok(responselist);

				case 3:
					res = operatorsRepository.updateOpDiscounttype(operatorid, isdiscount, discounttype); // Plan-wise
																											// discount
					break;
				default:

					break;
				}

				// Check if the update was successful
				if (res > 0) {
					return ResponseEntity.status(HttpStatus.OK)
							.body(new MessageResponse("Operator Discount Updated Successfully " + discounttype));
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Operator Discount Updation Failed"));
				}
			}

			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));

		} catch (Exception e) {

			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> billCollectionReport(int operatorid, int bill_type, int useragent, String fromdate,
			String todate, String searchname) {
		List<Map<String, Object>> responselist = new ArrayList<>();

		try {

			responselist = c.getBillcollectionReport(operatorid, bill_type, useragent, fromdate, todate, searchname);// customer
																														// type
																														// is
																														// useragent
			if (!responselist.isEmpty()) {
				return ResponseEntity.ok(responselist);
			}
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> updatePaybill(int operatorid, String smartcard, double paid_amount, int status,
			int useragent, int retailerid, int type) {

		try {
			if (operatorid != 0) {
				System.out.println("retailer id -------------- " + retailerid + " useragent ---" + useragent);

				if (type == 0) {// type 0 for bill payment
					SmartcardBillPayment sbp = smartbillPaymentRepository.getBySmartOpid(smartcard, operatorid);
					boolean result = c.insert_paybill(smartcard, sbp.getSubId(), operatorid,
							sbp.getNewBalance().doubleValue(), paid_amount, sbp.getPackages(), sbp.getExpiryDate(),
							useragent, is.collection, retailerid, status, type);

					if (result) {
						return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Success"));
					}
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Failed"));
				} else if (type == 1)// type 1 for lco and for edit pay amount
				{

					SmartcardBillPayment sbp = smartbillPaymentRepository.getBySmartOpid(smartcard, operatorid);
					double payamount = sbp.getPaidAmount().doubleValue() - paid_amount;
					double newbalance = sbp.getNewBalance().doubleValue() + payamount;
					System.out.println("paidamount:" + paid_amount);
					System.out.println("payamount:" + payamount);
					System.out.println("newbalance:" + newbalance);
					if (sbp.getOldBalance().doubleValue() > paid_amount) {
						status = 4;
					} else if (paid_amount == sbp.getOldBalance().doubleValue()) {
						status = 1;
					} else if (sbp.getOldBalance().doubleValue() < paid_amount) {
						status = 3;
					} else {
						status = 2;
					}
					boolean result = false;
					if (useragent == 4) {

						result = c.insert_paybill(smartcard, sbp.getSubId(), operatorid, newbalance, paid_amount,
								sbp.getPackages(), sbp.getExpiryDate(), useragent, is.collectionEdit, retailerid,
								status, type);

					} else {
						result = c.insert_paybill(smartcard, sbp.getSubId(), operatorid, newbalance, paid_amount,
								sbp.getPackages(), sbp.getExpiryDate(), useragent, is.collectionEdit, retailerid,
								status, type);

					}
					if (result) {
						return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Success"));
					}
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Failed"));

				} else if (type == 2)// type 2 for sublco and edit pay amount
				{
					boolean result = false;
					SmartcardBillPayment sbp = smartbillPaymentRepository.getBySmartOpid(smartcard, operatorid);
					double payamount = sbp.getPaidAmount().doubleValue() - paid_amount;
					double newbalance = sbp.getNewBalance().doubleValue() + payamount;
					if (sbp.getOldBalance().doubleValue() > paid_amount) {
						status = 4;
					} else if (paid_amount == sbp.getOldBalance().doubleValue()) {
						status = 1;
					} else if (sbp.getOldBalance().doubleValue() < paid_amount) {
						status = 3;
					} else {
						status = 2;
					}
//					if (sbp.getOldBalance().doubleValue() > newbalance) {
//						status = 3;
//					} else if (newbalance == 0) {
//						status = 1;
//					} else if (sbp.getOldBalance().doubleValue() < newbalance) {
//						status = 4;
//					} else {
//						status = 2;
//					}

					result = c.insert_paybill(smartcard, sbp.getSubId(), operatorid, newbalance, paid_amount,
							sbp.getPackages(), sbp.getExpiryDate(), useragent, is.collectionEdit, retailerid, status, // retailerid
																														// insteadof
																														// operatorid
																														// modified
																														// subha
							type);

					if (result) {
						return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Success"));
					}
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Failed"));
				}

			}
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> resetPayBill(List<Integer> resetid) {

		try {
			if (!resetid.isEmpty()) {

				System.out.println("intresetvalue:" + resetid);
				if (smartbillPaymentRepository.resetPayBill(resetid) != null) {
					String smartlist = smartbillPaymentRepository.getSmartcardListById(resetid);
					smartlist = smartlist != null ? smartlist : "0";
					smartlist = smartlist.endsWith(",") ? smartlist.substring(0, smartlist.length() - 1) : smartlist;
					subAccountsRepository.updateBillBalance(smartlist);// reset bill in subscriber accounts
				}
				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Bill Reset Successfully"));
			}
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getBulkRechargeList(int operatorid, int areaid, int streetid, int orderid,
			String from_date, String to_date, String role, HttpServletRequest request) {
		List<Map<String, Object>> response = new ArrayList<>();
		try {
			int useragent = c.getUseragentByRole(role);
			String ip = request.getRemoteAddr();
			String remarks = role + ":::" + request.getRemoteAddr();
			if (operatorid != 0 && orderid != 0) {
				if (from_date == null || to_date == null || from_date.equals("") || to_date.equals("")) {
					String cur_date = Dateformat.getCurrentDatetime();
					from_date = cur_date;
					to_date = cur_date;
				}

				response = c.getBulkRechargeList(operatorid, areaid, streetid, orderid, from_date, to_date);
				List<Map<String, Object>> list_content = new ArrayList<>(response);
				if (!response.isEmpty()) {
					for (Map<String, Object> s : response) {
						Map<String, Object> map = new HashMap<>();

						map.put("smartcard", s.get("smartcard").toString());
						map.put("customer_name", s.get("customer_name").toString());
						map.put("mobile_no", s.get("mobile_no").toString());
						map.put("boxid", s.get("boxid").toString());
						map.put("package_id", s.get("package_id").toString());
						map.put("packagename", s.get("product_name").toString());
						map.put("expirydate", s.get("expiry_date").toString());
//                          map.put("expiry", dateformat.dateformatclass.ddmmyyyys(s.getExpiry_date()));
						map.put("address", s.get("address").toString());
						map.put("castype", s.get("castype").toString());
						map.put("addon_count", s.get("addon_count").toString());
						map.put("alacarte_count", s.get("alacarte_count").toString());
						String smartcard = s.get("smartcard").toString();
						smartcardRecharge smart_info = c.getSmartcardInfo(smartcard, useragent);

						String productList = "";
						int base = smart_info.getNewBase();
						if (base == 0) {
							productList = c.GetCardoldChannellist(smartcard);

						} else {
							productList = c.GetCardCurrentChannellist(smartcard, useragent);
						}
						String[] pac = productList.split(",");
						List<Integer> plist = new ArrayList<>();
						for (String ss : pac) {
							plist.add(Integer.parseInt(ss));
						}

						list_content.add(map);

					}
					return ResponseEntity.ok(list_content);
				}

				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
			}
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getSublcoDiscountList(int operatorid, int retailerid) {
		List<Map<String, Object>> responselist = new ArrayList<>();

		try {
			boolean isdistributor = operatorsRepository.checkIsDistributor(operatorid) > 0;
			int lco_group_id = operatorsRepository.getlcogroupid(operatorid);
			System.out.println("isdistributor:");
			responselist = c.getSublcoDiscountlist(operatorid, retailerid, isdistributor, lco_group_id);
			if (!responselist.isEmpty()) {
				return ResponseEntity.ok(responselist);
			}
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> updateSublcoDiscount(int operatorid, int retailerid, int packageid, boolean isgst,
			double msoamount, double old_msoamount, double new_msoamount) {

		try {
//mso amount mso rate,old_msoamount - lco
			int count = sublcoRateRepository.getSubLcoPackCount(operatorid, retailerid, packageid);
			boolean result = false;
			double new_lco_comm_amt = new_msoamount - msoamount;
			if (count == 0) {
				SubLcoRate sl = new SubLcoRate(operatorid, retailerid, packageid, pt.basetype, new_lco_comm_amt, isgst,
						new_msoamount, Dateformat.getcurrentdatetime(), is.false_isactive, is.true_isactive);
				result = sublcoRateRepository.save(sl) != null;

			} else if (count == 1) {

				SubLcoRate s = sublcoRateRepository.getSubLcoRate(operatorid, retailerid, packageid);
				s.setSublcoRate(new_lco_comm_amt);
				s.setMsoAmount(new_msoamount);
				s.setUpdatedDate(Dateformat.getCurrentDatetime());
				s.setIsgst(isgst);
				result = sublcoRateRepository.save(s) != null;

			}
			SubLcoRate s = sublcoRateRepository.getSubLcoRate(operatorid, retailerid, packageid);

			SublcoRateUpdateHistory surh = new SublcoRateUpdateHistory(old_msoamount, new_msoamount, s.getSublcoRate(),
					new_lco_comm_amt, operatorid, packageid, retailerid, Dateformat.getcurrentdatetime());
			result = sublcorateupdateHisRepository.save(surh) != null;

			if (result) {

				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Success"));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("something went wrong please try again"));

			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getRetailerListByOpid(int operatorid) {
		List<Map<String, Object>> responselist = new ArrayList<>();
		try {
			if (operatorid != 0) {

				responselist = retailermasterRepository.getRetailerlistByopid(operatorid);

				if (!responselist.isEmpty()) {
					return ResponseEntity.ok(responselist);
				}

				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
			}
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> retailerOfflineRecharge(int operatorid, int retailerid, double amount) {

		try {
			if (retailerid != 0 && operatorid != 0 && amount != 0) {
				int payment_mode = 4;// OFFLINE RECHARGE
				int transactiongrouptype = is.msoid;// transactiong group type 1
				boolean result = c.checkOperatorBalanceForUpdation(operatorid, amount);
				if (result) {

					double old_balance = retailermasterRepository.getBalance(retailerid).doubleValue();
					Double cur_bal = old_balance + amount;
					RetailerRechargeLog rrl = new RetailerRechargeLog(payment_mode, transactiongrouptype,
							"OPERATOR_ID: " + operatorid, is.sublcoOfflineRecharge, is.walletRecharge, operatorid,
							retailerid, amount, old_balance, cur_bal, Dateformat.getcurrentdatetime(),
							is.initial_integer_value);
					// is.msoid 1 for payment mode
					double op_bal = operatorsRepository.getOperatorBalance(operatorid);
					double cur_balOP = op_bal - (amount);

					RechargeLog rl = new RechargeLog(operatorid, is.msoid, is.msoid, String.valueOf(retailerid), op_bal,
							amount, cur_balOP, payment_mode, is.sublcoOfflineRecharge, is.walletRecharge,
							Dateformat.getcurrentdatetime());
					rechargelogRepository.save(rl);
					if (operatorsRepository.debitBalance(operatorid, amount) != null) {
						retailRechargeLogRepository.save(rrl);
						if (retailermasterRepository.updateBalance(retailerid, amount) != null) {
							RetailerRechargeLog rrlog = retailRechargeLogRepository
									.getbyOpidRetailidPayMode(payment_mode, operatorid, retailerid);

							rrlog.setStatus(is.msoid);// status 1
							retailRechargeLogRepository.save(rrlog);
							return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Success"));
						} else {
							return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Failed"));
						}
					}
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Insufficient Balance Please Recharge"));
				}

			}
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> updateSublcoRate(int operatorid, int retailerid, int discounttype) {
		try {
			if (operatorid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check Operatorid"));
			}
			if (retailerid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check retailerid"));
			}

			RetailerMaster rm = retailermasterRepository.getByRetailerId(retailerid);
			rm.setSublcoDiscount(discounttype);
			rm.setUpdatedDate(Dateformat.getcurrentdatetime());
			retailermasterRepository.save(rm);
			return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Sublco rate Updated Successfully"));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> lcoRazorPayInitialRequest(double amount, int operatorid, String androidid, String deviceid,
			String role, int type, HttpServletRequest request) {
		Map<String, String> map = new HashMap<>();
		try {

			String remarks = "";
			if (type == 1)// webportal
			{
				remarks = role + ":::" + request.getRemoteAddr();
			} else {
				remarks = androidid + ":" + deviceid;
			}
			if (operatorid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check operatorid"));
			}
			if (amount == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check amount"));
			}
			Master mast = c.getmaster();
			if (amount < mast.getMinimumBalance().doubleValue()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please Enter the amount above: " + mast.getMinimumBalance()));
			}

			PaymentGatewayMaster pm = paymentgatewaymasterRepository.activePayment(operatorid);
			if (pm == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Gateway id not available"));
			}

			Operator op = operatorsRepository.getOperatorByOperatorId(operatorid);
			if (op == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Operator not available"));
			}

			String TRANSACTION_ID = c.generate_tid(14);
			TRANSACTION_ID = "rzp_" + TRANSACTION_ID;
			OnlinePaymentLog opl = new OnlinePaymentLog(is.msoid, operatorid, String.valueOf(operatorid),
					String.valueOf(pt.userAgent2), BigDecimal.valueOf(amount), String.valueOf(op.getContactnumber1()),
					is.created, is.orderinitiated, is.onlineportal, pm.getId(), TRANSACTION_ID,
					Dateformat.getcurrentdatetime());

			if (onlinepaymentlogRepository.save(opl) != null) {
				String server_ip = masterRepository.getSmsIp();

				if (server_ip.equalsIgnoreCase("192.168.75.95")) {
					server_ip = "192.168.75.95";
				}

				String apiUrl = "http://" + server_ip + ":8700/getOrderStatus";
				URL url = new URL(apiUrl);
				System.out.println("account_id :" + pm.getAccountid() + "amont:" + amount + "iv:" + pm.getIv()
						+ "api_key:" + pm.getApikey() + "transaction_id :" + TRANSACTION_ID);
				HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
				httpURLConnection.setDoOutput(true);
				OutputStream os = httpURLConnection.getOutputStream();
				OutputStreamWriter osw = new OutputStreamWriter(os, "UTF-8");
				org.json.simple.JSONObject robj = new org.json.simple.JSONObject();
				robj.put("account_id", pm.getAccountid());
				robj.put("amount", amount);
				robj.put("iv", pm.getIv());
				robj.put("api_key", pm.getApikey());
				robj.put("transaction_id", TRANSACTION_ID);

				osw.write(robj.toJSONString());
				osw.flush();
				osw.close();
				String data = "";
				StringBuilder builder = new StringBuilder();
				String line = "";
				if (httpURLConnection.getResponseCode() == HttpURLConnection.HTTP_OK) {
					System.out.println("11111111111111111111111");
					try (BufferedReader br = new BufferedReader(
							new InputStreamReader(httpURLConnection.getInputStream()))) {
						System.out.println("22222222222222222");
						line = br.readLine();
						byte[] lin = line.getBytes();
						builder.append(line);
						System.out.println("line is --" + line);
					}
					try {

						data = builder.toString();
						Object obj = null;
						org.json.simple.JSONObject json_data = null;
						System.out.println("data is  " + data);

						JSONParser parser = new JSONParser();
						obj = parser.parse(data);
						json_data = (org.json.simple.JSONObject) obj;
						onlinepaymentlogRepository.updateOrder(json_data.get("id").toString(), TRANSACTION_ID);

						map.put("orderid", json_data.get("id").toString());
						map.put("merchant_code", pm.getMerchantcode());
						map.put("scheme_code", pm.getRequestdetail());
						map.put("key", pm.getApikey());
						map.put("currency", pm.getCurrencycode());
						map.put("iv", pm.getIv());
						map.put("account_id", pm.getAccountid());
						map.put("merchant_transaction_id", TRANSACTION_ID);
						map.put("locator_url", pm.getLocatorurl());
						map.put("area", op.getArea());
						map.put("pincode", op.getPincode());
						map.put("state", op.getState());
						map.put("name", op.getOperatorname());
						map.put("mail", op.getMail());
						map.put("contact", op.getContactnumber1());
						map.put("order_status", String.valueOf(true));
						map.put("order_response", "Order initiated successfully");
						map.put("admin_logo", "");

					} catch (Exception e) {
						System.out.println("Exception in json lcoRazorPayInitialRequest:" + e.getMessage());
						return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
								.body(new MessageResponse(e.getMessage()));
					}
				}

			} else {
				map.put("order_status", String.valueOf(false));
				map.put("order_response", "something went wrong please try again later");
			}

			return ResponseEntity.ok(map);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getlcoRazorPayFailureOrSuccess(int operatorid, String orderid, String rsmsOrderid,
			String signature, String paymentid, boolean status, String role, String androidid, String deviceid,
			int type, HttpServletRequest request) {
		String result = "";
		try {
			PaymentGatewayMaster pm = paymentgatewaymasterRepository.activePayment(operatorid);
			if (pm == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Gateway id not available"));
			}
			String remarks = "";
			if (type == 1)// webportal
			{
				remarks = role + ":::" + request.getRemoteAddr();
			} else {
				remarks = androidid + ":" + deviceid;
			}
			String ORDER_ID = "";
			if (orderid.isEmpty()) {
				ORDER_ID = rsmsOrderid;
			} else {
				ORDER_ID = orderid;
			}
			// ui input
			if (rsmsOrderid == null && signature == null && paymentid == null && status == false) {
				rsmsOrderid = (String) request.getAttribute("rsms_order_id");
				signature = (String) request.getAttribute("signature");
				paymentid = (String) request.getAttribute("payment_id");
			}

			if (Boolean.TRUE.equals(status)) {

				String generated_signature = com.ridsys.rsms.comm.Signature
						.calculateRFC2104HMAC(ORDER_ID + "|" + paymentid, pm.getApikey());
				if (generated_signature.equals(signature)) {
					if (c.Success(paymentid, ORDER_ID, operatorid, "Success", "Transaction successful", remarks, 0,
							signature, generated_signature, type)) {

						return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Success"));
					} else {

						OnlinePaymentLog ol = onlinepaymentlogRepository
								.getOnlinePaymentLogByUseridOrderid(String.valueOf(operatorid), ORDER_ID);

						c.updatePaymentLog(ol, signature + "|" + generated_signature, "", is.paymentLogRemarks, remarks,
								is.attemptRemarks);

						return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Failed"));
					}
				} else {

					OnlinePaymentLog ol = onlinepaymentlogRepository
							.getOnlinePaymentLogByUseridOrderid(String.valueOf(operatorid), ORDER_ID);

					c.updatePaymentLog(ol, ORDER_ID + "|" + paymentid + "|" + signature + "|" + generated_signature, "",
							is.failedtransaction, remarks, is.failedRemarks);

					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Failed"));

				}

			} else {

				if (signature != null && signature.contains("Payment processing cancelled by user")) {

					OnlinePaymentLog ol = onlinepaymentlogRepository
							.getOnlinePaymentLogByUseridOrderid(String.valueOf(operatorid), ORDER_ID);

					c.updatePaymentLog(ol, "", is.paymenCanceledRemarks, is.paymenCanceledRemarks, remarks,
							is.attemptRemarks);

					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Failed"));
				} else if (signature != null && signature.contains("Payment_already_done_for_this_order")) {

					Map<String, Object> map = new HashMap<String, Object>();
					if (c.Success(paymentid, ORDER_ID, operatorid, "Pending Paid",
							"Payment already done for this order", remarks, 0, "Payment already done for this order",
							"", type)) {
					} else {
						OnlinePaymentLog ol = onlinepaymentlogRepository
								.getOnlinePaymentLogByUseridOrderid(String.valueOf(operatorid), ORDER_ID);

						c.updatePaymentLog(ol, signature + "|" + ORDER_ID + "|" + paymentid, "", is.paymentLogRemarks1,
								remarks, is.attemptRemarks);
					}
					map.put("order_status", false);
					map.put("order_response", "Your Payment Updated");
					return ResponseEntity.ok(map);
				}

				else {
					if (signature != null) {
						signature = signature.toLowerCase();
					}
					if (signature != null && signature.toLowerCase().contains("cancelled")) {

						OnlinePaymentLog ol = onlinepaymentlogRepository
								.getOnlinePaymentLogByUseridOrderid(String.valueOf(operatorid), ORDER_ID);

						c.updatePaymentLog(ol, "", signature, is.paymentCancel, remarks, is.attemptRemarks);
					} else {

						OnlinePaymentLog ol = onlinepaymentlogRepository
								.getOnlinePaymentLogByUseridOrderid(String.valueOf(operatorid), ORDER_ID);

						c.updatePaymentLog(ol, "", signature, is.failedtransaction, remarks, is.failedRemarks);
					}

					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Failed"));
				}

			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> lcoAgriPayInitialRequest(double amount, int operatorid, String androidid, String deviceid,
			int type, String role, HttpServletRequest request) {
		Map<String, String> map = new HashMap<>();
		try {
			String remarks = "";
			if (type == 1)// web
			{
				remarks = is.onlineportal + ":::" + role + ":::" + request.getRemoteAddr();
			} else {
				remarks = androidid + ":" + deviceid;
			}

			if (operatorid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check operatorid"));
			}
			if (amount == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check amount"));
			}
			Master mast = c.getmaster();
			if (amount < mast.getMinimumBalance().doubleValue()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please Enter the amount above: " + mast.getMinimumBalance()));
			}

			PaymentGatewayMaster pm = paymentgatewaymasterRepository.activePayment(operatorid);
			if (pm == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Gateway id not available"));
			}

			Operator op = operatorsRepository.getOperatorByOperatorId(operatorid);
			if (op == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Operator not available"));
			}

			String TRANSACTION_ID = c.generate_tid(14);
			TRANSACTION_ID = "AGP" + operatorid + "0" + TRANSACTION_ID;

			OnlinePaymentLog opl = new OnlinePaymentLog(is.msoid, operatorid, String.valueOf(operatorid),
					String.valueOf(pt.userAgent2), BigDecimal.valueOf(amount), String.valueOf(op.getContactnumber1()),
					is.pendingRemarks, "", remarks, pm.getId(), TRANSACTION_ID, Dateformat.getcurrentdatetime());
			if (onlinepaymentlogRepository.save(opl) != null) {

				map.put("merchant_code", pm.getMerchantcode());
				map.put("scheme_code", pm.getRequestdetail());
				map.put("key", pm.getApikey());
				map.put("currency", pm.getCurrencycode());
				map.put("iv", pm.getIv());
				map.put("merchant_transaction_id", TRANSACTION_ID);
				map.put("locator_url", pm.getLocatorurl());
				map.put("area", op.getArea());
				map.put("pincode", op.getPincode());
				map.put("state", op.getState());
				map.put("name", op.getOperatorname());
				map.put("mail", op.getMail());
				map.put("contact", op.getContactnumber1());

				return ResponseEntity.ok(map);
			}

			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please tray Again"));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> lcoAgripaySuccessOrFailure(int operatorid, String tspl_responce, String android_id,
			String device_id, String role, int type, HttpServletRequest request) {
		try {
			String remarks = "";
			if (type == 1)// web portal
			{
				remarks = role + ":::" + request.getRemoteAddr();
			} else {
				remarks = android_id + ":" + device_id;
			}

			if (operatorid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check operatorid"));
			}

			Operator op = operatorsRepository.getOperatorByOperatorId(operatorid);
			if (op == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Operator not available"));
			}

			String status_code = "CANCEL/FAILED";
			String txnmsg = "CANCEL/FAILED";
			String txnerrormsg = null;
			String transaction_id = null;

			String[] tsl = tspl_responce.split("\\{");

			tspl_responce = "{\"payment_response\":{" + tsl[2].substring(0, tsl[2].length() - 2) + "}";

			System.out.println("print  " + tspl_responce);

			try {

				JSONParser parser = new JSONParser();

				JSONObject json_data = (JSONObject) parser.parse(tspl_responce);

				String payment_response = json_data.get("payment_response").toString();

				json_data = (JSONObject) parser.parse(payment_response);

				transaction_id = json_data.get("order_id").toString();
				System.out.println("order id:" + transaction_id);

				txnmsg = json_data.get("response_message").toString();
				System.out.println("response_message:" + txnmsg);

				status_code = json_data.get("response_code").toString();
				System.out.println("response_code:" + status_code);

			} catch (Exception e) {
				System.out.println("No Data");
			}
			System.out.println("status_code:" + status_code);
			System.out.println("txnmsg :" + txnmsg);
			System.out.println("transaction_id :" + transaction_id);

			boolean flag = c.agriPaysettransaction(operatorid, transaction_id, txnmsg, txnerrormsg, tspl_responce,
					remarks, status_code, type);
			if (flag == true) {
				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Succcess"));

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Failed"));

			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public PagedResponse<OperatorDTO> searchOperators(String operatorname, int page, int size) {
		Pageable pageable = PageRequest.of(page, size, Sort.by("operator_id"));
		Page<Operator> pageResult = operatorsRepository.searchOperators(operatorname, pageable);

		List<OperatorDTO> dtos = pageResult.getContent().stream().map(op -> new OperatorDTO(op.getOperatorid(),
				op.getOperatorname(), op.getAddress(), op.getArea(), op.getState())).collect(Collectors.toList());

		return new PagedResponse<>(dtos, pageResult.getNumber(), pageResult.getSize(), pageResult.getTotalElements(),
				pageResult.getTotalPages(), pageResult.isLast());
	}

	@Override
	public ResponseEntity<?> getDynamicReportName(String role, String username, int operatorid) {
		try {

			if (operatorid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check Operatorid"));
			}

			Operator op = operatorsRepository.getOperatorByOperatorId(operatorid);

			if (op == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Given Operator is not Found"));
			}

			boolean isoperator = is.operator.equalsIgnoreCase(role);
			List lst1 = new ArrayList<>();
			if (isoperator) {

				List<DynamicReportDTO> dr = new ArrayList<>();

				dr.add(new DynamicReportDTO("CURRENT ACTIVE  SMARTCARD", 2, true, "#203549"));
				dr.add(new DynamicReportDTO("DEACTIVATED SMARTCARD", 3, true, "#203549"));
				dr.add(new DynamicReportDTO("BOX IN HAND", 4, true, "#203549"));
				dr.add(new DynamicReportDTO("MONTH WISE LCO ACTIVATION COUNT", 5, true, "#203549"));
				dr.add(new DynamicReportDTO("SMARTCARD SUSPEND REPORT", 6, true, "#203549"));
				dr.add(new DynamicReportDTO("EXPIRED SMARTCARD REPORT", 7, true, "#203549"));
				dr.add(new DynamicReportDTO("ALLOCATED SMARTCARD", 8, true, "#203549"));
				dr.add(new DynamicReportDTO("AREAWISE SUBSCRIBER", 9, true, "#203549"));
				if (op.isSublcorecharge()) {
					dr.add(new DynamicReportDTO("SUBLCO WALLET RECHARGE REPORT", 14, true, "#203549"));
				}
				dr.add(new DynamicReportDTO("WALLET SHARE REPORT", 15, true, "#203549"));
				dr.add(new DynamicReportDTO("SUBSCRIBER ONLINE RECHARGE REPORT", 10, true, "#203549"));
				dr.add(new DynamicReportDTO("SUBSCRIBER PACKAGE RECHARGE REPORT", 11, true, "#203549"));
				dr.add(new DynamicReportDTO("TRANSFER SMARTCARD REPORT", 12, true, "#203549"));
				dr.add(new DynamicReportDTO("COLLECTION BILL REPORT", 13, true, "#203549"));
				dr.add(new DynamicReportDTO("USER RECHARGE HISTORY", 16, true, "#203549"));
				dr.add(new DynamicReportDTO("SUBSCRIBER RECHARGE REPORT", 17, true, "#203549"));
				for (DynamicReportDTO r : dr) {
					Map m1 = new HashMap<>();
					m1.put("Id", r.getReport_id());
					m1.put("Name", r.getReport_name());
					m1.put("visible", r.is_active());
					m1.put("color", r.getColor());
					m1.put("Title", "REPORTS");
					lst1.add(m1);
				}
				System.out.println("list1:" + lst1);
			} else {// sublco
				List<DynamicReportDTO> dr = new ArrayList<>();
				dr.add(new DynamicReportDTO("CURRENT NOT EXPIRED SMARTCARD", 2, true, "#317659", "#FFFFFF"));
				dr.add(new DynamicReportDTO("CURRENT EXPIRED SMARTCARD", 3, true, "#317659", "#FFFFFF"));
				dr.add(new DynamicReportDTO("SMARTCARD SUSPEND REPORT", 6, true, "#317659", "#FFFFFF"));
				dr.add(new DynamicReportDTO("AREAWISE SUBSCRIBER", 9, true, "#317659" + "", "#FFFFFF"));
				dr.add(new DynamicReportDTO("MONTHLY PACKAGE REPORT", 11, true, "#317659", "#FFFFFF"));

				for (DynamicReportDTO r : dr) {
					Map m1 = new HashMap<>();
					m1.put("Id", r.getReport_id());
					m1.put("Name", r.getReport_name());
					m1.put("visible", r.is_active());
					m1.put("color", r.getColor());
					m1.put("f_color", r.getF_color());
					m1.put("Title", "REPORTS");
					lst1.add(m1);
				}

			}
			return ResponseEntity.status(HttpStatus.OK).body(lst1);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getDynamicReportButtonName(String role, String username, int operatorid, int reportid) {
		List lst1 = new ArrayList();
		try {
			if (operatorid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check Operatorid"));
			}
			if (reportid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check reportid"));
			}
			boolean isoperator = is.operator.equalsIgnoreCase(role);
			lst1 = c.getReportButtonlist(reportid, isoperator);
			System.out.println("list1:" + lst1);
			return ResponseEntity.status(HttpStatus.OK).body(lst1);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getDynamicReportList(String role, String username, int operatorid, int reportid,
			String fromdate, String todate, int spinid) {
		try {
			List lst2 = new ArrayList();
			boolean issublco = role.equals(is.sublco);
			int type = 1;
			int tooperatorid = 0;
			if (operatorid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check Operatorid"));
			}
			if (reportid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check reportid"));
			}
			System.out.println("fromdate:" + fromdate + "todate:" + todate);
			if (fromdate.isEmpty() || todate.isEmpty() || fromdate.equals("null") || todate.equals("null")
					|| fromdate.equals("") || todate.equals("")) {
				fromdate = Dateformat.getcurrentdate_ymd();
				todate = Dateformat.getcurrentdate_ymd();
			}

			if (issublco) {
				lst2 = c.getSublcoDynamicReportList(reportid, fromdate, todate, role, username, issublco);
			} else {
				lst2 = c.getDynamicReportList(reportid, fromdate, todate, type, tooperatorid, operatorid, role,
						username, issublco, spinid);
			}
			System.out.println("list2:" + lst2);
			return ResponseEntity.status(HttpStatus.OK).body(lst2);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

//	private List<?> getOpDashboardReportList(int type, boolean isreception, int operatorid, int month, int year,
//			String fromdate, String todate, int useragent, boolean isoperator, String username) {
//		System.out.println("month:" + month + "year:" + year + "fromdate:" + fromdate + "todate:" + todate);
//		boolean isdistributor=c.checkDistributor(operatorid);
//		
//		switch (type) {
//		case 1:// connection
//			if (useragent == 4) {
//				RetailerMaster rm = retailermasterRepository.getRetailerByUsername(username);
//				operatorid = rm != null ? rm.getRetailerId() : 0;
//
//			}
//
//			return c.getOperatorDashboardReport(operatorid, isreception, useragent, type,isdistributor);
//		case 2:// not expiry
//			return isreception ? operatorsRepository.getOpDashboardReceptionActivePackageReport(operatorid)
//					: operatorsRepository.getOpDashboardAllActivePackageReport(operatorid);
//		case 3:// expiry
//			return isreception ? operatorsRepository.getOpDashboardReceptionDeactivePackageReport(operatorid)
//					: operatorsRepository.getOpDashboardAllDeactivePackageReport(operatorid);
//		case 4:// new
//			return c.getOperatorDashboardReport(operatorid, isreception, useragent, type,isdistributor);
//		case 5:// block
//			return isreception ? operatorsRepository.getOpDashboardReceptionBlockReport(operatorid)
//					: operatorsRepository.getOpDashboardAllBlockReport(operatorid);
//		case 6:// box in hand
//			if (isoperator) {// check given role is isoperator
//				Operator op = operatorsRepository.getOperatorByUserid(username);
//				int opid = op != null ? op.getOperatorid() : 0;
//
//				return smartallocRepository.getOperatorCartonBoxDetails(opid);
//			} else {
//				return isreception ? operatorsRepository.getOpDashboardReceptionBoxInHand(operatorid)
//						: operatorsRepository.getOpDashboardAllBoxInHand(operatorid);
//			}
//		case 7:// total box
//			return isreception ? operatorsRepository.getOpDashboardReceptionTotalBox(operatorid)
//					: operatorsRepository.getOpDashboardAllTotalBox(operatorid);
//		case 8:// recharge report
//			return c.getopdashboardrechargereport(isreception, operatorid, month, year, type);
//
//		case 9:// retailer report
//			return retailermasterRepository.getRetailerListByOperatorId(operatorid);
//
//		case 10:// cancel subscription
//			return rechargelogRepository.getCancelsubReportByFromdateTodateOpId(fromdate, todate, operatorid);
//		case 11:// productwise report
//			return new ArrayList<>();
//		case 12:// area wise
//			return new ArrayList<>();
//
//		default:
//			throw new IllegalArgumentException("Invalid type");
//		}
//	}

	@Override
	public ResponseEntity<?> getLcoAccountsReport(String role, String username, int operatorid, String fromdate,
			String todate, int useragent, int status, int retailerid)

	{
		try {

			if (operatorid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your Operatorid"));
			}
			if (fromdate.isEmpty() || todate.isEmpty() || fromdate.equals("null") || todate.equals("null")
					|| fromdate.equals("") || todate.equals("")) {
				fromdate = Dateformat.getcurrentdate_ymd() + "00:00:00";
				todate = Dateformat.getcurrentdate_ymd() + "23:59:59";
			} else {
				fromdate = fromdate + " 00:00:00";
				todate = todate + " 23:59:59";
			}
			String agent = "";
			List<Integer> intuseragent = new LinkedList<>();
			if (useragent == 2) {
				agent = "2,3";

			} else {
				agent = String.valueOf(useragent);
			}
			intuseragent = Arrays.stream(agent.split(",")).map(Integer::parseInt).collect(Collectors.toList());
			List lst = new ArrayList();
			List lst3 = new ArrayList();
			List<Map<String, Object>> response = new ArrayList<>();
			DecimalFormat df2 = new DecimalFormat(".##");
			if (useragent == 0) {
				response = rechargelogRepository.getLcoAccoutsReportByFrTodateOpid(fromdate, todate, operatorid);

			} else {
				response = rechargelogRepository.getLcoAccountsReportByFrTodateOpidUserAgent(fromdate, todate,
						operatorid, intuseragent);
			}

			if (!response.isEmpty()) {
				boolean isAreaCusNo = c.checkDummyAreaCustomerno();
				boolean ismubarak = msomasterRepository.getMsoMasterDetails().getMsoName().contains("Mubarak");
				System.out.println("isareacusno" + isAreaCusNo + "ismubarak:" + ismubarak);
				if (ismubarak) {
					isAreaCusNo = isAreaCusNo;
				} else {
					isAreaCusNo = false;
				}

				Map map2 = new HashMap();
				double sum_cus_amount = 0;
				double Lco_Amount_Total = 0;
				double lco_comission = 0;
				int count = 0;

				for (Map<String, Object> s1 : response) {

					String smartcard = s1.get("smartcard").toString();
					List<Map<String, Object>> content1 = c.getLcoAccountsRechargeDetails(fromdate, todate, smartcard,
							operatorid, useragent, intuseragent, status);

					if (!content1.isEmpty()) {

						Map map = new HashMap();
						map.put("smartcard", smartcard);
						map.put("customer_name", s1.get("customer_name").toString());
						map.put("mobile_no", s1.get("mobile_no").toString());

						List lst1 = new ArrayList();
						count += 1;

						for (Map<String, Object> s : content1) {
							Map map1 = new HashMap();
							System.out.println("isrefund:" + Boolean.parseBoolean(s.get("is_refund").toString()));
//							Lco_Amount_Total = Boolean.parseBoolean(s.get("is_refund").toString()) ? Lco_Amount_Total
//									: (Lco_Amount_Total += Double.parseDouble(s.get("lco_amount").toString()));
//
//							sum_cus_amount = Boolean.parseBoolean(s.get("is_refund").toString()) ? sum_cus_amount
//									: (sum_cus_amount += Double.parseDouble(s.get("customer_amount").toString()));
//
//							lco_comission = Boolean.parseBoolean(s.get("is_refund").toString()) ? lco_comission
//									: (lco_comission += Double.parseDouble(s.get("lco_commission").toString()));
							boolean isRefund = "1".equals(s.get("is_refund").toString());
							System.out.println("isrefund:" + isRefund);

							double lco = Double.parseDouble(s.get("lco_amount").toString());
							double cus = Double.parseDouble(s.get("customer_amount").toString());
							double com = Double.parseDouble(s.get("lco_commission").toString());
							System.out.println(
									"Row -> refund=" + isRefund + ", lco=" + lco + ", cus=" + cus + ", com=" + com);

							if (!isRefund) {
								System.out.println("ADDING: lco=" + lco + ", cus=" + cus + ", com=" + com);

								Lco_Amount_Total += lco;
								sum_cus_amount += cus;
								lco_comission += com;
							} else {
								System.out.println("SKIPPING REFUND ROW");
							}

							System.out.println("lcoamounttotal:" + Lco_Amount_Total + "sumcusamount:" + sum_cus_amount
									+ "lcocommission:" + lco_comission);

							String doneby = s.get("doneby").toString();

							map1.put("transaction_date", s.get("transactiondate").toString());
							map1.put("packagename", s.get("product_name").toString());
							map1.put("days", s.get("days").toString());
							map1.put("tax", s.get("tax").toString());
							map1.put("mrp", s.get("mrp").toString());
							map1.put("customer_amount", s.get("customer_amount").toString());
							map1.put("lco_amount", s.get("lco_amount").toString());
							map1.put("lco_commission", s.get("lco_commission").toString());
							map1.put("expiry_date", s.get("expiry_date").toString());
							map1.put("is_refund", s.get("is_refund").toString());
							if (useragent == 4) {
								String extra1 = s.get("extra1").toString();
								RetailerMaster obj = retailermasterRepository
										.getRetailerByRetailerid(Integer.parseInt(extra1));

								String retailername = obj != null ? obj.getRetailerName() : "-";
								int retailer_id = obj != null ? obj.getRetailerId() : 0;

								map1.put("package_type", s.get("transaction_remarks2").toString() + " " + doneby + " ("
										+ retailername + "-" + retailer_id + ")");
							} else {
								map1.put("package_type", s.get("transaction_remarks2").toString() + " " + doneby);
							}
							lst1.add(map1);
						}
						map.put("product", lst1);
						map.put("boxid", s1.get("boxid").toString());// <----------------------------------

						if (!isAreaCusNo) {
							map.put("address", s1.get("address").toString());// <----------------------------------
						} else {
							SubscriberAccounts subacc = subAccountsRepository.getDummyAreaBySmartcard(smartcard);

							map.put("address",
									"Area & Cus no (" + subacc.getDummyarea() + " - " + subacc.getCustomerno() + ")");
						}

						lst3.add(map);

					}

				}
				System.out.println("final*******lcoamounttotal:" + Lco_Amount_Total + "sumcusamount:" + sum_cus_amount
						+ "lcocommission:" + lco_comission);
				map2.put("content", lst3);
				map2.put("mso_amt", df2.format(Lco_Amount_Total));// <------MSO AMT(UI)
				map2.put("lco_amt", df2.format(lco_comission));// <------LCO AMT(UI)
				map2.put("cus_amt", df2.format(sum_cus_amount));// <------CUS AMT(UI)
				map2.put("count", count);
				lst.add(map2);
				return ResponseEntity.status(HttpStatus.OK).body(lst);

			}
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getDistributorReport(String role, String username, int distributorid, int operatorid,
			String fromdate, String todate) {
		List lst1 = new ArrayList();
		try {
			if (distributorid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your distributorid"));
			}
			if (fromdate.isEmpty() || todate.isEmpty() || fromdate.equals("null") || todate.equals("null")
					|| fromdate.equals("") || todate.equals("")) {
				fromdate = Dateformat.getcurrentdate_ymd();
				todate = Dateformat.getcurrentdate_ymd();
			}

			lst1 = c.getDistributorRechargeReport(distributorid, operatorid, fromdate, todate);

			if (lst1.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
			}
			return ResponseEntity.status(HttpStatus.OK).body(lst1);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getDynamicSpinList(String role, String username, int operatorid, int reporttype) {
		List lst1 = new ArrayList();
		try {
			if (reporttype == 0) {
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
						.body(new MessageResponse("Please check your report type"));
			}
			if (operatorid == 0) {
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
						.body(new MessageResponse("Please check your Operator id"));
			}

			lst1 = c.getspinList(operatorid, reporttype);
			if (lst1.isEmpty()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("No Content"));
			}
			return ResponseEntity.status(HttpStatus.OK).body(lst1);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getActiveDeactivePackageCountByOpid(String role, String username, int operatorid) {
		try {
			if (operatorid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your Operatorid"));
			}

			boolean isoperator = role.equalsIgnoreCase(is.operator);
			List<Map<String, Object>> response;

			if (isoperator) {
				response = smartpackRepository.getAllBasePackageList();

				// Fix TupleBackedMap by creating modifiable copies
				response = updateActiveDeactiveCounts(response, operatorid, true, null);

			} else {
				RetailerMaster rm = retailermasterRepository.getByRetailerId(operatorid);

				if (rm == null) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Please check your retailerid"));
				}

				String areaid = c.getOnlyAreaIdByopidAndRetailerId(rm.getRetailerId());
				List<Integer> chanlist = Arrays.stream(areaid.split(",")).map(String::trim).map(Integer::parseInt)
						.collect(Collectors.toList());

				response = smartpackRepository.getAllBasePackageList();

				// Fix TupleBackedMap and update counts for Sublco
				response = updateActiveDeactiveCounts(response, operatorid, false, chanlist);
			}

			if (response.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
			}

			return ResponseEntity.ok(response);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	private List<Map<String, Object>> updateActiveDeactiveCounts(List<Map<String, Object>> originalList, int operatorid,
			boolean isOperator, List<Integer> areaList) {

		List<Map<String, Object>> updatedList = new ArrayList<>();

		for (Map<String, Object> row : originalList) {

			// Create a modifiable map copy to avoid TupleBackedMap errors
			Map<String, Object> map = new HashMap<>(row);

			int refid = (map.get("reference_id") != null) ? Integer.parseInt(map.get("reference_id").toString()) : 0;

			Map<String, BigInteger> countMap;

			if (isOperator) {
				countMap = smartpackRepository.getActiveDeactiveCountByOpid(operatorid, refid);
			} else {
				countMap = smartpackRepository.getSublcoActiveDeactiveCountByOpidArea(areaList, refid);
			}

			int activeCount = (countMap != null && countMap.get("active_count") != null)
					? countMap.get("active_count").intValue()
					: 0;

			int deactiveCount = (countMap != null && countMap.get("deactive_count") != null)
					? countMap.get("deactive_count").intValue()
					: 0;

			map.put("active_count", activeCount);
			map.put("deactive_count", deactiveCount);

			updatedList.add(map);
		}

		return updatedList;
	}

	@Override
	public ResponseEntity<?> getActiveORDeactiveSubListByPackageOpid(String role, String username, int operatorid,
			int referenceid, int status) {
		List<Map<String, Object>> response = new ArrayList<>();
		try {

			if (operatorid == 0) {
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
						.body(new MessageResponse("Please check your Operatorid"));
			}
			if (referenceid == 0) {
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
						.body(new MessageResponse("Please check your referenceid"));
			}
			boolean isoperator = role.equalsIgnoreCase(is.operator);

			if (isoperator) {
				if (status == 1) {
					response = smartpackRepository.getActiveSubListByPackageIdOpid(operatorid, referenceid);
				} else {
					response = smartpackRepository.getDeactiveSubListByPackageIdOpid(operatorid, referenceid);
				}

			} else {
				RetailerMaster rm = retailermasterRepository.getByRetailerId(operatorid);// role sublco operatorid is
				// retailerid

				if (rm == null) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Please check your retailerid"));
				}

				String areaid = c.getOnlyAreaIdByopidAndRetailerId(rm.getRetailerId());
				System.out.println("areaid:" + areaid);
				List<Integer> chanlist = Arrays.stream(areaid.split(",")).map(String::trim).map(Integer::parseInt)
						.collect(Collectors.toList());

				if (status == 1) {
					response = smartpackRepository.getSublcoActiveSubListByPackageIdOpidArea(referenceid, chanlist);
				} else {
					response = smartpackRepository.getSublcoDeactiveSubListByPackageIdOpidArea(referenceid, chanlist);

				}

			}

			if (response.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
			}
			return ResponseEntity.ok(response);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> payoutApi(String role, String username, String payoutdate) {
		try {
			System.out.println("payoutdate:" + payoutdate);
			payoutdate = Dateformat.dmy(payoutdate);
			System.out.println("afterpayoutdate:" + payoutdate);
			String email = "manikandans@ridsys.com";
			String merchant_key = "SZ7D7IMZA5";
			String salt = "K89W8WKBUJ";

//			String email = "aravindridsys@gmail.com";
//
//			String merchant_key = "QXESSGOAY3";
//			String salt = "3S3NHN82BW";
			String s1 = merchant_key.trim() + "|" + email.trim() + "|" + payoutdate.trim() + "|" + salt.trim();
			System.out.println("s1:" + s1);
			String hash = c.encryptThisString(s1);
			System.out.println("hash:" + hash);
			// Prepare JSON body
			String jsonInputString = "{" + "\"merchant_email\":\"" + email + "\"," + "\"merchant_key\":\""
					+ merchant_key + "\"," + "\"hash\":\"" + hash + "\"," + "\"payout_date\":\"" + payoutdate + "\""
					+ "}";

			URL url = new URL("https://dashboard.easebuzz.in/payout/v1/retrieve");
			HttpsURLConnection conn = (HttpsURLConnection) url.openConnection();

			conn.setRequestMethod("POST");
			conn.setDoOutput(true);
			conn.setRequestProperty("Accept", "application/json");
			conn.setRequestProperty("Content-Type", "application/json");

			try (OutputStream os = conn.getOutputStream()) {
				byte[] input = jsonInputString.getBytes("utf-8");
				os.write(input, 0, input.length);
			}

			BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream(), "utf-8"));
			StringBuilder response = new StringBuilder();
			String responseLine;

			while ((responseLine = br.readLine()) != null) {
				response.append(responseLine.trim());
			}
//			System.out.println("payoutresult:" + response.toString());
			return ResponseEntity.ok(getPayoutDetails(response.toString()));

//			return ResponseEntity.ok(response.toString());

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Error: " + e.getMessage()));
		}
	}

	private ResponseEntity<?> getPayoutDetails(String jsonResponse) {
		try {
			ObjectMapper mapper = new ObjectMapper();

			mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

			PayoutApiResponse apiResponse = mapper.readValue(jsonResponse, PayoutApiResponse.class);

			List<Payout> payouts = apiResponse.getPayoutsHistoryData();

			System.out.println("payouts history:" + payouts);

			// 1. Load LCO labels from DB

			List<LcoLabelView> lcoLabelList = operatorsRepository.getLcoLablellist();
			System.out.println("lcoLabelList:" + lcoLabelList);

			Set<String> lcoLabels = lcoLabelList.stream().map(LcoLabelView::getLcoLabel).filter(Objects::nonNull)
					.map(String::trim).filter(s -> !s.isEmpty()).collect(Collectors.toSet());

			List<LcoPayoutResult> responseList = new ArrayList<>();

			for (Payout payout : payouts) {

				/*
				 * ======================= A. split_payouts =======================
				 */
				Optional.ofNullable(payout.getSplitPayouts()).orElse(Collections.emptyList()).stream()
						.filter(sp -> lcoLabels.contains(sp.getAccountLabel())).forEach(sp -> {
							LcoPayoutResult res = new LcoPayoutResult();
							res.setLabel(sp.getAccountLabel());
							res.setSource("SPLIT_PAYOUT");
							res.setPayoutAmount(sp.getPayoutAmount());
							res.setSplitPayoutId(sp.getSplitPayoutId());
							res.setPayoutId(payout.getPayoutId());
							res.setPayoutDate(sp.getPayoutDate());
							res.setAccountNumber(sp.getAccountNumber());
							res.setBankName(sp.getBankName());
							res.setBankTransactionId(sp.getBankTransactionId());
							res.setPayoutStatus(sp.getPaidOut());

							responseList.add(res);
						});

				/*
				 * ======================= B. split_transactions =======================
				 */
				Optional.ofNullable(payout.getPebTransactions()).orElse(Collections.emptyList()).stream().flatMap(
						pt -> Optional.ofNullable(pt.getSplitTransactions()).orElse(Collections.emptyList()).stream())
						.filter(st -> lcoLabels.contains(st.getLabel())).forEach(st -> {
							LcoPayoutResult res = new LcoPayoutResult();
							res.setLabel(st.getLabel());
							res.setSource("SPLIT_TRANSACTION");
							res.setTransactionAmount(st.getAmount());
							res.setSplitPayoutId(st.getSplitPayoutId());
							res.setPayoutId(payout.getPayoutId());
							res.setServiceCharge(st.getServiceCharge());
							res.setServiceTax(st.getServiceTax());
							res.setSplitPayoutPercentage(st.getSplitPayoutPercentage());
							res.setPayoutDate(payout.getPayoutActualDate());
							responseList.add(res);
						});
			}
//	        //after split transactions
//	        List<LcoPayoutResult> allResults = responseList;
//
//	        List<LcoPayoutResult> splitPayoutList =
//	                allResults.stream()
//	                        .filter(r -> "SPLIT_PAYOUT".equalsIgnoreCase(r.getSource()))
//	                        .collect(Collectors.toList());
//
//	        List<LcoPayoutResult> splitTransactionList =
//	                allResults.stream()
//	                        .filter(r -> "SPLIT_TRANSACTION".equalsIgnoreCase(r.getSource()))
//	                        .collect(Collectors.toList());
//
//	        SplitResponse response = new SplitResponse();
//	        response.setSplitPayout(splitPayoutList);
//	        response.setSplitTransaction(splitTransactionList);

			// separte response

			Map<String, PayoutSplitGroup> groupedByPayoutId = new LinkedHashMap<>();

			for (LcoPayoutResult result : responseList) {

				String payoutId = result.getPayoutId();

				PayoutSplitGroup group = groupedByPayoutId.computeIfAbsent(payoutId, k -> new PayoutSplitGroup());

				if ("SPLIT_PAYOUT".equalsIgnoreCase(result.getSource())) {
					group.getSplitPayout().add(result);
				} else if ("SPLIT_TRANSACTION".equalsIgnoreCase(result.getSource())) {
					group.getSplitTransaction().add(result);
				}
			}

			return ResponseEntity.ok(groupedByPayoutId);

//	        return Responsentity.ok(responseList);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new MessageResponse("Parsing Error: " + e.getMessage()));
		}
	}

//	private ResponseEntity<?> getPayoutDetails(String jsonResponse) {
//		try {
//			ObjectMapper mapper = new ObjectMapper();
//
//			PayoutApiResponse apiResponse = mapper.readValue(jsonResponse, PayoutApiResponse.class);
//
//			System.out.println("apiResponse:"+apiResponse);
//			List<Payout> payoutsHistoryData = apiResponse.getPayoutsHistoryData();
//			System.out.println("payoutsHistoryData:"+payoutsHistoryData);
//			// 1. Load LCO labels from DB
//			List<LcoLabelView> lcoLabelList = operatorsRepository.getLcoLablellist();
//			System.out.println("lcoLabelList:"+lcoLabelList);
//			Set<String> lcoLabels = lcoLabelList.stream().map(LcoLabelView::getLcoLabel).filter(Objects::nonNull)
//					.map(String::trim).filter(s -> !s.isEmpty()).collect(Collectors.toSet());
//
//			// 2. Match labels
//			Map<String, LcoPayoutResult> resultMap = new HashMap<>();
//
//			for (Payout payout : payoutsHistoryData) {
//
//				// A. split_payouts
//				if (payout.getSplitPayouts() != null) {
//					for (SplitPayout sp : payout.getSplitPayouts()) {
//						String label = sp.getAccountLabel();
//						if (lcoLabels.contains(label)) {
//							LcoPayoutResult res = resultMap.computeIfAbsent(label, k -> new LcoPayoutResult());
//							res.setLabel(label);
//							res.setPayoutAmount(sp.getPayoutAmount());
//						}
//					}
//				}
//
//				// B. peb_transactions → split_transactions
//				if (payout.getPebTransactions() != null) {
//					for (PebTransaction pt : payout.getPebTransactions()) {
//						if (pt.getSplitTransactions() == null)
//							continue;
//
//						for (SplitTransaction st : pt.getSplitTransactions()) {
//							String label = st.getLabel();
//							if (lcoLabels.contains(label)) {
//								LcoPayoutResult res = resultMap.computeIfAbsent(label, k -> new LcoPayoutResult());
//								res.setLabel(label);
//								res.setTransactionAmount(st.getAmount());
//							}
//						}
//					}
//				}
//			}
//			System.out.println("resultvalues:" + resultMap.values());
//			return ResponseEntity.ok(resultMap.values());
//
//		} catch (Exception e) {
//			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//					.body(new MessageResponse("Parsing Error: " + e.getMessage()));
//		}
//	}

//	public ResponseEntity<?> updateLcoDiscountBytype(int operatorid, int discounttype, boolean isdiscount) {
//		String result = "";
//		try {
//			if (operatorid != 0 && discounttype != 0) {
//				int res = 0;
//				if (discounttype == 1) {
//					
//					res = operatorsRepository.updateOpDiscounttype(operatorid, isdiscount, is.initial_integer_value);// discount
//																														// 0
//																														// all
//																														// aread
//
////					List<Map<String, Object>> responselist = discountmstRepository
////							.getDiscountDetailsByOpidLcogroupArea(operatorid, areaid, lcogroupid);
////					return ResponseEntity.ok(responselist);
//				} else if (discounttype == 2) {
//					res = operatorsRepository.updateOpDiscounttype(operatorid, isdiscount, is.msoid);// 1 for areawise,
//																										// discount true
////					List<Map<String, Object>> responselist = discountmstRepository
////							.getDiscountDetailsByOpidLcogroupArea(operatorid, areaid, lcogroupid);
////					return ResponseEntity.ok(responselist);
//
//				} else if (discounttype == 3) {
//
//					res = operatorsRepository.updateOpDiscounttype(operatorid, isdiscount, is.intendtocard);// 2 for
//																											// smartcard,
//																											// discount
//																											// true
////					List<Map<String, Object>> responselist = discountmstRepository
////							.getOperatorWiseDisctounDetails(operatorid);
////					return ResponseEntity.ok(responselist);
//				} else {
//					res = operatorsRepository.updateOpDiscounttype(operatorid, isdiscount, is.planwisediscount);// 3 for
//																												// for
//																												// plan
//
//				}
//				if (res > 0) {
//					return ResponseEntity.status(HttpStatus.OK)
//							.body(new MessageResponse("Operator Discount Updated Successfully"));
//				}
//				else
//				{
//				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//						.body(new MessageResponse("Operator Discount Updation Failed"));
//				}
//			}
//			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
//		} catch (Exception e) {
//			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
//		}
//
//	}

	@Override
	public ResponseEntity<?> getDistributorDashboardCount(String role, String username) {
		Map<String, Object> responsemap = new HashMap<>();
		try {

			Operator op = operatorsRepository.getOperatorByUserid(username);
			if (op == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Given distributor is not found"));
			}

			List<Integer> intoplist = c.getOperatorListByDistributor(op.getOperatorid());

			System.out.println("operatorid:" + op.getOperatorid() + "oplist:" + intoplist);

			int activesubscription = smartpackRepository.getActiveSubscriptionByDistributor(intoplist);
			int deactivesubscription = smartpackRepository.getDeactiveSubscriptionByDistributor(intoplist);
			int todayexpirycount = subscribermstRepository.getExpiryCountByDistributorToDay(intoplist, is.todayexpiry);// 0
																														// is

			int tomorrowexpirycount = subscribermstRepository.getExpiryCountByDistributorToDay(intoplist,
					is.tomorrowexpiry);// 1

			int yesterdayexpirycount = subscribermstRepository.getExpiryCountByDistributorToDay(intoplist,
					is.yesterdayexpiry);// -1

			int suspendcount = subscribermstRepository.getSuspendCountByDistributor(intoplist);
			int activecount = subscribermstRepository.getActiveStatusCountDistributor(intoplist);
			int deactivecount = subscribermstRepository.getDectiveStatusCountDistributor(intoplist);
			int notallocated = smartallocRepository.getNotAllocatedCountByDistributor(intoplist);
			int todayrechargecount = rechargelogRepository.getTodayRechargeCountByDistributor(intoplist,
					is.todayexpiry);// 0 means

			int yesterdayrechargecount = rechargelogRepository.getTodayRechargeCountByDistributor(intoplist,
					is.yesterdayexpiry);// -1

			int areachange = subscribermstRepository.getAreaCountByDistributor(intoplist);
			int newsubscribercount = subscribermstRepository.getNewSubscriberCountByDistributor(intoplist);
			int newsmartcard = subscribermstRepository.getFirsttimeActivationCountByDistributor(intoplist);
			BigDecimal msorechargeamount = rechargelogRepository.getMsoRechargeamountByDistributor(intoplist);
			int totalconnection = subscribermstRepository.getTotalConnectionCountByDistributor(intoplist);

			responsemap.put("todayexpirycount", todayexpirycount);
			responsemap.put("tomorrowexpirycount", tomorrowexpirycount);
			responsemap.put("yesterdayexpirycount", yesterdayexpirycount);
			responsemap.put("suspendcount", suspendcount);
			responsemap.put("activecount", activecount);
			responsemap.put("deactivecount", deactivecount);
			responsemap.put("notallocated", notallocated);
			responsemap.put("todayrechargecount", todayrechargecount);
			responsemap.put("yesterdayrechargecount", yesterdayrechargecount);
			responsemap.put("areachange", areachange);
			responsemap.put("newsubscribercount", newsubscribercount);
			responsemap.put("todaymsorechargeamount", msorechargeamount);
			responsemap.put("activesubscription", activesubscription);
			responsemap.put("deactivesubscription", deactivesubscription);
			responsemap.put("newsmartcard", newsmartcard);
			responsemap.put("totalconnection", totalconnection);

			if (responsemap.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No Content");
			}
			return ResponseEntity.ok(responsemap);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	

}
