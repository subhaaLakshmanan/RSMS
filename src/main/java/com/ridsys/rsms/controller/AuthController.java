package com.ridsys.rsms.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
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
import com.ridsys.rsms.service.IsactiveService;
import com.ridsys.rsms.service.ProductTypeService;
import com.ridsys.rsms.service.UsernamePassword;
import com.ridsys.rsms.service.Impl.UserDetailsImpl;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.models.ERole;
import com.ridsys.rsms.models.Login;
import com.ridsys.rsms.models.Role;
import com.ridsys.rsms.models.User;
import com.ridsys.rsms.models.UserRole;
import com.ridsys.rsms.request.SignupRequest;
import com.ridsys.rsms.repository.LoginRepository;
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
	public ResponseEntity<?> authenticateUserSignIn(@RequestBody LoginRequest loginRequest) {
		System.out.println("dfkjdfk");

		System.out.println("username:" + loginRequest.getUsername());
		System.out.println("password:" + loginRequest.getPassword());
		insertdatainusersifnotexist();//to insert login data to users table for new client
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
		for (String s : roles) {
			if (ismatch(s)) {
				System.out.println("checklicense" + rl.getName());
//				checkLicense = roleRepository.CheckLicense(rl.getName().toString());
				String rol = getRole(rl.getName().toString());
				checkLicense = loginRepository.CheckLicense(rol);
				System.out.println("checklicense--" + checkLicense);

			} else {
				checkLicense = 1;
			}

		}
		System.out.println("role:$$$$$$" + rl.getName() + "CHECKLICENSE" + checkLicense);
		if (checkLicense == 0) {

			return ResponseEntity.badRequest().body(new MessageResponse("License Expired!"));
		} else {
			return ResponseEntity.ok(new JwtResponse(jwt, userDetails.getId(), userDetails.getUsername(),
					userDetails.getEmail(), roles));
		}

//			return ResponseEntity.ok(new JwtResponse(jwt, userDetails.getId(), userDetails.getUsername(),
//					userDetails.getEmail(), roles));

//		return ResponseEntity.badRequest().body(new MessageResponse("Login failed!"));
	}

	public void insertdatainusersifnotexist() {
		try {

			for (Login l : loginRepository.getAllLogin()) {
				int count = userRepository.checkcountByUsernamePassword(l.getUsername(),
						encoder.encode(l.getPassword()));
				System.out.println("count:" + count);
				String role = getRoleName(l.getRole());
				int roleid=roleRepository.getRoleidByRoleName(role);
				System.out.println("role:"+role);
				if (count == 0) {
					String email = c.generateemail(l.getUsername(), l.getPassword(), "gmail.com");
					System.out.println("email:" + email);
					User user = new User(l.getUsername(), email, encoder.encode(l.getPassword()),
							Dateformat.getCurrentDatetime(), l.getUsername());
					userRepository.save(user);
					
					Long userid=userRepository.getMaxUserId();
					UserRole ur=new UserRole(userid,roleid);
					userroleRepository.save(ur);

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
			isMatch = name.equals(userpass.rolename1.trim());
			System.out.println("Comparing with rolename1: " + isMatch);
			break;

		case "ROLE_RECEPTION":
			isMatch = name.equals(userpass.rolename2.trim());
			System.out.println("Comparing with rolename2: " + isMatch);
			break;
		case "ROLE_SPECIAL":
			isMatch = name.equals(userpass.rolename3.trim());
			System.out.println("Comparing with rolename3: " + isMatch);
			break;

		case "ROLE_INVENTORY":
			isMatch = name.equals(userpass.rolename6.trim());
			System.out.println("Comparing with rolename6: " + isMatch);
			break;

		case "ROLE_OPERATOR":
			isMatch = name.equals(userpass.rolename4.trim());
			System.out.println("Comparing with rolename6: " + isMatch);
			break;
		default:
			break;

		}

		return isMatch;
	}

	public String getRole(String rolename) {
		String role = "";
		try {
			switch (rolename) {
			case "ROLE_ADMIN":
				role = is.admin;
				break;
			case "ROLE_SPECIAL":
				role = is.special;
				break;
			case "ROLE_INVENTORY":
				role = is.inventory;
				break;
			case "ROLE_RECEPTION":
				role = is.reception;
				break;
			case "ROLE_CUSSERVICE":
				role = is.cusservice;
				break;
			default:
				break;

			}

		} catch (Exception e) {
			System.out.println("Exception in getrole:" + e.getMessage());
		}
		return role;

	}

	public String getRoleName(String rolename) {
		String role = "";
		try {
			switch (rolename) {
			case "Admin":
				role = pt.admin;
				break;
			case "Special":
				role = pt.special;
				break;
			case "Inventory":
				role = pt.inventory;
				break;
			case "Reception":
				role = pt.reception;
				break;
			case "cus_service":
				role = pt.cusservice;
				break;
			case "Developer":
				role = pt.developer;
				break;

			case "service_center":
				role = pt.servicecenter;
				break;
			default:
				break;

			}

		} catch (Exception e) {
			System.out.println("Exception in getrole:" + e.getMessage());
		}
		return role;

	}

}
