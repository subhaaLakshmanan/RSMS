package com.ridsys.rsms.service.Impl;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.math.BigDecimal;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.json.JSONObject;
import org.json.simple.parser.JSONParser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.ridsys.rsms.DTO.PackageInformation;
import com.ridsys.rsms.DTO.RechargeLogDTO;
import com.ridsys.rsms.DTO.SublcoReportDTO;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.comm.PdfFileGenerator;
import com.ridsys.rsms.comm.Signature;
import com.ridsys.rsms.models.AreaMst;
import com.ridsys.rsms.models.Dummy;
import com.ridsys.rsms.models.ERole;
import com.ridsys.rsms.models.Master;
import com.ridsys.rsms.models.MsoMaster;
import com.ridsys.rsms.models.OnlinePaymentLog;
import com.ridsys.rsms.models.Operator;
import com.ridsys.rsms.models.PaymentGatewayMaster;
import com.ridsys.rsms.models.PermissionMaster;
import com.ridsys.rsms.models.RetailerMaster;
import com.ridsys.rsms.models.Role;
import com.ridsys.rsms.models.SubscriberAccounts;
import com.ridsys.rsms.models.SubscriberMst;
import com.ridsys.rsms.models.User;
import com.ridsys.rsms.models.UserRole;
import com.ridsys.rsms.repository.AreaMstRepository;
import com.ridsys.rsms.repository.ChannelRepository;
import com.ridsys.rsms.repository.DummyRepository;
import com.ridsys.rsms.repository.MasterRepository;
import com.ridsys.rsms.repository.MsoMasterRepository;
import com.ridsys.rsms.repository.OnlinePaymentLogRepository;
import com.ridsys.rsms.repository.OperatorRepository;
import com.ridsys.rsms.repository.PackageMasterRepository;
import com.ridsys.rsms.repository.PackagesRepository;
import com.ridsys.rsms.repository.PaymentGatewayMasterRepository;
import com.ridsys.rsms.repository.PermissionMasterRepository;
import com.ridsys.rsms.repository.RechargeLogRepository;
import com.ridsys.rsms.repository.RetailerMasterRepository;
import com.ridsys.rsms.repository.RetailerRechargeLogRepository;
import com.ridsys.rsms.repository.RoleRepository;
import com.ridsys.rsms.repository.SmartcardAllocationRepository;
import com.ridsys.rsms.repository.SmartcardPackageRepository;
import com.ridsys.rsms.repository.SubscriberAccountsRepository;
import com.ridsys.rsms.repository.SubscriberMstRepository;
import com.ridsys.rsms.repository.UserRepository;
import com.ridsys.rsms.repository.UserRoleRepository;
import com.ridsys.rsms.repository.addonpackageRepository;
import com.ridsys.rsms.request.SublcoCreateRequest;
import com.ridsys.rsms.request.SublcoUpdateRequest;
import com.ridsys.rsms.responce.HybridCheckResult;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.HybridClient;
import com.ridsys.rsms.service.IsactiveService;
import com.ridsys.rsms.service.ProductTypeService;
import com.ridsys.rsms.service.SublcoService;

import feign.Response;

@Service
public class SublcoServiceImpl implements SublcoService {
	@Autowired
	private CommonClass c;

	@Autowired
	private RetailerMasterRepository retailermasterRepository;

	@Autowired
	private IsactiveService is;

	@Autowired
	private AreaMstRepository areamstRepository;

	@Autowired
	private RechargeLogRepository rechargelogRepository;

	@Autowired
	private SubscriberMstRepository subscribermstRepository;

	@Autowired
	private SubscriberAccountsRepository subscriberaccountsRepository;

	@Autowired
	private PackagesRepository packagesRepository;
	@Autowired
	private PackageMasterRepository packagemasterRepository;
	@Autowired
	private addonpackageRepository addonpackageRepository;
	@Autowired
	private SmartcardPackageRepository smartcardpackageRepository;
	@Autowired
	private ChannelRepository channelRepository;

	@Autowired
	private PermissionMasterRepository permissionmasterRepository;

	@Autowired
	private PaymentGatewayMasterRepository paymentgatewaymasterRepository;

	@Autowired
	private RoleRepository roleRepository;

	@Autowired
	private PasswordEncoder encoder;
	@Autowired
	private UserRepository userRepository;

	@Autowired
	private UserRoleRepository userroleRepository;

	@Autowired
	private SmartcardAllocationRepository smartallocRepository;

	@Autowired
	private ProductTypeService pt;

	@Autowired
	private RetailerRechargeLogRepository retailrechargelogRepository;

	@Autowired
	private OperatorRepository opRepository;

	@Autowired
	private OnlinePaymentLogRepository onlinepaymentlogRepository;
	@Autowired
	private DummyRepository dummyRepository;

	@Autowired
	private HybridClient hybridClient;

	@Autowired
	private MasterRepository masterRepository;
	
	@Autowired
	private MsoMasterRepository msomasterRepository;

	@Override
	public ResponseEntity<?> getAllSublcoListByOperatorId(int operatorid) {
		try {
			List<RetailerMaster> list = c.getAllRetailerMasterByOperatorId(operatorid);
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
	public ResponseEntity<?> sublcoCreate(SublcoCreateRequest sub) {
		try {
			MsoMaster msoobj = c.getMsoMaster();
			if (sub.getRetailername() != null && sub.getAddress() != null && sub.getContactno() != null
					&& sub.getContactno2() != null && sub.getPassword() != null) {
				int maxid = retailermasterRepository.getMaxRetailerId();
				maxid = maxid + 1;
				String uid = maxid + "@" + sub.getOperatorid();
				System.out.println("retailername:" + sub.getRetailername() + "contactno" + sub.getContactno()
						+ "password:" + sub.getPassword() + "alternate:" + sub.getContactno2());
				int mcount = retailermasterRepository.getCountByMobileno(sub.getContactno());
				int pcount = retailermasterRepository.getCountByPassword(sub.getPassword());

				String mail = c.generateemail(sub.getRetailername(), "rt", "gmail.com");

				if (mcount > 0) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Mobileno is already exists"));
				} else if (pcount > 0) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Password is already exists"));
				} else if (userRepository.existsByUsername(uid)) {
					return ResponseEntity.badRequest().body(new MessageResponse("Username is already taken."));
				} else if (userRepository.existsByEmail(mail)) {
					return ResponseEntity.badRequest().body(new MessageResponse("Email is already taken."));
				}

				// Create and save the User object
				Set<Role> roles = new HashSet<>();
				Role sublcoRole = roleRepository.findByName(ERole.ROLE_SUBLCO)
						.orElseThrow(() -> new RuntimeException("Error: Role is not found."));
				roles.add(sublcoRole);

				HybridCheckResult result = c.checkhybridConfirmation(uid, sub.getContactno(), msoobj, "ROLE_SUBLCO",
						0l,sub.isIshybrid());
				boolean hybridcheck = false;
				if (result.hasError()) {
					// Handle error response
					ResponseEntity<?> error = result.getErrorResponse();
					System.out.println("Hybrid check failed with status: " + error.getStatusCode());
					System.out.println("Error body: " + error.getBody());
					Map<String, Object> smsbody = (Map<String, Object>) error.getBody();
					String responsemsg = smsbody.get("message").toString();
					System.out.println("responsemsg:"+responsemsg);
					// You can return this error if in a controller, or log/report it
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(responsemsg));
					
					// You can return this error if in a controller, or log/report it
				} else {
					// Handle success (true/false)
					if (result.getSuccess()) {
						hybridcheck = true;
						System.out.println("Hybrid check passed");
					} else {
						System.out.println("Hybrid check failed (but not due to HTTP error)");
						return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Hybrid check failed (but not due to HTTP error"));
					}
				}

				System.out.println("hybridcheck:" + hybridcheck);

				if (hybridcheck) {
					User user = new User(uid, mail, encoder.encode(sub.getPassword()), Dateformat.getcurrentdatetime(),
							sub.getUsername());
					userRepository.save(user);

					Long userid = userRepository.finduseridbyUsername(uid);
					// find roleid
					int roleid = roleRepository.getRoleidByRoleName(is.sublco);
					UserRole rl = new UserRole(userid, roleid);
					userroleRepository.save(rl);

					RetailerMaster rm = new RetailerMaster(sub.getRetailername(), sub.getContactno(),
							sub.getContactno2(), sub.getAddress(), sub.getPassword(), sub.getOperatorid(),
							is.true_isactive, uid, Dateformat.getcurrentdatetime(), is.defaultareaid, 0l); // change
																											// this
																											// hybridid
																											// add
					retailermasterRepository.save(rm);

					int maxrid = retailermasterRepository.getMaxRetailerId();

					RetailerMaster rma = retailermasterRepository.getByRetailerId(maxrid);

					System.out.println("ishybrid:" + sub.isIshybrid());
					if (msoobj.isIshybridmso() && !sub.isIshybrid()) {
						Long hybridid = c.createhybridSublcoAndUpdatehybridid(rma, "ROLE_SUBLCO", sub.getUsername());
						System.out.println("hybridid:" + hybridid);
						rma.setHybridid(hybridid);
						retailermasterRepository.save(rma);

					}

					return ResponseEntity.status(HttpStatus.OK)
							.body(new MessageResponse("Sublco Created Successfully"));

				} else {
					return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Sublco Creation Failed"));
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
	public ResponseEntity<?> sublcoUpdate(SublcoUpdateRequest sub) {
		try {
			MsoMaster msoobj = c.getMsoMaster();
			RetailerMaster rm = retailermasterRepository.getByRetailerId(sub.getRetailerid());
			if (rm == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Given Retailer is not found"));
			}
			User us = userRepository.getLoginByUsername(rm.getUsername());
			if (us == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Given Retailer is not found"));

			}
			if (sub.getRetailername() != null && sub.getAddress() != null && sub.getContactno() != null
					&& sub.getContactno2() != null && sub.getPassword() != null) {
				int mcount = retailermasterRepository.getCountByMobilenoRetailerId(sub.getContactno(),
						sub.getRetailerid());
				int pcount = retailermasterRepository.getCountByPasswordRetailerid(sub.getPassword(),
						sub.getRetailerid());
				System.out.println("mcount:" + mcount + "pcount:" + pcount);
				if (mcount > 0) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Mobileno is already exists"));
				} else if (pcount > 0) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Password is already exists"));
				} else if (retailermasterRepository.checkUsernameId(sub.getUserid(), sub.getRetailerid()) > 0) {
					return ResponseEntity.badRequest()
							.body(new MessageResponse("Username is already available in Retailer."));
				}

				else if (userRepository.checkUsername(sub.getUserid(), us.getId()) > 0) {
					return ResponseEntity.badRequest()
							.body(new MessageResponse("Username is already available in Retailer.."));
				}

				// Additional check to user Repository
				if (!rm.getUsername().isEmpty() && rm.getUsername() != null) {

					Long id = userRepository.finduseridbyUsername(rm.getUsername());
					System.out.println("id" + id);

					if (id == null) {
						String mail = c.generateemail(sub.getRetailername(), "rt", "gmail.com");
						User u = new User();
						u.setUsername(rm.getUsername());
						u.setPassword(encoder.encode(sub.getPassword()));
						u.setEmail(mail);
						u.setCreateddate(Dateformat.getcurrentdatetime());
						u.setIsactive(is.true_isactive);
						u.setCreatedby(sub.getUsername());
						userRepository.save(u);

						Long maxid = userRepository.getMaxUserId();
						int roleid = roleRepository.getRoleidByRoleName(is.sublco);
						UserRole ur = new UserRole();
						ur.setUser_id(maxid);
						ur.setRole_id(roleid);
						userroleRepository.save(ur);

					}
				}

				HybridCheckResult result = c.checkhybridConfirmation(sub.getUserid(), sub.getContactno(), msoobj,
						"ROLE_SUBLCO", rm.getHybridid(),sub.isIshybrid());
				boolean hybridcheck = false;
				if (result.hasError()) {
					// Handle error response
					ResponseEntity<?> error = result.getErrorResponse();
					System.out.println("Hybrid check failed with status: " + error.getStatusCode());
					System.out.println("Error body: " + error.getBody());
					return result.getErrorResponse();
					// You can return this error if in a controller, or log/report it
				} else {
					// Handle success (true/false)
					if (result.getSuccess()) {
						hybridcheck = true;
						System.out.println("Hybrid check passed");
					} else {
						System.out.println("Hybrid check failed (but not due to HTTP error)");
					}
				}

				System.out.println("hybridcheck:" + hybridcheck);

				if (hybridcheck) {
					ResponseEntity<?> response = null;

					if (rm.getHybridid() != 0) {

//						List<Integer> arealist = c.getAreaList(rm.getRetailerId());
//						String areaname = areamstRepository.getAreanameByid(arealist);
						boolean status=sub.getIsactive();
						response = hybridClient.EditUser(sub.getRole(), sub.getUserid(), sub.getRetailername(),
								sub.getContactno(), sub.getPassword(), sub.getAddress(), rm.getHybridid(),status);
						System.out.println("response:" + response);

					} else {
						response = ResponseEntity.ok("Success");
					}

					if (response.getStatusCode().is2xxSuccessful()) {

						// Update user details if the password or email has changed
						if (!sub.getPassword().equals(rm.getPassword())
								|| !sub.getRetailername().equals(rm.getRetailerName())) {

							userRepository.findByUsername(rm.getUsername()).ifPresent(user -> {

								user.setUpdateddate(Dateformat.getcurrentdatetime());
								user.setPassword(encoder.encode(sub.getPassword()));
								user.setUsername(sub.getUserid());
								user.setIsactive(sub.getIsactive());
								userRepository.save(user);
							});
						}

						rm.setRetailerName(sub.getRetailername());
						rm.setAddress(sub.getAddress());
						rm.setContactNo(sub.getContactno());
						rm.setContactNo2(sub.getContactno2());
						rm.setUsername(sub.getUserid());
						rm.setPassword(sub.getPassword());
						rm.setUpdatedDate(Dateformat.getCurrentDatetime());
						rm.setIsactive(sub.getIsactive());
						retailermasterRepository.save(rm);

						return ResponseEntity.status(HttpStatus.OK)
								.body(new MessageResponse("Sublco Updated Successfully"));

					} else {
						return ResponseEntity.status(HttpStatus.BAD_REQUEST)
								.body(new MessageResponse("Sublco Updation Failed"));
					}

				} else {
					return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Sublco Updation Failed"));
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
	public ResponseEntity<?> sublcoDelete(List<Integer> id, boolean type) {
		try {
			boolean result = false;
			if (id.size() > 0) {

				boolean isactive = type ? is.true_isactive : is.false_isactive;
				for (int i = 0; i < id.size(); i++) {
					System.out.println("id:" + id.get(i));
					if (retailermasterRepository.updateIsactive(id.get(i), isactive) > 0) {
						result = true;
					}
				}
				if (result) {
					return ResponseEntity.status(HttpStatus.OK)
							.body(new MessageResponse("Sublco Updated Successfully"));
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Sublco Updation Failed"));
				}
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please select atleast one sublco for Updation"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getallAreaList(int retailerid, int operatorid) {
		Map<String, Object> map = new HashMap<>();
		try {
			RetailerMaster rm = retailermasterRepository.getByRetailerId(retailerid);
			map.put("notadded", c.getNotAvailableAreaListByOperatorIdArealist(operatorid, rm.getAreaId()));
			map.put("added", areamstRepository.getAreaListbyOperatorIdArealistIn(operatorid, rm.getAreaId()));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
		if (map.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
		} else {
			return ResponseEntity.ok(map);
		}
	}

	@Override
	public ResponseEntity<?> sublcoUpdateArea(int retailerId, String areaList, boolean isWebApp,
			boolean isAddOperation) {
		try {
			if (areaList == null || areaList.trim().isEmpty()) {
				return ResponseEntity.badRequest().body(new MessageResponse("Please select at least one area"));
			}

			if (isWebApp) {
				// Web flow
				int result = retailermasterRepository.UdpateAreaId(areaList, retailerId);
				return respondToUpdateResult(result, "Area");
			} else {
				// Mobile flow
				String area = c.getOnlyAreaIdByopidAndRetailerId(retailerId);
				System.out.println("areaa mobile:" + area);
				if (isAddOperation) {
					if (area == null || area.isEmpty()) {
						area = areaList;
					} else {
						area = area + "," + areaList;
					}
					if (area.endsWith(",")) {
						area = area.substring(0, area.length() - 1);
					}
					System.out.println("area add:" + area);
					int result = retailermasterRepository.UdpateAreaId(area, retailerId);
					return respondToUpdateResult(result, "Area");
				} else {
					// Remove areas
					List<Integer> currentAreas = parseAreaIds(area);
					List<Integer> toRemove = parseAreaIds(areaList);
					System.out.println("current areaa mobile:" + currentAreas + "remove area:" + areaList);
					String remainingAreas = areamstRepository.getAvailableAreaIdByRemoveArea(currentAreas, toRemove);
					System.out.println("remainingAreas:" + remainingAreas);
					int result = retailermasterRepository.UdpateAreaId(remainingAreas, retailerId);
					return respondToUpdateResult(result, "Area");
				}
			}

		} catch (Exception e) {

			System.out.println("Exception in sublco update:" + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("Error while updating areas"));
		}
	}

	private List<Integer> parseAreaIds(String input) {
		if (input == null || input.trim().isEmpty())
			return new ArrayList<>();
		return Arrays.stream(input.split(",")).map(String::trim).map(Integer::parseInt).collect(Collectors.toList());
	}

	private ResponseEntity<?> respondToUpdateResult(int result, String servicename) {
		String response = "";
		if (servicename.contains("Area")) {
			response = "Sublco Area Updated Successfully";
		} else {
			response = "Sublco Permission Updated Successfully";
		}
		return result > 0 ? ResponseEntity.ok(new MessageResponse(response))
				: ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Sublco Area Updation Failed"));
	}

//	@Override
//	public ResponseEntity<?> sublcoUpdateArea(int retailerid, String arealist, boolean webtype, boolean areatype) {
//		try {
//			if (arealist.length() > 0) {
//				System.out.println("arealist:" + arealist);
//
//				if (!webtype)// web application
//				{
//
//					System.out.println("arealist:" + arealist);
//					if (retailermasterRepository.UdpateAreaId(arealist, retailerid) > 0) {
//						return ResponseEntity.status(HttpStatus.OK)
//								.body(new MessageResponse("Sublco Area Updated Successfully"));
//					} else {
//						return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//								.body(new MessageResponse("Sublco Area Updation Failed"));
//					}
//				} else// mobile application
//				{
//
//					RetailerMaster rm = retailermasterRepository.getByRetailerId(retailerid);
//
//					String area = c.getOnlyAreaIdByopidAndRetailerId(retailerid);
//
//					if (areatype) {
//						area = area + "," + arealist;
//						System.out.println("area mobile:" + area);
//						area = area.endsWith(",") ? area.substring(0, area.length() - 1) : area;
//						if (retailermasterRepository.UdpateAreaId(area, retailerid) > 0) {
//							return ResponseEntity.status(HttpStatus.OK)
//									.body(new MessageResponse("Sublco Area Updated Successfully"));
//						} else {
//							return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//									.body(new MessageResponse("Sublco Area Updation Failed"));
//						}
//					} else {
//						List<Integer> areaint = Arrays.stream(area.split(",")).map(String::trim).map(Integer::parseInt)
//								.collect(Collectors.toList());
//						List<Integer> removeareaint = Arrays.stream(arealist.split(",")).map(String::trim)
//								.map(Integer::parseInt).collect(Collectors.toList());
//						String removearea = areamstRepository.getAvailableAreaIdByRemoveArea(areaint, removeareaint);
//
//						System.out.println("removearea:" + removearea);
//						if (retailermasterRepository.UdpateAreaId(removearea, retailerid) > 0) {
//							return ResponseEntity.status(HttpStatus.OK)
//									.body(new MessageResponse("Sublco Area Updated Successfully"));
//						} else {
//							return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//									.body(new MessageResponse("Sublco Area Updation Failed"));
//						}
//					}
//				}
//
//			} else {
//				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//						.body(new MessageResponse("Please select atleast one area"));
//			}
//
//		} catch (Exception e) {
//			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
//		}
//	}

	@Override
	public ResponseEntity<?> getsublcoDatewiseReport(int retailerid, int operatorid, String fromdate, String todate) {
		List<SublcoReportDTO> list = new ArrayList<>();
		try {

			fromdate = fromdate == null ? Dateformat.getcurrentdate_ymd() : fromdate;
			todate = todate == null ? Dateformat.getcurrentdate_ymd() : todate;
			list = rechargelogRepository.getRechargeListByFromdateTodateRetailerIdAndOperatorId(fromdate, todate,
					retailerid, operatorid);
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
	public ResponseEntity<?> getsublcoMonthwiseReport(int retailerid, int operatorid, int month, int year) {
		List<SublcoReportDTO> list = new ArrayList<>();
		try {
			list = rechargelogRepository.getRechargeListByMonthYearRetailerIdAndOperatorId(month, year, retailerid,
					operatorid);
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
	public ResponseEntity<?> getsublcoMonthwisePdfReport(int retailerid, int operatorid, int month, int year,
			HttpServletResponse response) {
		try {
			response.setContentType("application/pdf");
			DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:hh:mm:ss");
			String currentDateTime = dateFormatter.format(new java.util.Date());
			String headerKey = "Content-Disposition";
			String headerValue = "attachment; filename=Request_History_Report_" + currentDateTime + ".pdf";
			response.setHeader(headerKey, headerValue);

			MsoMaster msoobj = c.getMsoMaster();
			Operator operatorobject = c.getOperator(operatorid);
			SubscriberMst sub = subscribermstRepository.getbyOperatorid(operatorid);
			int castype = subscriberaccountsRepository.getCastypeBysubId(sub.getId());
			System.out.println("castype:" + castype + "retailerid:" + retailerid + "operatorid:" + operatorid);
			String ip = c.getmaster(castype).getServerIp();

			System.out.println(
					"castype:" + castype + "ip:" + ip + "retailerid:" + retailerid + "operatorid:" + operatorid);

			RetailerMaster retailerobject = retailermasterRepository.getRetailerMasterByRetailerId(retailerid);

			List<SublcoReportDTO> list = rechargelogRepository.getRechargeListByMonthYearRetailerIdAndOperatorId(month,
					year, retailerid, operatorid);
			System.out.println("list:" + list + "retailerobject:" + retailerobject);
			List<RechargeLogDTO> rechargelist = new ArrayList<>();
			List<PackageInformation> currentpackages = new ArrayList<>();
			List<String> smartcards = new ArrayList<>();
			List<SubscriberAccounts> subscriberaccounts = new ArrayList<>();

			PdfFileGenerator exporter = new PdfFileGenerator(rechargelist, currentpackages, packagesRepository,
					addonpackageRepository, channelRepository, packagemasterRepository, c, smartcardpackageRepository);
			exporter.SublcoMonthwisePDFReport(msoobj, ip, month, year, operatorobject, retailerobject, list, response);

			return ResponseEntity.ok().build();

		} catch (Exception e) {
			System.err.println("Exception in sublcomonthwise pdf report: " + e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error generating report: " + e.getMessage());
		}
	}

	@Override
	public ResponseEntity<?> getallPermissionList(int retailerid) {
		Map<String, Object> map = new HashMap<>();
		try {
			RetailerMaster rm = retailermasterRepository.getRetailerPermissionByRetailerId(retailerid);
			if (rm == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Retailer not found"));
			}
			String permissionlist = rm.getPermission();
			permissionlist = permissionlist != null ? permissionlist : "0";
			permissionlist = permissionlist.endsWith(",") ? permissionlist.substring(0, permissionlist.length() - 1)
					: permissionlist;

			List<Integer> intPermList = Arrays.stream(permissionlist.split(",")).map(str -> Integer.parseInt(str))
					.collect(Collectors.toList()); // Explicit
			System.out.println("retailerid***:" + rm.getRetailerId() + "permission:" + rm.getPermission());
			map.put("notadded", c.getNotAvailablePermissionMasterByRetailerIdPermissionList(rm.getPermission()));
			map.put("added", permissionmasterRepository.getAvailablePermissionMasterByPermissionList(intPermList));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
		if (map.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
		} else {
			return ResponseEntity.ok(map);
		}
	}

	@Override
	public ResponseEntity<?> sublcoUpdatePermission(int retailerid, String permissionlist, boolean isWebApp,
			boolean permissionType) {
		try {
			if (permissionlist.length() > 0) {

				if (isWebApp) {

					System.out.println("permissionlist:" + permissionlist);
					if (retailermasterRepository.UpdatePermission(permissionlist, retailerid) > 0) {
						return ResponseEntity.status(HttpStatus.OK)
								.body(new MessageResponse("Sublco Permission Updated Successfully"));
					} else {
						return ResponseEntity.status(HttpStatus.BAD_REQUEST)
								.body(new MessageResponse("Sublco Permission Updation Failed"));
					}

				} else {

					RetailerMaster rm = retailermasterRepository.getRetailerByRetailerid(retailerid);
					String permission = rm.getPermission();
					System.out.println("permission:" + permission);

					if (permissionType) {

						if (permission == null || permission.isEmpty()) {
							permission = permissionlist;
						} else {
							permission = permission + "," + permissionlist;
						}
						if (permission.endsWith(",")) {
							permission = permission.substring(0, permission.length() - 1);
						}

						System.out.println("added permission:" + permission);
						int result = retailermasterRepository.UpdatePermission(permission, retailerid);
						return respondToUpdateResult(result, "Permission");
					} else {
						List<Integer> currentpermission = parseAreaIds(permission);
						List<Integer> removedpermission = parseAreaIds(permissionlist);
						String removepermission = permissionmasterRepository
								.getPermissionByRemovepermission(currentpermission, removedpermission);
						System.out.println("remove permission:" + removepermission);
						int result = retailermasterRepository.UpdatePermission(removepermission, retailerid);
						return respondToUpdateResult(result, "Permission");
					}

				}

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please select atleast one Permission"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getPaymentGateWayList() {
		Map<String, Long> responsemap = new HashMap<>();
		try {
			for (PaymentGatewayMaster p : paymentgatewaymasterRepository.getPaymentGateWayList()) {
				responsemap.put(p.getGatewayname() + "(" + p.getId() + ")", p.getId());
			}
			if (!responsemap.isEmpty()) {
				return ResponseEntity.ok(responsemap);
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("No Content"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> sublcoUpdatePaymentGateway(int retailerid, int paymentid) {
		try {
			if (retailerid == 0 || paymentid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			} else {
				if (retailermasterRepository.UpdatePaymentId(retailerid, paymentid) > 0) {
					return ResponseEntity.status(HttpStatus.OK)
							.body(new MessageResponse("Sublco Paymentgateway Updated Successfully"));
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Sublco Paymentgateway Updation Failed"));
				}
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getSublcoLoginDashboardCount(String role, String username, int retailerid) {

		Map<String, Object> responsemap = new HashMap<>();
		try {

			if (retailerid != 0) {

				RetailerMaster retd = retailermasterRepository.getByRetailerId(retailerid);
				if (retd == null) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Given retailer is not found"));
				}
				int opid = retd.getOperatorId();

				String areaid = c.getOnlyAreaIdByopidAndRetailerId(retailerid);
				List<Integer> arealist = Arrays.stream(areaid.split(",")).map(Integer::parseInt)
						.collect(Collectors.toList());
				System.out.println("arealist:" + arealist + "areaid:" + areaid);
				int activesubscriptioncount = subscribermstRepository.getSublcoActiveSubscriptionCount(arealist);
				int deactivesubscriptioncount = subscribermstRepository.getSublcoDeactiveSubscriptionCount(arealist);
				int suspendcount = subscribermstRepository.getSublcoSuspendCount(arealist);
				String today = Dateformat.getTodayDate();
				String tomorrow = Dateformat.get_tommorrow();

				int todayexpirycount = subscribermstRepository.getSublcoTodayOrTomorrowExpiryCount(arealist,
						"%" + today + "%");
				int tomorrowexpirycount = subscribermstRepository.getSublcoTodayOrTomorrowExpiryCount(arealist,
						"%" + tomorrow + "%");
				int notallocated = smartallocRepository.getNotAllocatedCountByOpid(opid);
				int totalconnection = smartallocRepository.getSublcoTotalConnectionCount(arealist, opid);
				int newsmartcard = smartallocRepository.getSublcoNewSmartcard(arealist, opid);
				int activecount = smartallocRepository.getSublcoActiveOrDeactiveCount(arealist, opid, is.msoid);// 1 for
																												// active
				int deactivecount = smartallocRepository.getSublcoActiveOrDeactiveCount(arealist, opid, pt.addontype);// 2
																														// for
																														// deactive
				int newcount = smartallocRepository.getSublcoNewCount(arealist, opid);
				Double todayrechargeamount = retailrechargelogRepository
						.getTodayRechargeAmount(retailerid, is.todayexpiry).doubleValue();
				Double yesterdayrechargeamount = retailrechargelogRepository
						.getTodayRechargeAmount(retailerid, is.yesterdayexpiry).doubleValue();
				int areacount = subscribermstRepository.geSublcoAreaCount(opid, arealist);
				responsemap.put("todayexpirycount", todayexpirycount);
				responsemap.put("tomorrowexpirycount", tomorrowexpirycount);
				responsemap.put("suspendcount", suspendcount);
				responsemap.put("activecount", activecount);
				responsemap.put("deactivecount", deactivecount);
				responsemap.put("notallocated", notallocated);
				responsemap.put("newsmartcard", newsmartcard);
				responsemap.put("newsubscribercount", newcount);
				responsemap.put("totalsmartcard", totalconnection);
				responsemap.put("activesubscription", activesubscriptioncount);
				responsemap.put("deactivesubscription", deactivesubscriptioncount);
				responsemap.put("todayrechargeamount", todayrechargeamount);
				responsemap.put("yesterdayrechargeamount", yesterdayrechargeamount);
				responsemap.put("areacount", areacount);

				if (responsemap.isEmpty()) {
					return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
				}
				return ResponseEntity.ok(responsemap);
			}
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getSublcoDetails(String role, String username) {
		Map<String, Object> responsemap = new HashMap<>();
		try {
			RetailerMaster rm = retailermasterRepository.getRetailerByUsername(username);
			if (rm == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Retailer Not Found"));
			}
			MsoMaster ma=msomasterRepository.getMsoMasterDetails();
			// Clean and parse area list
			String areaListStr = Optional.ofNullable(rm.getAreaId()).orElse("0").replaceAll(",$", "");
			System.out.println("areaListStr:" + areaListStr + "dbareaid:" + rm.getAreaId());
			List<Integer> intAreaList = Arrays.stream(areaListStr.split(",")).map(Integer::parseInt)
					.collect(Collectors.toList());

			String opname = c.getoperatorname(rm.getOperatorId());

//			String permissionlist = rm.getPermission();
			String permissionListStr = Optional.ofNullable(rm.getPermission()).orElse("0").replaceAll(",$", "");
			System.out.println("permissionListStr:" + permissionListStr + "dabpermission:" + rm.getPermission());
			List<Integer> intPermList = Arrays.stream(permissionListStr.split(",")).map(Integer::parseInt)
					.collect(Collectors.toList());
			List<PermissionMaster> permissionname = permissionmasterRepository
					.getAvailablePermissionNamesByPermissionList(intPermList);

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
			responsemap.put("retailerid", rm.getRetailerId());
			responsemap.put("retailername", rm.getRetailerName());
			responsemap.put("balance", rm.getBalance());
			responsemap.put("contactnumber", rm.getContactNo());
			responsemap.put("address", rm.getAddress());
			responsemap.put("username", rm.getUsername());
			responsemap.put("password", rm.getPassword());
			responsemap.put("operatorid", rm.getOperatorId());
			responsemap.put("permission", rm.getPermission());
			responsemap.put("permissionlist", permissionmap);
			responsemap.put("areaid", rm.getAreaId());
			responsemap.put("sublcodiscount", rm.getSublcoDiscount());
			responsemap.put("areaname", areamap);
			responsemap.put("operatorname", opname);
			responsemap.put("msocanceldays", ma.getIsCancelDays());

			if (responsemap.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No Content");
			}
			return ResponseEntity.ok(responsemap);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> changeSublcoPassword(String oldpassword, String newpassword, String confirmpassword,
			int retailerid, String role, String username) {
		try {
			System.out.println("oldpassword: " + oldpassword + ", newpassword: " + newpassword + ", confirmpassword: "
					+ confirmpassword);
			RetailerMaster rm = retailermasterRepository.getByRetailerId(retailerid);
			MsoMaster mm = c.getMsoMaster();
			if (rm == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Retailer Not Found"));
			}
			int pcount = retailermasterRepository.checkPassword(newpassword, rm.getRetailerId());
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
			else if (!oldpassword.equals(rm.getPassword())) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Old password does not match. Please try again."));
			} else if (pcount > 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Password is already exists"));
			}

			else {
				// If all checks pass, set the new password

				rm.setPassword(newpassword);
				retailermasterRepository.save(rm);

				User u = userRepository.getLoginDetails(rm.getUsername());
				u.setPassword(encoder.encode(newpassword));
				userRepository.save(u);

				if (mm.isIshybridmso()) {
					ResponseEntity<?> response = hybridClient.PasswordUpdate("ROLE_SUBLCO", username, rm.getHybridid(),
							newpassword, false);
					System.out.println("response:" + response);

				}

				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Password successfully changed."));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> sublcoOnlineInitialRequest(double amount, int retailerid, HttpServletRequest request) {
		List<Map<String, Object>> list = new ArrayList<>();
		try {

			String apiresponse = "";
			if (retailerid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check retailerid"));
			}
			if (amount == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check amount"));
			}
			Master mast = c.getmaster();
			if (amount < mast.getMinimumBalance().doubleValue()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please Enter the amount above: " + mast.getMinimumBalance()));
			}
			RetailerMaster rm = retailermasterRepository.getByRetailerId(retailerid);
			if (rm == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Retailer Not Found"));
			}

			PaymentGatewayMaster pm = paymentgatewaymasterRepository.activePayment(rm.getOperatorId());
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
				Operator op = opRepository.getOperatorByOperatorId(rm.getOperatorId());

				if (op == null) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Operator Not Found"));
				}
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
				String s1 = pm.getApikey().trim() + "|" + txnid.trim() + "|" + amount + "|sublcorecharge|"
						+ rm.getRetailerName().trim() + "|" + op.getMail().trim() + "|||||||||||" + pm.getIv().trim();
				System.out.println("HASH S1-------" + s1);

				String hash = c.encryptThisString(s1);
				HashMap<String, String> m = new HashMap<>();
				m.put("key", pm.getApikey());
				m.put("txnid", txnid);
				m.put("amount", String.valueOf(amount));
				m.put("productinfo", "sublcorecharge");
				m.put("firstname", rm.getRetailerName());
				m.put("phone", String.valueOf(rm.getContactNo()));
				m.put("email", String.valueOf(op.getMail()));
				m.put("sub_merchant_id", pm.getMerchantcode());
				m.put("surl", surl);
				m.put("furl", furl);
				m.put("hash", hash);
				System.out.println("hash trim ---" + hash);

				String url_param = c.getDataString(m);
				OnlinePaymentLog opl = new OnlinePaymentLog(is.usertype, retailerid, String.valueOf(rm.getOperatorId()),
						String.valueOf(pt.userAgent4), BigDecimal.valueOf(amount),
						String.valueOf(op.getContactnumber1()), is.created, is.orderinitiated, is.onlineSublcoPortal,
						pm.getId(), txnid, Dateformat.getcurrentdatetime());
				onlinepaymentlogRepository.save(opl);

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
	public ResponseEntity<?> sublcoOnlineFailurelRecharge(double amount, int retailerid, String transactionid,
			String payment_status, String hash) {
		try {
			if (payment_status.equalsIgnoreCase("success") || payment_status.equalsIgnoreCase("Transaction Success")
					|| payment_status.equalsIgnoreCase("Transaction successful")) {
				String result = getSublcoOnlineSuccessRecharge(amount, retailerid, transactionid, payment_status, hash);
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
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	private String getSublcoOnlineSuccessRecharge(double amount, int retailerid, String transactionid,
			String payment_status, String hash) {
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
			if (onlinepaymentlogRepository.save(opl) != null) {
				c.sublcoOnlineRechargeLog(retailerid, amount, transactionid, "Success|" + amount);
			} else {
				Dummy d = new Dummy("success|captured", retailerid + "|" + transactionid + "|" + amount,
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
	public ResponseEntity<?> sublcoOnlinerechargeRazorpayInitialRequest(double amount, int retailerid, String androidid,
			String deviceid, int type, String role, HttpServletRequest request) {
		Map<String, Object> map = new HashMap<>();
		try {

			if (retailerid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check retailerid"));
			}
			if (amount == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check amount"));
			}
			Master mast = c.getmaster();
			if (amount < mast.getMinimumBalance().doubleValue()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please Enter the amount above: " + mast.getMinimumBalance()));
			}
			RetailerMaster rm = retailermasterRepository.getByRetailerId(retailerid);
			if (rm == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Retailer Not Found"));
			}

			PaymentGatewayMaster pm = paymentgatewaymasterRepository.activePayment(rm.getOperatorId());
			if (pm == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Gateway id not available"));
			}
			Operator op = opRepository.getOperatorByOperatorId(rm.getOperatorId());

			if (op == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Operator not available"));
			}

			String remarks = "";
			if (type == 1)// web
			{
				remarks = role + ":::" + request.getRemoteAddr();
			} else {
				remarks = "Sublco Online Payment from Mobile" + "|" + androidid + "|" + deviceid;
			}
			String TRANSACTION_ID = c.generate_tid(14);
			TRANSACTION_ID = "rzp_" + TRANSACTION_ID;

			OnlinePaymentLog opl = new OnlinePaymentLog(pt.addontype, retailerid, String.valueOf(op.getOperatorid()),
					String.valueOf(pt.userAgent4), BigDecimal.valueOf(amount), rm.getContactNo(), is.created,
					is.orderinitiated, remarks, pm.getId(), TRANSACTION_ID, Dateformat.getcurrentdatetime());// user
																												// type
																												// 2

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
						map.put("name", rm.getRetailerName());// retailername
						map.put("mail", op.getMail());
						map.put("contact", rm.getContactNo());// retailer contactnumber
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
				map.put("order_status", false);
				map.put("order_response", "something went wrong please try again later");

			}

			return ResponseEntity.ok(map);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> sublcoRazorpayFailureorSuccess(int retailerid, String orderid, String rsmsOrderid,
			String signature, String paymentid, boolean status, int type, String androidid, String deviceid,
			String role, HttpServletRequest request) {
		try {
			String remarks = "";
			if (type == 1)// web portal
			{
				remarks = role + ":::" + request.getRemoteAddr();
			} else {
				remarks = "SUBLCO Online Payment from Mobile |" + androidid + ":" + deviceid;
			}
			RetailerMaster rm = retailermasterRepository.getByRetailerId(retailerid);
			if (rm == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Retailer Not Found"));
			}
			Operator op = opRepository.getOperatorByOperatorId(rm.getOperatorId());

			if (op == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Operator not available"));
			}
			PaymentGatewayMaster pm = paymentgatewaymasterRepository.activePayment(rm.getOperatorId());
			if (pm == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Gateway id not available"));
			}
			// ui input
			String ORDER_ID = "";
			if (orderid.isEmpty()) {
				ORDER_ID = rsmsOrderid;
			} else {
				ORDER_ID = orderid;
			}
			if (rsmsOrderid == null && signature == null && paymentid == null && status == false) {
				rsmsOrderid = (String) request.getAttribute("rsms_order_id");
				signature = (String) request.getAttribute("signature");
				paymentid = (String) request.getAttribute("payment_id");
			}

			if (Boolean.TRUE.equals(status)) {
				String generated_signature = Signature.calculateRFC2104HMAC(ORDER_ID + "|" + paymentid, pm.getApikey());

				if (generated_signature.equals(signature)) {
					if (c.SublcoSuccess(paymentid, ORDER_ID, retailerid, "Success", "Transaction successful", remarks,
							0, signature, generated_signature, type, androidid, deviceid)) {

						return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Success"));
					} else {

						OnlinePaymentLog ol = onlinepaymentlogRepository
								.getOnlinePaymentLogByUseridOrderid(String.valueOf(retailerid), ORDER_ID);

						c.updatePaymentLog(ol, signature + "|" + generated_signature, "", is.paymentLogRemarks, remarks,
								is.attemptRemarks);

						return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Failed"));

					}
				} else {

					OnlinePaymentLog ol = onlinepaymentlogRepository
							.getOnlinePaymentLogByUseridOrderid(String.valueOf(retailerid), ORDER_ID);

					c.updatePaymentLog(ol, ORDER_ID + "|" + paymentid + "|" + signature + "|" + generated_signature, "",
							is.failedtransaction, remarks, is.failedRemarks);

					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Failed"));

				}

			} else {
				if (signature != null && signature.contains("Payment processing cancelled by user")) {

					OnlinePaymentLog ol = onlinepaymentlogRepository
							.getOnlinePaymentLogByUseridOrderid(String.valueOf(retailerid), ORDER_ID);

					c.updatePaymentLog(ol, "", is.paymenCanceledRemarks, is.paymenCanceledRemarks, remarks,
							is.attemptRemarks);

					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Failed"));

				} else if (signature != null && signature.contains("Payment_already_done_for_this_order")) {

					Map<String, Object> map = new HashMap<>();
					if (c.SublcoSuccess(paymentid, ORDER_ID, retailerid, "Pending Paid",
							"Payment already done for this order", remarks, 0, "Payment already done for this order.",
							"", type, androidid, deviceid)) {
					} else {
						OnlinePaymentLog ol = onlinepaymentlogRepository
								.getOnlinePaymentLogByUseridOrderid(String.valueOf(retailerid), ORDER_ID);

						c.updatePaymentLog(ol, signature + "|" + ORDER_ID + "|" + paymentid, "", is.paymentLogRemarks1,
								remarks, is.attemptRemarks);

					}
					map.put("order_status", false);
					map.put("order_response", "Your Payment Updated");

					return ResponseEntity.ok(map);

				} else {
					if (signature != null) {
						signature = signature.toLowerCase();
					}
					if (signature != null && signature.toLowerCase().contains("cancelled")) {

						OnlinePaymentLog ol = onlinepaymentlogRepository
								.getOnlinePaymentLogByUseridOrderid(String.valueOf(retailerid), ORDER_ID);

						c.updatePaymentLog(ol, "", signature, is.paymentCancel, remarks, is.attemptRemarks);

					} else {

						OnlinePaymentLog ol = onlinepaymentlogRepository
								.getOnlinePaymentLogByUseridOrderid(String.valueOf(retailerid), ORDER_ID);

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
	public ResponseEntity<?> sublcoAgripayOnlineRechargeRequest(int retailerid, double amount, String android_id,
			String device_id, String role, int type, HttpServletRequest request) {
		Map<String, Object> map = new HashMap<>();
		try {
			if (retailerid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check retailerid"));
			}
			if (amount == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check amount"));
			}
			Master mast = c.getmaster();
			if (amount < mast.getMinimumBalance().doubleValue()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please Enter the amount above: " + mast.getMinimumBalance()));
			}

			RetailerMaster rm = retailermasterRepository.getByRetailerId(retailerid);
			if (rm == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Retailer Not Found"));
			}
			int operatorid = rm.getOperatorId();
			Operator op = opRepository.getOperatorByOperatorId(operatorid);

			if (op == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Operator not available"));
			}

			PaymentGatewayMaster pm = paymentgatewaymasterRepository.activePayment(operatorid);
			if (pm == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Gateway id not available"));
			}
			String remarks = "";
			if (type == 1)// web portal
			{
				remarks = role + ":::" + request.getRemoteAddr();
			} else {
				remarks = "SUBLCO Online Payment from Mobile | " + android_id + "|" + device_id;
			}

			String TRANSACTION_ID = c.generate_tid(14);
			TRANSACTION_ID = "AGP" + retailerid + "0" + TRANSACTION_ID;

			OnlinePaymentLog opl = new OnlinePaymentLog(pt.addontype, retailerid, String.valueOf(op.getOperatorid()),
					String.valueOf(pt.userAgent4), BigDecimal.valueOf(amount), rm.getContactNo(), is.pendingRemarks, "",
					remarks, pm.getId(), TRANSACTION_ID, Dateformat.getcurrentdatetime());// user type 2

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
				map.put("name", rm.getRetailerName());
				map.put("mail", op.getMail());
				map.put("contact", rm.getContactNo());
				return ResponseEntity.ok(map);
			}

			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please Try Again Later"));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> sublcoAgripayFailureorSuccess(int retailerid, String tspl_responce, String android_id,
			String device_id, int type, String role, HttpServletRequest request) {
		try {
			if (retailerid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check retailerid"));
			}
			RetailerMaster rm = retailermasterRepository.getByRetailerId(retailerid);
			if (rm == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Retailer Not Found"));
			}
			int operatorid = rm.getOperatorId();
			Operator op = opRepository.getOperatorByOperatorId(operatorid);

			if (op == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Operator not available"));
			}

			String remarks = "";
			if (type == 1) {
				remarks = role + ":::" + request.getRemoteAddr();
			} else {
				remarks = android_id + ":" + device_id;
			}
			String transaction_id = null;
			String status_code = "CANCEL/FAILED";
			String txnmsg = "CANCEL/FAILED";
			String txnerrormsg = null;

			JSONParser parser = new JSONParser();
			tspl_responce = tspl_responce.replace("\\", "");

			String[] tsl = tspl_responce.split("\\{");

			tspl_responce = "{\"payment_response\":{" + tsl[2].substring(0, tsl[2].length() - 2) + "}";
			System.out.println("print  " + tspl_responce);

			try {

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

			boolean flag = c.sublcoSetTransaction(retailerid, transaction_id, txnmsg, txnerrormsg, tspl_responce,
					remarks, status_code, type, android_id, device_id);
			if (flag == true) {
				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Success"));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Failed"));

			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getSublcoRechargeHistory(String fromdate, String todate, int retailerid, int status) {
		List lst = new ArrayList();

		try {

			String cur_date = Dateformat.getcurrentdate_ymd();
			if ((fromdate == null && todate == null) || (fromdate.equals("") && todate.equals(""))) {
				fromdate = cur_date;
				todate = cur_date;
			}
			List lst3 = new ArrayList();
			RetailerMaster rm = retailermasterRepository.getByRetailerId(retailerid);
			boolean is_wallet = retailermasterRepository.CheckWalletBalance(retailerid) > 0;
			List<Map<String, Object>> content = new ArrayList<>();
			int opid = rm.getOperatorId();
			double total = 0.0;
			double base = 0.0;
			double addon = 0.0;
			double alacarte = 0.0;
			double TotalCustomerAMT = 0.0;
			if (is_wallet) {

				content = c.getSublcoRechargeDetailsByStatus(is_wallet, fromdate, todate, rm.getOperatorId(),
						retailerid, status);

//				content = retailrechargelogRepository.getRechargeLogDetailsByFrToDateOpidRetId(fromdate, todate,
//						rm.getOperatorId(), retailerid);

				total = retailrechargelogRepository
						.getTotalamountByFrToDateOpidRetId(fromdate, todate, rm.getOperatorId(), retailerid)
						.doubleValue();
				base = retailrechargelogRepository
						.getBaseAmountByFrToDateOpidRetId(fromdate, todate, rm.getOperatorId(), retailerid, 2)
						.doubleValue();// 2 base
				addon = retailrechargelogRepository
						.getBaseAmountByFrToDateOpidRetId(fromdate, todate, rm.getOperatorId(), retailerid, 3)
						.doubleValue();// 3 addon
				alacarte = retailrechargelogRepository
						.getBaseAmountByFrToDateOpidRetId(fromdate, todate, rm.getOperatorId(), retailerid, 4)
						.doubleValue();// 4 alacarte

				TotalCustomerAMT = retailrechargelogRepository
						.getTotalCustomerAmountByFrTodateOpidRetId(fromdate, todate, rm.getOperatorId(), retailerid)
						.doubleValue();

			} else {

//				content = retailrechargelogRepository.getRechargeDetailsByFrToDateOpidUserAgent(fromdate, todate,
//						rm.getOperatorId(), retailerid);

				content = c.getSublcoRechargeDetailsByStatus(is_wallet, fromdate, todate, rm.getOperatorId(),
						retailerid, status);

				total = retailrechargelogRepository
						.getTotalamountByFrToDateOpidRetIdUseragent(fromdate, todate, rm.getOperatorId(), retailerid)
						.doubleValue();
				base = retailrechargelogRepository
						.getBaseAmountByFrToDateOpidRetIdUseragent(fromdate, todate, rm.getOperatorId(), retailerid, 2)
						.doubleValue();
				addon = retailrechargelogRepository
						.getBaseAmountByFrToDateOpidRetIdUseragent(fromdate, todate, rm.getOperatorId(), retailerid, 3)
						.doubleValue();
				alacarte = retailrechargelogRepository
						.getBaseAmountByFrToDateOpidRetIdUseragent(fromdate, todate, rm.getOperatorId(), retailerid, 4)
						.doubleValue();

				TotalCustomerAMT = retailrechargelogRepository.getTotalCustomeramountbyFrToDateOpidRetIdUseragent(
						fromdate, todate, rm.getOperatorId(), retailerid).doubleValue();
			}

			double TotalLcoAmt = 0.0;
			int count = 0;
			Map map2 = new HashMap();
			if (opid != 0 && opid > 0) {

				if (!content.isEmpty()) {

					for (Map<String, Object> s1 : content) {

						Map map = new HashMap();
						map.put("smartcard", s1.get("smartcard").toString());
						map.put("customer_name", s1.get("customer_name").toString());
						map.put("mobile_no", s1.get("mobile_no").toString());
						List<Map<String, Object>> content1 = new ArrayList<>();

						content1 = c.getSublcodetailsbystatus(is_wallet, fromdate, todate,
								s1.get("smartcard").toString(), opid, retailerid, status);
//						
//						if (is_wallet) {
//							content1 = retailrechargelogRepository.getRechargeDetailsBySmartOpidFrToDate(fromdate,
//									todate, s1.get("smartcard").toString(), opid, retailerid);
//						} else {
//							content1 = retailrechargelogRepository.getRechargeDetailsBySmartOpidFrToDateUseragent(
//									fromdate, todate, s1.get("smartcard").toString(), opid, retailerid);
//						}
						System.out.println("testing1:");
						double sum_of_mrp = 0.0;
						double sum_of_tax = 0.0;
						double sum_cus_amount = 0.0;
						double Lco_Amount_Total = 0.0;
						List lst1 = new ArrayList();
						count += 1;
						if (!content1.isEmpty()) {

							for (Map<String, Object> s : content1) {

								System.out.println("testing:" + s.get("smartcard").toString());
								Map map1 = new HashMap();

								sum_of_mrp += s.get("mrp") != null ? Double.parseDouble(s.get("mrp").toString()) : 0.0;

								System.out.println("testing11:");
								sum_of_tax += s.get("tax") != null ? Double.parseDouble(s.get("tax").toString()) : 0.0;
								System.out.println("testing:22");
								Lco_Amount_Total += s.get("lco_amount") != null
										? Double.parseDouble(s.get("lco_amount").toString())
										: 0.0;
								System.out.println("testing3:");
								sum_cus_amount += s.get("customer_amount") != null
										? Double.parseDouble(s.get("customer_amount").toString())
										: 0.0;
								System.out.println("testing4:");
//								map1.put("transaction_date", s.get("log_date").toString());
//								System.out.println("testing5:");
//								map1.put("packagename", s.get("product_name").toString());
//								System.out.println("testing6:");
//								map1.put("days", s.get("days").toString());
//								System.out.println("testing7:");
//								map1.put("tax", s.get("tax").toString());
//								System.out.println("testing8:");
//								map1.put("mrp", s.get("mrp").toString());
//								System.out.println("testing9:");
//								map1.put("customer_amount", s.get("customer_amount").toString());
//								System.out.println("testing10:");
//								map1.put("lco_amount", s.get("lco_amount").toString());
//								System.out.println("testing11:");
////								map1.put("mrp", s.get("mrp").toString());
//								map1.put("package_type", s.get("transaction_group").toString());
//								System.out.println("testing12:");
//								map1.put("expiry_date", s.get("expiry_date").toString());
//								System.out.println("testing:13");
//								map1.put("is_refund", s.get("is_refund").toString());
//								System.out.println("testing:14");

								map1.put("transaction_date",
										s.get("log_date") != null ? s.get("log_date").toString() : "-");
								map1.put("packagename",
										s.get("product_name") != null ? s.get("product_name").toString() : "-");
								map1.put("days", s.get("days") != null ? s.get("days").toString() : "0");
								map1.put("tax", s.get("tax") != null ? s.get("tax").toString() : "0");
								map1.put("mrp", s.get("mrp") != null ? s.get("mrp").toString() : "0");
								map1.put("customer_amount",
										s.get("customer_amount") != null ? s.get("customer_amount").toString() : "0");
								map1.put("lco_amount",
										s.get("lco_amount") != null ? s.get("lco_amount").toString() : "0");
								map1.put("package_type",
										s.get("transaction_group") != null ? s.get("transaction_group").toString()
												: "-");
								map1.put("expiry_date",
										s.get("expiry_date") != null ? s.get("expiry_date").toString() : "-");
								map1.put("is_refund", s.get("is_refund") != null ? s.get("is_refund").toString() : "0");

								lst1.add(map1);

							}

						}
						TotalLcoAmt += Lco_Amount_Total;
						map.put("product", lst1);
						map.put("boxid", s1.get("boxid").toString());
						map.put("address", s1.get("address").toString());
						map.put("sum_mrp", sum_of_mrp);
						map.put("sum_tax", sum_of_tax);
						map.put("sum_customer", sum_cus_amount);
						map.put("sum_lco", Lco_Amount_Total);
						lst3.add(map);

					}
					map2.put("content", lst3);
					map2.put("lco_base_total", base);
					map2.put("lco_addon_total", addon);
					map2.put("lco_alacarte_total", alacarte);
					map2.put("lco_amt", total);// total lco commission
					map2.put("cus_amt", TotalCustomerAMT);
					map2.put("mso_amt", TotalLcoAmt);// lcoamount
					lst.add(map2);

					return ResponseEntity.status(HttpStatus.OK).body(lst);
				} else {
					return ResponseEntity.status(HttpStatus.OK).body(lst);
				}

			} else {
				return ResponseEntity.status(HttpStatus.OK).body(lst);
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

}
