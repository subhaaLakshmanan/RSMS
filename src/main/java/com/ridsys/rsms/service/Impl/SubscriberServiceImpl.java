package com.ridsys.rsms.service.Impl;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.PosixFileAttributeView;
import java.nio.file.attribute.PosixFilePermission;
import java.nio.file.attribute.PosixFilePermissions;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.Set;
import java.util.function.Supplier;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import org.apache.catalina.connector.Response;
import org.apache.poi.ss.usermodel.CellValue;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.json.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.lowagie.text.Cell;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.ridsys.rsms.DRMAPI.RdrmApi;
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
import com.ridsys.rsms.DTO.SubscriberListDTO;
import com.ridsys.rsms.DTO.SubscriberNameDTO;
import com.ridsys.rsms.DTO.smartcardboxidchangeDTO;
import com.ridsys.rsms.RCAS.CASAPI;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.RCAS.RSMSAPI;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.comm.PdfFileGenerator;
import com.ridsys.rsms.comm.Signature;
import com.ridsys.rsms.comm.differentcastype;
import com.ridsys.rsms.models.AddressProofTypeMst;
import com.ridsys.rsms.models.AmountCalculationByPlan;
import com.ridsys.rsms.models.AreaMst;
import com.ridsys.rsms.models.Authentication;
import com.ridsys.rsms.models.BulkServiceHistory;
import com.ridsys.rsms.models.CasMaster;
import com.ridsys.rsms.models.DepairVc;
import com.ridsys.rsms.models.IdProofTypeMst;
import com.ridsys.rsms.models.Login;
import com.ridsys.rsms.models.Master;
import com.ridsys.rsms.models.MessageHistory;
import com.ridsys.rsms.models.MsoMaster;
import com.ridsys.rsms.models.Operator;
import com.ridsys.rsms.models.OperatorStreamData;
import com.ridsys.rsms.models.PackageMaster;
import com.ridsys.rsms.models.PackagePlan;
import com.ridsys.rsms.models.Packages;
import com.ridsys.rsms.models.PaymentGatewayMaster;
import com.ridsys.rsms.models.PermissionMaster;
import com.ridsys.rsms.models.QuickOperationDetails;
import com.ridsys.rsms.models.RetailerMaster;
import com.ridsys.rsms.models.SmartcardAllocation;
import com.ridsys.rsms.models.SmartcardPackage;
import com.ridsys.rsms.models.StreetMst;
import com.ridsys.rsms.models.SubscriberAccounts;
import com.ridsys.rsms.models.SubscriberMst;
import com.ridsys.rsms.models.SubscriberOnlinePaymentLog;
import com.ridsys.rsms.models.SubscriberPvrInfo;
import com.ridsys.rsms.models.User;
import com.ridsys.rsms.models.UserRole;
import com.ridsys.rsms.models.channel;
import com.ridsys.rsms.models.smartcardRecharge;
import com.ridsys.rsms.repository.AddressProofTypeMstRepository;
import com.ridsys.rsms.repository.AreaMstRepository;
import com.ridsys.rsms.repository.AuthenticationRepository;
import com.ridsys.rsms.repository.BoxUpdateHistoryRepository;
import com.ridsys.rsms.repository.BulkServiceHistoryRepository;
import com.ridsys.rsms.repository.CasMasterRepository;
import com.ridsys.rsms.repository.ChannelRepository;
import com.ridsys.rsms.repository.DepairVcRepository;
import com.ridsys.rsms.repository.IdProofTypeMstRepository;
import com.ridsys.rsms.repository.LoginRepository;
import com.ridsys.rsms.repository.OperatorRepository;
import com.ridsys.rsms.repository.OperatorStreamDataRepository;
import com.ridsys.rsms.repository.PackageLogRepository;
import com.ridsys.rsms.repository.PackageMasterRepository;
import com.ridsys.rsms.repository.PackagePlanRepository;
import com.ridsys.rsms.repository.PackagesRepository;
import com.ridsys.rsms.repository.PairHistoryRepository;
import com.ridsys.rsms.repository.PaymentGatewayMasterRepository;
import com.ridsys.rsms.repository.RechargeLogRepository;
import com.ridsys.rsms.repository.RetailerMasterRepository;
import com.ridsys.rsms.repository.RoleRepository;
import com.ridsys.rsms.repository.SmartcardAllocationRepository;
import com.ridsys.rsms.repository.SmartcardPackageRepository;
import com.ridsys.rsms.repository.SmartcardRechargeRepository;
import com.ridsys.rsms.repository.StreetMstRepository;
import com.ridsys.rsms.repository.SubscriberAccountsRepository;
import com.ridsys.rsms.repository.SubscriberMstRepository;
import com.ridsys.rsms.repository.SubscriberOnlinePaymentLogRepository;
import com.ridsys.rsms.repository.UserRepository;
import com.ridsys.rsms.repository.UserRoleRepository;
import com.ridsys.rsms.repository.addonpackageRepository;
import com.ridsys.rsms.request.CreateHybridUserRequest;
import com.ridsys.rsms.request.SubscriberCreateRequest;
import com.ridsys.rsms.request.SubscriberEditRequest;
import com.ridsys.rsms.request.SubscriptionActivation;
import com.ridsys.rsms.responce.HybridCheckResult;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.responce.OperatorStreamDataResponse;
import com.ridsys.rsms.service.AddonAlacarteCountDetails;
import com.ridsys.rsms.service.HybridClient;
import com.ridsys.rsms.service.HybridService;
import com.ridsys.rsms.service.IsactiveService;
import com.ridsys.rsms.service.ProductTypeService;
import com.ridsys.rsms.service.SmartcardAllocationService;
import com.ridsys.rsms.service.SubscriberService;
import com.ridsys.rsms.service.UsernamePassword;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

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
	private BoxUpdateHistoryRepository boxupdatehistoryRepository;

	@Autowired
	private RetailerMasterRepository retailmasterRepository;

	@Autowired
	private LoginRepository loginRepository;

	@Autowired
	private PaymentGatewayMasterRepository paymentgatewaymasterRepository;

	@Autowired
	private SubscriberOnlinePaymentLogRepository subOnlinePaymentRepository;

	@Autowired
	private SmartcardAllocationService smartAllocService;

	@Autowired
	private HybridClient hybridClient;

	@Autowired
	private BulkServiceHistoryRepository bulkserhisRepository;

	@Autowired
	private differentcastype dt;
	
	@Autowired
	private RdrmApi rdrmapi;
	
	@Autowired
	private DepairVcRepository depairvcRepository;
	
	@Autowired
	private OperatorStreamDataRepository operatorStreamdataRepository;

	DecimalFormat df2 = new DecimalFormat(".##");
	DecimalFormat df3 = new DecimalFormat(".###");

	private Logger logger = LoggerFactory.getLogger(SubscriberServiceImpl.class);
	
	

	@Override
	public ResponseEntity<?> createSubscriber(SubscriberCreateRequest subscriber) {
		Boolean result = false;
		int subid = 0;
		MsoMaster msoobj = c.getMsoMaster();
		try {

			if (subscriber.getCustomername() == null || subscriber.getCustomername().isEmpty()
//					|| subscriber.getCustomernamelast().isEmpty() || subscriber.getCustomernamelast() == null
//					|| subscriber.getFathername() == null || subscriber.getFathername().isEmpty()
					|| subscriber.getDateofbirth() == null || subscriber.getDateofbirth().equals("")
//					|| subscriber.getEmail() == null || subscriber.getEmail().isEmpty()
					|| subscriber.getAddress() == null || subscriber.getAddress().isEmpty()
					|| subscriber.getInstalladdress() == null || subscriber.getInstalladdress().isEmpty()
					|| subscriber.getMobileno() == null || subscriber.getMobileno().isEmpty()
					|| subscriber.getAddressprooftypeid() == 0 || subscriber.getAddressproof() == null
					|| subscriber.getAddressproof().isEmpty()
//					|| subscriber.getCasformid() == null || subscriber.getCasformid().isEmpty()
					|| subscriber.getAreaid() == 0 || subscriber.getOperatorid() == 0 || subscriber.getStreetid() == 0
					|| subscriber.getFormsubmissiondate() == null || subscriber.getFormsubmissiondate().equals("")

			) {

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

				if (subscriber.isCredential()) {
					System.out.println("subuserid:" + subscriber.getUserid() + "password:" + subscriber.getPassword());
					if (subscriber.getUserid().isEmpty() || subscriber.getPassword().isEmpty()) {
						return ResponseEntity.status(HttpStatus.BAD_REQUEST)
								.body(new MessageResponse("Please check userid or password"));
					}
				} else {
					subid = subscribermstRepository.getMaxSubId() + 1;
					String suserid = String.valueOf(subscriber.getOperatorid()).concat(String.valueOf(subid));
					String spassword = generatePassword();
					subscriber.setUserid(suserid);
					subscriber.setPassword(spassword);
				}

				IsactiveService is = new IsactiveService();

				int ecount = subscribermstRepository.getCountByEmail(subscriber.getEmail());
				if (subscriber.getEmail() == null || subscriber.getEmail().equals("null") || subscriber.getEmail().equals("")) {
					ecount = 0;
					String email = generateemail(subscriber.getCustomername(), subscriber.getCustomernamelast(),
							"gmail.com");
//					System.out.println("email:" + email);
					subscriber.setEmail(email);
				}
				if (subscriber.getCustomernamelast() == null || subscriber.getCustomernamelast().isEmpty()) {
					subscriber.setCustomernamelast(subscriber.getFathername());
				}
				if (subscriber.getFathername() == null || subscriber.getFathername().isEmpty()) {
					subscriber.setFathername(is.defaultfathername);
				}

				int mcount = subscribermstRepository.getCountByMobile(subscriber.getMobileno());
				int addressproof = subscribermstRepository.getCountByAddressProof(subscriber.getAddressproof());

				//
				if ((subscriber.getIdproof().equals("0") || subscriber.getIdproof().equals(""))
						&& subscriber.getIdprooftypeid() == 0) {
					int idproofid = idprooftypemstRepository.getIdProofOthers();
					subscriber.setIdprooftypeid(idproofid);
					String idproofnum = c.generateidproofid();
					subscriber.setIdproof(idproofnum);

				}

				//
				int idproof = subscribermstRepository.getCountByIdProof(subscriber.getIdproof());

				int uemailcount = userRepository.existsByEmail(subscriber.getEmail()) ? 1 : 0;
				if (uemailcount == 1) {
					String email = generateemail(subscriber.getCustomername(), subscriber.getCustomernamelast(),
							"gmail.com");
//					System.out.println("email:" + email);
					subscriber.setEmail(email);
				}


				String casformid = "";
//				System.out.println("casformidbefore:" + subscriber.getCasformid());
				if (subscriber.getCasformid() == null || subscriber.getCasformid().equals("null")
						|| subscriber.getCasformid().isEmpty()) {
					casformid = c.generateCasformid();
//					System.out.println("casformid:" + casformid);
					subscriber.setCasformid(casformid);

				}
				int casformcount = subscribermstRepository.getCountByCasform(subscriber.getCasformid());
				ecount = subscribermstRepository.getCountByEmail(subscriber.getEmail());
				System.out.println("ecount:" + ecount + "mcount:" + mcount + "addproof" + addressproof + "idproof"
						+ idproof + "casformcount" + casformcount);

				checkConditions(mcount, ecount, addressproof, idproof, casformcount);

				HybridCheckResult results = c.checkhybridConfirmation(subscriber.getUserid(), subscriber.getMobileno(),
						msoobj, "ROLE_SUBSCRIBER", 0l, subscriber.isIshybrid());

				boolean hybridcheck = false;
				if (results.hasError()) {
					// Handle error response
					ResponseEntity<?> error = results.getErrorResponse();
					System.out.println("Hybrid check failed with status: " + error.getStatusCode());
					System.out.println("Error body: " + error.getBody());
					Map<String, Object> smsbody = (Map<String, Object>) error.getBody();
					String responsemsg = smsbody.get("message").toString();
					System.out.println("responsemsg:" + responsemsg);
					// You can return this error if in a controller, or log/report it
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(responsemsg));
					// You can return this error if in a controller, or log/report it
				} else {
					// Handle success (true/false)
					if (results.getSuccess()) {
						hybridcheck = true;
						System.out.println("Hybrid check passed");
					} else {
						System.out.println("Hybrid check failed (but not due to HTTP error)");
						return ResponseEntity.status(HttpStatus.BAD_REQUEST)
								.body(new MessageResponse("Hybrid check failed (but not due to HTTP error"));
					}
				}

				System.out.println("hybridcheck:" + hybridcheck);

				if (hybridcheck) {
					if (ecount != 1 && mcount != 1 && addressproof != 1 && idproof != 1 && casformcount != 1) {
						Operator op = operatorRepository.getOperatorByOperatorId(subscriber.getOperatorid());

						boolean isiptv=msoobj.isIsiptvsms();
						if(isiptv) {
							return createSubscriberIPTV(subscriber);
						}else {
							return  createSubscriberSMS(subscriber,msoobj);
						}

					} else {
						return ResponseEntity.status(HttpStatus.BAD_REQUEST)
								.body(new MessageResponse("Please check your input"));
					}

				} else {	
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(
							"Please check your mobile no,userid and password already available in hybrid app."));
				}

			}

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
			return ResponseEntity.badRequest().body(new MessageResponse(e.getMessage()));
		}
	}
	
	public ResponseEntity<?> createSubscriberSMS(SubscriberCreateRequest subscriber,MsoMaster msoobj ) {

	    try {

	        Operator op = operatorRepository.getOperatorByOperatorId(subscriber.getOperatorid());
	        IsactiveService is = new IsactiveService();

	        SubscriberMst mst = convertToSubscriberMst(subscriber, op);
	        subscribermstRepository.save(mst);

	        int subid = subscribermstRepository.getMaxSubId();

	        // Update username/password
	        subscribermstRepository.updateUsernamePassword(subscriber.getUserid(), subscriber.getPassword(), subid);

	        SubscriberMst subs = c.getSubscriberMstDetailsbySubId(subid);
			System.out.println("ishybrid:" + subscriber.isIshybrid());
			if (msoobj.isIshybridmso() && !subscriber.isIshybrid()) {
				Long hybridid = c.createhybriduserAndUpdatehybridid(subs, subscriber.getRole(), subscriber.getUsername());
				System.out.println("hybridid:" + hybridid);
				subscribermstRepository.updatSubHybridid(hybridid, subs.getId());
			}
	        // INSERT USER
	        User u = new User();
	        u.setUsername(subscriber.getUserid());
	        u.setPassword(passwordEncoder.encode(subscriber.getPassword()));
	        u.setEmail(subscriber.getEmail());
	        u.setCreateddate(Dateformat.getcurrentdatetime());
	        u.setIsactive(is.true_isactive);
	        u.setCreatedby(subscriber.getUserid());
	        userRepository.save(u);

	        Long uid = userRepository.getMaxUserId();
	        int roleid = roleRepository.getRoleidByRoleName("ROLE_SUBSCRIBER");

	        userroleRepository.save(new UserRole(uid, roleid));

	        return ResponseEntity.ok(new MessageResponse(
	                "SMS Subscriber Created Successfully: " + subid +
	                        " Username: " + subscriber.getUserid() +
	                        " Password: " + subscriber.getPassword()
	        ));

	    } catch (Exception e) {
	        return ResponseEntity.badRequest().body(new MessageResponse(e.getMessage()));
	    }
	}
	public String createSubscriberSMSBulk(SubscriberMst subscriber,MsoMaster msoobj ) {
String result="Failed";
	    try {

	        Operator op = operatorRepository.getOperatorByOperatorId(subscriber.getOperatorid());
	        IsactiveService is = new IsactiveService();

	        SubscriberMst mst = convertToSubscriberMst(subscriber, op);
	        subscribermstRepository.save(mst);

	        int subid = subscribermstRepository.getMaxSubId();

	        // Update username/password
	        subscribermstRepository.updateUsernamePassword(subscriber.getUsername(), subscriber.getPassword(), subid);

	        SubscriberMst subs = c.getSubscriberMstDetailsbySubId(subid);
			if (msoobj.isIshybridmso()) {
				Long hybridid = c.createhybriduserAndUpdatehybridid(subs, subscriber.getRole(), subscriber.getUsername());
				System.out.println("hybridid:" + hybridid);
				subscribermstRepository.updatSubHybridid(hybridid, subs.getId());
			}
	        // INSERT USER
	        User u = new User();
	        u.setUsername(subscriber.getUsername());
	        u.setPassword(passwordEncoder.encode(subscriber.getPassword()));
	        u.setEmail(subscriber.getEmail());
	        u.setCreateddate(Dateformat.getcurrentdatetime());
	        u.setIsactive(is.true_isactive);
	        u.setCreatedby(subscriber.getUsername());
	        userRepository.save(u);

	        Long uid = userRepository.getMaxUserId();
	        int roleid = roleRepository.getRoleidByRoleName("ROLE_SUBSCRIBER");

	        userroleRepository.save(new UserRole(uid, roleid));

	        result=
	                "SMS Subscriber Created Successfully: " + subid +
	                        " Username: " + subscriber.getUsername() +
	                        " Password: " + subscriber.getPassword()
	        ;

	    } catch (Exception e) {
	        result="Failed To Create Subscriber";
	        System.out.println("failed to create api "+result);
	    }
	    return result;
	}
	
	public ResponseEntity<?> createSubscriberIPTV(SubscriberCreateRequest subscriber) {

	    try {

	        Operator op = operatorRepository.getOperatorByOperatorId(subscriber.getOperatorid());

	        int nextSubId = subscribermstRepository.getMaxSubId() + 1;

	        if (!subscriber.isCredential()) {
	            subscriber.setUserid(subscriber.getOperatorid() + "" + nextSubId);
	            subscriber.setPassword(generatePassword());
	        }

	        String userid = subscriber.getUserid();
	        String password = subscriber.getPassword();
	        int deviceCount = subscriber.getNumber_of_device();
            System.out.println("userid here --"+userid+" password --"+password+" devicecount -"+deviceCount+"subscriber user  "+subscriber.getUserid());

	        int subscriberId = 0;
	        boolean mstInserted = false;
	        String firstsmartcard="";
	        for (int i = 1; i <= deviceCount; i++) {
	            String smartcard = subscriberaccountsRepository.getNextSmartcard();
	            System.out.println("smartcard here --"+smartcard);
	            String url = "SubscriberAllocationtoVC.do?operator_id=" +
	                    subscriber.getOperatorid() + "&vc=" + smartcard +
	                    "&mobile_no=" + subscriber.getMobileno() +
	                    "&username=" + userid + "&password=" + password+"&mail="+subscriber.getEmail();

	            String response = rdrmapi.sendHttp(url);

	            if (!response.equalsIgnoreCase("Success")) {
	                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
	                        .body(new MessageResponse("CAS IPTV Failed for VC: " + smartcard));
	            }
	            if (!mstInserted) {
	                SubscriberMst mst = convertToSubscriberMst(subscriber, op);
	                subscribermstRepository.save(mst);

	                subscriberId = subscribermstRepository.getMaxSubId();
	                mstInserted = true;

	                subscribermstRepository.updateUsernamePassword(userid, password, subscriberId);
	                
	                User u = new User();
	    	        u.setUsername(subscriber.getUserid());
	    	        u.setPassword(passwordEncoder.encode(subscriber.getPassword()));
	    	        u.setEmail(subscriber.getEmail());
	    	        u.setCreateddate(Dateformat.getcurrentdatetime());
	    	        u.setIsactive(is.true_isactive);
	    	        u.setCreatedby(subscriber.getUserid());
	    	        userRepository.save(u);

	    	        Long uid = userRepository.getMaxUserId();
	    	        int roleid = roleRepository.getRoleidByRoleName("ROLE_SUBSCRIBER");

	    	        userroleRepository.save(new UserRole(uid, roleid));
	    	        firstsmartcard=smartcard;
	                
	            }
	            SubscriberAccounts acc = new SubscriberAccounts();
	            acc.setSubid(subscriberId);
	            acc.setSmartcard(smartcard);
	            acc.setBoxid("0");
	            acc.setCastype(1);
	            acc.setCreateddate(Dateformat.getcurrentdatetime());

	            acc.setStatus(0);
	            subscriberaccountsRepository.save(acc);

	            SmartcardAllocation vc = new SmartcardAllocation();
	            vc.setOperatorid(subscriber.getOperatorid());
	            vc.setCreatedate(Dateformat.getcurrentdatetime());
	            vc.setSmartcard(smartcard);
	            vc.setCastype(1);
	            vc.setRetailerid(0L);
	            vc.setSubid(subscriberId);
	            
	            smartcardalloctionRepository.save(vc);
	        }

	        return ResponseEntity.ok(
	                new MessageResponse("IPTV Subscriber Created Successfully: " +
	                        subscriberId + " Username:" + userid + " Password:" + password+" smartcard:"+firstsmartcard+"**0"
	                ));

	    } catch (Exception e) {
	        return ResponseEntity.badRequest().body(new MessageResponse(e.getMessage()));
	    }
	}
	
	public String createSubscriberIPTVBulk(SubscriberMst subscriber) {
String result="Failed";
	    try {

	        Operator op = operatorRepository.getOperatorByOperatorId(subscriber.getOperatorid());

	        int nextSubId = subscribermstRepository.getMaxSubId() + 1;

	            subscriber.setUsername(subscriber.getOperatorid() + "" + nextSubId);
	            subscriber.setPassword(generatePassword());
	        

	        String userid = subscriber.getUsername();
	        String password = subscriber.getPassword();
	        int deviceCount = subscriber.getNumberofdevice();
            System.out.println("userid here --"+userid+" password --"+password+" devicecount -"+deviceCount+"subscriber user  "+subscriber.getUsername());

	        int subscriberId = 0;
	        boolean mstInserted = false;
	        String firstsmartcard="";
	        for (int i = 1; i <= deviceCount; i++) {
	            String smartcard = subscriberaccountsRepository.getNextSmartcard();
	            System.out.println("smartcard here --"+smartcard);
	            String url = "SubscriberAllocationtoVC.do?operator_id=" +
	                    subscriber.getOperatorid() + "&vc=" + smartcard +
	                    "&mobile_no=" + subscriber.getMobileno() +
	                    "&username=" + userid + "&password=" + password+"&mail="+subscriber.getEmail();

	            String response = rdrmapi.sendHttp(url);

	            if (!response.equalsIgnoreCase("Success")) {
	               result="CAS IPTV Failed for VC: " + smartcard;
	            }
	            if (!mstInserted) {
	                SubscriberMst mst = convertToSubscriberMst(subscriber, op);
	                subscribermstRepository.save(mst);

	                subscriberId = subscribermstRepository.getMaxSubId();
	                mstInserted = true;

	                subscribermstRepository.updateUsernamePassword(userid, password, subscriberId);
	                
	                User u = new User();
	    	        u.setUsername(subscriber.getUsername());
	    	        u.setPassword(passwordEncoder.encode(subscriber.getPassword()));
	    	        u.setEmail(subscriber.getEmail());
	    	        u.setCreateddate(Dateformat.getcurrentdatetime());
	    	        u.setIsactive(is.true_isactive);
	    	        u.setCreatedby(subscriber.getUsername());
	    	        userRepository.save(u);

	    	        Long uid = userRepository.getMaxUserId();
	    	        int roleid = roleRepository.getRoleidByRoleName("ROLE_SUBSCRIBER");

	    	        userroleRepository.save(new UserRole(uid, roleid));
	    	        firstsmartcard=smartcard;
	                
	            }
	            SubscriberAccounts acc = new SubscriberAccounts();
	            acc.setSubid(subscriberId);
	            acc.setSmartcard(smartcard);
	            acc.setBoxid("0");
	            acc.setCastype(1);
	            acc.setCreateddate(Dateformat.getcurrentdatetime());

	            acc.setStatus(0);
	            subscriberaccountsRepository.save(acc);

	            SmartcardAllocation vc = new SmartcardAllocation();
	            vc.setOperatorid(subscriber.getOperatorid());
	            vc.setCreatedate(Dateformat.getcurrentdatetime());
	            vc.setSmartcard(smartcard);
	            vc.setCastype(1);
	            vc.setRetailerid(0L);
	            vc.setSubid(subscriberId);
	            
	            smartcardalloctionRepository.save(vc);
	        }
	        result="IPTV Subscriber Created Successfully: " +
                    subscriberId + " Username:" + userid + " Password:" + password+" smartcard:"+firstsmartcard+"**0";  

	    } catch (Exception e) {
	        result="Failed to Create API";
	        System.out.println("failed to create api "+result);
	    }
	    return result;
	}
	
	private SubscriberMst convertToSubscriberMst(SubscriberCreateRequest s, Operator op) {

	    IsactiveService is = new IsactiveService();

	    String lastname = (s.getCustomernamelast() == null || s.getCustomernamelast().isEmpty())
	                        ? s.getFathername()
	                        : s.getCustomernamelast();

	    String father = (s.getFathername() == null || s.getFathername().isEmpty())
	                        ? "NA"
	                        : s.getFathername();

		String dob = Dateformat.formatdatetoymd(s.getDateofbirth());

	    return new SubscriberMst(
	            s.getCasformid(),                   // 1
	            s.getCustomername(),                // 2
	            lastname,                           // 3
	            father,                             // 4
	            dob,                                // 5
	            s.getAreaid(),                      // 6
	            s.getStreetid(),                    // 7
	            s.getAddress(),                     // 8
	            s.getMobileno(),                    // 9
	            s.getIdproof(),                     // 10
	            s.getIdprooftypeid(),               // 11
	            s.getAddressprooftypeid(),          // 12
	            Dateformat.getcurrentdatetime(),    // 13
	            is.initial_double_value,            // 14 old_balance
	            is.initial_integer_value,           // 15 ??
	            is.false_isdelete,                  // 16 is_delete = 0
	            is.true_isactive,                   // 17 is_active = 1
	            s.getAddressproof(),                // 18
	            s.getInstalladdress(),              // 19
	            s.getLandlineno(),                  // 20
	            s.getEmail(),                       // 21
	            s.getOperatorid(),                  // 22
	            s.getFormsubmissiondate(),          // 23
	            is.initial_double_value,            // 24 new_balance
	            op.isSubscriberlock() ,              // 25 subscriber_lock
	            s.getNumber_of_device()
	    		);
	}
	private SubscriberMst convertToSubscriberMst(SubscriberMst s, Operator op) {

	    IsactiveService is = new IsactiveService();

	    String lastname = (s.getCustomernamelast() == null || s.getCustomernamelast().isEmpty())
	                        ? s.getFathername()
	                        : s.getCustomernamelast();

	    String father = (s.getFathername() == null || s.getFathername().isEmpty())
	                        ? "NA"
	                        : s.getFathername();

		String dob =s.getDateofbirth();

	    return new SubscriberMst(
	            s.getCasformid(),                   // 1
	            s.getCustomername(),                // 2
	            lastname,                           // 3
	            father,                             // 4
	            dob,                                // 5
	            s.getAreaid(),                      // 6
	            s.getStreetid(),                    // 7
	            s.getAddress(),                     // 8
	            s.getMobileno(),                    // 9
	            s.getIdproof(),                     // 10
	            s.getIdprooftypeid(),               // 11
	            s.getAddressprooftypeid(),          // 12
	            Dateformat.getcurrentdatetime(),    // 13
	            is.initial_double_value,            // 14 old_balance
	            is.initial_integer_value,           // 15 ??
	            is.false_isdelete,                  // 16 is_delete = 0
	            is.true_isactive,                   // 17 is_active = 1
	            s.getAddressproof(),                // 18
	            s.getInstalladdress(),              // 19
	            s.getLandlineno(),                  // 20
	            s.getEmail(),                       // 21
	            s.getOperatorid(),                  // 22
	            s.getFormsubmissiondate(),          // 23
	            is.initial_double_value,            // 24 new_balance
	            op.isSubscriberlock() ,              // 25 subscriber_lock
	            s.getNumberofdevice()
	    		);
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
//		System.out.println("email*********:" + email);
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

	private class ResourceAlreadyExistsException extends RuntimeException {
		public ResourceAlreadyExistsException(String message) {
			super(message);
		}
	}

	@Override
	public ResponseEntity<?> getsubscriberlist(String role, int status) {
		List<SubscriberListDTO> list = new ArrayList<>();
		try {
			ProductTypeService pt = new ProductTypeService();
			boolean isreception = role.equals(pt.reception);
//			 int offset = page * size;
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
			return new ResponseEntity<List<SubscriberListDTO>>(list, HttpStatus.OK);
		} else {
//			System.out.println("list:" + list.size());
			return new ResponseEntity<List<SubscriberListDTO>>(list, HttpStatus.NO_CONTENT);
		}
	}

	@Override
	public ResponseEntity<?> getexpirysubscriberlist(int operatorid, String fromdate, String todate, int format,
			String role, String username, int areaid, int streetid) {

		List<SubscriberDetails> list = new ArrayList<>();
		try {

			boolean isreception = role.equals(pt.reception);
			boolean issublco = role.equals(is.sublco);
			boolean isoperator = is.operator.equalsIgnoreCase(role);
			boolean isservice = role.equalsIgnoreCase("ROLE_CUSSERVICE");

			if (format == is.reportformat) {
				if (operatorid == 0) {
					if (isreception || isoperator || isservice) {
						list = smartcardpackageRepository.getExpirySubscriberListReception(fromdate, todate);
					}
					if (issublco) {

						List<Integer> arealist = getArealist(username);
						list = smartcardpackageRepository.getExpirySubscriberListBySublcoAll(fromdate, todate,
								arealist);

					} else {
						list = smartcardpackageRepository.getExpirySubscriberListAll(fromdate, todate);
					}
				} else {
					if (isreception || isoperator || isservice) {

						if (areaid > 0 && streetid == 0) {

							list = smartcardpackageRepository.getExpirySubscriberListByOperatorArea(fromdate, todate,
									operatorid, areaid);
						} else if (areaid > 0 && streetid > 0) {
							list = smartcardpackageRepository.getExpirySubscriberListByOperatorAreaStreet(fromdate,
									todate, operatorid, areaid, streetid);
						} else {
							list = smartcardpackageRepository.getExpirySubscriberListByOperatorReception(fromdate,
									todate, operatorid);
						}

					} else if (issublco) {
						List<Integer> arealist = getArealist(username);

						if (areaid > 0 && streetid == 0) {

							list = smartcardpackageRepository.getExpirySubscriberListBySublcoOpid(fromdate, todate,
									areaid, operatorid);
						} else if (areaid > 0 && streetid > 0) {

							list = smartcardpackageRepository.getExpirySubscriberListBySublcoOpidStreetid(fromdate,
									todate, areaid, operatorid, streetid);
						} else {
							list = smartcardpackageRepository.getExpirySubscriberListBySublcoOpidArea(fromdate, todate,
									arealist, operatorid);

						}

					}

					else {
						list = smartcardpackageRepository.getExpirySubscriberListByOperatorAll(fromdate, todate,
								operatorid);
					}

				}

			} else {
				if (operatorid == 0) {
					if (isreception || isoperator || isservice) {

						list = smartcardpackageRepository.getExpirySubscriberListReceptions(fromdate, todate);
						// areaid!=0

						// list =
						// smartcardpackageRepository.getExpirySubscriberListforOperatorArea(fromdate,
						// todate,areaid);

					} else if (issublco) {
						List<Integer> arealist = getArealist(username);
						list = smartcardpackageRepository.getExpirySubscriberListforSublcoAll(fromdate, todate,
								arealist);
					}

					else {
						list = smartcardpackageRepository.getExpirySubscriberListAlls(fromdate, todate);
					}

				} else {
					if (isreception || isoperator || isservice) {

						if (areaid > 0 && streetid == 0) {

							list = smartcardpackageRepository.getExpirySubscriberListforByOperatorArea(fromdate, todate,
									operatorid, areaid);
						} else if (areaid > 0 && streetid > 0) {

							list = smartcardpackageRepository.getExpirySubscriberListforByOperatorAreaStreet(fromdate,
									todate, operatorid, areaid, streetid);
						} else {
							list = smartcardpackageRepository.getExpirySubscriberListByOperatorReceptions(fromdate,
									todate, operatorid);
						}

					} else if (issublco) {
						List<Integer> arealist = getArealist(username);

						if (areaid > 0 && streetid == 0) {
							list = smartcardpackageRepository.getExpirySubscriberListforSublcoOpidAreaid(fromdate,
									todate, areaid, operatorid);
						} else if (areaid > 0 && streetid > 0) {

							list = smartcardpackageRepository.getExpirySubscriberListforSublcoOpidAreaidStreet(fromdate,
									todate, areaid, operatorid, streetid);
						} else {
							list = smartcardpackageRepository.getExpirySubscriberListforSublcoOpid(fromdate, todate,
									arealist, operatorid);
						}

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
//			System.out.println("list:" + list.size());
			return new ResponseEntity<List<SubscriberDetails>>(list, HttpStatus.NO_CONTENT);
		}
	}

	private List<Integer> getArealist(String username) {
		List<Integer> arealist = new ArrayList<>();
		try {
			RetailerMaster rm = retailmasterRepository.getRetailerByUsername(username);

			String areaid = c.getOnlyAreaIdByopidAndRetailerId(rm.getRetailerId());

			arealist = Arrays.stream(areaid.split(",")).map(String::trim) // removes spaces
					.filter(s -> !s.isEmpty()) // avoid empty strings
					.map(Integer::parseInt) // convert to integer
					.collect(Collectors.toList());

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return arealist;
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
	public ResponseEntity<?> getarealistbyOperatorid(int operatorid, String role, String username) {
		Map<String, Integer> map = new LinkedHashMap<>();
		try {

			boolean issublco = role.equals(is.sublco);

			// check sublco
			if (issublco) {
				RetailerMaster r = retailmasterRepository.getRetailerByUsername(username);
				String areaid = "0";

				if (r != null && r.getAreaId() != null) {
					if (r.getAreaId().endsWith(",")) {
						areaid = r.getAreaId().substring(0, r.getAreaId().length() - 1);
					} else {
						areaid = r.getAreaId();
					}

				}
				List<AreaMst> arealist = areamstRepository.getAreaListByIdList(areaid);
				System.out.println("arealist:" + arealist);
				if (arealist.size() > 0) {
					for (AreaMst o : arealist) {
						map.put(o.getName() + "(" + o.getId() + ")", o.getId());
					}

				}

			} else {
				List<AreaMst> list = areamstRepository.getAllByOperatorid(operatorid);
				if (list.size() > 0) {
					for (AreaMst o : list) {
						map.put(o.getName() + "(" + o.getId() + ")", o.getId());
					}
				}
			}
			if (map.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));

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
//							System.out.println("mobileno: " + mobileno);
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
//				System.out.println("CHECK MOBILE NUMBER IS NOT EXIST ");
//				System.out.println("CHECK MANDATORY FIELDS ARE AVAILABLE ");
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
//				System.out.println("final************");
			} catch (Exception e) {
				result = e.getMessage();
				System.err.println("Exception in row processing: " + e.getMessage());
			}
		}

		if (subscriber_list.size() > 0) {
			result = insertBulkSubscriber(subscriber_list, opid, msoid, password);

		} else {
			result = "No Data Available";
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
				String casformid = c.generateCasformid();
				System.out.println("casformid:" + casformid);
				s.setCasformid(casformid);

			}
			int casformcount = subscribermstRepository.getCountByCasform(s.getCasformid());
			if (mcount != 1 && casformcount != 1 && ecount != 1) {

				// NEW

				String userid = c.generateUserid(s.getCustomername());
				String password = generatePassword();

				MsoMaster msoobj = c.getMsoMaster();
				HybridCheckResult results = c.checkhybridConfirmation(userid, s.getMobileno(), msoobj,
						"ROLE_SUBSCRIBER", 0l, false);

				boolean hybridcheck = false;
				if (results.hasError()) {
					// Handle error response
					ResponseEntity<?> error = results.getErrorResponse();
					System.out.println("Hybrid check failed with status: " + error.getStatusCode());
					System.out.println("Error body: " + error.getBody());
					Map<String, Object> smsbody = (Map<String, Object>) error.getBody();
					String responsemsg = smsbody.get("message").toString();
					System.out.println("responsemsg:" + responsemsg);
					// You can return this error if in a controller, or log/report it

					result = responsemsg;
					// You can return this error if in a controller, or log/report it
				} else {
					// Handle success (true/false)
					if (results.getSuccess()) {
						hybridcheck = true;
						System.out.println("Hybrid check passed");
					} else {
						result = "Hybrid check failed (but not due to HTTP error)";
						System.out.println("Hybrid check failed (but not due to HTTP error)");
					}
				}

				System.out.println("hybridcheck:" + hybridcheck);

if (hybridcheck) {
	if (ecount != 1 && mcount != 1 && addressproof != 1 && idproof != 1 && casformcount != 1) {
		Operator op = operatorRepository.getOperatorByOperatorId(s.getOperatorid());

		boolean isiptv=msoobj.isIsiptvsms();
		if(isiptv) {
			result= createSubscriberIPTVBulk(s);
		}else {
			result=createSubscriberSMSBulk(s,msoobj);
		}

	} else {
		result="Please check your input";
	}

} else {	
			result=result;
}
			

			} else {

				if (mcount == 1) {
					result = "Mobiel No Already Exists";
				} else if (casformcount == 1) {
					result = "Casformid Already Exists";
				} else {
					result = "Email Already Exists";
				}

			}

			BulkServiceHistory bsh = new BulkServiceHistory(s.getCustomername(), s.getMobileno(), is.bulkSubInsert,
					Dateformat.getcurrentdatetime(), result);
			bulkserhisRepository.save(bsh);

		}
		// check count for file data insertion
		int newcount = c.getMaxSubId();
		System.out.println("opid****:" + opid + "newcount:" + newcount);
		result = newcount > maxcount ? "File is Uploaded Successfully" : result;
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
	public ResponseEntity<?> getActiveCasList(String role) {
		Map<String, Integer> responseMap = new LinkedHashMap<>();
		try {
			boolean isreception = role.equals(pt.reception);

			List<CasMaster> list = casmasterRepository.findallisactive();

			if (list.size() > 0) {
				for (CasMaster c : list) {
//					if(isreception)
//					{
//						responseMap.put("FCAS" + "(" +8 + ")", 8);
//					}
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
	public ResponseEntity<?> getSmartcardListBySubId(int subid, String role) {
		List<SmartcardDTO> list = new ArrayList<>();
		try {
			if (subid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Given subscriber is not found"));

			}
			int useragent = c.getUseragentByRole(role);
			list = c.getSmartcardListBySubid(subid, useragent, 0l);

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
	public ResponseEntity<?> getSearchDetails(String searchname, String role, String username) {

		if (searchname == null || searchname.trim().isEmpty()) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new MessageResponse("Invalid input: searchname is required"));
		}

		List<SubscriberAccountsDTO> list;
		boolean isReception = role.equals(pt.reception);

		boolean isoperator = role.equals(is.operator);

		boolean issublco = role.equals(is.sublco);
		boolean issubscriber = role.equals(is.subscriber);
		boolean isservice = role.equalsIgnoreCase("ROLE_CUSSERVICE");
		try {

			System.out.println("searchname:" + searchname);
			if (isReception || isservice) {
				list = subscriberaccountsRepository.getSearchDetailsForReception1("%" + searchname + "%");
				if (list.isEmpty()) {
					list = subscriberaccountsRepository.getSearchDetailsForReception("%" + searchname + "%");// showing
																												// all
																												// data
																												// fcas
																												// data

				}
			} else {
				list = subscriberaccountsRepository.getSearchDetailsForAll1("%" + searchname + "%");
				if (list.isEmpty()) {
					list = subscriberaccountsRepository.getSearchDetailsForAll("%" + searchname + "%");// not showing
				}
			}

			// check given user is operator or not
			if (isoperator) {

				Operator opdisop = operatorRepository.getOperatorByUserid(username);
				int operatorid = opdisop != null ? opdisop.getOperatorid() : 0;
				boolean isdistributor = c.checkIsDistributor(opdisop.getOperatorid());
				String oplist = "";
				if (isdistributor) {
					oplist = opdisop.getLcolist() != null ? opdisop.getLcolist() : "0";
					oplist = oplist != null && oplist.endsWith(",") ? oplist.substring(0, oplist.length() - 1) : oplist;
					oplist = oplist + "," + operatorid;
				}
				String operatorIds = isdistributor ? oplist : String.valueOf(operatorid);

				final String finalOperatorIds = operatorIds;// not modifying after
				list = fetchWithFallback(
						() -> subscriberaccountsRepository.getSearchDetailsForOperatorDis("%" + searchname + "%",
								finalOperatorIds),
						() -> subscriberaccountsRepository.getSearchDetailsForAllOperatorDis("%" + searchname + "%",
								finalOperatorIds));

			}

			// check given user is sublco

			if (issublco) {
				RetailerMaster rm = retailmasterRepository.getRetailerByUsername(username);
				if (rm == null) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Given Retailer Not Found!"));
				}
				String arealist = rm.getAreaId();

				if (arealist != null && arealist.contains("-1")) {
					if (rm.getOperatorId() != null) {
						arealist = areamstRepository.getAreaIdByOperatorId(rm.getOperatorId());
					}
				}

				System.out.println("arealist:" + arealist);
				arealist = arealist != null ? arealist : "0";
				arealist = arealist.endsWith(",") ? arealist.substring(0, arealist.length() - 1) : arealist;
				List<Integer> intarealist = Arrays.stream(arealist.split(",")).map(str -> Integer.parseInt(str))
						.collect(Collectors.toList());
				System.out.println("arealist:" + arealist);
				list = fetchWithFallback(
						() -> subscriberaccountsRepository.getSearchDetailsForSublco("%" + searchname + "%",
								rm.getOperatorId(), intarealist),
						() -> subscriberaccountsRepository.getSearchDetailsForAllSublco("%" + searchname + "%",
								rm.getOperatorId(), intarealist));
			}

			if (issubscriber) {
				SubscriberMst sub = subscribermstRepository.getSubscriberByUsername(username);

				if (sub == null) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Given Subscriber Not Found!"));
				}

				list = fetchWithFallback(
						() -> subscriberaccountsRepository.getSearchDetailsForSubscriber("%" + searchname + "%",
								sub.getOperatorid(), sub.getId()),
						() -> subscriberaccountsRepository.getSearchDetailsForAllSubscriber("%" + searchname + "%",
								sub.getOperatorid(), sub.getId()));

			}

			if (list.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content found"));
			}

			Map<String, String> responseMap = new HashMap<>();
			for (SubscriberAccountsDTO sub : list) {
				String key = String.format("%s**%s**%s**%s**%s**%s", sub.getSmartcard(), sub.getBoxid(),
						sub.getCusname(), sub.getMobile(), sub.getCasformid(), sub.getHybridid());
				String value = String.format("%s**%s", sub.getSmartcard(), sub.getBoxid());
				responseMap.put(key, value);
			}

			return ResponseEntity.ok(responseMap);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	private List<SubscriberAccountsDTO> fetchWithFallback(Supplier<List<SubscriberAccountsDTO>> primary,
			Supplier<List<SubscriberAccountsDTO>> fallback) {
		List<SubscriberAccountsDTO> result = primary.get();
		return result.isEmpty() ? fallback.get() : result;
	}

	@Override
	public ResponseEntity<?> getQuickOperationDetailsBySearchName(String searchname, String role, String username) {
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
			String hid = (searchdetail.length > 2) ? searchdetail[2] : "0"; // default or empty

			Long hybridid = 0L;
			try {
				hybridid = (hid != null && !hid.isEmpty()) ? Long.parseLong(hid) : 0L;
			} catch (NumberFormatException e) {
				return ResponseEntity.badRequest().body(new MessageResponse("Invalid hybrid id format"));
			}
			int subid = 0;
			System.out.println("smartcard" + smartcard + "boxid" + boxid + "hid:" + hybridid);
			if ((smartcard.equalsIgnoreCase("null") || smartcard.equalsIgnoreCase(null) || smartcard == null)
					&& hybridid == 0) {
//				System.out.println("11111111111111111");
				subid = c.getSubIdByBoxid(boxid);
				System.out.println("sub--" + subid);
				responseMap = showQuieckoperationdetails(boxid, subid, role, username);

			} else if ((hybridid != 0) && (smartcard == null || smartcard.equalsIgnoreCase("null"))
					&& (boxid == null || boxid.equalsIgnoreCase("null"))) {
				SubscriberMst s = subscribermstRepository.getSubscriberByHybridid(hybridid);

				if (s == null) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Given Subscriber Not Found"));
				}

				responseMap = c.getNewstatusDetailsbyHybridid(hybridid, s.getId(), role, 1);
			}

			else {
				subid = c.getSubIdBySmartcard(smartcard);
				responseMap = showQuieckoperationdetails(smartcard, subid, role, username);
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

	private Map<String, Object> showQuieckoperationdetails(String smartcard, int subid, String role, String username) {

		Map<String, Object> responseMap = new HashMap<>();

		try {
			// check the given input is smartcard or boxid,common name used smartcard
			int type = 0;
			int scount = c.getCountBySmartcard(smartcard);
			int bcount = c.getCountByBoxId(smartcard);
			if (scount == 1) {
				type = 1;

			} else if (bcount == 1) {
				type = 2;
			}

			if (type == 2) {
				if (!subscriberaccountsRepository.checkIsblockBoxId(smartcard)) {
					responseMap = ShowBoxDetails(smartcard, subid, role, username, 1);// 1 for web
				}

			} else {

				boolean isBlocked = subscriberaccountsRepository.checkIsblockSmartcard(smartcard);
				if (!isBlocked) {
					System.out.println("smartcard:" + smartcard);
					responseMap = ShowSmartcardDetails(smartcard, subid, role, username);
				} else {
					responseMap = ShowBlockSmartcardDetails(smartcard, subid, role, 1);// 1 for web
				}

			}

		} catch (Exception e) {
			System.out.println("Exception in get show quick operation in subsciber service impl" + e.getMessage());
		}
		return responseMap;

	}

	private void handleEmiStatus(String smartcard) {
		String expiryDate = c.getExpiryByRechargeLogSmartcard(smartcard);
		java.util.Date currentDate = new java.util.Date();
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		String check_date = dateFormat.format(currentDate);

		int status = c.getStatusBySmartcard(smartcard);
		if (status == 0) {
			c.updateEmiStatus(smartcard, is.true_isactive); // active EMI
		} else {
			if (expiryDate != null && !expiryDate.equals("")) {
				if (expiryDate.compareTo(check_date) > 0) {
					c.updateEmiStatus(smartcard, is.true_isactive); // active EMI
				}
			} else {
				c.updateEmiStatus(smartcard, is.false_isactive); // inactive EMI
			}
		}
	}

	private SmartcardDetails buildSmartcardDetails(String smartcard, int subid, int userAgent,
			SubscriberAccounts subdetails) {
		SmartcardDetails smartDet = new SmartcardDetails();
		smartcardRecharge smartInfo = c.getSmartcardInfo(smartcard, userAgent); // Avoid repeated calls
		smartDet.setNewpackageid(smartInfo.getNewBase());

		return smartDet;
	}

	private List<PackageMasterDTO> getmanagepacklist(int base, String smartcard, int useragent) {
		List<PackageMasterDTO> managepacklist_notexp = new ArrayList<>();
		String productlist = "0";
		if (base == 0) {

			productlist = c.GetCardoldChannellist(smartcard);
		} else {

			productlist = c.GetCardCurrentChannellist(smartcard, useragent);

		}
		int days = c.getRemainingCardDays(smartcard);

		managepacklist_notexp = c.getProductSubscriptionDetails(productlist, days);
		return managepacklist_notexp;
	}

	private MessageHistory getmessage(String smartcard) {
		MessageHistory msg = new MessageHistory();
		msg = c.getLastForceMessageBySmartcard(smartcard);
		return msg;
	}

	private QuickOperationDetails buildQuickOperationDetails(String smartcard, SubscriberAccounts subdetails,
			List<SmartcardDTO> smartcardList, List<String> pairSmartcardList, List<String> pairBoxIdList, int userAgent,
			int subid, String username) throws java.text.ParseException {
		QuickOperationDetails qc = new QuickOperationDetails();
		SubscriberMst sub = c.getSubscriberMstDetailsbySubId(subid);
		SubscriberAccounts dummydetails = c.getDummyareaDetailsBySmartcard(smartcard);
		boolean issuspend = c.getOperatorSuspend(sub.getOperatorid());
		String smarts = subdetails.getSmartcard();
		if (smarts.contains("null")) {
			qc.setSmartcard("No Smartcard");
		} else {
			qc.setSmartcard(smartcard);
		}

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
		double opbalance = 0;
		if (userAgent == 4) {
			RetailerMaster rm = retailmasterRepository.getRetailerByUsername(username);
			if (rm == null) {
				return null;
			}
			opbalance = c.getSublcoBalance(rm.getRetailerId());
		} else {
			opbalance = c.getOperatorBalance(sub.getOperatorid());
		}

		qc.setOpbalance(opbalance);

		qc.setAddressproofname(sub.getProoftypename());
		qc.setIdproofname(sub.getAddresstypename());
		qc.setHybridid(sub.getHybridid());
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
		qc.setIssuspend(issuspend);

		smartcardRecharge smartInfo = c.getSmartcardInfo(smartcard, userAgent);
		if (smartInfo.getNewBase() == null || smartInfo.getNewExpiryDate() == null) {
			smartInfo.setNewBase(0);
			smartInfo.setNewExpiryDate(Dateformat.getCurrentDatetime());
		}

		int base = smartInfo.getNewBase();

		PackageMaster pack = c.getPackageMasterByBase(base);
		if (pack != null) {
			qc.setPackageid(pack.getId());
			qc.setSmartpackagename(pack.getProductname());

		} else {
			qc.setPackageid(0);
			qc.setSmartpackagename("0");
		}

		int noOfDays = 0;
		PackageDate packDateObj = c.getSmartcardPackData(smartcard);

		if (packDateObj != null) {
			noOfDays = Dateformat.get_No_Of_Days(packDateObj.getExpirydate(), Dateformat.getTodayDate());
			qc.setNoofdays(noOfDays);
			qc.setMonthupstr(Dateformat.getmonth1(packDateObj.getMonthup()));
			qc.setMonthexpstr(Dateformat.getmonth1(packDateObj.getMonthexp()));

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
		PackageMaster packObj = new PackageMaster();
		packObj.setId(base);

		int castype = subdetails.getCastype();
		boolean castypedis = false;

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

		boolean baseplan = false;
		double sum_lco_amount = 0.00;
		if (base == 0) {
			baseplan = false;

		} else {
			baseplan = true;

		}
		boolean expired = !c.is_not_expired(smartInfo.getNewExpiryDate());
		sum_lco_amount = !expired ? Double.valueOf(df2.format(sum_lco_amount)) : sum_lco_amount;
		baseplan = !expired ? false : true;

		qc.setBaseplan(baseplan);
		qc.setSumlcoamount(sum_lco_amount);
		qc.setPackage_status(expired ? "Expired" : "Not Expired");

//		String product_list = c.getAvailableProductByTypeOperatorid(pt.addontype, sub.getOperatorid());

//		List<PackageMaster> addonlist = packagemasterRepository.getallAddonPackageUI(castype, smartcard, base,
//				product_list, pt.basetype, pt.basetype);

		Integer totaladdon = packagemasterRepository.getTotalAddon(smartcard);

		Integer acount = packagemasterRepository.getNotExpiryAddonCount(smartcard);
		Integer dcount = packagemasterRepository.getExpiryAddonCount(smartcard);

		qc.setTcount(totaladdon != null ? totaladdon : 0);// addon total count
		qc.setAcount(acount != null ? acount : 0);// addon active count
		qc.setDcount(dcount != null ? dcount : 0);// addon deactive count
		Integer totalalacarte = packagemasterRepository.getTotalAlacartes(smartcard);
		System.out.println("alacartelist size:" + totalalacarte);

		qc.setTotalchannels(totalalacarte != null ? totalalacarte : 0);// alacarte total channels
		Integer alAcount = packagemasterRepository.getTotalAlacarteNotExpiry(smartcard, castype);
		System.out.println("notexpiryalacartecount:" + alAcount);
		Integer alDcount = packagemasterRepository.getTotalAlacarteExpiry(smartcard, castype);
		qc.setAchannels(alAcount != null ? alAcount : 0); // alacartye expiry channels
		qc.setDchannels(alDcount != null ? alDcount : 0);// alacarte not expiry paychannels
		qc.setActivationdate(subdetails.getActivationdate());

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
		SmartcardPackage sp = c.getSmartcardPackage(smartcard);
		if (sp != null) {
			qc.setIsrecuring(sp.isIsrecuring());
		} else {
			qc.setIsrecuring(is.false_isactive);
		}

		qc.setCardbalance(c.getcardbalance(smartcard, userAgent));

		Integer bulkstatus = c.getBulkStatus(sub.getOperatorid());
		System.out.println("bulkstatus****:" + bulkstatus);
		if (bulkstatus == 1) {
			qc.setStatusSus(is.true_isactive);
		} else {
			qc.setStatusSus(is.false_isactive);
		}
		qc.setShowPairUnpair(is.false_isactive);
		String boxid = subscriberaccountsRepository.getBySmartcard(smartcard).getBoxid();

		int smartcount = c.getCountBySmartcard(smartcard);
		int boxcount = c.getCountByBoxId(boxid);

		if (smartcount == 1 && boxcount == 1) {
			qc.setShowPairUnpair(is.true_isactive);
			System.out.println("showunpairstatus;" + qc.getShowPairUnpair());
			qc.setFirstTimeActivationDisable(1);
		}

		qc.setSuspendstatus(subdetails.getSuspendstate());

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

		if (subdetails.getStatus() != 0) {
			SubscriberAccounts sa = subscriberaccountsRepository.getBySubAccountsSmartcard(smartcard);
			String oldexpirydate = "";
			if (sa.getSuspendstatus()) {
				smartcardRecharge sr = smartcardrechargeRepository.getBySmartcardLastRecord(smartcard);
				oldexpirydate = sr != null ? sr.getOldExpiryDate() : "";
			} else {
				oldexpirydate = "";
			}

			qc.setOldexpirydate(oldexpirydate);
		} else {
			qc.setOldexpirydate("");
		}

		qc.setSmartcardlist(pairSmartcardList);
		qc.setBoxidlist(pairBoxIdList);

		return qc;
	}

///new
	private void setAddonAndAlacarteDetails(QuickOperationDetails qc, String smartcard, SubscriberAccounts subdetails) {
		// Use a single method to fetch all addon and alacarte counts in one go
		AddonAlacarteCountDetails astats = packagemasterRepository.getAddoncount(smartcard);
		AddonAlacarteCountDetails alstats = packagemasterRepository.getAlacartecount(smartcard,
				subdetails.getCastype());
		qc.setTcount(astats.getTcount());
		qc.setAcount(astats.getNotexpirycount());
		qc.setDcount(astats.getExpirycount());
		qc.setTotalchannels(alstats.getTcount());
		qc.setAchannels(alstats.getNotexpirycount());
		qc.setDchannels(alstats.getExpirycount());
	}

	private void setPackageDetails(QuickOperationDetails qc, PackageMaster pack, smartcardRecharge smartInfo,
			SubscriberAccounts subdetails, String smartcard, int userAgent) throws java.text.ParseException {

		if (pack != null) {
			qc.setPackageid(pack.getId());
			qc.setSmartpackagename(pack.getProductname());
		} else {
			qc.setPackageid(0);
			qc.setSmartpackagename("0");
		}
		int noOfDays = 0;
		PackageDate packDateObj = c.getSmartcardPackData(smartcard);
		if (packDateObj != null) {
			noOfDays = Dateformat.get_No_Of_Days(packDateObj.getExpirydate(), Dateformat.getTodayDate());
			qc.setNoofdays(noOfDays);
			qc.setMonthupstr(Dateformat.getmonth1(packDateObj.getMonthup()));
			qc.setMonthexpstr(Dateformat.getmonth1(packDateObj.getMonthexp()));
			qc.setPackageupdateddate(packDateObj.getLogdate());
			qc.setDayup(packDateObj.getDayup());
			qc.setYearup(packDateObj.getYearup());
			qc.setDayexp(packDateObj.getDayexp());
			qc.setYearexp(packDateObj.getYearexp());
		} else {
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
	}

	private void setSubscriberDetails(QuickOperationDetails qc, SubscriberMst sub, SubscriberAccounts subdetails,
			String smartcard, boolean issuspend) {
		SubscriberAccounts smarts = c.getSubAccountsDetailsBySmartcard(smartcard);
		if (smarts.getSmartcard().contains("null")) {
			qc.setSmartcard("No Smartcard");
		} else {
			qc.setSmartcard(smartcard);
		}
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
		qc.setOperatorcontact(c.getOperator(sub.getOperatorid()).getContactnumber1());
		qc.setIssuspend(issuspend);
		qc.setCastype(subdetails.getCastype());
		qc.setSubid(sub.getId());
		qc.setAddressproofname(sub.getProoftypename());
		qc.setIdproofname(sub.getAddresstypename());
		qc.setHybridid(sub.getHybridid());
		qc.setInstalladdress(sub.getInstalladdress());

	}

	private double getOperatorBalance(int userAgent, String username, SubscriberMst sub) {
		double opbalance = 0;
		if (userAgent == 4) {
			RetailerMaster rm = retailmasterRepository.getRetailerByUsername(username);
			if (rm != null) {
				opbalance = c.getSublcoBalance(rm.getRetailerId());
			}
		} else {
			opbalance = c.getOperatorBalance(sub.getOperatorid());
		}
		return opbalance;
	}

	private void setDummyAreaDetails(QuickOperationDetails qc, SubscriberAccounts dummydetails) {
		if (dummydetails != null) {
			qc.setIscollected(dummydetails.isIscollected());
			qc.setDummyarea(dummydetails.getDummyarea());
			qc.setCustomerno(dummydetails.getCustomerno());
		} else {
			qc.setIscollected(false);
			qc.setDummyarea(0);
			qc.setCustomerno(0);
		}
	}

	private smartcardRecharge getSmartcardRechargeDetails(String smartcard, int userAgent) {
		smartcardRecharge smartInfo = c.getSmartcardInfo(smartcard, userAgent);
		if (smartInfo.getNewBase() == null || smartInfo.getNewExpiryDate() == null) {
			smartInfo.setNewBase(0);
			smartInfo.setNewExpiryDate(Dateformat.getCurrentDatetime());
		}
		return smartInfo;
	}

	private void setPvrInfo(QuickOperationDetails qc, String smartcard, SubscriberAccounts subdetails) {

		boolean pvrinfo = c.getPvrStatus(smartcard);
		String pvrdisplay = "Disable";
		subdetails.setPvrstatus(pvrinfo);
		pvrdisplay = pvrinfo ? "Enable" : "Disable";
		qc.setPvrdisplay(pvrdisplay);
		qc.setPvrsupport(subdetails.isPvrstatus());

		qc.setPinnumber(subdetails.getPin());
		qc.setStatusdisplay(subdetails.getStatusdisplay());
		qc.setBoxstatus(subdetails.getIsblockbox());
	}

	private void setBasePlanAndExpiry(QuickOperationDetails qc, smartcardRecharge smartInfo,
			SubscriberAccounts subdetails) {
		boolean expired = !c.is_not_expired(smartInfo.getNewExpiryDate());
		boolean baseplan = expired ? false : (smartInfo.getNewBase() == 0 ? false : true);
		double sum_lco_amount = 0.00;
		sum_lco_amount = !expired ? Double.valueOf(df2.format(sum_lco_amount))
				: Double.valueOf(df2.format(sum_lco_amount));
		qc.setBaseplan(baseplan);
		qc.setSumlcoamount(sum_lco_amount);
		qc.setPackage_status(expired ? "Expired" : "Not Expired");
		qc.setActivationdate(subdetails.getActivationdate());
		if (subdetails.getStatus() == 0) {
			qc.setExpirydate("");
		} else {
			qc.setExpirydate(smartInfo.getNewExpiryDate());
		}

	}

	// Helper method to set pairing information
	private void setPairingInfo(QuickOperationDetails qc, String smartcard, List<String> pairSmartcardList,
			List<String> pairBoxIdList, int useragent, int opid, SubscriberAccounts subdetails) {

		SmartcardPackage sp = c.getSmartcardPackage(smartcard);
		int castype = subdetails.getCastype();
		if (sp != null) {
			qc.setIsrecuring(sp.isIsrecuring());
			qc.setIsrecuring(is.false_isactive);
		}
		boolean castypedis = false;
		qc.setCardbalance(c.getcardbalance(smartcard, useragent));
		Integer bulkstatus = c.getBulkStatus(opid);
		System.out.println("bulkstatus****:" + bulkstatus);
		if (bulkstatus == 1) {
			qc.setStatusSus(is.true_isactive);
		} else {
			qc.setStatusSus(is.false_isactive);
		}
		qc.setShowPairUnpair(is.false_isactive);
		String boxid = subscriberaccountsRepository.getBySmartcard(smartcard).getBoxid();

		int smartcount = c.getCountBySmartcard(smartcard);
		int boxcount = c.getCountByBoxId(boxid);

		if (smartcount == 1 && boxcount == 1) {
			qc.setShowPairUnpair(is.true_isactive);
			System.out.println("showunpairstatus;" + qc.getShowPairUnpair());
			qc.setFirstTimeActivationDisable(1);
		}

		qc.setSuspendstatus(subdetails.getSuspendstate());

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

		if (subdetails.getStatus() != 0) {
			SubscriberAccounts sa = subscriberaccountsRepository.getBySubAccountsSmartcard(smartcard);
			String oldexpirydate = "";
			if (sa.getSuspendstatus()) {
				smartcardRecharge sr = smartcardrechargeRepository.getBySmartcardLastRecord(smartcard);
				oldexpirydate = sr != null ? sr.getOldExpiryDate() : "";
			} else {
				oldexpirydate = "";
			}

			qc.setOldexpirydate(oldexpirydate);
		} else {
			qc.setOldexpirydate("");
		}

		qc.setSmartcardlist(pairSmartcardList);
		qc.setBoxidlist(pairBoxIdList);
	}

	private Map<String, Object> ShowSmartcardDetails(String smartcard, int subid, String role, String username) {
		Map<String, Object> responseMap = new HashMap<>();

		try {
			int useragent = c.getUseragentByRole(role);
			System.out.println("smartcard search start:**********************" + subid);
			List<SmartcardDTO> smartcardList = c.getSmartcardListBySubid(subid, useragent, 0l);// 0l hybrid id 0 for web

			List<String> pairsmartcardlist = c.getPairdSmartcardOrBoxidlist(pt.unpairsmartcard);// type 1 is smartcard
																								// pair list

			List<String> pairboxidlist = c.getPairdSmartcardOrBoxidlist(pt.unpairboxid);// type 2 is boxid pair list

			boolean isEmi = smartcardalloctionRepository.checkEmibySmartcard(smartcard);

//			Byte isemiresult = smartcardalloctionRepository.checkEmibySmartcard1(smartcard);
//			boolean isEmi = (isemiresult != null && isemiresult == 1);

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

				smartcardRecharge sm = c.getSmartcardInfo(smartcard, userAgent);
				System.out.println("smartInfo**:" + sm);
				SmartcardPackage sp = c.getSmartcardPackage(smartcard);
				double sum_lco_amount = 0.00;
				PackageMaster packObj = new PackageMaster();
				// getting smartcard package information

//				System.out.println("packobje:" + packDateObj);
//				System.out.println("subid:" + packDateObj.getLogdate()+"updateddate:"+packDateObj.getUpdateddate());

				smartcardRecharge smartInfo = c.getSmartcardInfo(smartcard, userAgent);
				SubscriberMst sub = c.getSubscriberMstDetailsbySubId(subid);
				System.out.println("sub:" + sub);
				String boxid = subscriberaccountsRepository.getBySmartcard(smartcard).getBoxid();

				int smartcount = c.getCountBySmartcard(smartcard);
				int boxcount = c.getCountByBoxId(boxid);
				boolean issuspend = c.getOperatorSuspend(sub.getOperatorid());

				System.out.println(
						"smartcount**********:" + smartcount + "boxcount:" + boxcount + "issuspend:" + issuspend);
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
				System.out.println("days:" + days);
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
//				System.out.println("testingquickoperation1****");
				qc.setCustomername(sub.getCustomername());
//				System.out.println("testingquickoperation2****");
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
//				System.out.println("testingquickoperation****");
				double opbalance = 0;
				if (userAgent == 4) {
					RetailerMaster rm = retailmasterRepository.getRetailerByUsername(username);
					if (rm == null) {
						return new HashMap<>();
					}
					opbalance = c.getSublcoBalance(rm.getRetailerId());
				} else {
					opbalance = c.getOperatorBalance(sub.getOperatorid());
				}

				qc.setOpbalance(opbalance);

				qc.setAddressproofname(sub.getProoftypename());
				qc.setIdproofname(sub.getAddresstypename());
				qc.setHybridid(sub.getHybridid());
//				System.out.println("testingquickoperation****1");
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
				qc.setIssuspend(issuspend);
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
				System.out.println("packdateobj*****" + packDateObj);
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
//					System.out.println("latupdatedelse********");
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
				qc.setAndroidid(subdetails.getAndroidid());		//subha update isiptv		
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
//				qc.setCardbalance(c.getcardbalance(smartcard, userAgent));
				if (sp != null) {
					qc.setIsrecuring(sp.isIsrecuring());
				} else {
					qc.setIsrecuring(is.false_isactive);
				}
				qc.setBaseplan(baseplan);
//				System.out.println("balancebefore");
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
				
				MsoMaster msoobj = c.getMsoMaster();

				boolean isiptv=msoobj.isIsiptvsms();

				if(isiptv) {
						qc.setShowPairUnpair(is.true_isactive);
						qc.setFirstTimeActivationDisable(1);
					}
				else {
					if (smartcount == 1 && boxcount == 1) {
						qc.setShowPairUnpair(is.true_isactive);
						System.out.println("showunpairstatus;" + qc.getShowPairUnpair());
						qc.setFirstTimeActivationDisable(1);
					}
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

				if (subdetails.getStatus() != 0) {
					SubscriberAccounts sa = subscriberaccountsRepository.getBySubAccountsSmartcard(smartcard);
					String oldexpirydate = "";
					if (sa.getSuspendstatus()) {
						smartcardRecharge sr = smartcardrechargeRepository.getBySmartcardLastRecord(smartcard);
						oldexpirydate = sr != null ? sr.getOldExpiryDate() : "";
					} else {
						oldexpirydate = "";
					}

					qc.setOldexpirydate(oldexpirydate);
				} else {
					qc.setOldexpirydate("");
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

//	private Map<String, Object> ShowSmartcardDetails(String smartcard, int subid, String role, String username) {
//		Map<String, Object> responseMap = new HashMap<>();
//
//		try {
//			int useragent = c.getUseragentByRole(role);
//			System.out.println("smartcard search start:**********************" + subid);
//			List<SmartcardDTO> smartcardList = c.getSmartcardListBySubid(subid, useragent);
//			List<String> pairsmartcardlist = c.getPairdSmartcardOrBoxidlist(pt.unpairsmartcard);// type 1 is smartcard
//			List<String> pairboxidlist = c.getPairdSmartcardOrBoxidlist(pt.unpairboxid);// type 2 is boxid pair list
//
//			boolean isEmi = smartcardalloctionRepository.checkEmibySmartcard(smartcard);
//
//			SubscriberAccounts subdetails = c.getSubAccountsDetailsBySmartcard(smartcard);
//			smartcardRecharge smartInfos = c.getSmartcardInfo(smartcard, useragent); // for card insert for first time
//			QuickOperationDetails qc = new QuickOperationDetails();
//			if (subdetails == null) {
//
//				responseMap.put("subscriberdetails", "");
//				responseMap.put("managepacklist_notexp", "");
//				responseMap.put("smartcardlist", "");
//				responseMap.put("pairedsmartcard", "");
//				responseMap.put("pairedboxid", "");
//				responseMap.put("message", "");
//				responseMap.put("cancelproduct", "");
//				return responseMap;
//			}
//
//			System.out.println("status:" + subdetails.getStatus());
//			System.out.println("smartcardlistsize:" + smartcardList.size());
//
//			if (isEmi) {
//				handleEmiStatus(smartcard); // Extracted EMI status handling into a helper method
//			}
//
//			SmartcardDetails smartDet = buildSmartcardDetails(smartcard, subid, useragent, subdetails);
//			List<SmartcardPackage> cancel_product = new ArrayList<>();
//
//			SubscriberMst sub = c.getSubscriberMstDetailsbySubId(subid);
//			SubscriberAccounts dummydetails = c.getDummyareaDetailsBySmartcard(smartcard);
//			boolean issuspend = c.getOperatorSuspend(sub.getOperatorid());
//
//			setSubscriberDetails(qc, sub, subdetails, smartcard, issuspend);
//			double opbalance = getOperatorBalance(useragent, username, sub);
//			qc.setOpbalance(opbalance);
//			setDummyAreaDetails(qc, dummydetails);
//
//			smartcardRecharge smartInfo = getSmartcardRechargeDetails(smartcard, useragent);
//			PackageMaster pack = c.getPackageMasterByBase(smartInfo.getNewBase());
//			setPackageDetails(qc, pack, smartInfo, subdetails, smartcard, useragent);
//
//			setAddonAndAlacarteDetails(qc, smartcard, subdetails);
//			setPvrInfo(qc, smartcard, subdetails);
//			setBasePlanAndExpiry(qc, smartInfo, subdetails);
//
//			// Set Pairing info and bulk status
//			setPairingInfo(qc, smartcard, pairsmartcardlist, pairboxidlist, useragent, sub.getOperatorid(), subdetails);
//
//			List<PackageMasterDTO> managepacklist_notexp = getmanagepacklist(smartInfo.getNewBase(), smartcard,
//					useragent);
//			MessageHistory msg = getmessage(smartcard);
//
//			responseMap.put("subscriberdetails", qc);
//			responseMap.put("managepacklist_notexp", managepacklist_notexp);
//			responseMap.put("smartcardlist", smartcardList);
//			responseMap.put("pairedsmartcard", pairsmartcardlist);
//			responseMap.put("pairedboxid", pairboxidlist);
//			responseMap.put("message", msg);
//			responseMap.put("cancelproduct", cancel_product);
//
//		} catch (Exception e) {
//			System.out.println(
//					"Exception in get quick opertion smartcard details in subsciber service impl:" + e.getMessage());
//		}
//		return responseMap;
//	}

	private Map<String, Object> ShowBoxDetails(String boxid, int subid, String role, String username, int uitype) {
		Map<String, Object> responseMap = new HashMap<>();
		try {
			int useragent = c.getUseragentByRole(role);
			System.out.println("searchstartbasedonboxid:*************" + boxid);
			List<SmartcardDTO> smartList = new ArrayList<>();
			if (uitype == 1) {
				smartList = c.getSmartcardListBySubid(subid, useragent, 0l);// web 0l hybrid is 0

			}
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
			boolean issuspend = c.getOperatorSuspend(sub.getOperatorid());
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
//			System.out.println("testingbox****:");
			if (smarts == null || smarts.equals("null")) {
				System.out.println("smartcardnull****:");
				qc.setSmartcard("No Smartcard");
			} else {
				qc.setSmartcard(subdetails.getSmartcard());
			}
//subscriber details
			qc.setCustomername(sub.getCustomername());
//			System.out.println("testingquickoperation2****");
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
//			System.out.println("testingquickoperation****");

			double opbalance = 0;
			if (useragent == 4) {
				RetailerMaster rm = retailmasterRepository.getRetailerByUsername(username);
				if (rm == null) {
					return new HashMap<>();
				}
				opbalance = c.getSublcoBalance(rm.getRetailerId());
			} else {
				opbalance = c.getOperatorBalance(sub.getOperatorid());
			}
			qc.setOpbalance(opbalance);
			qc.setAddressproofname(sub.getProoftypename());
			qc.setIdproofname(sub.getAddresstypename());
			qc.setIssuspend(issuspend);// operator suspend
//			System.out.println("testingquickoperation****1");
			qc.setInstalladdress(sub.getInstalladdress());

//			String product_list = c.getAvailableProductByTypeOperatorid(pt.addontype, sub.getOperatorid());
//			List<PackageMaster> addonlist = packagemasterRepository.getallAddonPackageUI(castype, subdetails.getSmartcard(), base,
//					product_list, pt.basetype, pt.basetype);
//
//			int acount = c.getAddonCountBySmartcardStatus(subdetails.getSmartcard(), pt.activestatus);// active count
//			int dcount = c.getAddonCountBySmartcardStatus(subdetails.getSmartcard(), pt.expirystatus);// deactive count

//			System.out.println("testingbox****1:");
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

	private Map<String, Object> ShowBlockSmartcardDetails(String smartcard, int subid, String role, int uitype) {
		Map<String, Object> responseMap = new HashMap<>();

		try {
			// Handle blocked smartcard scenario
			int useragent = c.getUseragentByRole(role);
			List<PackageMaster> addonpackagelist = new ArrayList<>();
			List<channel> alacartedetails = new ArrayList<>();
			List<channel> expiry_alacartedetils = new ArrayList<>();
			List<PackageMasterDTO> managepacklist_notexp = new ArrayList<>();
			List<String> pairsmartcardlist = new ArrayList<>();
			List<String> pairboxidlist = new ArrayList<>();
			MessageHistory msg = new MessageHistory();
			List<SmartcardDTO> smartcardList = new ArrayList<>();
			if (uitype == 1) {

				smartcardList = c.getSmartcardListBySubid(subid, useragent, 0l);// 0l for web hybridid 0
			}
			double sum_lco_amount = 0.00;
			List<SmartcardPackage> cancel_product = new ArrayList<>();

			int userAgent = c.getUseragentByRole(role);
			// getting smartcard recharge information
			smartcardRecharge smartInfo = c.getSmartcardInfo(smartcard, userAgent);

			QuickOperationDetails qc = new QuickOperationDetails();
			SubscriberAccounts subdetails = c.getSubAccountsDetailsBySmartcard(smartcard);
			SubscriberAccounts dummydetails = c.getDummyareaDetailsBySmartcard(smartcard);
			SubscriberMst sub = c.getSubscriberMstDetailsbySubId(subid);
			boolean issuspend = c.getOperatorSuspend(sub.getOperatorid());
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
			qc.setIssuspend(issuspend);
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
	public ResponseEntity<?> getQuickOperationDetailsBySmartcard(String smartcard, String role, String username) {
		Map<String, Object> responseMap = new HashMap<>();
		try {
			SubscriberAccounts subdetails = subscriberaccountsRepository.getBySmartcard(smartcard);

			if (subdetails != null) {

				System.out.println("subidinquickoperationdetailsbysmartcard:" + subdetails.getSubid());

				responseMap = showQuieckoperationdetails(smartcard, subdetails.getSubid(), role, username);
				return ResponseEntity.ok(responseMap);

			} else {

				subdetails = subscriberaccountsRepository.getByBoxid(smartcard);

				if (subdetails != null) {
					responseMap = showQuieckoperationdetails(smartcard, subdetails.getSubid(), role, username);
					return ResponseEntity.ok(responseMap);
				} else {

					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Given smartcard is not available"));
				}
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));

		}
	}

	@Override
	public ResponseEntity<?> getNewSubscriberDetails(int subid, String role) {
		Map<String, Object> responseMap = new HashMap<>();
		try {
			if (subid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Given subscriber is not found"));
			}
			int useragent = c.getUseragentByRole(role);
			SubscriberMst subdetails = subscribermstRepository.getSubscriberDetails(subid);
			String opcontact = c.getOperator(subdetails.getOperatorid()).getContactnumber1();
			subdetails.setOperatorcontact(opcontact);

			List<SmartcardDTO> list = c.getSmartcardListBySubid(subid, useragent, 0l);// 0l hybrid id 0 for web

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
					|| subreq.getAddressprooftypeid() == 0 || subreq.getAreaid() == 0 || subreq.getStreetid() == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

			// Retrieve the subscriber by ID
			SubscriberMst sub = subscribermstRepository.findById(subreq.getId())
					.orElseThrow(() -> new RuntimeException("Subscriber not found"));

			MsoMaster msoobj = c.getMsoMaster();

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

				String casform = c.generateCasformid();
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

			//
			String areaname = areamstRepository.getAreanameByid(subreq.getAreaid());
			boolean hybridcheck = false;
			String res = "";
			if (sub.getCustomername() != subreq.getCustomername() || sub.getMobileno() != subreq.getMobileno()
					|| sub.getAreaname() != areaname) {
				HybridCheckResult result = c.checkhybridConfirmation(sub.getUsername(), subreq.getMobileno(), msoobj,
						"ROLE_SUBSCRIBER", sub.getHybridid(), subreq.isIshybrid());

				if (result.hasError()) {
					// Handle error response
					ResponseEntity<?> error = result.getErrorResponse();
					System.out.println("Hybrid check failed with status: " + error.getStatusCode());
					System.out.println("Error body: " + error.getBody());
					res = error.getBody().toString();

					Map<String, Object> smsbody = (Map<String, Object>) error.getBody();
					String responsemsg = smsbody.get("message").toString();
					System.out.println("responsemsg:" + responsemsg);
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
						return ResponseEntity.status(HttpStatus.BAD_REQUEST)
								.body(new MessageResponse("Hybrid check failed (but not due to HTTP error)"));
					}
				}

			}

			//

//			userRepository.findByUsername(sub.getUsername()).ifPresent(user -> {
//				System.out.println("useremailchange:**********");
//				user.setEmail(subreq.getEmail());
//				user.setUpdateddate(Dateformat.getcurrentdatetime());
//				userRepository.save(user);
//			});
			Optional<User> userOptional = userRepository.findByUsername(sub.getUsername());

			boolean isiptv=msoobj.isIsiptvsms();
			if (hybridcheck) {
				if(isiptv) {
					String result1=rdrmapi.SubscriberEditDetails(sub.getUsername(), subreq.getMobileno(),subreq.getEmail());

				}
				if (userOptional.isPresent()) {
					User user = userOptional.get();
//				System.out.println("useremailchange:**********");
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
				sub.setAreaid(subreq.getAreaid());
				sub.setStreetid(subreq.getStreetid()); // Save updated subscriber
				SubscriberMst updatedSub = subscribermstRepository.save(sub);
				if (updatedSub != null) {
					// need to call update hybrid api
					String aname = areamstRepository.getAreanameByid(updatedSub.getAreaid());
					boolean status = sub.isIsactive();
					if (updatedSub.getHybridid() != 0) {
						ResponseEntity<?> response = hybridClient.EditUser(subreq.getRole(), sub.getUsername(),
								updatedSub.getCustomername(), updatedSub.getMobileno(), updatedSub.getPassword(), aname,
								updatedSub.getHybridid(), status);
						System.out.println("response:" + response);
					}

					return ResponseEntity.status(HttpStatus.OK)
							.body(new MessageResponse("Subscriber personal information updated successfully"));
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Failed to update subscriber personal information"));
				}

			} else {
				if (res != null) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(res));
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Hybrid user not Found"));
				}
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

			String cas = (castype == 1 || castype == 8) ? "1,8" : String.valueOf(castype);
			List<SmartcardAllocationDTO> list = new ArrayList<>();

			list = smartcardalloctionRepository.getAllSmartcardByOperatorCasTypeIsNotAllocated1(operatorid, cas);
//			if (type == 1) {
//				list = smartcardalloctionRepository.getAllSmartcardByOperatorCasTypeIsNotAllocated1(operatorid, cas);
//
//			} else {
//				list = smartcardalloctionRepository.getAllBoxidByOperatorCasTypeIsNotAllocated(operatorid, cas);
//
//			}

			if (list.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No data available"));
			}

			for (SmartcardAllocationDTO s : list) {

				responseMap.put(s.getSmartcard(), s.getId());
//				if (type == 1 && s.getSmartcard() != null) {
//					responseMap.put(s.getSmartcard(), s.getId());
//				} else if (type != 1 && s.getBoxid() != null) {
//					responseMap.put(s.getBoxid(), s.getId());
//				}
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

	private boolean isMobile(String userAgent) {

		String ua = userAgent.toLowerCase();

		return ua.contains("mobi") || ua.contains("android") || ua.contains("iphone");
	}

	@Override
	public ResponseEntity<?> transferLcoToSubscriber(int operatorId, int areaId, int streetId, int subId,
			boolean withSubscription, String role, int retailerid, int type, String android_id, String device_id,
			int ui_type, String comment, String username, HttpServletRequest httprequest) {
		try {

			System.out.println("withSubscription:" + withSubscription);
			String loginAgent = httprequest.getHeader("User-Agent");
			System.out.println("loginAgent:" + loginAgent);
			System.out.println("ismobile:" + loginAgent);
			boolean ismobile = false;
			if (loginAgent != null && isMobile(loginAgent)) {
				ismobile = true;
				System.out.println("Accessed from mobile:");

			} else {
				ismobile = false;
				System.out.println("Accessed from web:");

			}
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

			if (ismobile) {
				// for mobile phone using the web url just show success message
				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Success"));
			}

			int oldOpId = subDetails.getOperatorid();
			Long oldophybrdid = operatorRepository.getHybrididByOpid(oldOpId);
			Long newophybrdid = operatorRepository.getHybrididByOpid(operatorId);
			System.out.println("oldopid:" + oldOpId + "oldhyrbidid:" + oldophybrdid + "newhybridid:" + newophybrdid);
			System.out.println("subdetails:" + subDetails);
			int userAgent = c.getUseragentByRole(role);
			List<Long> hybrduserids = new ArrayList<>();

// Get MSO master details
			MsoMaster msoMaster = c.getMsoMaster();
			if (msoMaster == null) {
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
						.body(new MessageResponse("MSO Master not found."));
			}
			String msoId = msoMaster.getMsoUserid();
			String password = msoMaster.getMsoMasterPassword();
			String remarks = "";
			if (ui_type == 1) {
				remarks = role + ":::" + httprequest.getRemoteAddr();
			} else {
				remarks = android_id + ":::" + device_id;
			}
			String areaname = areamstRepository.getAreanameByid(areaId);

			// Get smartcard list
			List<SubscriberAccounts> smartcardList = subscriberaccountsRepository.getallSmartcardBySubId(subId);
			if (!smartcardList.isEmpty()) {
				String result = "";
//				System.out.println("smartcardlistsizse********" + smartcardList.size());
				for (SubscriberAccounts s : smartcardList) {
//					int oldsubid = c.getSubscriberAccount(s.getSmartcard()).getSubid();

//					int oldsubid = c.getSubiforLcotransfer(s.getSmartcard());
					int oldsubid = subId;

					String smartcard = s.getSmartcard();
					String intendTo = is.intendto; // Ensure this is defined correctly

					if (!withSubscription) {
						type = 12;
					}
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
								remarks + is.lcotransfercancelremarks, retailerid, isEmi, comment,
								is.initial_integer_value, is.initial_value);
						if (result.contains("Success")) {
							result = "Ok";// for without subscription
						}

					} else {
						result = "Ok";
					}

					if (result.contains("Ok")) {
						System.out.println("changeapi:************" + oldsubid + "newsubid" + subId);
						Long subhybrdid = subscribermstRepository.getHybridIdBySubid(oldsubid);
						result = a.changeLco(smartcard, areaId, streetId, intendTo, operatorId, oldOpId, subId,
								oldsubid, userAgent, msoId, password, subinfo, is.false_isactive,
								username + ":lco transfer");// type
						// false
						// means
						// update subscriber
						// mst table for lco
						// transfer all
						// smartcard

						hybrduserids.add(subhybrdid);
					}
				}

				String hybrduser = hybrduserids.stream().map(String::valueOf).collect(Collectors.joining(","));
				System.out.println("hybrduser:" + hybrduser);
				if (result.contains("Success")) {
					if (msoMaster.isIshybridmso()) {

						if (oldophybrdid != 0) {

							hybridClient.TransferLco(role, username, newophybrdid, oldophybrdid, hybrduser, areaname);
						}

					}
					return ResponseEntity.status(HttpStatus.OK)
							.body(new MessageResponse("LCO transferred successfully."));
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Failed to transfer LCO: " + result));
				}
			} else {
				// Update subscriber and insert history
				Long subhybrdid = subscribermstRepository.getHybridIdBySubid(subId);
				hybrduserids.add(subhybrdid);
				String hybrduser = hybrduserids.stream().map(String::valueOf).collect(Collectors.joining(","));
				System.out.println("testing1" + "operatorid:" + operatorId + "areaid:" + areaId + "streetId" + streetId
						+ "subid:" + subId);
				SubscriberMst sub = subscribermstRepository.getSubscriberById(subId);
				c.updateSubMstChangeLco(operatorId, areaId, streetId, subId);
				System.out.println("testing2");
				c.insertOperatorUpdateHistory(is.lcotransfersmartcard, oldOpId, operatorId, subId, areaId, streetId,
						sub.getId(), username, sub.getAreaid(), sub.getStreetid());
//				System.out.println("testing3");

				if (c.updateSmartcardAllocationOpSub(is.lcotransfersmartcard, subId, operatorId, oldOpId)) {
					if (msoMaster.isIshybridmso()) {
						if (oldophybrdid != 0) {
							hybridClient.TransferLco(role, username, newophybrdid, oldophybrdid, hybrduser, areaname);
						}
					}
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

	public ResponseEntity<?> UpdateLoginDetails(int subid, boolean islock, String password, String username,
			String role) {
		try {
			if (subid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}
			SubscriberMst sub = subscribermstRepository.getSubscriberDetails(subid);
			MsoMaster msoobj = c.getMsoMaster();
			HybridCheckResult result = c.checkhybridConfirmation(sub.getUsername(), sub.getMobileno(), msoobj,
					"ROLE_SUBSCRIBER", sub.getHybridid(), false);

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
				// You can return this error if in a controller, or log/report it
			} else {
				// Handle success (true/false)
				if (result.getSuccess()) {
					hybridcheck = true;
					System.out.println("Hybrid check passed");
				} else {
					System.out.println("Hybrid check failed (but not due to HTTP error)");
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Hybrid check failed (but not due to HTTP error)"));
				}
			}
			System.out.println("hybridcheck:" + hybridcheck);

			if (hybridcheck) {
				boolean isiptv=msoobj.isIsiptvsms();
boolean ischeckiptvapi=true;
if(isiptv) {
	
	String result1=rdrmapi.SubscriberEdit(sub.getUsername(), password);
	if(result1.contains("Success")) {
		ischeckiptvapi=true;
	}else {
		ischeckiptvapi=false;
	}
}
if(ischeckiptvapi) {
			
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
					// need to call hybrid update api
					boolean results = false;
					if (msoobj.isIshybridmso()) {
						ResponseEntity<?> response = null;
						if (sub.getHybridid() != 0) {
							response = hybridClient.PasswordUpdate(role, username, sub.getHybridid(), password, false);
							System.out.println("response:" + response);
							results = response.getStatusCode() == HttpStatus.OK;
							System.out.println("hybridid:" + sub.getHybridid());
						}

					}

					return ResponseEntity.status(HttpStatus.OK)
							.body(new MessageResponse("Login details updated successfully"));

				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Login details updation Failed"));

				}
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Login details updation Failed"));

			}
				
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Hybrid user not Found"));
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
					responseMap.put(p.getProductname() + "(" + p.getPackageid() + ")", p.getPackageid());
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
			System.out.println("plan:" + plan + "packageid:" + packageid);
			if (packageid == 0 || plantype == 0 || plan == null || plan.isEmpty()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));

			}

			SubscriberAccounts subdetails = c.getSubAccountsDetailsBySmartcard(smartcard);

			String remarks = role + httprequest.getRemoteAddr();
			int userAgent = c.getUseragentByRole(role);
			int operatorid = c.getoperatorid(smartcard);
			double opbalance = 0;
			if (userAgent == 4) {
				RetailerMaster rm = retailmasterRepository.getByRetailerId(retailerid);
				if (rm == null) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Retailer Not Found"));
				}
				opbalance = c.getSublcoBalance(rm.getRetailerId());
			} else {
				opbalance = c.getOperatorBalance(operatorid);
			}

//			PackageMaster packObj = new PackageMaster();
//			packObj.setId(packageid);

			PackageMaster packm = packagemasterRepository.getByPackageId(packageid);
			Packages pk = packagesRepository.getByOrderid(packm.getReferenceid());
			subinfo = pm.getSubscriberInfoFirsttimeActivation(smartcard, role, retailerid, type,
					httprequest.getRemoteAddr(), remarks, plantype, plan, packageid);

			System.out.println("firsttimeactivationconfirmationexpirydate:" + subinfo.getExpiryDate() + "msoamount:"
					+ subinfo.getMsoAmount() + "subinfo:" + subinfo + "customeramount:"
					+ subinfo.getCustomerPayAmount());
			boolean isEmi = c.checkEmiStatus(smartcard);
			double Olddue_amount = c.getDueAmount(smartcard);
			// new
			if (userAgent == 4) {
				RetailerMaster rm = retailmasterRepository.getByRetailerId(retailerid);
				int opid = rm != null ? rm.getOperatorId() : 0;
				if (plantype == 1) {
					List<Double> discount_amounts = c.GET_DISCOUNT_DETAILS(opid, smartcard, String.valueOf(packageid),
							0, plantype, plan, retailerid, userAgent, 0);
					subinfo.setCustomerPayAmount(discount_amounts.get(1));
					subinfo.setWithoutBaseAmount(discount_amounts.get(3));
					subinfo.setSublcoAmount(discount_amounts.get(4));

				}
				int check_sublcorate = c.CheckSublcoDiscount(retailerid);

				double withoutbaseamt = subinfo.getWithoutBaseAmount();

				double sublco_rate = subinfo.getSublcoAmount();
				System.out.println("sublco rate in manage pack =======" + sublco_rate + "customeramount:"
						+ subinfo.getCustomerPayAmount());

				double total_cus_amt = 0;
				double cus_amt_sublco = sublco_rate + withoutbaseamt;
				System.out.println("isEmi:" + isEmi + "cus_amt_sublco:" + cus_amt_sublco);
				double emi_amt = 0;
				if (isEmi) {

					String EMIAmt = df3.format(c.getPerDayEMIAmt(smartcard) * subinfo.getDays());
					emi_amt = Double.valueOf(EMIAmt);

				}
				if (check_sublcorate == 0) {
					total_cus_amt = subinfo.getCustomerPayAmount();
					System.out.println("total_cus_amt:" + total_cus_amt);
					if (isEmi) {

						double cus_amount = 0;
						if (emi_amt <= Olddue_amount) {
							total_cus_amt = subinfo.getCustomerPayAmount() + emi_amt;
							cus_amount = subinfo.getCustomerPayAmount() + emi_amt;

						} else {
							total_cus_amt = subinfo.getCustomerPayAmount() + Olddue_amount;
							cus_amount = subinfo.getCustomerPayAmount() + Olddue_amount;
						}
						subinfo.setCustomerPayAmount(cus_amount);
//						subinfo.setMsoAmount(total_cus_amt);// for sublco
					}
					subinfo.setMsoAmount(total_cus_amt);// for sublco

				} else {
					total_cus_amt = cus_amt_sublco;
					System.out.println("total_cus_amt:" + total_cus_amt);
					double cus_amount = 0;
					if (isEmi) {

						if (emi_amt <= Olddue_amount) {
							total_cus_amt = cus_amt_sublco + emi_amt;
							cus_amount = subinfo.getCustomerPayAmount() + emi_amt;

						} else {
							total_cus_amt = cus_amt_sublco + Olddue_amount;
							cus_amount = subinfo.getCustomerPayAmount() + emi_amt;

						}
						subinfo.setCustomerPayAmount(cus_amount);
//						subinfo.setMsoAmount(total_cus_amt);// for sublco
					}

					subinfo.setMsoAmount(total_cus_amt);// for sublco

				}
				System.out.println("else msoamount:" + subinfo.getMsoAmount());
			}

			// end new

			else {
				double emi_amount = 0.0;

				if (plantype == 1) {

					int opid = c.getoperatorid(smartcard);
					int daysforplan = c.getPlanDays(Integer.parseInt(plan));

					int month = daysforplan / 30;
					double discount = c.getMsoDiscountByOperatorPackageidAndMonth(opid,
							String.valueOf(pk.getPackageid()), month, 1);
					System.out.println("discount:" + discount);
//					discount = discount / daysforplan;
					System.out.println("perday discount :" + discount);
					double msoamount = subinfo.getMsoAmount() - discount;
					subinfo.setMsoAmount(msoamount);
				}

				if (isEmi) {
					double emi_amt = 0;

					String EMIAmt = df3.format(c.getPerDayEMIAmt(smartcard) * subinfo.getDays());
					emi_amt = Double.valueOf(EMIAmt);
					emi_amount = subinfo.getMsoAmount() + emi_amt;
					subinfo.setMsoAmount(emi_amount);
				}

			}
			System.out.println("msoamount:" + subinfo.getMsoAmount());
			double dayperview = c.getPerdayCustomerAmount(String.valueOf(packageid));
			System.out.println("&&&&&&&&&&&msoamount" + subinfo.getMsoAmount() + "daypervierw" + dayperview);
//			boolean result = c.checkOperatorBalanceForUpdation(subinfo.getOpId(), subinfo.getMsoAmount());

			boolean result = c.checkUseragentBalance(userAgent, smartcard, String.valueOf(packageid), retailerid,
					subinfo);

			double minimamount = c.getmaster(subdetails.getCastype()).getMinimumRecharge().doubleValue();
			System.out.println("*******msoamount" + subinfo.getMsoAmount() + "daypervierw" + dayperview + "result:"
					+ result + "minimumrecharge:" + minimamount);
			System.out.println("billbalance" + subdetails.getBillbalance());
			subinfo.setBillbalance(subdetails.getBillbalance().doubleValue());
			subinfo.setOpbalance(opbalance);
			System.out.println("subinfo:" + subinfo);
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
			String comments, String android_id, String device_id, int ui_type, boolean iscollected,
			HttpServletRequest httprequest) {
		String result = "";
		try {

			String remarks = "";
			if (ui_type == 1) {
				remarks = role + ":::" + httprequest.getRemoteAddr() + ":::" + username;
			} else {
				remarks = android_id + ":::" + device_id;
			}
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
			sub.setRetailerid(retailerid);
			sub.setComments(comments);
			sub.setIscollected(iscollected);
			List<SubscriptionActivation> list = Collections.singletonList(sub);// this is common for bulk activation so
																				// format to list

			int useragent = c.getUseragentByRole(role);

			List<Integer> packlist = new ArrayList<>();
			AmountCalculationByPlan amounc = c.getAmountCalculationByPlan(plantype, String.valueOf(packageid), plan,
					type, "", smartcard);
			SubscriberInfo subinfo = pm.firsttimeactivation(smartcard, packageid, amounc.getAmount(), useragent,
					retailerid, type, amounc.getViewabledays(), amounc.getDayperview(), httprequest.getRemoteAddr(),
					remarks, packlist, plantype, plan);

			boolean checkbal = c.checkUseragentBalance(useragent, smartcard, String.valueOf(packageid), retailerid,
					subinfo);
			System.out.println("checkbal*************:" + checkbal);
			// result = checkbal ? casapi.FirsttimeActivation(list,
			// httprequest.getRemoteAddr()) : "Please Recharge";

			Map<String, String> resultMap = checkbal ? casapi.FirsttimeActivation(list, httprequest.getRemoteAddr())
					: Collections.singletonMap(smartcard, "Please Recharge");
			String finalResult = resultMap.getOrDefault(smartcard, "UNKNOWN ERROR");
			System.out.println("subscriberserviceresult*************:" + finalResult);
			if (finalResult.contains("Success")) {
				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(finalResult));
			} else {
				System.out.println("else*************:" + finalResult);
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(finalResult));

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
			String comments = "No Comments";
			result = casapi.deactivation(smartcard, userAgent, remarks, force_status, type, httprequest.getRemoteAddr(),
					remarks, comments);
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
	public ResponseEntity<?> CancelSubscriptionSmartcardDetails(String smartcard, String role, String username,
			int retailerid, HttpServletRequest httprequest) {
		Map<String, Object> responseMap = new HashMap<>();

		try {
			int userAgent = c.getUseragentByRole(role);
			smartcardRecharge sr = c.getSmartcardInfo(smartcard, userAgent);
			SubscriberAccounts sa = c.getSubAccountsDetailsBySmartcard(smartcard);
			SubscriberMst sm = c.getSubscriberMstDetailsbySubId(sa.getSubid());
			String remarks = role + ":::" + httprequest.getRemoteAddr() + username;
			int opid = 0;
			if (userAgent == 2) {
				Operator op = operatorRepository.getOperatorByUserid(username);
				if (op == null) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Operator is not Found"));

				}
				opid = op.getOperatorid();
			} else if (userAgent == 4) {
				RetailerMaster rm = retailmasterRepository.getRetailerByUsername(username);
				opid = rm != null ? rm.getOperatorId() : 0;

				retailerid = rm.getRetailerId();
			}
			String rechargeresponse = c.RechargeLimitCheck(smartcard, opid, "BASE CANCEL SUBSCRIPTION", userAgent,
					retailerid);
			System.out.println("rechargeresposne" + rechargeresponse);
			if (rechargeresponse.contains("Success")) {
				
				String productlist = c.GetCardCurrentChannellist(smartcard, userAgent);
				System.out.println("productlistcurrent:" + productlist);
				int days = c.getRemainingCardDays(smartcard);
				System.out.println("remainingcarddays:" + days);
				if (c.checkIsFullRefund(sm.getOperatorid())) {
					days++;
				}
				System.out.println("afterremainingdays:" + days);
				double sum_lco_amount = 0.00;
				if (c.is_not_expired(sr.getNewExpiryDate())) {
					// new
					if (userAgent == 4) {

						DecimalFormat df2 = new DecimalFormat("##.##");
						SubscriberInfo subinfo = pm.getSubscriberInfo(smartcard, role, retailerid, pt.addontype,
								httprequest.getRemoteAddr(), remarks);// addontype is 2 for cancel type

						System.out.println("subinfo:" + subinfo);

//						String extra3 = rechargelogRepository.getLastrechargeUseragent(opid, smartcard);
//						int lastrechargeagent = extra3 != null ? Integer.parseInt(extra3) : 0;
						
//						if (!subinfo.getRemovePackageInfo().isEmpty()) {
//							for (PackageInformation pm : subinfo.getRemovePackageInfo()) {
//								double sub_payamount = 0;
//								if (pm.getProducttype() == 1) {
//									int sub_id = c.getSubId_By_Smartcard(smartcard);
//
//									int area_id = subscribermstRepository.getAreaid(sub_id);
//									PackageMaster pkm = packagemasterRepository.getByPackageId(pm.getPackageid());
//									int new_order_id = pkm != null ? pkm.getReferenceid() : 0;
//									Packages pk = packagesRepository.getByOrderid(new_order_id);
//									int new_pack_id = pk != null ? pk.getPackageid() : 0;
//
//									double new_mrp = pkm != null ? pkm.getLcocommission() : 0;
//
//									double new_discount = c.getDiscountByOpAreaPack(opid, new_pack_id, area_id,
//											smartcard, new_mrp, 1);
//
////									sub_payamount = pm.getCustomeramount().doubleValue() - new_discount;
//
//									// new
//
//									if (lastrechargeagent == 2) {
//										sub_payamount = pm.getCustomeramount().doubleValue();
//									} else {
//										sub_payamount = pm.getCustomeramount().doubleValue() - new_discount;
//									}
//
//									// end new
//
//									System.out.println("subpayamount:" + sub_payamount);
//
//									pm.setCustomeramount(
//											new BigDecimal(df2.format((sub_payamount / 30) * pm.getDays())));
//
//								} else {
//
//									// new
//
//									List<Double> discount_amounts = c.GET_DISCOUNT_DETAILS(opid, smartcard,
//											String.valueOf(pm.getPackageid()), 0, 0, "0", retailerid, userAgent, 0);
//									double new_discount = discount_amounts.get(2);// discount
//									double days_discount = (new_discount / 30) * pm.getDays();
//
//									if (lastrechargeagent == 2) {
//										pm.setCustomeramount(new BigDecimal(df2
//												.format((pm.getCustomeramount().doubleValue() / 30) * pm.getDays())));
//									} else {
//										pm.setCustomeramount(new BigDecimal(
//												df2.format((pm.getCustomeramount().doubleValue() / 30) * pm.getDays()
//														- days_discount)));
//									}
//									// end new
//
////									pm.setCustomeramount(new BigDecimal(
////											df2.format((pm.getCustomeramount().doubleValue() / 30) * pm.getDays())));
//
//								}
//
//								pm.setMsoamount(new BigDecimal(
//										df2.format((pm.getMsoamount().doubleValue() / 30) * pm.getDays())));
//
//							}
//
//						}
						
						
//						if (!subinfo.getPackageInfo().isEmpty()) {
//							for (PackageInformation pm : subinfo.getPackageInfo()) {
//
//								double sub_payamount = 0;
//								if (pm.getProducttype() == 1) {
//									int sub_id = c.getSubId_By_Smartcard(smartcard);
//
//									int area_id = subscribermstRepository.getAreaid(sub_id);
//									PackageMaster pkm = packagemasterRepository.getByPackageId(pm.getPackageid());
//									int new_order_id = pkm != null ? pkm.getReferenceid() : 0;
//									Packages pk = packagesRepository.getByOrderid(new_order_id);
//									int new_pack_id = pk != null ? pk.getPackageid() : 0;
//
//									double new_mrp = pkm != null ? pkm.getLcocommission() : 0;
//
//									double new_discount = c.getDiscountByOpAreaPack(opid, new_pack_id, area_id,
//											smartcard, new_mrp, 1);
//
//									sub_payamount = pm.getCustomeramount().doubleValue() - new_discount;
//									System.out.println("subpayamount:" + sub_payamount);
//
//									if (lastrechargeagent == 2) {
//										sub_payamount = pm.getCustomeramount().doubleValue();
//									} else {
//										sub_payamount = pm.getCustomeramount().doubleValue() - new_discount;
//									}
//
//									pm.setCustomeramount(
//											new BigDecimal(df2.format((sub_payamount / 30) * pm.getDays())));
//
//								} else {
//
//									pm.setCustomeramount(new BigDecimal(
//											df2.format((pm.getCustomeramount().doubleValue() / 30) * pm.getDays())));
//
//								}
//
//								pm.setMsoamount(new BigDecimal(
//										df2.format((pm.getMsoamount().doubleValue() / 30) * pm.getDays())));
//
//							}
//
//						}

//						List<PackageInformation> cancelProductList = new ArrayList<>();
//
//						cancelProductList.addAll(subinfo.getPackageInfo());
//						cancelProductList.addAll(subinfo.getRemovePackageInfo());
						
						List<PackageInformation> cancelProductList =	c.CancelCalculation(days, sa.getCastype(), productlist,
								smartcard,role);
						
						for (PackageInformation cl : cancelProductList) {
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
						responseMap.put("cancelproduct", cancelProductList);
						responseMap.put("removeproduct", subinfo.getRemovePackageInfo());
//						responseMap.put("totallcoamount", subinfo.getTotalRefundToLco());
						responseMap.put("totallcoamount", sum_lco_amount);
						
						System.out.println("sublcoamount:" + subinfo.getTotalRefundToLco()+"toltallcoamount:"+sum_lco_amount);
						return ResponseEntity.ok(responseMap);

					}
					// end
					else {

						

						List<PackageInformation> cancelproduct = c.CancelCalculation(days, sa.getCastype(), productlist,
								smartcard,role);
//						List<PackageInformation> removeproductlist = c.RemoveProductListBySmartcard(smartcard, days,
//								productlist);
						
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
//						responseMap.put("removeproduct", removeproductlist);
						responseMap.put("totallcoamount", sum_lco_amount);

						System.out.println("sublcoamount:" + sum_lco_amount);
						return ResponseEntity.ok(responseMap);

					}

				} else {
					responseMap.put("cancelproduct", new ArrayList<>());
					responseMap.put("removeproduct", new ArrayList<>());
					responseMap.put("totallcoamount", 0.00);
					return ResponseEntity.ok(responseMap);
				}

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(rechargeresponse));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> CancelSmartcard(String smartcard, String role, String username, int type, int retailerid,
			String android_id, String device_id, String comment, int ui_type, HttpServletRequest httprequest) {
		String result = "";
		try {
			System.out.println("retailerid:" + retailerid + "comment:" + comment);
			String remarks = "";
			if (ui_type == 1) {
				remarks = role + ":::" + httprequest.getRemoteAddr() + username;
			} else {
				remarks = android_id + ":::" + device_id;
			}

			int userAgent = c.getUseragentByRole(role);
			int packid = c.getexistingpackage_id(smartcard);
			boolean isEmi = c.checkEmiStatus(smartcard);
			SubscriberInfo subinfo = pm.getSubscriberInfo(smartcard, role, retailerid, type,
					httprequest.getRemoteAddr(), remarks);
			System.out.println("cancel subinfo:" + subinfo);
			System.out.println("cancel remove packageinfo***************:" + subinfo.getRemovePackageInfo());
			System.out.println("cancel subinfo msoincomes:" + subinfo.getMsoIncomes() + "userAgent:" + userAgent);

			result = casapi.cancelSubscription(smartcard, packid, subinfo, userAgent, remarks, retailerid, isEmi,
					comment, is.initial_integer_value, is.initial_value);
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
	@Override
	public ResponseEntity<?> checkLoginCredentials(String userid, String password, int type) {
		try {
			Login au = null;

			// Check if the mso userid exists and the password matches
//	        System.out.println("type:" + type + " userid:" + userid + " password:" + password);

			switch (type) {
			case 1: // msoadmin and channel report download
				au = loginRepository.checkusernameAndPassword(userid, password, is.mso);
				break;
			case 2: // lcoadmin
				au = loginRepository.checkusernameAndPassword(userid, password, is.lco);
				break;
			case 3: // inventory
				au = loginRepository.checkusernameAndPassword(userid, password, is.inventory);
				break;
			case 4: // dashboard
				au = loginRepository.checkusernameAndPassword(userid, password, is.istopsubscription);
				break;
			case 5: // inventory upload
				au = loginRepository.checkusernameAndPassword(userid, password, is.isinventoryupload);
				break;
			case 6: // license extend and login details credentials

				au = loginRepository.checkusernameAndPassword(userid, password, is.isloginsetting);
				break;

//				au = new Login(); // Setting default empty Login for these types
//				
//				break;
			case 7:
				au = loginRepository.checkusernameAndPassword(userid, password, is.opgrid);
				break;
			case 8:
				au = loginRepository.checkusernameAndPassword(userid, password, is.issignout);
				break;
			default:
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Invalid type"));
			}

			if (au != null && au.getId() != 0) {
				System.out.println("Authenticated user: " + au);

				// Matching authentication types for pt
				if (type == pt.packageauthenticationtype || type == pt.packageauthenticationtypelco
						|| type == pt.inventoryauthenticationtype || type == pt.opgridauthenticationtype || type== pt.Signouttype || type == 4
						|| type == 5 || type == 6 || type == 7) {// type =4 top subscription
					return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Login details matched"));
				} else {
//					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//							.body(new MessageResponse("Type is mismatched"));
//					
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Login details mismatched"));

				}
			} else {
//				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//						.body(new MessageResponse("Type is mismatched"));

				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Login details mismatched"));
			}
////	        System.out.println("Authenticated user: " + au);
//			// Handle specific cases when au is null for types 4, 5, 6
//			if (au.getId() == 0 && au.getRole() == null) {
//				boolean credentialsMatched = false;
//
//				switch (type) {
//				case 4:
//					credentialsMatched = userid.equals(is.dashboardusername) && password.equals(is.dashboardpassword);
//					break;
//				case 5:
//					credentialsMatched = userid.equals(is.inventoryusername) && password.equals(is.inventorypassword);
//					break;
//				case 6:
//					System.out.println("type6" + userid + "password:" + password);
//					credentialsMatched = userid.equals(is.licenseusername) && password.equals(is.licensepassword);
//					break;
//				case 7:
//					credentialsMatched = false;
//					break;
//				default:
//					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//							.body(new MessageResponse("Invalid type for null user"));
//				}
//
//				if (credentialsMatched) {
//					return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Login details matched"));
//				} else {
//					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//							.body(new MessageResponse("Invalid credentials for this type"));
//				}
//			}
//
//			// If no matching conditions were found, return login mismatch
//			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Login details mismatched"));

		} catch (Exception e) {
			// Catch specific exceptions instead of general Exception
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}

	@Override
	public ResponseEntity<?> GetSubscriberIdListByOperatorId(int operatorid, int subid) {
		Map<String, Integer> responseMap = new LinkedHashMap<>();
		try {
			if (operatorid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}
			List<SubscriberNameDTO> list = new ArrayList<>();
			if (subid == 0) {
				list = subscribermstRepository.getSubscriberidByOperatorid(operatorid);
			} else {
				list = subscribermstRepository.getSubscriberidByOperatoridExceptsubid(operatorid, subid);
			}

			if (list.isEmpty()) {

				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No data available"));
			}
			for (SubscriberNameDTO s : list) {
				responseMap.put(s.getCustomername() + "(" + s.getId() + ")", s.getId());
			}

			return ResponseEntity.ok(responseMap);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> LcoTransferSmartcard(String role, int operatorid, int newsubid, boolean withsubscription,
			String smartcard, int retailerid, int type, String android_id, String device_id, int ui_type,
			String comment, HttpServletRequest httprequest, String username) {
		String result = "";
		try {

			if (operatorid != 0 && newsubid != 0 && type != 0) {
				int userAgent = c.getUseragentByRole(role);
				String remarks = "";
				if (ui_type == 1)// web
				{
					remarks = role + ":::" + httprequest.getRemoteAddr();

				} else {
					remarks = android_id + ":::" + device_id;
				}
				boolean ismobile = false;
				String loginAgent = httprequest.getHeader("User-Agent");
				System.out.println("loginAgent:" + loginAgent);
				System.out.println("ismobile:" + loginAgent);
				if (loginAgent != null && isMobile(loginAgent)) {
					ismobile = true;
					System.out.println("Accessed from mobile:");

				} else {
					ismobile = false;
					System.out.println("Accessed from web:");

				}

//				System.out.println("withsubscription:" + withsubscription);
				SubscriberAccounts sa = c.getSubAccountsDetailsBySmartcard(smartcard);
				int oldsubid = sa.getSubid();
				System.out.println("newsubid********:" + newsubid + "oldsubid:" + oldsubid + "type:" + type);
				SubscriberMst sub = c.getSubscriberMstDetailsbySubId(newsubid);
				String areaname = areamstRepository.getAreanameByid(sub.getAreaid());
				SubscriberMst oldsub = c.getSubscriberMstDetailsbySubId(oldsubid);
				Long oldophybrdid = operatorRepository.getHybrididByOpid(oldsub.getOperatorid());
				Long newophybrdid = operatorRepository.getHybrididByOpid(operatorid);
				System.out.println("newopertorid********:" + operatorid + "oldoperatorid:" + oldsub.getOperatorid());
				// Get MSO master details
				MsoMaster msoMaster = c.getMsoMaster();

				if (msoMaster == null) {
					return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
							.body(new MessageResponse("MSO Master not found."));
				}

				if (ismobile) {
					// for mobile phone using the url just show message
					return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Success"));
				}
				String msoId = msoMaster.getMsoUserid();
				String password = msoMaster.getMsoMasterPassword();
				List<Long> hybrduserids = new ArrayList<>();

				if (!withsubscription) {
					type = 12;// lco transfer
				}
				SubscriberInfo subinfo = pm.getSubscriberInfo(smartcard, role, retailerid, type,
						httprequest.getRemoteAddr(), remarks);// 12 is type for lco transfer
				if (smartcardrechargeRepository.checkSmartcardExpiryStatus(smartcard) > 0 && withsubscription) {
					boolean isEmi = c.checkEmiStatus(smartcard);
//					System.out.println("checksmartcard************");
					int packid = c.getexistingpackage_id(smartcard);
					result = casapi.cancelSubscription(smartcard, packid, subinfo, userAgent,
							remarks + is.lcotransfercancelremarks, retailerid, isEmi, comment, is.initial_integer_value,
							is.initial_value);
					if (result.contains("Success")) {
						result = "ok";// for put ok for without subscription
					}

				} else {
					result = "ok";//// for put ok for without subscription

				}
				if (result.contains("ok")) {
					result = a.changeLco(smartcard, sub.getAreaid(), sub.getStreetid(), is.intendto, operatorid,
							oldsub.getOperatorid(), newsubid, oldsubid, userAgent, msoId, password, subinfo,
							is.true_isactive, username + ":smartcard transfer");// change api for lco transfer and
																				// single smartcard transfer so
					// does not
					// update subscriber mst table so use that type value

					if (msoMaster.isIshybridmso()) {

						if (oldophybrdid != 0) {
							Long subhybrdid = subscribermstRepository.getHybridIdBySubid(newsubid);
							System.out.println("subhybridid:" + subhybrdid);
							hybrduserids.add(subhybrdid);
							String hybrduser = hybrduserids.stream().map(String::valueOf)
									.collect(Collectors.joining(","));
							System.out.println("hybriduserid:" + hybrduser);
							ResponseEntity<?> response = hybridClient.TransferLco(role, username, newophybrdid,
									oldophybrdid, hybrduser, areaname);
							System.out.println("hybrid response:" + response);
						}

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
			String username, int billtype, double paidamount, double dueamount, int type, String comments,
			String android_id, String device_id, int ui_type, boolean iscollected, int retailerid,
			HttpServletRequest httprequest) {
		String result = "";
		try {
			if (packageid != 0 && plantype != 0 && plan != null && smartcard != null && role != null && username != null
					&& type != 0) {

				String remarks = "";
				int useragent = c.getUseragentByRole(role);
				if (ui_type == 1) {
					remarks = role + ":::" + httprequest.getRemoteAddr() + ":::" + username;
				} else {
					remarks = android_id + ":::" + device_id;
				}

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
				sub.setComments(comments);
				sub.setIscollected(iscollected);
				sub.setRetailerid(retailerid);
				List<SubscriptionActivation> list = Collections.singletonList(sub);// this is common for bulk activation
																					// so
																					// format to list
				AmountCalculationByPlan amounc = c.getAmountCalculationByPlan(plantype, String.valueOf(packageid), plan,
						type, "", smartcard);
				SubscriberInfo subinfo = pm.firsttimeactivation(smartcard, packageid, amounc.getAmount(), useragent,
						retailerid, type, amounc.getViewabledays(), amounc.getDayperview(), httprequest.getRemoteAddr(),
						remarks, new ArrayList<>(), plantype, plan);

				boolean checkbal = c.checkUseragentBalance(useragent, smartcard, String.valueOf(packageid), retailerid,
						subinfo);

				result = checkbal ? casapi.ReActivation(list, httprequest) : "Please Recharge";
//				System.out.println("subscriberserviceresult:" + result);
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
				String ip = m != null ? m.getSmsIp() : "";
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
			int type, String android_id, String device_id, int ui_type, String comment,
			HttpServletRequest httprequest) {
		String result = "";
		try {
			if (type != 0) {

				int userAgent = c.getUseragentByRole(role);
				String remarks = "";
				if (ui_type == 1) {
					remarks = role + ":::" + httprequest.getRemoteAddr();
				} else {
					remarks = android_id + ":::" + device_id;
				}

				SubscriberAccounts sub = c.getSubAccountsDetailsBySmartcard(smartcard);
				if (c.checkSmartcardExpiryStatus(smartcard)) {
					SubscriberInfo subinfo = pm.getSubscriberInfo(smartcard, role, retailerid, type,
							httprequest.getRemoteAddr(), is.unpairremarks);
					int remainingDays = c.getRemainingCardDays(smartcard);

					String old_channellist = "0";
					int packId = 0;
					if (remainingDays >= 0) {
						old_channellist = c.GetCardCurrentChannellist(smartcard, userAgent);

						packId = c.getBasedIdByChannellist(old_channellist, pt.basetype);

					}

					boolean isEmi = c.checkEmiStatus(smartcard);
					result = casapi.cancelSubscription(smartcard, packId, subinfo, userAgent,
							remarks + is.unpairremarks, retailerid, isEmi, comment, is.initial_integer_value,
							is.initial_value);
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
				double opbalance = 0;
				if (userAgent == 4) {
					RetailerMaster rm = retailmasterRepository.getByRetailerId(retailerId);
					if (rm == null) {
						return ResponseEntity.status(HttpStatus.BAD_REQUEST)
								.body(new MessageResponse("Retailer Not Found"));
					}
					opbalance = c.getSublcoBalance(rm.getRetailerId());
				} else {
					opbalance = c.getOperatorBalance(allocation.getOperatorid());
				}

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
					// new
					int oprid = c.getoperatorid(smartcard);
					boolean isdistributor = c.checkIsDistributor(oprid);
					if (cardStatus) {
						if (allocation.getCastype() == pt.fcastype) {
							allocation.setCastype(pt.rcastype);
						}
						int lcoGroupId = c.getOperator(allocation.getOperatorid()).getLcogroupid();

						int oldlcogroupId = c.getRechargeLogLcogroupid(oprid, smartcard);

//						String productListUserLcoGroup = c.getPackageIdByLcogroupidAndCastypeDistributor(lcoGroupId,
//								allocation.getCastype(),isdistributor);
//						
//						productListUserLcoGroup = productListUserLcoGroup == null || productListUserLcoGroup.equals("")
//								? "0"
//								: productListUserLcoGroup;
//						productListUserLcoGroup = productListUserLcoGroup.endsWith(",")
//								? productListUserLcoGroup.substring(0, productListUserLcoGroup.length() - 1)
//								: productListUserLcoGroup;
//						String withoutAlacarte = packagemasterRepository
//								.getPackIdWithoutAlacarte(channelList.toString(), pt.channeltype);
//						withoutAlacarte = withoutAlacarte == null || withoutAlacarte.equals("") ? "0" : withoutAlacarte;
//						withoutAlacarte = withoutAlacarte.endsWith(",")
//								? withoutAlacarte.substring(0, withoutAlacarte.length() - 1)
//								: withoutAlacarte;
//						isLcoGroupStatus = c.checkLCOGroupChange(withoutAlacarte, productListUserLcoGroup);
//						System.out.println("lcogroupstatus********:" + isLcoGroupStatus + "withoutAlacarte:"
//								+ withoutAlacarte + "productListuserlcogrou:" + productListUserLcoGroup);

						if (oldlcogroupId == lcoGroupId) {
							isLcoGroupStatus = true;
						}

						if (isLcoGroupStatus) {
//							System.out.println("notexpiry*********");
							subscriberInfo = pm.firsttimeactivation(smartcard, is.initial_integer_value, amount,
									userAgent, retailerId, type, viewableDays, dayPerView, httpRequest.getRemoteAddr(),
									remarks, packageList, planType, plan);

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
								packageList, planType, plan);

						if (c.checkEmiStatus(smartcard)) {
							double emiAmount = Double
									.valueOf(df3.format(c.getPerDayEMIAmt(smartcard) * subscriberInfo.getDays()));
							subscriberInfo.setMsoAmount(subscriberInfo.getMsoAmount() + emiAmount);
						}
					}

					// new
					if (userAgent == 4) {

						int check_sublcorate = c.CheckSublcoDiscount(retailerId);
						RetailerMaster rm = retailmasterRepository.getByRetailerId(retailerId);
						int opid = rm != null ? rm.getOperatorId() : 0;
						if (planType == 1) { // for scndigital
							List<Double> discount_amounts = c.GET_DISCOUNT_DETAILS(opid, smartcard,
									channelList.toString(), 0, planType, plan, retailerId, userAgent, 0);
							subscriberInfo.setBasePackCusAmount(discount_amounts.get(0));
//							subscriberInfo.setCustomerPayAmount(discount_amounts.get(1));

							subscriberInfo.setWithoutBaseAmount(discount_amounts.get(3));
							subscriberInfo.setSublcoAmount(discount_amounts.get(4));
						}
						double withoutbaseamt = subscriberInfo.getWithoutBaseAmount();
						System.out
								.println("without base amount after  check --" + subscriberInfo.getWithoutBaseAmount());
						double sublco_rate = subscriberInfo.getSublcoAmount();
						System.out.println("sublco rate in manage pack =======" + sublco_rate);

						double base_amt = 0;
						double total_cus_amt = 0;

						double cus_amt_sublco = sublco_rate + withoutbaseamt;
						System.out.println("withour base amout get ------" + withoutbaseamt);
						System.out.println("cus amount sublco =======" + cus_amt_sublco);
						boolean isEmi = c.checkEmiStatus(smartcard);

						if (check_sublcorate == 0) {
							base_amt = subscriberInfo.getBasePackCusAmount();
							total_cus_amt = subscriberInfo.getCustomerPayAmount();

							if (isEmi) {
								double emi_amt = 0;
								String EMIAmt = df3.format(c.getPerDayEMIAmt(smartcard) * subscriberInfo.getDays());
								emi_amt = Double.valueOf(EMIAmt);
								double Olddue_amount = 0;

								Olddue_amount = c.getDueAmount(smartcard);
								double emi_amount = 0;
								if (emi_amt <= Olddue_amount) {
									emi_amount = subscriberInfo.getCustomerPayAmount() + emi_amt;
									base_amt = subscriberInfo.getBasePackCusAmount() + emi_amt;
								} else {
									emi_amount = subscriberInfo.getCustomerPayAmount() + Olddue_amount;
									base_amt = subscriberInfo.getBasePackCusAmount() + Olddue_amount;
								}

								subscriberInfo.setCustomerPayAmount(emi_amount);
								total_cus_amt = subscriberInfo.getCustomerPayAmount();
								subscriberInfo.setBasePackCusAmount(base_amt);
								subscriberInfo.setMsoAmount(total_cus_amt); // for sublco
							}

						} else {
							base_amt = sublco_rate;
							total_cus_amt = cus_amt_sublco;
							if (isEmi) {
								double emi_amt = 0;
								String EMIAmt = df3.format(c.getPerDayEMIAmt(smartcard) * subscriberInfo.getDays());
								emi_amt = Double.valueOf(EMIAmt);
								double Olddue_amount = 0;
								Olddue_amount = c.getDueAmount(smartcard);
								double emi_amount = 0;
								if (emi_amt <= Olddue_amount) {
									emi_amount = cus_amt_sublco + emi_amt;
								} else {
									emi_amount = cus_amt_sublco + Olddue_amount;
								}

								total_cus_amt = emi_amount;
								System.out.println("total_cus_amt:" + total_cus_amt);
							}
							subscriberInfo.setMsoAmount(total_cus_amt); // for sublco
						}

					}
					// end new

					if (planType == 1) {

						int opid = c.getoperatorid(smartcard);
						int daysforplan = c.getPlanDays(Integer.parseInt(plan));

						PackageMaster object = c.getBaseByChannellistType(channelList.toString(), pt.basetype);

						int new_pack_id = c.getPackageIdByOrderid(object.getReferenceid());

						int month = daysforplan / 30;
						double discount = c.getMsoDiscountByOperatorPackageidAndMonth(opid, String.valueOf(new_pack_id),
								month, 1);
						System.out.println("discount:" + discount);
//						discount = discount / daysforplan;
						System.out.println("perday discount :" + discount);
						double msoamount = subscriberInfo.getMsoAmount() - discount;
						subscriberInfo.setMsoAmount(msoamount);

					}

					SubscriberAccounts sub = c.getSubAccountsDetailsBySmartcard(smartcard);
					subscriberInfo.setBillbalance(sub.getBillbalance().doubleValue());
					subscriberInfo.setOpbalance(opbalance);
					System.out.println("billbalance:" + sub.getBillbalance());
					System.out.println("subscriberInfo:" + subscriberInfo);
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

							if (userAgent == 4) {
								return ResponseEntity.badRequest().body(
										new MessageResponse("Retailer has insufficient balance Please recharge!"));
							} else {
								return ResponseEntity.badRequest().body(
										new MessageResponse("Operator has insufficient balance Please recharge!"));
							}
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
			boolean isCollected, String username, String comment, double dueamount, double paidamount,
			String android_id, String device_id, int ui_type, int billtype, HttpServletRequest httpRequest) {

		try {
			System.out.println("plantype:" + plantype + "plan" + plan);
			if (type != 0 && plantype != 0) {

				int userAgent = c.getUseragentByRole(role);
				String remarks = "";
				if (ui_type == 1) {
					remarks = role + ":::" + httpRequest.getRemoteAddr() + ":::" + username;
				} else {
					remarks = android_id + ":" + device_id;
				}
				User us = userRepository.getLoginByUsername(username);
				Long userid = us.getId();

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
									am.getDayperview(), am.getViewabledays(), is.initial_integer_value, plantype, plan,
									comment, dueamount, paidamount, billtype, userid, username)
							: casapi.ExpiryManagePackageUpdation(smartcard, packageList, am.getAmount(), userAgent,
									remarks, retailerId, isCollected, type, httpRequest.getRemoteAddr(),
									am.getViewabledays(), am.getDayperview(), is.initial_integer_value, plantype, plan,
									comment, dueamount, paidamount, billtype, userid, username);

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
//				System.out.println("addonlistsize**********:" + addonpackagelist.size());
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

			SubscriberAccounts sub = c.getSubAccountsDetailsBySmartcard(smartcard);
			int operatorid = c.getoperatorid(smartcard);
			System.out.println("operatorid:" + operatorid);
			boolean isEmi = c.checkEmiStatus(smartcard);
			double opbalance = 0;

			if (userAgent == 4) {
				RetailerMaster rm = retailmasterRepository.getByRetailerId(retailerid);
				if (rm == null) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Retailer Not Found"));
				}
				opbalance = c.getSublcoBalance(rm.getRetailerId());
			} else {
				opbalance = c.getOperatorBalance(operatorid);
			}

			System.out.println("operatorid:" + operatorid);
//			PackageMaster packm=packagemasterRepository.getByPackageId(packageid);
//			Packages pk=packagesRepository.getByOrderid(packm.getReferenceid());

//			String rechargeresponse = c.RechargeLimitCheck(smartcard, operatorid, remarks, userAgent, retailerid);
//			if (rechargeresponse.equalsIgnoreCase("Success")) {

			if (c.is_not_expired(smart_info.getNewExpiryDate())) {

				subinfo = pm.firsttimeactivation(smartcard, packageid, is.initial_double_value, userAgent, retailerid,
						type, is.initial_integer_value, is.initialdayperviewvalue, httprequest.getRemoteAddr(), remarks,
						list, plantype, plan);

				if (isEmi) {
					double emi_amt = 0;
					String EMIAmt = df3.format(c.getPerDayEMIAmt(smartcard) * subinfo.getDays());
					emi_amt = Double.valueOf(EMIAmt);
					double emi_amount = subinfo.getMsoAmount() + emi_amt;
					subinfo.setMsoAmount(emi_amount);
				}
				subinfo.setIsvisible(is.true_isactive);

				if (plantype == 1) {

					int opid = c.getoperatorid(smartcard);
					int daysforplan = c.getPlanDays(Integer.parseInt(plan));

					int month = daysforplan / 30;
					double discount = c.getMsoDiscountByOperatorPackageidAndMonth(opid, String.valueOf(packageid),
							month, 1);
					System.out.println("discount:" + discount);
//					discount = discount / daysforplan;
					System.out.println("perday discount :" + discount);
					double msoamount = subinfo.getMsoAmount() - discount;
					subinfo.setMsoAmount(msoamount);
				}

			} else {

				if (type != 0 && plantype != 0) {
					AmountCalculationByPlan ac = c.getAmountCalculationByPlan(plantype, String.valueOf(packageid), plan,
							type, "", smartcard);

					System.out.println("testingbasechange***" + ac.getAmount());
					type = pt.managechangebasetypeexpiry;// to expiry set type to 9 for getting subscriber info

					subinfo = pm.firsttimeactivation(smartcard, packageid, ac.getAmount(), userAgent, retailerid, type,
							ac.getViewabledays(), ac.getDayperview(), httprequest.getRemoteAddr(), remarks, list,
							plantype, plan);

					System.out.println("base change expiry subinfo:" + subinfo);
					if (userAgent == 4) {
						RetailerMaster rm = retailmasterRepository.getByRetailerId(retailerid);
						int opid = rm != null ? rm.getOperatorId() : 0;
						if (plantype == 1) {
							List<Double> discount_amounts = c.GET_DISCOUNT_DETAILS(opid, smartcard,
									String.valueOf(packageid), 0, plantype, plan, retailerid, userAgent, 0);
							subinfo.setCustomerPayAmount(discount_amounts.get(1));
							subinfo.setWithoutBaseAmount(discount_amounts.get(3));
							subinfo.setSublcoAmount(discount_amounts.get(4));

						}
						int check_sublcorate = c.CheckSublcoDiscount(retailerid);

						double withoutbaseamt = subinfo.getWithoutBaseAmount();

						double sublco_rate = subinfo.getSublcoAmount();
						System.out.println("sublco rate in manage pack =======" + sublco_rate);

						double total_cus_amt = 0;
						double cus_amt_sublco = sublco_rate + withoutbaseamt;
						System.out.println("isEmi:" + isEmi + "cus-amt_sublco:" + cus_amt_sublco);
						double emi_amt = 0;
						double Olddue_amount = c.getDueAmount(smartcard);
						if (isEmi) {

							String EMIAmt = df3.format(c.getPerDayEMIAmt(smartcard) * subinfo.getDays());
							emi_amt = Double.valueOf(EMIAmt);

						}
						if (check_sublcorate == 0) {
							total_cus_amt = subinfo.getCustomerPayAmount();
							System.out.println("total_cus_amt:" + total_cus_amt);
							if (isEmi) {

								double cus_amount = 0;
								if (emi_amt <= Olddue_amount) {
									total_cus_amt = subinfo.getCustomerPayAmount() + emi_amt;
									cus_amount = subinfo.getCustomerPayAmount() + emi_amt;

								} else {
									total_cus_amt = subinfo.getCustomerPayAmount() + Olddue_amount;
									cus_amount = subinfo.getCustomerPayAmount() + Olddue_amount;
								}
								subinfo.setCustomerPayAmount(cus_amount);
//								subinfo.setMsoAmount(total_cus_amt);// for sublco
							}

							subinfo.setMsoAmount(total_cus_amt);// for sublco
							System.out.println("msoamount:" + subinfo.getMsoAmount());

						} else {
							total_cus_amt = cus_amt_sublco;
							System.out.println("else total_cus_amt:" + total_cus_amt);
							double cus_amount = 0;
							if (isEmi) {

								if (emi_amt <= Olddue_amount) {
									total_cus_amt = cus_amt_sublco + emi_amt;
									cus_amount = subinfo.getCustomerPayAmount() + emi_amt;

								} else {
									total_cus_amt = cus_amt_sublco + Olddue_amount;
									cus_amount = subinfo.getCustomerPayAmount() + emi_amt;

								}
								subinfo.setCustomerPayAmount(cus_amount);
//								subinfo.setMsoAmount(total_cus_amt);// for sublco
							}
							subinfo.setMsoAmount(total_cus_amt);// for sublco
						}

						System.out.println("msoamount:" + subinfo.getMsoAmount());
					}

					// end new

					else {

//					boolean isEmi = c.checkEmiStatus(smartcard);
						System.out.println("customeramount:" + subinfo.getCustomerPayAmount());
						if (isEmi) {
							double emi_amt = 0;
							String EMIAmt = df3.format(c.getPerDayEMIAmt(smartcard) * subinfo.getDays());
							emi_amt = Double.valueOf(EMIAmt);
							double emi_amount = subinfo.getMsoAmount() + emi_amt;
							subinfo.setMsoAmount(emi_amount);
						}

						subinfo.setIsvisible(is.true_isactive);

						if (plantype == 1) {

							int opid = c.getoperatorid(smartcard);
							int daysforplan = c.getPlanDays(Integer.parseInt(plan));

							PackageMaster object = c.getBaseByChannellistType(String.valueOf(packageid), pt.basetype);

							int new_pack_id = c.getPackageIdByOrderid(object.getReferenceid());

							int month = daysforplan / 30;
							double discount = c.getMsoDiscountByOperatorPackageidAndMonth(opid,
									String.valueOf(new_pack_id), month, 1);
							System.out.println("discount:" + discount);
//							discount = discount / daysforplan;
							System.out.println("perday discount :" + discount);
							double msoamount = subinfo.getMsoAmount() - discount;
							subinfo.setMsoAmount(msoamount);

						}

					}

				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Please check plantype value"));
				}

			}
			subinfo.setBillbalance(sub.getBillbalance().doubleValue());
			subinfo.setOpbalance(opbalance);
			System.out.println("subinfo:" + subinfo);
			return ResponseEntity.ok(subinfo);
//			} 
//		else {
//				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(rechargeresponse));
//			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> baseChangeofSmartcardPackage(int packageid, int plantype, String plan, String smartcard,
			String role, String username, int billtype, double paidamount, double dueamount, int type, int retailerid,
			boolean iscollected, String comment, String android_id, String device_id, int ui_type,
			HttpServletRequest httprequest) {
		String result = "";
		try {

			int userAgent = c.getUseragentByRole(role);
			String remarks = "";
			if (ui_type == 1) {
				remarks = role + ":::" + httprequest.getRemoteAddr();
			} else {
				remarks = android_id + ":::" + device_id;
			}

//			paidamount = iscollected ? paidamount : is.initial_double_value;

			SmartcardAllocation object = c.getSmartcardAllocationBySmartcard(smartcard);
			smartcardRecharge smart_info = c.getSmartcardInfo(smartcard, userAgent);

			if (c.is_not_expired(Dateformat.ymdhmss(smart_info.getNewExpiryDate()))) { // change base for active card

				result = casapi.changeBaseNotExpiry(smartcard, packageid, userAgent, remarks, retailerid, paidamount,
						dueamount, billtype, httprequest.getRemoteAddr(), type, comment, plantype, plan, iscollected);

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
						+ type + "billtype:" + billtype + "amount:" + ac.getAmount() + "userAgent:" + userAgent);
				result = casapi.changeBaseExpiry(smartcard, packageid, userAgent, remarks, retailerid, type,
						httprequest, ac.getAmount(), paidamount, dueamount, billtype, plantype, plan, comment,
						iscollected);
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
				int opid = c.getoperatorid(smartcard);
				Operator op = operatorRepository.getOperatorByOperatorId(opid);
				double opbalance = 0;
				if (userAgent == 4) {
					RetailerMaster rm = retailmasterRepository.getByRetailerId(retailerid);
					if (rm == null) {
						return ResponseEntity.status(HttpStatus.BAD_REQUEST)
								.body(new MessageResponse("Retailer Not Found"));
					}
					opbalance = c.getSublcoBalance(rm.getRetailerId());
				} else {
					opbalance = c.getOperatorBalance(opid);
				}

				newproductList = newproductList == null ? "0" : newproductList;
				newproductList = newproductList.endsWith(",") ? newproductList.substring(0, newproductList.length() - 1)
						: newproductList;
				int days = c.getRemainingCardDays(smartcard);
				double amount = packagemasterRepository.findSumCustomerAmount(newproductList) * days;

				if (c.checkSmartcardExpiryStatus(smartcard)) {

					subinfo = pm.Product_Add_Active_status(smartcard, prdlist, amount, userAgent, retailerid, type,
							httprequest.getRemoteAddr());
					// new
					if (userAgent == 4) {
						if (!subinfo.getMsoIncomes().isEmpty()) {
							for (PackageInformation pm : subinfo.getMsoIncomes()) {
								pm.setCustomeramount(new BigDecimal(
										df2.format(pm.getCustomeramount().doubleValue() * subinfo.getDays())));
								pm.setMsoamount(new BigDecimal(
										df2.format(pm.getMsoamount().doubleValue() * subinfo.getDays())));

							}

						}
					}
					// end new

				} else {

					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Please recharge Base package..."));
					// only active card only update addon package not for expiry addon
				}
				System.out.println("amount:" + subinfo.getMsoAmount() + "opid:" + subinfo.getOpId());
				boolean result = c.checkOperatorBalanceForUpdation(subinfo.getOpId(), subinfo.getMsoAmount());
				SubscriberAccounts sub = c.getSubAccountsDetailsBySmartcard(smartcard);
				System.out.println("billbalance:" + sub.getBillbalance());
				subinfo.setBillbalance(sub.getBillbalance().doubleValue());
				subinfo.setOpbalance(opbalance);
				System.out.println("subinfo:" + subinfo);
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
			boolean iscollected, int retailerid, List<PackageMaster> selectedaddonlist, double dueamount,
			double paidamount, String android_id, String device_id, int ui_type, String comment, int billtype,
			HttpServletRequest httprequest) {
		String result = "";
		try {
			System.out.println("type addon add:" + type + "smartcard:" + smartcard);
			int userAgent = c.getUseragentByRole(role);
			if (!selectedaddonlist.isEmpty()) {
				String remarks = "";
				if (ui_type == 1) {
					remarks = role + ":::" + httprequest.getRemoteAddr() + ":::" + username;
				} else {
					remarks = android_id + ":::" + device_id;
				}

				List<Integer> addonlist = new ArrayList<>();
				String newproductList = "";
				for (PackageMaster p : selectedaddonlist) {
					newproductList += String.valueOf(p.getId()) + ",";

					addonlist.add(p.getId());
				}

				int days = c.getRemainingCardDays(smartcard);

				double amount = c.getPerdayCustomerAmount(newproductList) * days;

				result = casapi.product_add_activestatus(smartcard, addonlist, amount, userAgent, remarks, retailerid,
						iscollected, httprequest.getRemoteAddr(), type, dueamount, paidamount, comment, billtype,
						is.initial_integer_value, is.initial_value);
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
				int opid = c.getoperatorid(smartcard);
				Operator op = operatorRepository.getOperatorByOperatorId(opid);
				double opbalance = 0;
				if (userAgent == 4) {
					RetailerMaster rm = retailmasterRepository.getByRetailerId(retailerid);
					if (rm == null) {
						return ResponseEntity.status(HttpStatus.BAD_REQUEST)
								.body(new MessageResponse("Retailer Not Found"));
					}
					opbalance = c.getSublcoBalance(rm.getRetailerId());
				} else {
					opbalance = c.getOperatorBalance(opid);
				}

				newproductList = newproductList.endsWith(",") ? newproductList.substring(0, newproductList.length() - 1)
						: newproductList;
				if (c.checkSmartcardExpiryStatus(smartcard)) {

					subinfo = pm.Product_Add_Active_status(smartcard, prdlist, amount, userAgent, retailerid, type,
							httprequest.getRemoteAddr());
					// new
					if (userAgent == 4) {
						if (!subinfo.getMsoIncomes().isEmpty()) {
							for (PackageInformation pm : subinfo.getMsoIncomes()) {
								pm.setCustomeramount(new BigDecimal(
										df2.format(pm.getCustomeramount().doubleValue() * subinfo.getDays())));
								pm.setMsoamount(new BigDecimal(
										df2.format(pm.getMsoamount().doubleValue() * subinfo.getDays())));

							}

						}
					}
					// end new

				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Please recharge Base package..."));
					// only active card only update addon package not for expiry addon
				}
				System.out.println("amount:" + subinfo.getMsoAmount() + "opid:" + subinfo.getOpId());
				boolean result = c.checkOperatorBalanceForUpdation(subinfo.getOpId(), subinfo.getMsoAmount());
				SubscriberAccounts sub = c.getSubAccountsDetailsBySmartcard(smartcard);
				System.out.println("billbalance:" + sub.getBillbalance());

				subinfo.setBillbalance(sub.getBillbalance().doubleValue());
				subinfo.setOpbalance(opbalance);
				System.out.println("subinfo:" + subinfo);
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
			boolean iscollected, int retailerid, List<ChannelDTO> selectedalacartelist, double dueamount,
			double paidamount, String android_id, String device_id, int ui_type, String comment, int billtype,
			HttpServletRequest httprequest) {
		String result = "";
		try {
			int userAgent = c.getUseragentByRole(role);
			if (!selectedalacartelist.isEmpty()) {

				String remarks = "";
				if (ui_type == 1) {
					remarks = role + ":::" + httprequest.getRemoteAddr() + ":::" + username;
				} else {
					remarks = android_id + ":::" + device_id;
				}

				List<Integer> alacartelist = new ArrayList<>();
				String newproductList = "";
				for (ChannelDTO p : selectedalacartelist) {
					newproductList += String.valueOf(p.getPid()) + ",";

					alacartelist.add(p.getPid());
				}

				int days = c.getRemainingCardDays(smartcard);
				double amount = c.getPerdayCustomerAmount(newproductList) * days;

				result = casapi.product_add_activestatus(smartcard, alacartelist, amount, userAgent, remarks,
						retailerid, iscollected, httprequest.getRemoteAddr(), type, dueamount, paidamount, comment,
						billtype, is.initial_integer_value, is.initial_value);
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
			List<PackageInformation> selectedproductlist, HttpServletRequest httprequest, int retailerid,
			String username) {
		try {
			List<Integer> prdlist = new ArrayList<>();
			int userAgent = c.getUseragentByRole(role);
			String remarks = role + ":::" + httprequest.getRemoteAddr() + username;
			int operid = 0;
			if (userAgent == 2) {
				Operator op = operatorRepository.getOperatorByUserid(username);
				if (op == null) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Operator is not Found"));

				}
				operid = op.getOperatorid();
			}

			String rechargeresponse = c.RechargeLimitCheck(smartcard, operid, "REMOVE", userAgent, retailerid);
			System.out.println("rechargeresposne" + rechargeresponse);
			if (rechargeresponse.equalsIgnoreCase("Success")) {
				if (!selectedproductlist.isEmpty()) {
					for (PackageInformation p : selectedproductlist) {

						prdlist.add(p.getPackageid());//
					}

					SubscriberInfo subinfo = pm.Product_Remove(smartcard, prdlist, userAgent, type,
							httprequest.getRemoteAddr(), retailerid, remarks);
					// new
					if (userAgent == 4) {
						RetailerMaster rm = retailmasterRepository.getByRetailerId(retailerid);
						int opid = rm != null ? rm.getOperatorId() : 0;
						DecimalFormat df2 = new DecimalFormat("##.##");
//					SubscriberInfo subinfo = pm.getSubscriberInfo(smartcard, role, retailerid, type,
//							httprequest.getRemoteAddr(), remarks);

						if (!subinfo.getRemovePackageInfo().isEmpty()) {
							for (PackageInformation pm : subinfo.getRemovePackageInfo()) {

								double sub_payamount = 0;
								if (pm.getProducttype() == 1) {
									int sub_id = c.getSubId_By_Smartcard(smartcard);

									int area_id = subscribermstRepository.getAreaid(sub_id);
									PackageMaster pkm = packagemasterRepository.getByPackageId(pm.getPackageid());
									int new_order_id = pkm != null ? pkm.getReferenceid() : 0;
									Packages pk = packagesRepository.getByOrderid(new_order_id);
									int new_pack_id = pk != null ? pk.getPackageid() : 0;

									double new_mrp = pkm != null ? pkm.getLcocommission() : 0;

									double new_discount = c.getDiscountByOpAreaPack(opid, new_pack_id, area_id,
											smartcard, new_mrp, 1);

									sub_payamount = pm.getCustomeramount().doubleValue() - new_discount;
									pm.setCustomeramount(
											new BigDecimal(df2.format((sub_payamount / 30) * pm.getDays())));

								}

								else {
									pm.setCustomeramount(new BigDecimal(
											df2.format((pm.getCustomeramount().doubleValue() / 30) * pm.getDays())));

								}

								pm.setMsoamount(new BigDecimal(
										df2.format((pm.getMsoamount().doubleValue() / 30) * pm.getDays())));

							}

						}
						if (!subinfo.getPackageInfo().isEmpty()) {
							for (PackageInformation pm : subinfo.getPackageInfo()) {

								double sub_payamount = 0;
								if (pm.getProducttype() == 1) {
									int sub_id = c.getSubId_By_Smartcard(smartcard);

									int area_id = subscribermstRepository.getAreaid(sub_id);
									PackageMaster pkm = packagemasterRepository.getByPackageId(pm.getPackageid());
									int new_order_id = pkm != null ? pkm.getReferenceid() : 0;
									Packages pk = packagesRepository.getByOrderid(new_order_id);
									int new_pack_id = pk != null ? pk.getPackageid() : 0;

									double new_mrp = pkm != null ? pkm.getLcocommission() : 0;

									double new_discount = c.getDiscountByOpAreaPack(opid, new_pack_id, area_id,
											smartcard, new_mrp, 1);

									sub_payamount = pm.getCustomeramount().doubleValue() - new_discount;
									pm.setCustomeramount(
											new BigDecimal(df2.format((sub_payamount / 30) * pm.getDays())));

								} else {
									pm.setCustomeramount(new BigDecimal(
											df2.format((pm.getCustomeramount().doubleValue() / 30) * pm.getDays())));

								}

								pm.setMsoamount(new BigDecimal(
										df2.format((pm.getMsoamount().doubleValue() / 30) * pm.getDays())));

							}

						}

					}
					// end

					System.out.println("remove subinfo:**********" + subinfo);
					subinfo.setIsvisible(is.true_isactive);
					return ResponseEntity.ok(subinfo);
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Atleast select one product"));
				}
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(rechargeresponse));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> removeProductForSmartcard(String smartcard, String role, String username, int type,
			int retailerid, boolean iscollected, List<PackageInformation> removeproductlist, String android_id,
			String device_id, int ui_type, String comment, int billtype, HttpServletRequest httprequest) {
		String result = "";
		try {
			String remarks = "";

			if (ui_type == 1)// web
			{
				remarks = role + ":::" + httprequest.getRemoteAddr() + ":::" + username;
			} else {
				remarks = android_id + ":::" + device_id;
			}

			int userAgent = c.getUseragentByRole(role);
			List<Integer> removelist = new ArrayList<>();
			if (!removeproductlist.isEmpty()) {

				for (PackageInformation p : removeproductlist) {
					removelist.add(p.getPackageid());

				}
				result = casapi.productremove(smartcard, removelist, userAgent, remarks, retailerid, iscollected,
						httprequest.getRemoteAddr(), type, comment, is.initial_integer_value, is.initial_value,
						billtype);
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
					: smartcardalloctionRepository.getTotalMsoCountByAll();// isallocated=0
			int lcocount = isreception ? smartcardalloctionRepository.getTotalLcoCountByReception()
					: smartcardalloctionRepository.getTotalLcoCountByAll();// operatorid!=0
			int newcount = isreception ? smartcardalloctionRepository.getTotalNewCountByReception()
					: smartcardalloctionRepository.getTotalNewCountByAll();// status 0
			int totalcount = isreception ? smartcardalloctionRepository.getReceptionTotalSmartCount()
					: smartcardalloctionRepository.getAllTotalSmartCount();
//			
//			int totalcount=msocount+lcocount+newcount;

			responseMap.put("New box in MSO Hand", msocount);
			responseMap.put("New box in LCO End", lcocount);
			responseMap.put("New in Customer End", newcount);
			responseMap.put("Inventory total count", totalcount);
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

			}

			else {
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

			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	public ResponseEntity<?> getCasFormActivationReport(String role, String smartcard, int reporttype,
			HttpServletResponse response) {

		try {

//			boolean isReception = role.equals(pt.reception);
			// Split searchname
			System.out.println("searchname:" + smartcard);
//			String[] searchdetail = searchname.split("\\*\\*");
//			if (searchdetail.length < 2) {
//				return ResponseEntity.badRequest().body(new MessageResponse("Invalid searchname format"));
//			}

//			String smartcard = searchdetail[0];
//			String boxid = searchdetail[1];

//			System.out.println("smartcard" + smartcard + "boxid" + boxid);
			if (smartcard.equalsIgnoreCase("null") || smartcard.equalsIgnoreCase(null) || smartcard == null) {
//				System.out.println("11111111111111111");
				return ResponseEntity.badRequest().body(new MessageResponse("Invalid searchname name"));

			}
			int subid = c.getSubIdBySmartcard(smartcard);
			return getCasformReport(subid, response);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> getDataBysmartcardOrBoxid(String role, String username, int type, String card,
			HttpServletResponse response) {
		try {
			boolean isflag = false;
			int count = 0;

			String result = "Invalid Data";
			SmartcardAllocation sal = new SmartcardAllocation();
			if (type == 1) {
				count = smartcardalloctionRepository.getSmartCount(card);
			} else {
				count = smartcardalloctionRepository.getBoxCount(card);
			}
			if (count > 0) {
				isflag = true;
				if (type == 1) {
					sal = smartcardalloctionRepository.getBySmartcard(card);

				} else {
					sal = smartcardalloctionRepository.getByBoxid(card);
				}

				result = "Success";
			}
			Map<String, Object> responseMap = new HashMap<>();

			boolean isreplace = false;
			if (sal.getCastype() == dt.rcas || sal.getCastype() == dt.fcas) {
				isreplace = true;
			}
			responseMap.put("flag", isflag);
			responseMap.put("smartcard", sal.getSmartcard());
			responseMap.put("boxid", sal.getBoxid());
			responseMap.put("isreplace", isreplace);
			responseMap.put("result", result);
			return ResponseEntity.ok(responseMap);
		} catch (Exception e) {
			System.out.println("visible " + e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Erro to Visible Data :" + e.getMessage());
		}
	}

	public ResponseEntity<?> SmartcardChange(String role, String username, String oldsmartcard, String newsmartcard,
			String boxid, int type, HttpServletRequest httprequest) {
		String result = "";
		try {

			SmartcardAllocation sl = smartcardalloctionRepository.getBySmartcard(oldsmartcard);
			int castype = sl != null ? sl.getCastype() : 0;
			castype = (castype == 8) ? 1 : castype;// modified by jl

//			int castype = subscriberaccountsRepository.findBySmartcard(oldsmartcard).getCastype();

			int length = c.getmastercastype(castype).getSmartcardLength();
			int new_smart_count = smartcardalloctionRepository.getSmartCount(newsmartcard);

			if (newsmartcard.length() == length && new_smart_count == 0) {

				Integer status = subscriberaccountsRepository.getStatusBySmartcard(newsmartcard);
				status = status != null ? status : 0;
				SubscriberInfo subinfo = new SubscriberInfo();
				if (status != 0)// active card
				{
					subinfo = pm.getSubscriberInfo(oldsmartcard, role, 0, type, httprequest.getRemoteAddr(),
							is.issmboxchange);
				}
				result = casapi.smartcardChange(oldsmartcard, newsmartcard, boxid, httprequest.getRemoteAddr(), castype,
						subinfo);
				if (result.contains("Success")) {
					return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
				} else {
					result = "Smartcard Change " + result;
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
				}
			} else if (newsmartcard.length() != length) {
				result = "Please Enter Valid Smartcard , Smartcard Length Should be " + length;
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
			} else {
				result = "Please Enter Valid Smartcard , Smartcard Already Exist";
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
			}

		} catch (Exception e) {
			System.out.println("Exception in change smartcard or boxid:" + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	public ResponseEntity<?> BoxChange(String role, String username, String oldboxid, String newboxid, String smartcard,
			HttpServletRequest httprequest) {
		String result = "";
		try {
			SmartcardAllocation sl = smartcardalloctionRepository.getBySmartcard(smartcard);
			int castype = sl != null ? sl.getCastype() : 0;
			castype = (castype == 8) ? 1 : castype;// modified by jl

//			int castype = subscriberaccountsRepository.findBySmartcard(smartcard).getCastype();

			int length = c.getmastercastype(castype).getBoxLength();
			int new_box_count = smartcardalloctionRepository.getBoxCount(newboxid);

			if (newboxid.length() == length && new_box_count == 0) {

				result = casapi.BoxChange(oldboxid, newboxid, smartcard, httprequest.getRemoteAddr(), castype);
				if (result.contains("Success")) {
					return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
				} else {
					result = "Box Change " + result;
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
				}
			} else if (newboxid.length() != length) {
				result = "Please Enter Valid Box , Box Length Should be " + length;
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
			} else {
				result = "Please Enter Valid Box , Box Already Exist";
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
			}

		} catch (Exception e) {
			System.out.println("Exception in change smartcard or boxid:" + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getSmartcardBoxidList(int type) {
		List<smartcardboxidchangeDTO> list = new ArrayList<>();
		try {
			if (type == 1) {
				list = boxupdatehistoryRepository.getSmartcardList();

			} else {
				list = boxupdatehistoryRepository.getBoxidList();

			}
			if (list.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
			}
			return ResponseEntity.ok(list);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> subscriberOnlineInitialRequest(double amount, int subid, HttpServletRequest request) {
		List<Map<String, Object>> list = new ArrayList<>();
		try {

			String apiresponse = "";
			if (subid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check subid"));
			}
			if (amount == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check amount"));
			}
			Master mast = c.getmaster();
			if (amount < mast.getMinimumBalance().doubleValue()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please Enter the amount above: " + mast.getMinimumBalance()));
			}
			SubscriberMst sub = subscribermstRepository.getSubscriberDetails(subid);

			if (sub == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Subscriber Not Found"));
			}
			PaymentGatewayMaster pm = paymentgatewaymasterRepository.activePayment(sub.getOperatorid());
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
				String s1 = pm.getApikey().trim() + "|" + txnid.trim() + "|" + amount + "|subscriberrecharge|"
						+ sub.getCustomername().trim() + "|" + sub.getEmail().trim() + "|||||||||||"
						+ pm.getIv().trim();
				System.out.println("HASH S1-------" + s1);

				String hash = c.encryptThisString(s1);

				HashMap<String, String> m = new HashMap<>();
				m.put("key", pm.getApikey());
				m.put("txnid", txnid);
				m.put("amount", String.valueOf(amount));
				m.put("productinfo", "subscriberrecharge");
				m.put("firstname", sub.getCustomername());
				m.put("phone", String.valueOf(sub.getMobileno()));
				m.put("email", String.valueOf(sub.getEmail()));
				m.put("sub_merchant_id", pm.getMerchantcode());
				m.put("surl", surl);
				m.put("furl", furl);
				m.put("hash", hash);
				System.out.println("hash trim ---" + hash);

				String url_param = c.getDataString(m);

				System.out.println("insert start -------------" + url_param);

				SubscriberOnlinePaymentLog subl = new SubscriberOnlinePaymentLog(BigDecimal.valueOf(amount), subid,
						sub.getOperatorid(), is.created, sub.getMobileno(), pt.userAgent5, "",
						is.SubOnlineRechargeRemarks, String.valueOf(pt.userAgent5), txnid, pm.getId(),
						Dateformat.getCurrentDatetime());
				subOnlinePaymentRepository.save(subl);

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
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> subscriberOnlineFailurelRecharge(double amount, int subid, String transactionid,
			String paymentstatus, String hash, String role, String username) {

		try {
			if (paymentstatus.equalsIgnoreCase("success") || paymentstatus.equalsIgnoreCase("Transaction Success")
					|| paymentstatus.equalsIgnoreCase("Transaction successful")) {
				String remarks = role + ":::" + username;
				String result = getSubscriberOnlineSuccessRecharge(amount, subid, transactionid, paymentstatus, hash,
						remarks);
				if (result.contains("Success")) {
					return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
				}
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));

			} else {

				SubscriberOnlinePaymentLog subonl = subOnlinePaymentRepository
						.getSubscriberOnlinePaymentByTransactionIdSubId(transactionid, subid);
				subonl.setRespMsg(is.failedtransaction);
				subonl.setResponse(paymentstatus);
				subonl.setCasresponse(paymentstatus);
				subOnlinePaymentRepository.save(subonl);
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Transaction failed"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	private String getSubscriberOnlineSuccessRecharge(double amount, int subid, String transactionid,
			String paymentstatus, String hash, String remarks) {
		String result = "";

		try {

			SubscriberOnlinePaymentLog subonl = subOnlinePaymentRepository
					.getSubscriberOnlinePaymentByTransactionIdSubId(transactionid, subid);
			subonl.setStatus(paymentstatus);
			subonl.setRespMsg(is.successtransaction);
			subonl.setResponse(paymentstatus);
			subonl.setCasresponse(paymentstatus);
			if (subOnlinePaymentRepository.save(subonl) != null) {

				c.insert_subscriber_recharge_log(amount, subid, remarks, transactionid);

			}
			result = "Transaction Success";
		} catch (Exception e) {
			result = e.getMessage();

		}
		return result;
	}

	@Override
	public ResponseEntity<?> getSubscriberDetails(String role, String username) {
		Map<String, Object> responsemap = new HashMap<>();
		try {

			SubscriberMst sub = subscribermstRepository.getSubscriberByUsername(username);
			if (sub == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Subscriber Not Found"));
			}

			responsemap.put("subid", sub.getId());
			responsemap.put("subscribername", sub.getCustomername());
			responsemap.put("balance", sub.getBalance());
			responsemap.put("contactnumber", sub.getMobileno());
			responsemap.put("address", sub.getAddress());
			responsemap.put("username", sub.getUsername());
			responsemap.put("password", sub.getPassword());
			responsemap.put("email", sub.getEmail());
			responsemap.put("opcontact", sub.getOperatorcontact());
			responsemap.put("operatorid", sub.getOperatorid());
			responsemap.put("areaid", sub.getAreaid());
			responsemap.put("streetid", sub.getStreetid());

			String gatewayname = paymentgatewaymasterRepository.activePayment(sub.getOperatorid()).getGatewayname();
			responsemap.put("gateway_name", gatewayname);
			Boolean onlinepayment = c.getMsoMaster().isPaymentEnable();

			responsemap.put("online_recharge", onlinepayment);
//			responsemap.put("status", 1);
			responsemap.put("month", true);
			responsemap.put("datetodate", false);
			responsemap.put("date", false);
			responsemap.put("is_base", false);
			responsemap.put("live_tv", sub.isIslivetv());
			responsemap.put("product_remove", true);
			responsemap.put("subscription_access", !sub.isIslock());
			responsemap.put("areaname", areamstRepository.getAreanameByid(sub.getAreaid()));
			responsemap.put("streetname", streetmstRepository.getStreetNameByid(sub.getStreetid()));
			responsemap.put("operatorname", operatorRepository.getOpertornameByOpid(sub.getOperatorid()));
			return ResponseEntity.ok(responsemap);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	public ResponseEntity<?> changeSubscriberPassword(String oldpassword, String newpassword, String confirmpassword,
			int subid) {
		try {
			System.out.println("oldpassword: " + oldpassword + ", newpassword: " + newpassword + ", confirmpassword: "
					+ confirmpassword);

			SubscriberMst sub = subscribermstRepository.getSubscriberById(subid);
			if (sub == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Subscriber Not Found"));
			}
			int pcount = subscribermstRepository.checkPassword(newpassword, subid);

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
			else if (!oldpassword.equals(sub.getPassword())) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Old password does not match. Please try again."));
			} else if (pcount > 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Password is already exists"));
			}

			else {
				// If all checks pass, set the new password

				sub.setPassword(newpassword);
				subscribermstRepository.save(sub);

				User u = userRepository.getLoginDetails(sub.getUsername());
				u.setPassword(passwordEncoder.encode(newpassword));
				userRepository.save(u);

				MsoMaster mm = c.getMsoMaster();

				if (mm.isIshybridmso()) {
					ResponseEntity<?> response = hybridClient.PasswordUpdate("ROLE_SUBSCRIBER", sub.getUsername(),
							sub.getHybridid(), newpassword, false);
					System.out.println("response:" + response);
				}

				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Password successfully changed."));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
//	public ResponseEntity<?> generateQrCode(String role, String username, String smartcard) {
//		try {
//			if (smartcard != null && !smartcard.trim().isEmpty() && !"null".equalsIgnoreCase(smartcard)) {
//				SubscriberAccounts sub = subscriberaccountsRepository.getBySmartcard(smartcard);
//				String chipid = smartcardalloctionRepository.getChipid(smartcard);
//				String boxid = sub.getBoxid();
//				int boxlenght = boxid.length();
//				int chipidlength = chipid.length();
//				String qrText = "";
//
//				if (sub.getCastype() == 1) {
//					if ((chipid.equals("0")) || (chipid == null)) {
//						qrText = "0  " + smartcard + " " + boxlenght + " " + boxid;
//					} else {
//						qrText = chipidlength + " " + chipid + " " + smartcard + " " + boxlenght + " " + boxid;
//					}
//
//				} else {
//					qrText = "0  " + smartcard + " 12 " + smartcard;
//				}
//				int width = 300;
//				int height = 300;
//				String destination_path = "";
//				destination_path = "/home/user/QRGenerate";
//
//				File dirchecking = new File(destination_path);
//				if (!dirchecking.exists()) {
//					System.out.println("directory created");
//					dirchecking.mkdirs();
//				} else {
//					System.out.println("Already Created");
//				}
//				String filePath = "/home/user/QRGenerate/" + smartcard + ".png";
//				c.generateQRCodeImage(qrText, width, height, filePath);
//
////				File qrFile = new File(filePath);
////				InputStream stream = new FileInputStream(qrFile);
//				String rename = smartcard + "_QR.png";
//
//				String tofilepath = "/var/www/html/QRGenerate";
//				File dircheck = new File(tofilepath);
//				if (!dircheck.exists()) {
//					dircheck.mkdirs();
//				}
//				String toFile1 = "/var/www/html/QRGenerate/" + rename;
//				Path source = Paths.get(filePath);
//				Path target = Paths.get(toFile1);
//
//				System.out.println("" + filePath);
//				System.out.println("" + toFile1);
//
//				try {
//					Files.copy(source, target);
//					System.out.println("download---------------------");
//
//				} catch (IOException e) {
//					System.out.println("Execption  :" + e);
//					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
//					
//				}
//
//				return ResponseEntity.status(HttpStatus.OK).body(
//						new MessageResponse("QR Code successfully generated and ready for download: " + filePath));
//
//			}
//			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
//		} catch (Exception e) {
//			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
//		}
//
//	}
	public ResponseEntity<?> generateQrCode(String role, String username, String smartcard) {
		try {
			if (smartcard != null && !smartcard.trim().isEmpty() && !"null".equalsIgnoreCase(smartcard)) {
				SubscriberAccounts sub = subscriberaccountsRepository.getBySmartcard(smartcard);
				String chipid = smartcardalloctionRepository.getChipid(smartcard);
				SubscriberMst s = subscribermstRepository.getSubscriberDetails(sub.getSubid());
				String boxid = sub.getBoxid();

				String qrText;
				if (sub.getCastype() == 1) {
					if (chipid == null || chipid.equals("0")) {
						qrText = "0 " + smartcard + " " + boxid.length() + " " + boxid;
					} else {
						qrText = chipid.length() + " " + chipid + " " + smartcard + " " + boxid.length() + " " + boxid;
					}
				} else {
					qrText = "0  " + smartcard + " 12 " + smartcard;
				}

				int width = 400, height = 400;

				String tempDir = "/home/user/QRGenerate";
				Files.createDirectories(Paths.get(tempDir));

				String fileName = smartcard + ".png";
				String filePath = tempDir + "/" + fileName;

//				c.generateQRCodeImage(qrText, width, height, filePath);
				String label = "";
				if (sub.getCastype() == 6) {
					label = smartcard;
				} else {
					label = boxid;
				}

				c.generateQRCodeImage(qrText, label, width, height, filePath.toString());
				// Move to public download directory
				String finalDir = "/var/www/html/QRGenerate";
				Files.createDirectories(Paths.get(finalDir));

				String finalPath = finalDir + "/" + s.getCustomername() + "_QR.png";
				Files.copy(Paths.get(filePath), Paths.get(finalPath), StandardCopyOption.REPLACE_EXISTING);

				return downloadQR(s.getCustomername());
//				return ResponseEntity.ok(
//						new MessageResponse("QR Code generated. Download from: /download-qr?smartcard=" + smartcard));

//				 String filename = smartcard + "_QR.png";
//
//			        return ResponseEntity.ok()
//			                .contentLength(resource.contentLength())
//			                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + "\"")
//			                .contentType(MediaType.APPLICATION_OCTET_STREAM)
//			                .body(resource);
			}

			return ResponseEntity.badRequest().body(new MessageResponse("Invalid smartcard"));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	private ResponseEntity<?> downloadQR(String smartcard) {
		try {
			String filePath = "/var/www/html/QRGenerate/" + smartcard + "_QR.png";
			Path path = Paths.get(filePath);
			if (!Files.exists(path)) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);

			}

			Resource resource = new UrlResource(path.toUri());
			String contentType = Files.probeContentType(path);

			if (contentType == null)
				contentType = "application/octet-stream";

			return ResponseEntity.ok().contentType(MediaType.parseMediaType(contentType))
					.header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + path.getFileName() + "\"")
					.body(resource);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> swapSubscriberSmartcard(String oldsmartcard, String newsmartcard, int type, int retailerid,
			String role, String username, HttpServletRequest request) {
		try {
			if (type != 0 && oldsmartcard != null && !oldsmartcard.trim().isEmpty()
					&& !"null".equalsIgnoreCase(oldsmartcard) && newsmartcard != null && !newsmartcard.trim().isEmpty()
					&& !"null".equalsIgnoreCase(newsmartcard)) {
				ResponseEntity<?> deactivationResponse = DeactivationSmartcard(oldsmartcard, role, username, type,
						request);
//				Object deactbody = deactivationResponse.getBody();
//				HttpStatus deactstatus = deactivationResponse.getStatusCode();
//				String deacresult = (String) deactivationResponse.getBody();
				System.out.println("deacresult:" + deactivationResponse);
				MessageResponse deacResult = (MessageResponse) deactivationResponse.getBody();
				if (deacResult != null && deacResult.getMessage().contains("Success")) {
					SmartcardAllocation al = smartcardalloctionRepository.getBySmartcard(oldsmartcard);
					SmartcardAllocation newobject = smartcardalloctionRepository.getBySmartcard(newsmartcard);

					if (al == null || newobject == null) {
						return ResponseEntity.status(HttpStatus.NOT_FOUND)
								.body(new MessageResponse("Old or New smartcard not found"));
					}

					int id = al.getId();

					String boxid = newobject.getBoxid();
					return smartAllocService.replacesmartcard(id, newsmartcard, boxid);

				}
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Swap Operation Failed"));
			}
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> subscriberOnlineRechargeRazarpayInitialRequest(int subid, double amount, String android,
			String deviceid, String role, int type, HttpServletRequest request) {
		Map<String, Object> map = new HashMap<>();
		try {
			String remarks = "";
			if (type == 1) {
				remarks = role + ":::" + request.getRemoteAddr();
			} else {
				remarks = android + ":" + deviceid;
			}
			if (subid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check subid"));
			}
			if (amount == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check amount"));
			}
			Master mast = c.getmaster();
			if (amount < mast.getMinimumBalance().doubleValue()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please Enter the amount above: " + mast.getMinimumBalance()));
			}
			SubscriberMst sub = subscribermstRepository.getSubscriberDetails(subid);

			if (sub == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Subscriber Not Found"));
			}
			PaymentGatewayMaster pm = paymentgatewaymasterRepository.activePayment(sub.getOperatorid());
			if (pm == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Gateway id not available"));
			}
			Operator op = operatorRepository.getOperatorByOperatorId(sub.getOperatorid());
			if (op == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Operator not available"));
			}
			String TRANSACTION_ID = c.generate_tid(14);
			TRANSACTION_ID = "rzp_" + TRANSACTION_ID;

			SubscriberOnlinePaymentLog subol = new SubscriberOnlinePaymentLog(BigDecimal.valueOf(amount), subid,
					sub.getOperatorid(), is.created, sub.getMobileno(), 3, sub.getSmartcard(), remarks,
					String.valueOf(pt.userAgent5), TRANSACTION_ID, pm.getId(), Dateformat.getcurrentdatetime());
			if (subOnlinePaymentRepository.save(subol) != null) {
				RazorpayClient razorpay = new RazorpayClient(pm.getIv(), pm.getApikey()); // key_id,key_secret
				JSONObject orderRequest = new JSONObject();
				orderRequest.put("amount", (amount * 100)); // amount in the smallest currency unit
				orderRequest.put("currency", pm.getCurrencycode());
				orderRequest.put("receipt", TRANSACTION_ID);
				Order orders = razorpay.orders.create(orderRequest);
				JSONObject json = orders.toJson();

				System.out.println("Order Id :" + json.getString("id"));// given by razorpay
				System.out.println("receipt" + json.getString("receipt"));
				System.out.println("status:" + json.getString("status"));
				System.out.println("amount:" + json.get("amount"));

				SubscriberOnlinePaymentLog subl = subOnlinePaymentRepository.getbytxnid(TRANSACTION_ID);
				subl.setExtra1(json.getString("id"));// orderid
				subOnlinePaymentRepository.save(subl);

				if (c.checkIsOnlineOperator(sub.getOperatorid())) {
					map.put("key", op.getApiKey());
					map.put("iv", op.getSalt());
					map.put("merchant_code", "61751");
				} else {

					map.put("key", pm.getApikey());
					map.put("iv", pm.getIv());
					map.put("merchant_code", pm.getMerchantcode());
				}
				map.put("orderid", json.getString("id"));
				map.put("scheme_code", pm.getRequestdetail());
				map.put("currency", pm.getCurrencycode());
				map.put("merchant_transaction_id", TRANSACTION_ID);
				map.put("locator_url", pm.getLocatorurl());
				map.put("area", sub.getAreaname());

				map.put("name", sub.getCustomername());

				map.put("contact", sub.getMobileno());
				map.put("order_status", true);
				map.put("order_response", "Order initiated successfully");
				map.put("admin_logo", "http://192.168.70.100/online_payment/checkout_rlogo.png");

			}
			return ResponseEntity.ok(map);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}

	public ResponseEntity<?> subscriberOnlineRechargeRazorpayFailureorSuccess(int subid, String orderid,
			String rsmsOrderid, String paymentid, String signature, boolean status, int type, String role,
			String androidid, String deviceid, HttpServletRequest request) {
		try {
			String remarks = "";
			if (type == 1) {
				remarks = role + ":::" + request.getRemoteAddr();
			} else {
				remarks = androidid + ":" + deviceid;
			}

			if (subid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check subid"));
			}
			SubscriberMst sub = subscribermstRepository.getSubscriberDetails(subid);

			if (sub == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Subscriber Not Found"));
			}

			PaymentGatewayMaster pm = paymentgatewaymasterRepository.activePayment(sub.getOperatorid());
			if (pm == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Gateway id not available"));
			}

			String ORDER_ID = "";
			System.out.println("status: " + status + " ORDER_ID: " + ORDER_ID + " OPID: " + subid);
			if (orderid.isEmpty()) {
				ORDER_ID = rsmsOrderid;
			} else {
				ORDER_ID = orderid;
			}

			if (status == true) {

				String generated_signature = Signature.calculateRFC2104HMAC(ORDER_ID + "|" + paymentid, pm.getApikey());

				System.out.println("signature:" + signature);
				System.out.println("generated_signature:" + generated_signature);

				if (generated_signature.equals(signature)) {
					System.out.println("payment is successful");
					if (c.SubscriberSuccess(paymentid, ORDER_ID, subid, "Success", "Transaction successful", remarks, 0,
							signature, generated_signature)) {

						return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Success"));

					} else {
						SubscriberOnlinePaymentLog subol = subOnlinePaymentRepository
								.getSubscriberOnlinePaymentLogBySubidOrderid(subid, ORDER_ID);

						c.updateSubscriberPaymentLog(subol, signature + "|" + generated_signature, "",
								is.paymentLogRemarks1, remarks, is.attemptRemarks);

						return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Failed"));

					}
				} else {

					SubscriberOnlinePaymentLog subol = subOnlinePaymentRepository
							.getSubscriberOnlinePaymentLogBySubidOrderid(subid, ORDER_ID);

					c.updateSubscriberPaymentLog(subol,
							ORDER_ID + "|" + paymentid + "|" + signature + "|" + generated_signature, "",
							is.failedtransaction, remarks, is.failedRemarks);

					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Failed"));

				}
			} else {
				System.out.println("signature: " + signature);
				if (signature.contains("Payment processing cancelled by user")) {

					SubscriberOnlinePaymentLog subol = subOnlinePaymentRepository
							.getSubscriberOnlinePaymentLogBySubidOrderid(subid, ORDER_ID);

					c.updateSubscriberPaymentLog(subol, "", signature, is.paymenCanceledRemarks, remarks,
							is.attemptRemarks);

					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Failed"));

				} else if (signature.contains("Payment already done for this order.")) {

					if (c.SubscriberSuccess(paymentid, ORDER_ID, subid, "Pending Paid",
							"Payment already done for this order", remarks, 0, signature, "")) {

						return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Success"));
					} else {

						SubscriberOnlinePaymentLog subol = subOnlinePaymentRepository
								.getSubscriberOnlinePaymentLogBySubidOrderid(subid, ORDER_ID);

						c.updateSubscriberPaymentLog(subol, signature + "|" + ORDER_ID + "|" + paymentid, "",
								is.paymentLogRemarks1, remarks, is.attemptRemarks);

						return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Failed"));

					}
				} else {
					signature = signature.toLowerCase();
					if (signature.toLowerCase().contains("cancelled")) {

						SubscriberOnlinePaymentLog subol = subOnlinePaymentRepository
								.getSubscriberOnlinePaymentLogBySubidOrderid(subid, ORDER_ID);

						c.updateSubscriberPaymentLog(subol, "", signature, is.paymentCancel, remarks,
								is.attemptRemarks);
					} else {
						SubscriberOnlinePaymentLog subol = subOnlinePaymentRepository
								.getSubscriberOnlinePaymentLogBySubidOrderid(subid, ORDER_ID);

						c.updateSubscriberPaymentLog(subol, "", signature, is.failedtransaction, remarks,
								is.failedRemarks);

					}
				}
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Failed"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}

	public ResponseEntity<?> subscriberAgripayOnlineRechargeRequest(int subid, String smartcard, String android_id,
			String device_id, int type, String role, double amount, HttpServletRequest request)

	{
		Map<String, Object> map = new HashMap<>();
		try {
			String remarks = "";
			if (type == 1) {
				remarks = role + ":::" + request.getRemoteAddr();
			} else {
				remarks = "Subscriber Mobile:" + android_id + ":" + device_id;
			}

			if (subid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check subid"));
			}
			SubscriberMst sub = subscribermstRepository.getSubscriberDetails(subid);

			if (sub == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Subscriber Not Found"));
			}
			if (amount == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check amount"));
			}
			Master mast = c.getmaster();
			if (amount < mast.getMinimumBalance().doubleValue()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please Enter the amount above: " + mast.getMinimumBalance()));
			}
			PaymentGatewayMaster pm = paymentgatewaymasterRepository.activePayment(sub.getOperatorid());
			if (pm == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Gateway id not available"));
			}
			Operator op = operatorRepository.getOperatorByOperatorId(sub.getOperatorid());
			if (op == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Operator not available"));
			}

			String TRANSACTION_ID = c.generate_tid(14);
			TRANSACTION_ID = "AGP" + subid + "0" + TRANSACTION_ID;

			SubscriberOnlinePaymentLog subol = new SubscriberOnlinePaymentLog(BigDecimal.valueOf(amount), subid,
					sub.getOperatorid(), is.pendingRemarks, sub.getMobileno(), 1, sub.getSmartcard(), remarks,
					String.valueOf(pt.userAgent5), TRANSACTION_ID, pm.getId(), Dateformat.getcurrentdatetime());

			if (subOnlinePaymentRepository.save(subol) != null) {

				map.put("key", pm.getApikey());
				map.put("iv", pm.getIv());
				map.put("merchant_code", pm.getMerchantcode());
				map.put("scheme_code", pm.getRequestdetail());
				map.put("currency", pm.getCurrencycode());
				map.put("merchant_transaction_id", TRANSACTION_ID);
				map.put("locator_url", pm.getLocatorurl());
				map.put("area", sub.getAreaname());
				map.put("pincode", op.getPincode());
				map.put("state", op.getState());
				map.put("name", sub.getCustomername());
				map.put("mail", "nomail@gmail.com");
				map.put("contact", sub.getMobileno());

				return ResponseEntity.ok(map);
			}
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please Try Again Later"));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}

	public ResponseEntity<?> subscriberAgripayRechargeSuccessorFailure(int subid, String tspl_responce,
			String android_id, String device_id, int type, String role, HttpServletRequest request) {
		try {

			String remarks = "";
			if (type == 1) {
				remarks = role + ":::" + request.getRemoteAddr();
			} else {
				remarks = android_id + ":" + device_id;
			}
			if (subid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check subid"));
			}
			SubscriberMst sub = subscribermstRepository.getSubscriberDetails(subid);

			if (sub == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Subscriber Not Found"));
			}
			String transaction_id = "null";
			String status_code = "CANCEL/FAILED";
			String txnmsg = "CANCEL/FAILED";
			JSONParser parser = new JSONParser();
			try {
				JSONObject json = (JSONObject) parser.parse(tspl_responce);
				json = (JSONObject) json.get("payment_response");
				status_code = json.get("response_code").toString();
				txnmsg = (String) json.get("response_message");
				transaction_id = (String) json.get("order_id");
			} catch (Exception e) {
			} finally {
				if (transaction_id.equals("null")) {
					JSONObject json = null;
					try {
						json = (JSONObject) parser.parse(tspl_responce);
					} catch (ParseException ex) {
						System.out.println("exception:" + ex.getMessage());
					}
					status_code = json.get("response_code").toString();
					txnmsg = (String) json.get("response_message");
					transaction_id = (String) json.get("order_id");
				}
			}

			SubscriberOnlinePaymentLog subol = subOnlinePaymentRepository.getbytxnid(transaction_id);
			String status = subol.getStatus();

			if (status.equalsIgnoreCase("Pending")) {
				if (txnmsg.equalsIgnoreCase("Transaction successful")) {
					status = "Success";
				} else {
					status = "Failed";
				}

				SubscriberOnlinePaymentLog obj = subOnlinePaymentRepository
						.getSubscriberOnlinePaymentByTransactionIdSubId(transaction_id, subid);

				obj.setStatus(status);
				obj.setCasresponse(is.pendingRemarks);
				obj.setResponse(status_code);
				obj.setRespMsg(txnmsg);
				obj.setTEndTime(Dateformat.getCurrentDatetime());
				subOnlinePaymentRepository.save(obj);

			}

			if (status.equalsIgnoreCase("Success")) {

				c.insert_subscriber_recharge_log(subol.getAmount().doubleValue(), subid, remarks, transaction_id);

				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Success"));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Subscriber Payment Failed"));

			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getDashboardCaswiseBoxDetails(String role) {
		List<Map<String, Object>> responseMap = new ArrayList<>();
		try {
			boolean isreception = role.equals("ROLE_RECEPTION") ? true : false;
			responseMap = isreception ? smartcardalloctionRepository.getReceptionCaswiseBoxDetails()
					: smartcardalloctionRepository.getAllCaswiseBoxDetails();

			if (responseMap.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
			} else {
				return ResponseEntity.ok(responseMap);

			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getDashboardMonthwiseFirstTimeActivationDetails(String role) {
		List<Map<String, Object>> responseMap = new ArrayList<>();
		try {
			List<String> months = Dateformat.getLastFourMonths();
			boolean isreception = is.rolereception.equals(role);

			int year = Dateformat.getcurrentyear();
			for (String s : months) {
				int month = Integer.parseInt(s);
				System.out.println("MONTH:" + month);
				int activationcount = isreception
						? subscriberaccountsRepository.getReceptionMonthwiseFirsttimeActCount(month, year)
						: subscriberaccountsRepository.getAllMonthwiseFirsttimeActCount(month, year);
				System.out.println("activationcount:" + activationcount);
				String monthname = Dateformat.getmonth1(month);
				Map<String, Object> map = new HashMap<>();
				map.put("Month", monthname);
				map.put("count", activationcount);
				responseMap.add(map);
			}
			if (responseMap.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
			} else {
				return ResponseEntity.ok(responseMap);
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> createSubscriberConfirmation(SubscriberCreateRequest subscriber) {
		boolean result = false;
		try {
			if (subscriber.getCustomername() == null || subscriber.getCustomername().isEmpty()
//					|| subscriber.getCustomernamelast().isEmpty() || subscriber.getCustomernamelast() == null
					|| subscriber.getFathername() == null || subscriber.getFathername().isEmpty()
					|| subscriber.getDateofbirth() == null || subscriber.getDateofbirth().equals("")
//					|| subscriber.getEmail() == null || subscriber.getEmail().isEmpty()
					|| subscriber.getAddress() == null || subscriber.getAddress().isEmpty()
					|| subscriber.getInstalladdress() == null || subscriber.getInstalladdress().isEmpty()
					|| subscriber.getMobileno() == null || subscriber.getMobileno().isEmpty()
					|| subscriber.getAddressprooftypeid() == 0 || subscriber.getAddressproof() == null
					|| subscriber.getAddressproof().isEmpty()
//					|| subscriber.getCasformid() == null || subscriber.getCasformid().isEmpty()
					|| subscriber.getAreaid() == 0 || subscriber.getOperatorid() == 0 || subscriber.getStreetid() == 0
					|| subscriber.getFormsubmissiondate() == null || subscriber.getFormsubmissiondate().equals("")) {

				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));

			} else {
				IsactiveService is = new IsactiveService();
				int ecount = subscribermstRepository.getCountByEmail(subscriber.getEmail());
				if (subscriber.getEmail() == null || subscriber.getEmail().equals("null")) {
					ecount = 0;
					String email = generateemail(subscriber.getCustomername(), subscriber.getCustomernamelast(),
							"gmail.com");
					subscriber.setEmail(email);
				}
				if (subscriber.getCustomernamelast() == null || subscriber.getCustomernamelast().isEmpty()
						|| subscriber.getFathername() == null || subscriber.getFathername().isEmpty()) {
					subscriber.setCustomernamelast("s");
					subscriber.setFathername("f");
				}
				int mcount = subscribermstRepository.getCountByMobile(subscriber.getMobileno());
				int addressproof = subscribermstRepository.getCountByAddressProof(subscriber.getAddressproof());
				//
				if ((subscriber.getIdproof().equals("0") || subscriber.getIdproof().equals(""))
						&& subscriber.getIdprooftypeid() == 0) {
					int idproofid = idprooftypemstRepository.getIdProofOthers();
					subscriber.setIdprooftypeid(idproofid);
					String idproofnum = c.generateidproofid();
					subscriber.setIdproof(idproofnum);

				}
				//
				int idproof = subscribermstRepository.getCountByIdProof(subscriber.getIdproof());
				int uemailcount = userRepository.existsByEmail(subscriber.getEmail()) ? 1 : 0;
				if (uemailcount == 1) {
					String email = generateemail(subscriber.getCustomername(), subscriber.getCustomernamelast(),
							"gmail.com");
					subscriber.setEmail(email);
				}

				String casformid = "";
				if (subscriber.getCasformid() == null || subscriber.getCasformid().equals("null")
						|| subscriber.getCasformid().isEmpty()) {
					casformid = c.generateCasformid();
					subscriber.setCasformid(casformid);

				}
				int casformcount = subscribermstRepository.getCountByCasform(subscriber.getCasformid());
				ecount = subscribermstRepository.getCountByEmail(subscriber.getEmail());
				System.out.println("ecount:" + ecount + "mcount:" + mcount + "addproof" + addressproof + "idproof"
						+ idproof + "casformcount" + casformcount);

				checkConditions(mcount, ecount, addressproof, idproof, casformcount);

				if (ecount != 1 && mcount != 1 && addressproof != 1 && idproof != 1 && casformcount != 1) {

					result = true;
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
			return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Success"));

		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new MessageResponse("Subscriber Confirmation Failed"));

		}
	}

	@Override
	public ResponseEntity<?> QRSmartcardMigration(String role, String username, String smartcard, int operatorid,
			int subid, String android_id, String device_id, HttpServletRequest httprequest) {
		try {
			String result = "Invalid Smartcard";
			String remarks = android_id + ":::" + device_id;
			MsoMaster mm = c.getMsoMaster();
			String msoid = mm.getMsoUserid();
			String password = mm.getMsoMasterPassword();
			if (smartcard.contains("-")) {
				smartcard = smartcard.replace("-", "");
			}
			System.out.println("smartcard:" + smartcard);
			int checkcount = smartcardalloctionRepository.checkSmartUnderOpid(smartcard, operatorid);
			if (checkcount == 1) {
				int oldsubid = c.getSubId_By_Smartcard(smartcard);
				int checkexpiry = subscribermstRepository.checkExpiryCount(subid);
				int checksmartcard = smartcardalloctionRepository.checkCountBySmartcard(smartcard);
				String boxid = smartcardalloctionRepository.getBoxidBySmartcard(smartcard);
				SubscriberMst subscriber = subscribermstRepository.getSubById(subid);
				if (checkexpiry == 1 && checksmartcard == 1) {

					String packageid = "857";
					String plan = subscribermstRepository.getExpiryDateBySubid(subid);

					result = a.insert_smartcard(smartcard, boxid, operatorid, subid, is.true_isactive,
							is.false_isactive, msoid, password, subscriber, is.pin, is.false_isactive);
					if (result.contains("Success")) {

						if (subscriberaccountsRepository.checkSmartcardStatus(smartcard) > 0) {

							AmountCalculationByPlan amounc = c.getAmountCalculationByPlan(2, packageid, plan, 1, "",
									smartcard);
							double amount = amounc.getAmount();

							SubscriptionActivation sub = new SubscriptionActivation();

							sub.setBilltype(2);
							sub.setPaidamt(0.00);
							sub.setDueamt(amount);
							sub.setPackageid(Integer.parseInt(packageid));
							sub.setPlan(plan);
							sub.setPlantype(2);
							sub.setSmartcard(smartcard);
							sub.setRole(role);
							sub.setUsername(username);
							sub.setType(1);
							sub.setUseragentremarks(remarks);
							sub.setRetailerid(0);
							sub.setComments(is.qrComments);
							sub.setIscollected(false);
							List<SubscriptionActivation> list = Collections.singletonList(sub);// this is common for
																								// bulk activation so
																								// format to list
							SubscriberInfo subinfo = pm.firsttimeactivation(smartcard, Integer.parseInt(packageid),
									amounc.getAmount(), 2, 0, 1, amounc.getViewabledays(), amounc.getDayperview(),
									httprequest.getRemoteAddr(), remarks, new ArrayList<>(), 2, plan);

							boolean checkbal = c.checkUseragentBalance(2, smartcard, String.valueOf(packageid), 0,
									subinfo);

							Map<String, String> resultMap = checkbal
									? casapi.FirsttimeActivation(list, httprequest.getRemoteAddr())
									: Collections.singletonMap(smartcard, "Please Recharge");
							result = resultMap.getOrDefault(smartcard, "UNKNOWN ERROR");

						} else {
							result = "BOX IS ALREDY ACTIVATED";

						}

					} else {
						result = result;
					}

				} else if (oldsubid == 0) {

					result = a.insert_smartcard(smartcard, boxid, operatorid, subid, is.true_isactive,
							is.false_isactive, msoid, password, subscriber, is.pin, is.false_isactive);
				} else {
					result = a.change_lco_subscriber(smartcard, operatorid, subid, msoid, password, role, 0,
							httprequest.getRemoteAddr(), remarks);// 0 is retailerid

				}

				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> updateAccountInformationIcas(String smartcard, String role, String username) {
		String result = "";
		try {
			boolean status = c.checkSmartcardStatus(smartcard);
			if (!status) {
				SmartcardAllocation sm = c.getSmartcardAllocationBySmartcard(smartcard);

				if (sm == null) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Given smartcard not available"));
				}
				SubscriberMst sub = subscribermstRepository.getSubById(sm.getSubid());
				if (sub == null) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Given Subscriber is Not Found"));
				}

				Operator op = operatorRepository.getOperatorByOperatorId(sm.getOperatorid());
				if (op == null) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Given Smartcard Operator not Found"));
				}

				if (sm.getCastype() == dt.icas) {
					result = casapi.updateAccountInfoIcas(sub.getCustomername(), sub.getCustomernamelast(), smartcard,
							sub.getMobileno(), String.valueOf(sub.getPincode()), sub.getGroupid(),
							String.valueOf(sub.getOperatorid()));
					System.out.println("result:" + result);
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("This operation not available for this castype"));
				}

				if (result.contains("Success")) {
					return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
				}
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));

			}
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new MessageResponse("Given smartcard is not in active status"));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getSmartcardDetails(String role, String username, String smartcard, String hybridid) {
		Map<String, Object> responseMap = new HashMap<>();
		try {

			Long hybid = Long.parseLong(hybridid);

			if (smartcard.equals("0") && hybid != 0) {

				int subid = subscribermstRepository.getSubIdByHybridid(hybid);
				responseMap = c.getNewstatusDetailsbyHybridid(hybid, subid, role, 2);// for 2 is mobile application
			} else {
				int type = 0;
				int scount = c.getCountBySmartcard(smartcard);
				int bcount = c.getCountByBoxId(smartcard);
				int subid = 0;
				if (scount == 1) {
					type = 1;
					subid = c.getSubIdBySmartcard(smartcard);

				} else if (bcount == 1) {
					type = 2;
					subid = c.getSubIdByBoxid(smartcard);
				}

				if (type == 2) {
					if (!subscriberaccountsRepository.checkIsblockBoxId(smartcard)) {
						responseMap = ShowBoxDetails(smartcard, subid, role, username, 2);// mobile application
					}

				} else {

					boolean isBlocked = subscriberaccountsRepository.checkIsblockSmartcard(smartcard);
					if (!isBlocked) {
						System.out.println("smartcard:" + smartcard);
						responseMap = ShowMobileAppSmartcardDetails(smartcard, subid, role, username);
					} else {
						responseMap = ShowBlockSmartcardDetails(smartcard, subid, role, 2);// mobile application
					}

				}

			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

		return ResponseEntity.ok(responseMap);
	}

	public Map<String, Object> ShowMobileAppSmartcardDetails(String smartcard, int subid, String role,
			String username) {
		Map<String, Object> responseMap = new HashMap<>();
		try {

			int useragent = c.getUseragentByRole(role);
			System.out.println("smartcard search start:**********************" + subid);
//			List<SmartcardDTO> smartcardList = subscriberaccountsRepository.getSmartcardListForNewSubBySubId(subid);

			List<String> pairsmartcardlist = c.getPairdSmartcardOrBoxidlist(pt.unpairsmartcard);// type 1 is smartcard
																								// pair list

			List<String> pairboxidlist = c.getPairdSmartcardOrBoxidlist(pt.unpairboxid);// type 2 is boxid pair list

			boolean isEmi = smartcardalloctionRepository.checkEmibySmartcard(smartcard);

			SubscriberAccounts subdetails = c.getSubAccountsDetailsBySmartcard(smartcard);
			System.out.println("status:" + subdetails.getStatus());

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
//				System.out.println("useragent:" + userAgent);
				SmartcardDetails smartDet = new SmartcardDetails();
				// getting smartcard recharge information

				smartcardRecharge sm = c.getSmartcardInfo(smartcard, userAgent);
//				System.out.println("smartInfo**:" + sm);
				SmartcardPackage sp = c.getSmartcardPackage(smartcard);
				double sum_lco_amount = 0.00;
				PackageMaster packObj = new PackageMaster();
				// getting smartcard package information
				smartcardRecharge smartInfo = c.getSmartcardInfo(smartcard, userAgent);
				SubscriberMst sub = c.getSubscriberMstDetailsbySubId(subid);
				System.out.println("sub:" + sub);
				String boxid = subscriberaccountsRepository.getBySmartcard(smartcard).getBoxid();

				int smartcount = c.getCountBySmartcard(smartcard);
				int boxcount = c.getCountByBoxId(boxid);
				boolean issuspend = c.getOperatorSuspend(sub.getOperatorid());

				System.out.println(
						"smartcount**********:" + smartcount + "boxcount:" + boxcount + "issuspend:" + issuspend);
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
				System.out.println("days:" + days);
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

				String casname = subscriberaccountsRepository.getCasnameBySmartcard(smartcard);
				System.out.println("casname:" + casname); // set the value
				QuickOperationDetails qc = new QuickOperationDetails();
				if (smarts.contains("null")) {
					qc.setSmartcard("No Smartcard");
				} else {
					qc.setSmartcard(smartcard);
				}
				qc.setCasname(casname);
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
				double opbalance = 0;
				if (userAgent == 4) {
					RetailerMaster rm = retailmasterRepository.getRetailerByUsername(username);
					if (rm == null) {
						return new HashMap<>();
					}
					opbalance = c.getSublcoBalance(rm.getRetailerId());
				} else {
					opbalance = c.getOperatorBalance(sub.getOperatorid());
				}

				qc.setOpbalance(opbalance);

				qc.setAddressproofname(sub.getProoftypename());
				qc.setIdproofname(sub.getAddresstypename());
				qc.setHybridid(sub.getHybridid());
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
				qc.setIssuspend(issuspend);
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
				System.out.println("packDateObj*****" + packDateObj);
				System.out.println("packdateobj*****" + packDateObj);
				if (packDateObj != null) {
					noOfDays = Dateformat.get_No_Of_Days(packDateObj.getExpirydate(), Dateformat.getTodayDate());
					qc.setNoofdays(noOfDays);
					qc.setMonthupstr(Dateformat.getmonth1(packDateObj.getMonthup()));
					qc.setMonthexpstr(Dateformat.getmonth1(packDateObj.getMonthexp()));
					System.out.println("lastupdatedate:" + packDateObj.getUpdateddate());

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

				qc.setActivationdate(subdetails.getActivationdate());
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
				if (sp != null) {
					qc.setIsrecuring(sp.isIsrecuring());
				} else {
					qc.setIsrecuring(is.false_isactive);
				}
				qc.setBaseplan(baseplan);
				qc.setCardbalance(c.getcardbalance(smartcard, userAgent));
				qc.setSumlcoamount(sum_lco_amount);
				Integer bulkstatus = c.getBulkStatus(sub.getOperatorid());
				System.out.println("bulkstatus****:" + bulkstatus);
				if (bulkstatus == 1) {
					qc.setStatusSus(is.true_isactive);
				} else {
					qc.setStatusSus(is.false_isactive);
				}
				qc.setShowPairUnpair(is.false_isactive);
				if (smartcount == 1 && boxcount == 1) {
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

				if (subdetails.getStatus() != 0) {
					SubscriberAccounts sa = subscriberaccountsRepository.getBySubAccountsSmartcard(smartcard);
					String oldexpirydate = "";
					if (sa.getSuspendstatus()) {
						smartcardRecharge sr = smartcardrechargeRepository.getBySmartcardLastRecord(smartcard);
						oldexpirydate = sr != null ? sr.getOldExpiryDate() : "";
					} else {
						oldexpirydate = "";
					}

					qc.setOldexpirydate(oldexpirydate);
				} else {
					qc.setOldexpirydate("");
				}

				qc.setSmartcardlist(pairsmartcardlist);
				qc.setBoxidlist(pairboxidlist);
				responseMap.put("subscriberdetails", qc);
				responseMap.put("managepacklist_notexp", managepacklist_notexp);
				responseMap.put("smartcardlist", new ArrayList<>());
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
			System.out
					.println("Exception in ShowMobileAppSmartcardDetails in subsciber service impl:" + e.getMessage());
		}
		return responseMap;
	}

	@Override
	public ResponseEntity<?> getSmartcardList(String role, String username, Long hybridid) {
		try {
			if (hybridid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your hybridid"));
			}

			Integer subid = subscribermstRepository.getSubIdByHybridid(hybridid);

			if (subid == 0 || subid == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Subscriber is not available for given hybridid"));
			}

			List<String> smartcardList = subscriberaccountsRepository.getSmartcardListBySubid(subid);

			if (smartcardList.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
			}
			return ResponseEntity.ok(smartcardList);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}
	
public ResponseEntity<?> SignoutDevice(String smartcard,HttpServletRequest httprequest){
		
		String result = "";
		try {
			result=rdrmapi.SignOutFromDevice(smartcard);
				System.out.println("result" + result);
			
			if (result.contains("Success")) {
				String androidid=subscriberaccountsRepository.getAndroidIdBySmartcard(smartcard);
				subscriberaccountsRepository.update_subscriber_accounts_AndroidId(smartcard);
				DepairVc depair=new DepairVc();
				depair.setAndroidid(result);
				depair.setVc(smartcard);
				depair.setUpdateddate(Dateformat.getCurrentDatetime());
				depairvcRepository.save(depair);
				rdrmapi.SignoutDeviceFromIPTV(androidid);
				
				
				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}
	
	
	public ResponseEntity<?> GetOperatorListNotInStream() {
		Map<String, Integer> responseMap = new HashMap<>();
		try {
			List<Operator> listobj=operatorRepository.getStreamingOperator();																// distributor
			for (Operator o : listobj) {
				String key = o.getOperatorname() + "(" + o.getOperatorid() + ")";
				responseMap.put(key, o.getOperatorid());
			}
			if (responseMap.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
			} else {
				return ResponseEntity.ok(responseMap);
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}
	

	public ResponseEntity<?> UpdateOperatorStreamUrl(String streamurl,int operatorid,int id) {

		

		if (operatorStreamdataRepository.existsById(id) > 0) {
			
			if (!operatorStreamdataRepository.checkStreamUrl(streamurl,id)) {
				return ResponseEntity.badRequest().body(new MessageResponse("streamurl Already Exists"));
			}
			
			String result=rdrmapi.OperatorStreamUrl(operatorid,streamurl);
			if(result.contains("Success")) {
			OperatorStreamData bm = operatorStreamdataRepository.getById(id);

			bm.setStreamurl(streamurl);
			operatorStreamdataRepository.save(bm);
			return ResponseEntity.ok(new MessageResponse("streamurl Updated Successfully"));
}else {
				
				return ResponseEntity.badRequest().body(new MessageResponse("streamurl not update"));

			}
		} else {

			return ResponseEntity.ok(new MessageResponse("streamurl Not Exists"));
		}

	}
	 public List<OperatorStreamDataResponse> getOperatorStreamData() {

	        List<Object[]> rows = operatorStreamdataRepository.getOperatorStreamRawData();
	        List<OperatorStreamDataResponse> responseList = new ArrayList<>();

	        for (Object[] row : rows) {
	            OperatorStreamDataResponse dto = new OperatorStreamDataResponse();
	            dto.setId(((Number) row[0]).intValue());
	            dto.setOperatorid(((Number) row[1]).intValue());
	            dto.setStreamurl((String) row[2]);
	            dto.setOperatorname((String) row[3]);
	            responseList.add(dto);
	        }
	        return responseList;
	    }

	 public ResponseEntity<?> createOperatorStream(String streamurl,int operatorid) {

			if (operatorStreamdataRepository.existsByOperatorid(operatorid)) {
				return ResponseEntity.badRequest().body(new MessageResponse("The operatorid is already Exists!"));

			} else {
				String result=rdrmapi.OperatorStreamUrl(operatorid,streamurl);
				if(result.contains("Success")) {
				rdrmapi.updatePackageToVC(streamurl, streamurl, streamurl);
				OperatorStreamData streamobj = new OperatorStreamData();
				streamobj.setOperatorid(operatorid);
				streamobj.setStreamurl(streamurl);
				operatorStreamdataRepository.save(streamobj);
				return ResponseEntity.ok(new MessageResponse("Streamurl created successfully!"));
				}else {
					
					return ResponseEntity.badRequest().body(new MessageResponse("streamurl not update"));

				}
			}

		}
	

}
