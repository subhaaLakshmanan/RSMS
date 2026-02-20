package com.ridsys.rsms.controller;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ridsys.rsms.responce.JwtResponse;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.EmailService;
import com.ridsys.rsms.service.IsactiveService;
import com.ridsys.rsms.service.ProductTypeService;
import com.ridsys.rsms.service.UsernamePassword;
import com.ridsys.rsms.service.Impl.UserDetailsImpl;
import com.ridsys.rsms.DTO.PermissionDTO;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.models.ERole;
import com.ridsys.rsms.models.Login;
import com.ridsys.rsms.models.Master;
import com.ridsys.rsms.models.MsoMaster;
import com.ridsys.rsms.models.NavigationMaster;
import com.ridsys.rsms.models.PermissionMaster;
import com.ridsys.rsms.models.Role;
import com.ridsys.rsms.models.User;
import com.ridsys.rsms.models.UserRole;
import com.ridsys.rsms.request.SignupRequest;
import com.ridsys.rsms.repository.LoginRepository;
import com.ridsys.rsms.repository.NavigationRepository;
import com.ridsys.rsms.repository.OperatorRepository;
import com.ridsys.rsms.repository.RoleRepository;
import com.ridsys.rsms.repository.UserRepository;
import com.ridsys.rsms.repository.UserRoleRepository;
import com.ridsys.rsms.request.LoginRequest;
import com.ridsys.rsms.security.jwt.JwtUtils;
import javax.validation.constraints.NotBlank;
import org.springframework.web.bind.annotation.RequestParam;
import javax.net.ssl.SSLEngineResult.Status;
import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/auth")
@Validated
public class AuthController {

	@Autowired
	AuthenticationManager authenticationManager;

	@Autowired
	UserRepository userRepository;

	@Autowired
	RoleRepository roleRepository;

	@Autowired
	PasswordEncoder encoder;
	@Autowired
	UserRoleRepository userroleRepository;

	@Autowired
	JwtUtils jwtUtils;
	@Autowired
	private ProductTypeService producttypeService;

	@Autowired
	private LoginRepository loginRepository;

	@Autowired
	private IsactiveService is;

	@Autowired
	private CommonClass c;

	@Autowired
	private ProductTypeService pt;

	@Autowired
	private OperatorRepository operatorRepository;
	@Autowired
	private NavigationRepository navRepository;

	@Autowired
	private EmailService emailService;

	@GetMapping("/user")
	public String helloUser() {
//		System.out.println("next monthdate"+new Dateformat().addMonth(new Dateformat().getcurrentdate(), 1));
		System.out.println("currentdate:" + new Dateformat().getcurrentdate());
		return "Hello User";
	}

	@GetMapping("/checkNotification")
	public ResponseEntity<?> checkNotification() {
		Map<String, String> response = new HashMap<>();

		try {

			String sub_notification_msg = "";
			String notification_msg = "";
			boolean notification = false;
			Login log = loginRepository.getLoginByRole(is.admin);
//			int id = roleRepository.getRoleidByRoleName(producttypeService.admin);
//			Role rol = roleRepository.findRoleId(id);
			sub_notification_msg = "Expiry Date :" + log.getExpiryDate();
//						Integer remainingdays = roleRepository.getRemainingDays(log.getId());
//			Integer remainingdays = loginRepository.getRemainingDays(log.getId());
			Integer remainingdays = log.getRemainingdays();
			System.out.println("remainingdays:" + remainingdays);

			if (remainingdays != null) {
				if (remainingdays < 0) {
					System.out.println("remainingdays:" + notification);
					notification = true;
					notification_msg = "Your RSMS license expired";
				} else if ((remainingdays > 0 || remainingdays == 0) && remainingdays <= 5) {
					notification = true;
					notification_msg = "Your SMS Service license will expire soon";
				}
			}

			System.out.println("notification***********:" + notification);
			response.put("notificationmsg", notification_msg);
			response.put("sub_notification_msg", sub_notification_msg);
			response.put("notification", String.valueOf(notification));

		} catch (Exception e) {
			return ResponseEntity.badRequest().body(new MessageResponse(e.getMessage()));
		}
		return ResponseEntity.ok(response);
	}

	@PostMapping("/signup")
	public ResponseEntity<?> registerUser(@Valid @RequestBody SignupRequest signUpRequest) {

		if (userRepository.existsByUsername(signUpRequest.getUsername())) {
			return ResponseEntity.badRequest().body(new MessageResponse("Error: Username is already taken!"));
		}

		if (userRepository.existsByEmail(signUpRequest.getEmail())) {
			return ResponseEntity.badRequest().body(new MessageResponse("Error: Email is already in use!"));
		}

		Set<String> strRoles = signUpRequest.getRole();
		Set<Role> roles = new HashSet<>();

		if (strRoles == null) {
			Role userRole = roleRepository.findByName(ERole.ROLE_USER)
					.orElseThrow(() -> new RuntimeException("Error: Role is not found."));
			roles.add(userRole);

		} else {

			strRoles.forEach(role -> {
				switch (role) {
				case "ROLE_ADMIN":
					Role adminRole = roleRepository.findByName(ERole.ROLE_ADMIN)
							.orElseThrow(() -> new RuntimeException("Error: Role is not found."));
					roles.add(adminRole);
//					Role rl=new Role();
//					System.out.println("1 month date:"+new Dateformat().addMonth(new Dateformat().getcurrentdate(), 1));
//					rl.setExpiry_date(new Dateformat().getCurrentDatetime());

					break;
				case "ROLE_OPERATOR":
					Role operatorRole = roleRepository.findByName(ERole.ROLE_OPERATOR)
							.orElseThrow(() -> new RuntimeException("Error: Role is not found."));
					roles.add(operatorRole);

					break;
				case "ROLE_RECEPTION":
					Role modRole = roleRepository.findByName(ERole.ROLE_RECEPTION)
							.orElseThrow(() -> new RuntimeException("Error: Role is not found."));
					roles.add(modRole);

					break;
				case "ROLE_SPECIAL":
					Role splRole = roleRepository.findByName(ERole.ROLE_SPECIAL)
							.orElseThrow(() -> new RuntimeException("Error: Role is not found."));
					roles.add(splRole);

					break;
				case "ROLE_DISTRIBUTOR":
					Role disRole = roleRepository.findByName(ERole.ROLE_DISTRIBUTOR)
							.orElseThrow(() -> new RuntimeException("Error: Role is not found"));
					roles.add(disRole);
					break;
				case "ROLE_CUSSERVICE":
					Role cusserRole = roleRepository.findByName(ERole.ROLE_CUSSERVICE)
							.orElseThrow(() -> new RuntimeException("Error: Role is not found"));
					roles.add(cusserRole);
					break;
				case "ROLE_LCORECHARGE":
					Role lcorechargeRole = roleRepository.findByName(ERole.ROLE_LCORECHARGE)
							.orElseThrow(() -> new RuntimeException("Error:Role is not found"));
					roles.add(lcorechargeRole);
					break;
				case "ROLE_LCO":
					Role lcoRole = roleRepository.findByName(ERole.ROLE_LCO)
							.orElseThrow(() -> new RuntimeException("Error:Role is not found"));
					roles.add(lcoRole);
					break;

				case "ROLE_SUBLCO":
					Role sublcoRole = roleRepository.findByName(ERole.ROLE_SUBLCO)
							.orElseThrow(() -> new RuntimeException("Error:Role is not found"));
					roles.add(sublcoRole);
					break;
				case "ROLE_SUBSCRIBER":
					Role subscriberRole = roleRepository.findByName(ERole.ROLE_SUBSCRIBER)
							.orElseThrow(() -> new RuntimeException("Error:Role is not found"));
					roles.add(subscriberRole);
					break;
				case "ROLE_RETAILER":
					Role retailerRole = roleRepository.findByName(ERole.ROLE_RETAILER)
							.orElseThrow(() -> new RuntimeException("Error:Role is not found"));
					roles.add(retailerRole);
					break;
				case "ROLE_ADMINSMS":
					Role adminsmsRole = roleRepository.findByName(ERole.ROLE_ADMINSMS)
							.orElseThrow(() -> new RuntimeException("Error:Role is not found"));
					roles.add(adminsmsRole);
					break;

				case "ROLE_INVENTORY":
					Role inventoryRole = roleRepository.findByName(ERole.ROLE_INVENTORY)
							.orElseThrow(() -> new RuntimeException("Error:Role is not found"));
					roles.add(inventoryRole);
					break;

				case "ROLE_SERVICECENTER":
					Role serviceRole = roleRepository.findByName(ERole.ROLE_SERVICECENTER)
							.orElseThrow(() -> new RuntimeException("Error:Role is not found"));
					roles.add(serviceRole);
					break;

				default:
					Role userRole = roleRepository.findByName(ERole.ROLE_USER)
							.orElseThrow(() -> new RuntimeException("Error: Role is not found."));
					roles.add(userRole);
				}
			});
		}
		// Create new user's account
		User user = new User(signUpRequest.getUsername(), signUpRequest.getEmail(),
				encoder.encode(signUpRequest.getPassword()));
		user.setRoles(roles);
		String currentdatetime = Dateformat.getCurrentDatetime();
		user.setCreateddate(currentdatetime);
		user.setCreatedby(signUpRequest.getUsername());
		System.out.println("tesing;" + user);
		userRepository.save(user);

		return ResponseEntity.ok(new MessageResponse("User registered successfully!"));
	}

	@PostMapping("/signin")
	public ResponseEntity<?> authenticateUserSignIn(@RequestBody LoginRequest loginRequest,
			HttpServletRequest request) {
		System.out.println("dfkjdfk");

		System.out.println("username:" + loginRequest.getUsername());
		System.out.println("password:" + loginRequest.getPassword());
		insertdatainusersifnotexist();// to insert login data to users table for new client
		Authentication authentication = authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword()));
		System.out.println("6");

		SecurityContextHolder.getContext().setAuthentication(authentication);
		String jwt = jwtUtils.generateJwtToken(authentication);
		System.out.println("7");
		UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();

		List<String> roles = userDetails.getAuthorities().stream().map(item -> item.getAuthority())
				.collect(Collectors.toList());
		System.out.println("roles:" + roles);

		User loginDetails = userRepository.getLoginDetails(loginRequest.getUsername());
		System.out.println("logindetails:" + loginDetails.getId());
		UserRole user = userroleRepository.findbyid(loginDetails.getId());
		Role rl = roleRepository.findRoleId(user.getRole_id());
		System.out.println("role:****" + rl.getName());

		Integer checkLicense = 0;
		PermissionDTO permission = new PermissionDTO();
		for (String s : roles) {
			permission = new PermissionDTO();
			if (ismatch(s)) {
				System.out.println("checklicense" + rl.getName());
				String rol = c.getRole(rl.getName().toString());// check login table role
				checkLicense = loginRepository.CheckLicense(rol);
				System.out.println("checklicense--" + checkLicense);
				permission = computePermissionsFromRole(rol);

			} else {
				System.out.println("testelse");

				User us = userRepository.getLoginByUsername(loginRequest.getUsername());
				if (us == null) {
					checkLicense = 3;
				}
				boolean res = encoder.matches(loginRequest.getPassword(), us.getPassword());

				if (res) {
					checkLicense = 1;
				}

			}

		}
		System.out.println("role:$$$$$$" + rl.getName() + "CHECKLICENSE" + checkLicense + "permission:" + permission);

		if (checkLicense == 0) {

			return ResponseEntity.badRequest().body(new MessageResponse("License Expired!"));
		} else if (checkLicense == 3) {
			return ResponseEntity.badRequest().body(new MessageResponse("Username and Password not available!"));
		} else {

			// new

			emailService.sendSimpleMail(userDetails.getEmail(), " Logined: ",
					"Hello " + userDetails.getUsername() + ",\n\nYour Logined In IP: " + request.getRemoteAddr());

			return ResponseEntity.ok(new JwtResponse(jwt, userDetails.getId(), userDetails.getUsername(),
					userDetails.getEmail(), roles, permission.getPermissionMap(), request.getRemoteAddr(),
					permission.isLco(), permission.isTopSubs(), permission.isLcoRecharge(),
					permission.isInventoryUpload(), permission.isVersion()));
		}

	}

	public PermissionDTO computePermissionsFromRole(String roleName) {
		PermissionDTO dto = new PermissionDTO();

		// Get Login row by role
		Login login = loginRepository.getIdbyRole(roleName);

		if (login == null || login.getPermission() == null) {
			return dto; // no permissions
		}
		List<String> roles = loginRepository.getPermissionroles();
		for (String r : roles) {
			r = r.trim();
			System.out.println("roles:" + r);
			if (r.equals(is.opgrid)) {
				dto.setLco(true);
			}
			if (r.equals(is.istopsubscription)) {
				dto.setTopSubs(true);
			}
			if (r.equals(is.lco)) {
				dto.setLcoRecharge(true);
			}
			if (r.equals(is.isinventoryupload)) {
				dto.setInventoryUpload(true);
			}
			if (r.equals(is.isversion)) {
				dto.setVersion(true);
			}
		}

		String permissionListStr = Optional.ofNullable(login.getPermission()).orElse("0").replaceAll(",$", "");
		System.out.println("permissionListStr:" + permissionListStr + "dabpermission:" + login.getPermission());
		List<Integer> intPermList = Arrays.stream(permissionListStr.split(",")).map(Integer::parseInt)
				.collect(Collectors.toList());
		List<NavigationMaster> permissionname = navRepository.getAvailableNavigationNamesByNavigationList(intPermList);

		if (!permissionname.isEmpty()) {
			for (NavigationMaster p : permissionname) {

				dto.getPermissionMap().put(p.getNickName(), p.isIsactive());

			}
		}

		return dto;
	}

	public void insertdatainusersifnotexist() {
		try {

			List<Login> logincontent = loginRepository.getAllLogin();
			List<User> usercontent = userRepository.getAllUser();
			System.out.println("contentsize:" + logincontent.size());
			if (usercontent.size() == 0) {
				for (Login l : logincontent) {
					Long count = userRepository.checkcountByUsernamePassword(l.getUsername(),
							encoder.encode(l.getPassword()));
					System.out.println("count:" + count);
					String role = c.getRoleName(l.getRole());
					int roleid = roleRepository.getRoleidByRoleName(role);
					System.out.println("role:" + role);
					if (count == 0) {
						String email = c.generateemail(l.getUsername(), l.getPassword(), "gmail.com");
						System.out.println("email:" + email);
						User user = new User(l.getUsername(), email, encoder.encode(l.getPassword()),
								Dateformat.getCurrentDatetime(), l.getUsername());
						userRepository.save(user);

						Long userid = userRepository.getMaxUserId();
						UserRole ur = new UserRole(userid, roleid);
						userroleRepository.save(ur);

					}

				}
			}

		} catch (Exception e) {
			System.out.println("Exception in insertdatainusersifnotexist" + e.getMessage());
		}

	}

	private boolean ismatch(String name) {
		UsernamePassword userpass = new UsernamePassword();
		System.out.println(
				"rolename1:" + userpass.rolename1 + "role2" + userpass.rolename2 + "role3:" + userpass.rolename3);
//		return name.equals(userpass.rolename1) ||name.equals(userpass.rolename2)
//				|| name.equals(userpass.rolename3);

		boolean isMatch = false;
		switch (name) {
		case "ROLE_ADMIN":
			isMatch = name.equals(userpass.rolename1.trim());// admin
			System.out.println("Comparing with rolename1: " + isMatch);
			break;

		case "ROLE_RECEPTION":
			isMatch = name.equals(userpass.rolename2.trim());// reception
			System.out.println("Comparing with rolename2: " + isMatch);
			break;
		case "ROLE_SPECIAL":
			isMatch = name.equals(userpass.rolename3.trim());// special
			System.out.println("Comparing with rolename3: " + isMatch);
			break;

		case "ROLE_INVENTORY":
			isMatch = name.equals(userpass.rolename6.trim());// inventory
			System.out.println("Comparing with rolename6: " + isMatch);
			break;

//		case "ROLE_OPERATOR":
//			isMatch = name.equals(userpass.rolename4.trim());
//			System.out.println("Comparing with rolename6: " + isMatch);
//			break;
		default:
			break;

		}

		return isMatch;
	}

	@GetMapping("/getMso")
	public ResponseEntity<?> getMso() {

		try {
			MsoMaster m = c.getMsoMaster();
			Master ms = c.getmaster();
			String path = m.getMsoLogo();
			String ip = "";
			if (m.getMsoName().contains("AJK")) {
				ip = "cas.ridsys.in";
			} else {
				ip = ms.getSmsIp();
			}
			String newpath = path.substring(13, path.length());
			System.out.println("newpath:" + newpath);
			System.out.println("logopath:" + "http://" + ip + newpath);
			m.setMsoLogo("http://" + ip + newpath);
			if (m != null) {
				return ResponseEntity.ok(m);
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Mso Details not found"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}

}
