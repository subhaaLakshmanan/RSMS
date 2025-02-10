package com.ridsys.rsms.service.Impl;

import java.io.File;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjuster;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.apache.catalina.connector.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.codec.Decoder;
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
import com.ridsys.rsms.repository.StreetMstRepository;
import com.ridsys.rsms.repository.SubscriberMstRepository;
import com.ridsys.rsms.repository.UserRepository;
import com.ridsys.rsms.repository.UserRoleRepository;
import com.ridsys.rsms.DTO.AllOpDTO;
import com.ridsys.rsms.DTO.AreaMstDTO;
import com.ridsys.rsms.DTO.OperatorDTO;
import com.ridsys.rsms.DTO.Operator_permissionDTO;
import com.ridsys.rsms.DTO.RechargeLogDTO;
import com.ridsys.rsms.DTO.StreetDTO;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.models.AreaMst;
import com.ridsys.rsms.models.Authentication;
import com.ridsys.rsms.models.ERole;
import com.ridsys.rsms.models.LcoBusiness;
import com.ridsys.rsms.models.Login;
import com.ridsys.rsms.models.MsoMaster;
import com.ridsys.rsms.models.Operator;
import com.ridsys.rsms.models.OperatorInvoice;
import com.ridsys.rsms.models.PaymentGatewayMaster;
import com.ridsys.rsms.models.RechargeLog;
import com.ridsys.rsms.models.Role;
import com.ridsys.rsms.models.StreetMst;
import com.ridsys.rsms.models.User;
import com.ridsys.rsms.models.UserRole;
import com.ridsys.rsms.repository.AreaMstRepository;
import com.ridsys.rsms.repository.AuthenticationRepository;
import com.ridsys.rsms.repository.LcoBusinessRepository;
import com.ridsys.rsms.repository.LcoGroupMasterRepository;
import com.ridsys.rsms.repository.LoginRepository;
import com.ridsys.rsms.repository.MsoMasterRepository;
import com.ridsys.rsms.repository.OperatorInvoiceRepository;
import com.ridsys.rsms.repository.OperatorRepository;
import com.ridsys.rsms.repository.PaymentGatewayMasterRepository;
import com.ridsys.rsms.repository.RechargeLogRepository;
import com.ridsys.rsms.request.AreaRequest;
import com.ridsys.rsms.request.AreaUpdateRequest;
import com.ridsys.rsms.request.CreateOperatorRequest;
import com.ridsys.rsms.request.RechargeRequest;
import com.ridsys.rsms.request.StreetRequest;
import com.ridsys.rsms.request.StreetUpdateRequest;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.ClientIP;
import com.ridsys.rsms.service.IsactiveService;
import com.ridsys.rsms.service.OperatorService;
import com.ridsys.rsms.service.ProductTypeService;
import com.ridsys.rsms.service.UsernamePassword;

import javax.persistence.ColumnResult;
import javax.servlet.http.HttpServletRequest;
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
			if (reqobj.getUserid().length() < 5 || reqobj.getUserid().length() > 10) {
				return ResponseEntity.badRequest()
						.body(new MessageResponse("The username length should be between 5 and 10 characters."));
			}

			// Validate password length
			if (reqobj.getPassword().length() < 6 || reqobj.getPassword().length() > 12) {
				return ResponseEntity.badRequest()
						.body(new MessageResponse("The password length should be between 6 and 12 characters."));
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
			int roleid = roleRepository.getRoleidByRoleName(reqobj.getRole());
			UserRole rl = new UserRole(userid, roleid);
			userroleRepository.save(rl);

			// Return true if both operations succeed
			return true;

		} catch (Exception e) {

			System.out.println("Exception:" + e.getMessage());
			return false;
		}

	}

	public ResponseEntity<?> EditOperator(OperatorDTO reqobj) {

		// Fetch the operator by ID
		Operator opObj = operatorsRepository.findByOperatorids(reqobj.getOperatorid());

		// Check if the operator exists
		if (opObj == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new MessageResponse("Operator Id not found"));
		}

		// Check if the mobile number or email address is already in use
		if (!reqobj.getContactnumber1().isEmpty()
				&& operatorsRepository.checkMobilenumber(reqobj.getContactnumber1(), opObj.getOperatorid()) > 0) {
			return ResponseEntity.badRequest().body(new MessageResponse("The mobile number is already in use!"));
		}

		if (reqobj.getUserid().length() < 5 || reqobj.getUserid().length() > 10) {
			return ResponseEntity.badRequest()
					.body(new MessageResponse("The username length should be between 5 and 10 characters."));
		}

		// Validate password length
		if (reqobj.getPassword().length() < 6 || reqobj.getPassword().length() > 12) {
			return ResponseEntity.badRequest()
					.body(new MessageResponse("The password length should be between 6 and 12 characters."));
		}
		if (!reqobj.getMail().isEmpty()
				&& operatorsRepository.checkEmailaddress(reqobj.getMail(), opObj.getOperatorid()) > 0) {
			String email = generateemail(reqobj.getOperatorname(), "rsr", "gmail.com");
			System.out.println("email*****:" + email);
			reqobj.setMail(email);
//			return ResponseEntity.badRequest().body(new MessageResponse("The email Id is already in use!"));
		}

		if (!reqobj.getUserid().isEmpty()
				&& operatorsRepository.checkUserId(reqobj.getUserid(), opObj.getOperatorid()) > 0) {
			String usid = generateUserid(reqobj.getOperatorname());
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

		Long id = 0l;

		if (!reqobj.getUserid().isEmpty() && userRepository.checkUsername(reqobj.getUserid(), id) > 0) {

			String usid = generateUserid(reqobj.getOperatorname());
			System.out.println("userid in users:***" + usid);
			reqobj.setUserid(usid);

//			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//					.body(new MessageResponse("Userid is Already exists in User"));
		}

		// additional check in user Repository
		if (!reqobj.getMail().isEmpty() && userRepository.checkEmail(reqobj.getMail(), id) > 0) {
			String email = generateemail(reqobj.getOperatorname(), "rsr", "gmail.com");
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
				u.setCreatedby(reqobj.getRole());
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
				System.out.println("useremailchange:**********");
				user.setEmail(reqobj.getMail());
				user.setUsername(reqobj.getUserid());
				user.setUpdateddate(Dateformat.getcurrentdatetime());
				user.setPassword(encoder.encode(reqobj.getPassword()));
				userRepository.save(user);
			});
		}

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
		operatorsRepository.save(opObj);

		return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Operator Details Editied Successfully"));

	}

	// opertor permission edit
	public ResponseEntity<?> EditOperatorPermission(Operator_permissionDTO reqobj) {
		// fetch operator details

		Operator opObj = operatorsRepository.findByOperatorids(reqobj.getOperatorid());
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
				|| reqobj.getIssuspend() == null) {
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
		// save the operator permission
		operatorsRepository.save(opObj);
		return ResponseEntity.ok(new MessageResponse("Operator Permission Updated Successfully"));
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

	private static String generateUserid(String firstname) {

		// Generate a random number for uniqueness

		String num = "0214357642";
		int length = 2;
		Random random = new Random();
		char[] ch = new char[length];
		for (int i = 0; i < length; i++) {
			ch[i] = num.charAt(random.nextInt(num.length()));
		}
		if (firstname.length() > 20) {
			firstname = firstname.substring(0, 18);
		}
		System.out.println("firstname*****:" + firstname);
		System.out.println("userid*****:" + String.valueOf(ch));
		String userid = firstname + String.valueOf(ch);
		System.out.println("userid&&&&:" + userid);
		// Construct the email

		return userid;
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

	public ResponseEntity<?> getOperatorList(int type) {
		Map<String, Integer> operatorlist = new HashMap<>();
		try {
			System.out.println("*****type******" + type);
			boolean isactive = type == 1 ? is.true_isactive : is.false_isactive;
			System.out.println("***********" + isactive);
			operatorlist = c.getOperatorlist(isactive);

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
		}
		return ResponseEntity.ok(operatorlist);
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
//			boolean isReception = role.equals(pt.reception);

			// Fetch the list of operators based on the role and operator ID
			if (operatorid == 0) {
				list = operatorsRepository.getAllOperatorList();
			} else {
				// Fetch details for a specific operator
				list = operatorsRepository.getOperatorlistByOperatorid(operatorid);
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
			System.out.println("size:&&&&" + list.size());
			// Process the list to set month names
			for (RechargeLogDTO rl : list) {
				int monthIndex = 0;
				if (rl.getMonth() != null) {
					monthIndex = Integer.parseInt(rl.getMonth());
				}
				System.out.println("testing:*****" + rl.getMonth());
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
			role=is.lco;
			Login au=loginRepository.checkusernameAndPassword(userid, password, role);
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
			boolean isreception = role.equals(pt.reception) ? true : false;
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
				double opBal = operatorsRepository.getByOperatorid(operatorId).getBalance().doubleValue();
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
				double op_bal = operatorsRepository.getByOperatorid(recharge.getOperatorid()).getBalance()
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
			System.out.println("total:" + total);
			System.out.println("list:" + list.size());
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

			boolean mvclient = msomasterRepository.getMsoMasterDetails().getMsoName().equals(pt.ajkmsoname);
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

				Operator op = operatorsRepository.getByOperatorid(operatorid);
				String ip = request.getRemoteAddr();
				String refund_date = Dateformat.getcurrentdates();
				RechargeLog rcl = rechargelogRepository.getById(id);
				packname = c.getPackageMasterByBase(rcl.getPackageId()).getProductname();
				RechargeLog rl = new RechargeLog();
				int transaction_group_type = 0;
				int transaction_type = 0;
				String is_refund_type = "0";
				double balance = 0.0;
				int refund_type = isenablesmartcard ? 1 : 2;
				if (refund_type == 1) {
					balance = op.getBalance().doubleValue() + amount;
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
				}

				rl.setLcoAmount(amount);
				rl.setCurrentBalance(balance);
				rl.setPaymentMode(1);// for cash
				rl.setTransactionType(transaction_type);
				rl.setOldBalance(op.getBalance().doubleValue());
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
					System.out.println("refund:***********");
					rechargelogRepository.save(rl);
					if (rl != null) {
						if (refund_type == 1) {
							System.out.println("refund:***********");
//							String expirydate = c.getexistingPackageExpiryDate(rcl.getReferenceId());
							System.out.println("expirydate************:" + rcl.getExpiryDate());
							if (rcl.getExpiryDate() != null && Dateformat.is_not_expierd(rcl.getExpiryDate())) {
								if (operatorsRepository.updateCreditBalance(op.getBalance().doubleValue() + amount,
										operatorid) > 0) {
									result = true;
								}
							}
						} else {
							System.out.println("refund debit:***********");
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
}
