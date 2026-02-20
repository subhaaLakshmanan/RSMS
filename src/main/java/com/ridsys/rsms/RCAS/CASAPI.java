package com.ridsys.rsms.RCAS;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.hamcrest.core.IsSame;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.ridsys.rsms.ABVCAS.GenerateStreams;
import com.ridsys.rsms.DRMAPI.RdrmApi;
import com.ridsys.rsms.DTO.PackageInformation;
import com.ridsys.rsms.DTO.PackageMasterDTO;
import com.ridsys.rsms.DTO.SmartcardPackageDTO;
import com.ridsys.rsms.DTO.SubscriberAccountsDTO;
import com.ridsys.rsms.DTO.SubscriberDTO;
import com.ridsys.rsms.DTO.SubscriberInfo;
import com.ridsys.rsms.ENSCURITY.GenerateStream1;
import com.ridsys.rsms.ENSCURITY.ResponceObject;
import com.ridsys.rsms.GOCAS.GenerateStreamGOCAS;
import com.ridsys.rsms.ICAS.GenerateStreamICAS;
import com.ridsys.rsms.ICAS.ICAS_API;
import com.ridsys.rsms.KVCAS.GenerateStreamKVCAS;
import com.ridsys.rsms.KVCAS.KVCAS_API;
import com.ridsys.rsms.TELECAS.GenerateStreamTCAS;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.comm.RcasVerify;
import com.ridsys.rsms.comm.differentcastype;
import com.ridsys.rsms.models.AlacarteHistory;
import com.ridsys.rsms.models.AmountCalculationByPlan;
import com.ridsys.rsms.models.Master;
import com.ridsys.rsms.models.MsoMaster;
import com.ridsys.rsms.models.Operator;
import com.ridsys.rsms.models.PackageMaster;
import com.ridsys.rsms.models.Packages;
import com.ridsys.rsms.models.PairHistory;
import com.ridsys.rsms.models.RetailerMaster;
import com.ridsys.rsms.models.SmartcardAllocation;
import com.ridsys.rsms.models.SmartcardPackage;
import com.ridsys.rsms.models.SubscriberAccounts;
import com.ridsys.rsms.models.SubscriberMst;
import com.ridsys.rsms.models.User;
import com.ridsys.rsms.models.operatorMembershipFUP;
import com.ridsys.rsms.models.smartcardRecharge;
import com.ridsys.rsms.repository.AddonpackageLogRepository;
import com.ridsys.rsms.repository.AddonpackageMstRepository;
import com.ridsys.rsms.repository.AlacarteHistoryRepository;
import com.ridsys.rsms.repository.AlacarteLogRepository;
import com.ridsys.rsms.repository.AlacarteRepository;
import com.ridsys.rsms.repository.LcoCommissionMasterRepository;
import com.ridsys.rsms.repository.LcoGroupMasterRepository;
import com.ridsys.rsms.repository.MasterRepository;
import com.ridsys.rsms.repository.MsoMasterRepository;
import com.ridsys.rsms.repository.OperatorRepository;
import com.ridsys.rsms.repository.PackageLogRepository;
import com.ridsys.rsms.repository.PackageMasterRepository;
import com.ridsys.rsms.repository.PackagesRepository;
import com.ridsys.rsms.repository.RechargeLogRepository;
import com.ridsys.rsms.repository.RetailerMasterRepository;
import com.ridsys.rsms.repository.SmartcardAllocationRepository;
import com.ridsys.rsms.repository.SmartcardPackageRepository;
import com.ridsys.rsms.repository.SubscriberAccountsRepository;
import com.ridsys.rsms.repository.SubscriberMstRepository;
import com.ridsys.rsms.repository.UserRepository;
import com.ridsys.rsms.repository.operatorMembershipFUPRepository;
import com.ridsys.rsms.request.SubscriptionActivation;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.IsactiveService;
import com.ridsys.rsms.service.ProductTypeService;

import com.ridsys.rsms.service.Impl.PackageManage;
import com.ridsys.rsms.service.Impl.SubscriberServiceImpl;

import javax.servlet.http.HttpServletRequest;

@Service
public class CASAPI {
	@Autowired
	private CommonClass c;

	@Autowired
	private SmartcardAllocationRepository smartcardallocationRepository;
	@Autowired
	private SubscriberAccountsRepository subscriberaccountsRepository;
	@Autowired
	private PackageMasterRepository packagemasterRepository;
	@Autowired
	private GenerateStream rc;
	@Autowired
	private GenerateStreamGOCAS gc;
	@Autowired
	private GenerateStream1 ec;
	@Autowired
	private GenerateStreams abv;
	@Autowired
	private GenerateStreamTCAS tc;
	@Autowired
	private KVCAS_API kv;
	@Autowired
	private ICAS_API ic;
	@Autowired
	private MasterRepository masterRepository;

	@Autowired
	private LcoGroupMasterRepository lcogroupmasterRepository;
	@Autowired
	private OperatorRepository operatorRepository;
	@Autowired
	private LcoCommissionMasterRepository lcocommissionmasterRepository;
	@Autowired
	private RechargeLogRepository rechargelogRepository;
	@Autowired
	private operatorMembershipFUPRepository operatormembershipfupRepository;
	@Autowired
	private SmartcardPackageRepository smartcardpackageRepository;
	@Autowired
	private SubscriptionType subtype;
	@Autowired
	private ProductTypeService pt;
	@Autowired
	private IsactiveService is;
	@Autowired
	private MsoMasterRepository msomasterRepository;
	@Autowired
	private PackageManage packobj;

	@Autowired
	private RetailerMasterRepository retailermasterRepository;
	@Autowired
	private SubscriberMstRepository subscribermstRepository;

	@Autowired
	private PackageLogRepository packagelogRepository;
	@Autowired
	private AddonpackageMstRepository addonpackagemstRepository;

	@Autowired
	private AddonpackageLogRepository addonpackagelogRepository;

	@Autowired
	private AlacarteRepository alacarteRepository;

	@Autowired
	private AlacarteLogRepository alacartelogRepository;

	@Autowired
	private differentcastype dc;
	@Autowired
	private PackagesRepository packRepository;

	@Autowired
	private SafeViewAPI svcas;

	@Autowired
	private UserRepository userRepository;

	DecimalFormat df3 = new DecimalFormat(".###");
	String mso_id = "";
	String pswd = "";
	private Logger log = LoggerFactory.getLogger(CASAPI.class);
	DecimalFormat df2 = new DecimalFormat("#.##");

	boolean isiptv=false;
	@Autowired
	private RdrmApi rdrmapi;

	public CASAPI(CommonClass c, MsoMasterRepository msomasterRepository, PackageManage packobj) {
		this.c = c;
		this.msomasterRepository = msomasterRepository;
		this.packobj = packobj;
		MsoMaster m = msomasterRepository.getMsoMasterDetails();
		mso_id = m.getMsoUserid();
		pswd = m.getMsoMasterPassword();
		isiptv=m.isIsiptvsms();

	}

	public Map<String, String> FirsttimeActivation(List<SubscriptionActivation> reqobj, String ip) {
//		String result = "";
		Map<String, String> resultMap = new HashMap<>();
		System.out.println("reqobj:" + reqobj);
		try {
			double Olddue_amount = 0.0;
			double emi_amt = 0.0;
			System.out.println("size:" + reqobj.size());
			for (SubscriptionActivation obj : reqobj) {
				String result = "";
				String smartcard = obj.getSmartcard();
				int newPackageId = obj.getPackageid();
				try {
					System.out.println("smartcard:" + smartcard);
					// Calculate amount based on plan
					AmountCalculationByPlan amounc = c.getAmountCalculationByPlan(obj.getPlantype(),
							String.valueOf(obj.getPackageid()), obj.getPlan(), obj.getType(), "", obj.getSmartcard());
					double amount = amounc.getAmount();
					int viewabledays = amounc.getViewabledays();
					double dayperview = amounc.getDayperview();

					// Get user agent and remarks
					int userAgent = c.getUseragentByRole(obj.getRole());
					int retailer_id = obj.getRetailerid();
					String comment = obj.getComments();
//				String userAgentRemarks = c.getUseAgentRemarksByRole(userAgent, obj.getType());
					String userAgentRemarks = obj.getUseragentremarks();
					System.out.println("usergentremarks:" + userAgentRemarks);
					User us = userRepository.getLoginByUsername(obj.getUsername());
					Long userid = us.getId();
					String remarks = userAgentRemarks;

					String username = obj.getUsername();
					List<Integer> addonlist = new ArrayList<>();
					// Get SubscriberInfo object
					com.ridsys.rsms.DTO.SubscriberInfo subinfo = packobj.firsttimeactivation(smartcard, newPackageId,
							amount, userAgent, retailer_id, obj.getType(), viewabledays, dayperview, ip, remarks,
							addonlist, obj.getPlantype(), obj.getPlan());

					System.out.println("msoinfomcecasapi:***********" + subinfo.getMsoIncomes());
					System.out.println("lcoinfomcecasapi:***********" + subinfo.getMsoIncomes());
					// Log subscriber information
					log.info("First time activation: opId={}, intendTo={}, expiryDate={}", subinfo.getOpId(),
							subinfo.getIntendTo(), subinfo.getExpiryDate());

					// Check if EMI is enabled
					boolean isEmi = false;
					Boolean isemi = smartcardallocationRepository.getBySmartcard(smartcard).isIsemi();
					if (isemi != null) {
						isEmi = isemi;
					}
					log.info("Is EMI enabled: {}", isEmi);

					if (userAgent == 4) {

						if (obj.getPlantype() == 1) {
							List<Double> discount_amounts = c.GET_DISCOUNT_DETAILS(subinfo.getOpId(), smartcard,
									String.valueOf(newPackageId), 0, obj.getPlantype(), obj.getPlan(), retailer_id,
									userAgent, 0);
							subinfo.setCustomerPayAmount(discount_amounts.get(1));
							subinfo.setSublcoAmount(discount_amounts.get(4));
						}

						List<Double> discount_amounts = c.GET_DISCOUNT_DETAILS(subinfo.getOpId(), smartcard,
								String.valueOf(newPackageId), 0, obj.getPlantype(), obj.getPlan(), retailer_id,
								userAgent, 0);
						subinfo.setDiscountCusAmount(discount_amounts.get(2));

					}

					if (isEmi) {
						Olddue_amount = smartcardallocationRepository.getBySmartcard(smartcard).getDueamount();
						emi_amt = Double.parseDouble(df3.format(c.getPerDayEMIAmt(smartcard) * subinfo.getDays()));
						System.out.println("emiamount:*****" + emi_amt + "days:" + subinfo.getDays());
						if (emi_amt <= Olddue_amount) {
							result = processActivation(smartcard, newPackageId, subinfo, userAgent, userAgentRemarks,
									retailer_id, isEmi, obj.getBilltype(), obj.getDueamt(), obj.getPaidamt(), comment,
									obj.getPlantype(), obj.getPlan(), obj.getIscollected(), ip, userid, username);
						} else {
							double perDayAmt = pt.bulkperdayemiAmount; // Example value
							int days = (int) (Olddue_amount / perDayAmt);
							result = "Activate for " + days + " Days Only";
							// return ResponseEntity.ok(new MessageResponse("Activate For " + days + " Days
							// Only"));
						}
					} else {
						// Non-EMI logic
						result = processActivation(smartcard, newPackageId, subinfo, userAgent, userAgentRemarks,
								retailer_id, isEmi, obj.getBilltype(), obj.getDueamt(), obj.getPaidamt(), comment,
								obj.getPlantype(), obj.getPlan(), obj.getIscollected(), ip, userid, username);
					}
				} catch (Exception e) {
					log.error("Activation failed for smartcard {}: {}", smartcard, e.getMessage());
					result = "Activation Failed: " + e.getMessage();
				}
				resultMap.put(smartcard, result);
				Thread.sleep(1000);
			}

			// return ResponseEntity.ok(new MessageResponse("Plan Activation Successful!"));

		} catch (Exception e) {
//			log.error("CAS_API.FirsttimeActivation() Exception: ", e);
//			result = "Plan Activation Failed: " + e.getMessage();
			log.error("Bulk FirsttimeActivation failed: ", e);
			for (SubscriptionActivation obj : reqobj) {
				resultMap.put(obj.getSmartcard(), "General failure: " + e.getMessage());
			}
		}

//		log.info("Result: {}", result);

		// return result;
		return resultMap;
	}

	public String ReActivation(List<SubscriptionActivation> reqobj, HttpServletRequest httprequest) {
		String result = "";
		System.out.println("reqobj:" + reqobj);
		try {
			double Olddue_amount = 0.0;
			double emi_amt = 0.0;

			for (SubscriptionActivation obj : reqobj) {
				String smartcard = obj.getSmartcard();
				int newPackageId = obj.getPackageid();

				// Calculate amount based on plan
				AmountCalculationByPlan amounc = c.getAmountCalculationByPlan(obj.getPlantype(),
						String.valueOf(obj.getPackageid()), obj.getPlan(), obj.getType(), "", obj.getSmartcard());
				double amount = amounc.getAmount();
				int viewabledays = amounc.getViewabledays();
				double dayperview = amounc.getDayperview();

				// Get user agent and remarks
				int userAgent = c.getUseragentByRole(obj.getRole());
				int retailer_id = obj.getRetailerid();
				User us = userRepository.getLoginByUsername(obj.getUsername());
				Long userid = us.getId();
//				String userAgentRemarks = c.getUseAgentRemarksByRole(userAgent, obj.getType());
				String remarks = obj.getUseragentremarks();
				String comment = obj.getComments();
				List<Integer> addonlist = new ArrayList<>();
				// Get SubscriberInfo object
				com.ridsys.rsms.DTO.SubscriberInfo subinfo = packobj.firsttimeactivation(smartcard, newPackageId,
						amount, userAgent, retailer_id, obj.getType(), viewabledays, dayperview,
						httprequest.getRemoteAddr(), remarks, addonlist, obj.getPlantype(), obj.getPlan());

				// Log subscriber information
				log.info("First time activation: opId={}, intendTo={}, expiryDate={}", subinfo.getOpId(),
						subinfo.getIntendTo(), subinfo.getExpiryDate());

				// Check if EMI is enabled
				boolean isEmi = smartcardallocationRepository.findSmartcardAllocationBySmartcard(smartcard).isIsemi();
				log.info("Is EMI enabled: {}", isEmi);

				if (isEmi) {
					emi_amt = Double.parseDouble(df3.format(c.getPerDayEMIAmt(smartcard) * subinfo.getDays()));

					if (emi_amt <= Olddue_amount) {

						result = processReActivation(smartcard, newPackageId, subinfo, userAgent, remarks, retailer_id,
								isEmi, obj.getBilltype(), obj.getDueamt(), obj.getPaidamt(), comment, obj.getPlantype(),
								obj.getPlan(), obj.getIscollected(), httprequest.getRemoteAddr(), userid,
								obj.getUsername());
					} else {
						double perDayAmt = pt.bulkperdayemiAmount; // Example value
						int days = (int) (Olddue_amount / perDayAmt);
						result = "Activate for " + days + " Days Only";
						// return ResponseEntity.ok(new MessageResponse("Activate For " + days + " Days
						// Only"));
					}
				} else {
					// Non-EMI logic

					result = processReActivation(smartcard, newPackageId, subinfo, userAgent, remarks, retailer_id,
							isEmi, obj.getBilltype(), obj.getDueamt(), obj.getPaidamt(), comment, obj.getPlantype(),
							obj.getPlan(), obj.getIscollected(), httprequest.getRemoteAddr(), userid,
							obj.getUsername());
				}

				Thread.sleep(1000);
			}

			// return ResponseEntity.ok(new MessageResponse("Plan Activation Successful!"));

		} catch (Exception e) {
			log.error("CAS_API.FirsttimeActivation() Exception: ", e);
			result = "Plan Activation Failed: " + e.getMessage();
			// return ResponseEntity.badRequest().body(new MessageResponse("Plan Activation
			// Failed! " + e.getMessage()));
		}

		log.info("Result: {}", result);

		return result;
	}

	private String processActivation(String smartcard, int newPackageId, SubscriberInfo subinfo, int userAgent,
			String userAgentRemarks, int retailer_id, boolean isEmi, int billtype, double dueamount, double paidamount,
			String comment, int plantype, String plan, boolean iscollected, String ip, Long userid, String username) {
		String result = "";
		try {
			System.out.println("testingprocessactivation" + smartcard);

			int castype = subscriberaccountsRepository.findBySmartcard(smartcard).getCastype();
			int casProductId = packagemasterRepository.getBycas(newPackageId, castype).getCasproductid();
			String transaction_id = "0";
			String currentdatetime = Dateformat.getCurrentDatetime();
			SmartcardAllocation object = smartcardallocationRepository.findSmartcardAllocationBySmartcard(smartcard);
			boolean isretailer_wallet = false;
			if (userAgent == 4) {
				System.out.println("retailer id --" + retailer_id);
				isretailer_wallet = c.checkWalletBalance(retailer_id);

			}
			switch (castype) {
			case 1: // rcas
				if(isiptv) {
					result = rdrmapi.Activation(smartcard);// activation
					if(result.contains("Success")) {
						result=rdrmapi.BaseActivation(smartcard,subinfo.getExpiryDate(),casProductId);
					}	
				}else {
				if (object.getCastype() == pt.rcastype) {
					int is_log = pt.islog1;// 1 for islog value

					System.out.println("lco_id:" + subinfo.getOpId() + "castype:" + castype + "intend_id:" + smartcard
							+ "Intendto:" + subinfo.getIntendTo() + "pack_id" + casProductId + "expiry_date"
							+ subinfo.getExpiryDate() + "is_log" + is_log + "mso_userid:" + mso_id + "msopass:" + pswd);
					result = rc.activation1(castype, smartcard, subinfo.getIntendTo(), casProductId,
							subinfo.getExpiryDate(), is_log, subinfo.getOpId(), mso_id, pswd);
//result="Success";
					System.out.println("activationresult" + result);
					if (result.equalsIgnoreCase("Success")) {
						Thread.sleep(500);
//						String ip = c.getServerIp(castype);
//						int port = c.getServerPort(castype);
//						System.out.println("vssubscription start:***************");
//						boolean status = c.isServerConnected(ip, port, 9000);
//						System.out.println("status:" + status);
//						if (status) {
						result = rc.VCSubscription(mso_id, pswd, subinfo, subinfo.getPackageInfo(),
								subinfo.getRemovePackageInfo(), subtype.SUBSCRIPTION_CHANGE);
						System.out.println("resultin vcsub*****:" + result);
//						} else {
//							result = "Server not connected";
//						}
					}
				} else if (object.getCastype() == pt.fcastype) {
					List<Integer> p_list = new ArrayList<>();
					if (!subinfo.getPackageInfo().isEmpty()) {
						subinfo.getPackageInfo().forEach((pi) -> {
							p_list.add(pi.getCasproductid());
						});
						result = rc.F_CAS_PACKAGE_ADD(object.getCastype(), smartcard, "cardonly", p_list,
								subinfo.getLastRechargedDate(), subinfo.getExpiryDate(), mso_id, pswd);
					}
				}
			}
				break;
			case 2: // gocas
				result = gc.activation(smartcard, object.getBoxid(), subinfo);
				break;
			case 3: // abv cas
				String ppid = masterRepository.findByCastype(castype).getGroupId();// for default value program provider
																					// id for saitv
				abv.smart_card_resuming(smartcard);
				String startdate = currentdatetime;
				result = abv.EntitleUpdation(ppid, smartcard, startdate, subinfo.getExpiryDate(),
						subinfo.getExpiryDate(), subinfo.getPackageInfo());
				
//				result="Success";
				
				break;
			case 4:// telecas
				int cardno = Integer.parseInt(object.getBoxid());
				byte areacode = pt.areacode;
				int res = tc.Activation(cardno, areacode);
				if (res == 0) {
					res = tc.addEntitlement6_0(cardno, subinfo.getPackageInfo(), subinfo.getExpiryDate());
				}
				if (res == 0) {
					result = "Success";
				} else {
					result = "Failed in Telecas ";
				}
				break;
			case 5: // KVCAS

				String add_device_result = kv.add_device(Integer.parseInt(smartcard),
						Integer.parseInt(object.getBoxid()), subinfo.getOpId());
				if (add_device_result.equals("Success")) {
					result = kv.add_entitle(Integer.parseInt(smartcard), subinfo.getPackageInfo(),
							subinfo.getExpiryDate());
				}
				break;
			case 6:// ICAS

				String enableSTBActivation = ic.enableSTBActivation(smartcard, object.getBoxid());

				if (enableSTBActivation.equalsIgnoreCase("Success")) {
					String cus_id = subscriberaccountsRepository.findBySmartcard(smartcard).getCustomerid();
					transaction_id = ic.enablePackageSubscription(cus_id, String.valueOf(casProductId),
							subinfo.getExpiryDate());
					if (!transaction_id.equalsIgnoreCase("Failed")) {
						result = "Success";
					} else {
						transaction_id = "0";
//						result = "Failed";
						result=transaction_id;
					}
				}
				break;
			case 7: // ensurity cas
				int flag = pt.islog1;// islog vlaue is 1
				String operator_name = smartcardallocationRepository.getOperatorName(smartcard);
				ResponceObject responceObject = new ResponceObject();
				responceObject = ec.sendAuthorization(Integer.parseInt(smartcard), operator_name,
						subinfo.getPackageInfo(), subinfo.getExpiryDate(), flag);
				result = responceObject.getResponce();
				break;
			case 9:// safeview cas
				result = svcas.PurchaseOrDeactivation(smartcard, subinfo.getPackageInfo(), castype, 0);// activation
				break;

			default:
				result = "Not Availble for this CAS";
				break;
			}
			if (result.contains("Success")) {

				System.out.println("msoincome*********:" + subinfo.getMsoIncomes());
				System.out.println("lcoincome************:" + subinfo.getLcoIncomes());
				c.smartcardRechargeInsert(subinfo, userAgent, userAgentRemarks, is.rechargeremarks);
				if (userAgent == 4) {

					if (!isretailer_wallet) {

						if (!subinfo.getLcoIncomes().isEmpty()) {
							packobj.rechargeLogRefundToLco(smartcard, castype, subinfo.getLcoIncomes(),
									subinfo.getExpiryDate(), userAgent, userAgentRemarks + "  (Emp)", retailer_id,
									is.remarks, iscollected, plantype, plan);
						}
						if (!subinfo.getMsoIncomes().isEmpty()) {

							packobj.recharge_logDetectFromlco(smartcard, castype, subinfo.getMsoIncomes(),
									subinfo.getExpiryDate(), userAgent, userAgentRemarks + "  (Emp)", retailer_id,
									is.remarks, iscollected, comment, plantype, plan);
						}

					} else {
						// userAgent == 4 && isretailer_wallet
						packobj.recharge_logDetectFromretailer(castype, smartcard, subinfo.getExpiryDate(), subinfo,
								userAgentRemarks, result, is.billlogRemarks, retailer_id, subinfo.getSublcoAmount(),plantype,plan,userAgent);

						int check_sublcorate = c.CheckSublcoDiscount(retailer_id);
						if (check_sublcorate == 1) {
							packobj.recharge_logDetectFromOperator(smartcard, castype, subinfo, subinfo.getExpiryDate(),
									userAgent, userAgentRemarks, retailer_id, is.billlogRemarks, iscollected,
									newPackageId, comment);
						} else {
							packobj.recharge_logDetectFromOperatortoProductAddCus(smartcard, castype, subinfo,
									subinfo.getExpiryDate(), userAgent, userAgentRemarks, String.valueOf(retailer_id),
									is.billlogRemarks, iscollected, is.initial_integer_value, comment);

						}

					}

				} else {// userAgent != 4

					if (!subinfo.getLcoIncomes().isEmpty()) {
						packobj.rechargeLogRefundToLco(smartcard, castype, subinfo.getLcoIncomes(),
								subinfo.getExpiryDate(), userAgent, userAgentRemarks, retailer_id, is.remarks,
								iscollected, plantype, plan);
					}
					if (!subinfo.getMsoIncomes().isEmpty()) {

						packobj.recharge_logDetectFromlco(smartcard, castype, subinfo.getMsoIncomes(),
								subinfo.getExpiryDate(), userAgent, userAgentRemarks, retailer_id, is.remarks,
								iscollected, comment, plantype, plan);
					}
				}
				boolean checkdisunderlco = operatorRepository.checkIsDistributorUnderLco(subinfo.getOpId()) > 0;

				if (checkdisunderlco) {
					int distributorid = operatorRepository.getDistributorId(subinfo.getOpId());

					packobj.recharge_logDetectFromDistributor(smartcard, castype, subinfo.getMsoIncomes(),
							subinfo.getExpiryDate(), userAgent, userAgentRemarks, distributorid, subinfo.getOpId(),
							is.remarks);
				}
				c.insert_bill_log(smartcard, (int) subinfo.getSubscriberId(), subinfo.getOpId(),
						BigDecimal.valueOf(dueamount), BigDecimal.valueOf(paidamount), subinfo.getNewProductList(),
						subinfo.getExpiryDate(), billtype, userAgent, userAgentRemarks, retailer_id, is.billlogRemarks);

				System.out.println("subinfo**********:" + subinfo.getPackageInfo() + "expirydate:"
						+ subinfo.getExpiryDate() + "castype:" + castype + "transaction_id:" + transaction_id);
				for (PackageInformation sp : subinfo.getPackageInfo()) {
					switch (sp.getProducttype()) {
					case 1:
						baselog(smartcard, sp.getPackageid(), subinfo.getExpiryDate(), object.getCastype(), is.baseremarks,
								transaction_id);
						break;
					case 2:
						addonlog(smartcard, subinfo.getExpiryDate(), sp.getPackageid(), object.getCastype());
						break;
					case 3:
						alacartelog(smartcard, subinfo.getExpiryDate(), sp.getReferenceid(), object.getCastype());
						break;
					default:
						break;
					}
				}

				if (castype != pt.fcastype) {
					c.ActivationLog(smartcard, subinfo.getIntendTo(), is.activation_servicetype, newPackageId, object.getCastype(),
							userAgentRemarks);
				}

				c.update_subscriber_accounts_activation(smartcard);
				c.update_subscriber_accounts_change_base(subinfo);
//				if (userAgent == 4 && isretailer_wallet && check_sublcorate == 1 && newPackageId == 0) {
//					packobj.recharge_logDetectFromOperatortoProductAdd(smartcard, castype, subinfo,
//							subinfo.getExpiryDate(), userAgent, userAgentRemarks, String.valueOf(retailer_id),
//							is.billlogRemarks, is.false_isactive, is.initial_integer_value, comment);
//				}
				MsoMaster m = c.getMsoMaster();
				Operator op = operatorRepository.getOperatorByOperatorId(object.getOperatorid());
				if (m.isIsmsoSmsService() && op.isIssmsService()) {
					SubscriberDTO sub = subscribermstRepository.getSubDetailsBySubId(object.getSubid());
					boolean msres = c.sendSms(subinfo.getCustomerPayAmount(), String.valueOf(op.getContactnumber1()),
							ip, userid, is.smspackagerechargetype, sub.getMobileno(), username, smartcard);

				}

			}
		} catch (Exception e) {
			System.out.println("Exception in cas api process activation:" + e.getMessage());
		}
		System.out.println("resultinprocess*****:" + result);
		return result;
	}

	private String processReActivation(String smartcard, int newPackageId, SubscriberInfo subinfo, int userAgent,
			String userAgentRemarks, int retailer_id, boolean isEmi, int billtype, double dueamount, double paidamount,
			String comment, int plantype, String plan, boolean iscollected, String ip, Long userid, String username) {
		String result = "";
		try {
			System.out.println("testindreprocessactivation" + smartcard);

//			int castype = subscriberaccountsRepository.findBySmartcard(smartcard).getCastype();
			int castype=c.getSubscriberAccountscastype(smartcard);
			int casProductId = packagemasterRepository.getBycas(newPackageId, castype).getCasproductid();
			String transaction_id = "0";
			String currentdatetime = Dateformat.getCurrentDatetime();
			SmartcardAllocation object = smartcardallocationRepository.findSmartcardAllocationBySmartcard(smartcard);

			boolean isretailer_wallet = false;
			if (userAgent == 4) {
				System.out.println("retailer id --" + retailer_id);
				isretailer_wallet = c.checkWalletBalance(retailer_id);

			}

			switch (castype) {
			case 1: // rcas
				if(isiptv) {
					result = rdrmapi.Activation(smartcard);// activation
					if(result.contains("Success")) {
						result=rdrmapi.BaseActivation(smartcard,subinfo.getExpiryDate(),casProductId);
					}	
				}else {
				if (object.getCastype() == pt.rcastype) {
					int is_log = pt.islog1;// 1 for islog value

					System.out.println("lco_id:" + subinfo.getOpId() + "castype:" + castype + "intend_id:" + smartcard
							+ "Intendto:" + subinfo.getIntendTo() + "pack_id" + casProductId + "expiry_date"
							+ subinfo.getExpiryDate() + "is_log" + is_log + "mso_userid:" + mso_id + "msopass:" + pswd);
					result = rc.activation1(castype, smartcard, subinfo.getIntendTo(), casProductId,
							subinfo.getExpiryDate(), is_log, subinfo.getOpId(), mso_id, pswd);

					System.out.println("activationresult" + result);
					if (result.equalsIgnoreCase("Success")) {
//						Thread.sleep(500);

						result = rc.VCSubscription(mso_id, pswd, subinfo, subinfo.getPackageInfo(),
								subinfo.getRemovePackageInfo(), subtype.SUBSCRIPTION_CHANGE);
						System.out.println("resultin vcsub:" + result);

					}
				} else if (object.getCastype() == pt.fcastype) {
					List<Integer> p_list = new ArrayList<>();
					if (!subinfo.getPackageInfo().isEmpty()) {
						subinfo.getPackageInfo().forEach((pi) -> {
							p_list.add(pi.getCasproductid());
						});
						result = rc.F_CAS_PACKAGE_ADD(object.getCastype(), smartcard, is.intendto, p_list,
								subinfo.getLastRechargedDate(), subinfo.getExpiryDate(), mso_id, pswd);
					}
				}
				}
				break;
			case 2: // gocas
				result = gc.activation(smartcard, object.getBoxid(), subinfo);
				break;
			case 3: // abv cas
				String ppid = masterRepository.findByCastype(castype).getGroupId();// for default value program provider
				List<SmartcardPackage> pack_remove = new ArrayList<SmartcardPackage>();
				pack_remove = c.getallactiveBasepackdetailsforabv(smartcard, castype);

				abv.smart_card_resuming(smartcard);
				for (SmartcardPackage pack : pack_remove) {
					result = abv.EntitleCancel(ppid, smartcard, pack.getUpdateddate(), pack.getExpirydate(),
							pack.getCasproductid());
				}
				String startdate = c.getcurrentdatetime();
				result = abv.EntitleUpdation(ppid, smartcard, startdate, subinfo.getExpiryDate(),
						subinfo.getExpiryDate(), subinfo.getPackageInfo());
//				
//				result="Success";

				break;
			case 4:// telecas

				int cardno = Integer.parseInt(object.getBoxid());
				int res = tc.addEntitlement6_0(cardno, subinfo.getPackageInfo(), subinfo.getExpiryDate());
//             System.out.println("telecas package_add reslut:" + res);
				if (res == 0) {
					result = "Success";
//                 System.out.println("Successfully activated Telecast Box");
				} else {
					result = "Failed in Telecas ";
				}
				break;

			case 5: // KVCAS

				String add_device_result = kv.add_device(Integer.parseInt(smartcard),
						Integer.parseInt(object.getBoxid()), subinfo.getOpId());
				if (add_device_result.equals("Success")) {
					result = kv.add_entitle(Integer.parseInt(smartcard), subinfo.getPackageInfo(),
							subinfo.getExpiryDate());
				}
				break;
			case 6:// ICAS

				String enableSTBActivation = ic.enableSTBActivation(smartcard, object.getBoxid());

				if (enableSTBActivation.equalsIgnoreCase("Success")) {
					casProductId = packagemasterRepository.getBycas(newPackageId, castype).getCasproductid();
					String cus_id = subscriberaccountsRepository.findBySmartcard(smartcard).getCustomerid();
					transaction_id = ic.enablePackageSubscription(cus_id, String.valueOf(casProductId),
							subinfo.getExpiryDate());
					if (!transaction_id.equalsIgnoreCase("Failed")) {
						result = "Success";
					} else {
						transaction_id = "0";
//						result = "Failed";
						result=transaction_id;
					}
				}
				break;
			case 7: // ensurity cas
				int flag = pt.islog1;// islog vlaue is 1
				String operator_name = smartcardallocationRepository.getOperatorName(smartcard);
				ResponceObject responceObject = new ResponceObject();
				responceObject = ec.sendAuthorization(Integer.parseInt(smartcard), operator_name,
						subinfo.getPackageInfo(), subinfo.getExpiryDate(), flag);
				result = responceObject.getResponce();
				break;
			case 9:
				result = svcas.PurchaseOrDeactivation(smartcard, subinfo.getPackageInfo(), castype, 0);// activation
				break;

			default:
				result = "Not Availble for this CAS";
				break;
			}
			if (result.contains("Success")) {
				c.smartcardRechargeInsert(subinfo, userAgent, userAgentRemarks, is.reactivationRechargeRemarks);

				if (userAgent == 4 && !(isretailer_wallet)) {
					if (!subinfo.getLcoIncomes().isEmpty()) {
						packobj.rechargeLogRefundToLco(smartcard, castype, subinfo.getLcoIncomes(),
								subinfo.getExpiryDate(), userAgent, userAgentRemarks + "  (Emp)", retailer_id,
								is.reactivaionRemarks, iscollected, plantype, plan);
					}
					if (!subinfo.getMsoIncomes().isEmpty()) {

						packobj.recharge_logDetectFromlco(smartcard, castype, subinfo.getMsoIncomes(),
								subinfo.getExpiryDate(), userAgent, userAgentRemarks + "  (Emp)", retailer_id,
								is.reactivaionRemarks, iscollected, comment, plantype, plan);
					}
				} else if (userAgent != 4) {

					if (!subinfo.getLcoIncomes().isEmpty()) {
						packobj.rechargeLogRefundToLco(smartcard, castype, subinfo.getLcoIncomes(),
								subinfo.getExpiryDate(), userAgent, userAgentRemarks, retailer_id,
								is.reactivaionRemarks, iscollected, plantype, plan);
					}
					if (!subinfo.getMsoIncomes().isEmpty()) {

						packobj.recharge_logDetectFromlco(smartcard, castype, subinfo.getMsoIncomes(),
								subinfo.getExpiryDate(), userAgent, userAgentRemarks, retailer_id,
								is.reactivaionRemarks, iscollected, comment, plantype, plan);
					}
				}
				boolean checkdisunderlco = operatorRepository.checkIsDistributorUnderLco(subinfo.getOpId()) > 0;

				if (checkdisunderlco) {
					int distributorid = operatorRepository.getDistributorId(subinfo.getOpId());

					packobj.recharge_logDetectFromDistributor(smartcard, castype, subinfo.getMsoIncomes(),
							subinfo.getExpiryDate(), userAgent, userAgentRemarks, distributorid, subinfo.getOpId(),
							is.reactivaionRemarks);
				}

				c.insert_bill_log(smartcard, (int) subinfo.getSubscriberId(), subinfo.getOpId(),
						BigDecimal.valueOf(dueamount), BigDecimal.valueOf(paidamount), subinfo.getNewProductList(),
						subinfo.getExpiryDate(), billtype, userAgent, userAgentRemarks, retailer_id,
						is.billreactRemarks);

				System.out.println("subinfo:" + subinfo.getPackageInfo());
				for (PackageInformation sp : subinfo.getPackageInfo()) {
					switch (sp.getProducttype()) {
					case 1:
						System.out.println("subinfo:" + subinfo.getPackageInfo() + "sp.getpackid:" + sp.getPackageid());
						if (userAgent == 4 && isretailer_wallet) {
							baselog(smartcard, sp.getPackageid(), subinfo.getExpiryDate(), object.getCastype(),
									is.sublcoReactivationRemarks, transaction_id);

						} else {
							baselog(smartcard, sp.getPackageid(), subinfo.getExpiryDate(), object.getCastype(),
									is.lcoReactivationRemarks, transaction_id);
						}
						break;
					case 2:
						addonlog(smartcard, subinfo.getExpiryDate(), sp.getPackageid(), object.getCastype());
						break;
					case 3:
						alacartelog(smartcard, subinfo.getExpiryDate(), sp.getReferenceid(), object.getCastype());
						break;
					default:
						break;
					}
				}

				if (castype != pt.fcastype) {
					c.ActivationLog(smartcard, subinfo.getIntendTo(), is.activation_servicetype, newPackageId, object.getCastype(),
							is.reactivaionRemarks);
				}
				c.update_subscriber_accounts_reactivation(smartcard);
				c.update_subscriber_accounts_change_base(subinfo);
				// new

				if (userAgent == 4 && isretailer_wallet) {

					packobj.recharge_logDetectFromretailer(castype, smartcard, subinfo.getExpiryDate(), subinfo,
							userAgentRemarks, result, is.reactivaionRemarks, retailer_id, subinfo.getSublcoAmount(),plantype,plan,userAgent);
				}
				int check_sublcorate = c.CheckSublcoDiscount(retailer_id);
				if (userAgent == 4 && isretailer_wallet && check_sublcorate == 1) {
					packobj.recharge_logDetectFromOperator(smartcard, castype, subinfo, subinfo.getExpiryDate(),
							userAgent, userAgentRemarks, retailer_id, is.reactivaionRemarks, iscollected, newPackageId,
							comment);
				} else if (userAgent == 4 && isretailer_wallet && check_sublcorate == 0) {
					packobj.recharge_logDetectFromOperatortoProductAddCus(smartcard, castype, subinfo,
							subinfo.getExpiryDate(), userAgent, userAgentRemarks, String.valueOf(retailer_id),
							is.reactivaionRemarks, iscollected, is.initial_integer_value, comment);

				}

//				if (userAgent == 4 && isretailer_wallet && check_sublcorate == 1 && newPackageId == 0) {
//					packobj.recharge_logDetectFromOperatortoProductAdd(smartcard, castype, subinfo,
//							subinfo.getExpiryDate(), userAgent, userAgentRemarks, String.valueOf(retailer_id),
//							is.reactivaionRemarks, is.false_isactive, is.initial_integer_value, comment);
//				}

				MsoMaster m = c.getMsoMaster();
				Operator op = operatorRepository.getOperatorByOperatorId(object.getOperatorid());
				if (m.isIsmsoSmsService() && op.isIssmsService()) {
					SubscriberDTO sub = subscribermstRepository.getSubDetailsBySubId(object.getSubid());
					boolean msres = c.sendSms(subinfo.getCustomerPayAmount(), String.valueOf(op.getContactnumber1()),
							ip, userid, is.smspackagerechargetype, sub.getMobileno(), username, smartcard);

				}

			}
		} catch (Exception e) {
			System.out.println("Exception in cas api reactivation process:" + e.getMessage());
		}
		System.out.println("resultinreprocess*****:" + result);
		return result;
	}

	public void baselog(String smartcard, int packageId, String expiryDate, int castype, String remarks,
			String transactionId) {
		try {
			// Check EMI condition
			System.out.println("product id ========" + packageId);
			boolean isEmi = smartcardallocationRepository.findSmartcardAllocationBySmartcard(smartcard).isIsemi();
			int groupId = 0;
			Integer group = lcogroupmasterRepository.findIdByIdSharepaid();
			if (group != null) {
				groupId = group;
			}
			if (!isEmi) {
				SmartcardAllocation smart = smartcardallocationRepository.findSmartcardAllocationBySmartcard(smartcard);
				int isSharePaid = operatorRepository.checkLcoMemeberShip(smart.getOperatorid(), groupId);
				if (isSharePaid == is.sharepaidtype && remarks.contains(is.remarkproductadd)) {
//                    String packname = packagemasterRepository.findById(packageId).getProductname();
					int checkSharePaidPack = lcocommissionmasterRepository.getCountBySharepaidUser(packageId, groupId);
					if (checkSharePaidPack > 0) {
						int days = rechargelogRepository.findRecentLogBySmartcard(smartcard).getDays();
						int shareCount = days / is.noOfDays;
						if (shareCount > 0) {
							Operator op = operatorRepository.getOperatorByOperatorId(smart.getOperatorid());
							operatorMembershipFUP opmemfup = operatormembershipfupRepository
									.findByOperatorid(op.getOperatorid());
							int NotInMemberShip = lcogroupmasterRepository.getOneGroupId();
							if (opmemfup.getOperatorid() > 0) {
								if (opmemfup.getUsedCount() < opmemfup.getShareCount()) {
									if (operatormembershipfupRepository.addUsedCount(opmemfup.getOperatorid(),
											shareCount) > 0) {
										opmemfup = operatormembershipfupRepository.findByOperatorid(op.getOperatorid());
										if (opmemfup.getUsedCount() >= opmemfup.getShareCount()) {
											op.setLcogroupid(NotInMemberShip);
											operatorRepository.save(op);
										}
									}
								} else {
									op.setLcogroupid(NotInMemberShip);
									operatorRepository.save(op);
								}
							}
						}
					}
				}
			}
			if (castype != pt.fcastype) {
				c.subscriber_package_history_log(smartcard, packageId, expiryDate, castype, remarks,
						is.activation_servicetype);
				String currentdatetime = Dateformat.getCurrentDatetime();

				if (c.getCountSmartcardPackid(smartcard, packageId)) {
					c.updateSmartcardPackage(smartcard, packageId, expiryDate, transactionId);
					if (c.getPackageExpired(smartcard, packageId)) {
						System.out.println("packageidbaselog:*****" + packageId);
						c.insertPackageLog(packageId, expiryDate, smartcard, castype);
					} else {
						c.updatepackagelog(packageId, expiryDate, smartcard);
					}
				} else {
					SmartcardPackage sm = smartcardpackageRepository.findBySmartcard(smartcard);

					String preExpiryDate = sm == null || sm.equals("") ? "" : sm.getExpirydate();
					System.out.println("preExpirydate:" + preExpiryDate);
					if (preExpiryDate == null || preExpiryDate.equals("")) {
						c.insertsmartcardpackage(smartcard, packageId, expiryDate, castype, is.false_isactive);
						c.insertPackageLog(packageId, expiryDate, smartcard, castype);
					} else {
						c.updateSmartcardPackage(smartcard, packageId, expiryDate, transactionId);
						if (c.is_not_expired(preExpiryDate)) {
							int exPackId = smartcardpackageRepository.findBySmartcard(smartcard).getPackageid();
							c.updatepackagelog(exPackId, currentdatetime, smartcard);
							c.insertPackageLog(packageId, expiryDate, smartcard, castype);
						} else {
							c.insertPackageLog(packageId, expiryDate, smartcard, castype);
						}
					}
				}

			} else if (castype == pt.fcastype) {
				if (c.getCountSmartcardPackid(smartcard, packageId)) {
					c.updateSmartcardPackage(smartcard, packageId, expiryDate, transactionId);
				} else {
					SmartcardPackage sm = smartcardpackageRepository.findBySmartcard(smartcard);

					String preExpiryDate = sm == null || sm.equals("") ? "" : sm.getExpirydate();

					if (preExpiryDate == null || preExpiryDate.equals("")) {
						c.insertsmartcardpackage(smartcard, packageId, expiryDate, castype, is.false_isactive);
					} else if (!preExpiryDate.equals(null)) {
						c.updateSmartcardPackage(smartcard, packageId, expiryDate, transactionId);
					}
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Exception in cas api baselog:" + e.getMessage());
		}
	}

	public void addonlog(String smartcard, String expiry_date, int package_id, int castype) {
		try {
			int sub_id = smartcardallocationRepository.findSmartcardAllocationBySmartcard(smartcard).getSubid();
			System.out.println("pacakgeidcasapi*********:" + package_id);
			if (castype != pt.fcastype) {
				c.subscriber_addonpackage_history_log(smartcard, package_id, expiry_date, castype, sub_id);
				if (c.isaddonpackageused(smartcard, package_id)) {
					String pre_ex_date = c.getexpiry_date_Addonpackage(smartcard, package_id);
					c.update_addonpackage_mst(smartcard, package_id, expiry_date);
					if (c.is_not_expired(pre_ex_date)) {
						c.update_addon_package_log(package_id, expiry_date, smartcard);
					} else {
						c.insert_addonpackage_log(smartcard, package_id, expiry_date, castype);
					}
				} else {
					c.insert_addonpackage_log(smartcard, package_id, expiry_date, castype);
					c.insert_addonpackage_mst(smartcard, package_id, expiry_date, castype, is.false_isactive);
				}
			} else if (castype == pt.fcastype) {
				if (c.isaddonpackageused(smartcard, package_id)) {
					c.update_addonpackage_mst(smartcard, package_id, expiry_date);
				} else {
					c.insert_addonpackage_mst(smartcard, package_id, expiry_date, castype, is.false_isactive);
				}
			}
		} catch (Exception e) {
			System.out.println("Exception in casapi addonlog:" + e.getMessage());
		}

	}

	public void alacartelog(String smartcard, String expiry_date, int channel_id, int castype) {
		try {
			if (castype != pt.fcastype) {
				c.alcarteHistory(smartcard, channel_id, expiry_date, castype);
				if (c.alacarteUsed(smartcard, channel_id)) {
					c.alacarteUpdate(smartcard, channel_id, expiry_date, is.false_isactive);
					if (c.alacarteExpired(smartcard, channel_id)) {
						c.alacartelogInsert(smartcard, channel_id, expiry_date, castype);

					} else {
						c.alacartelogUpdate(smartcard, channel_id, expiry_date);
					}
				} else {
					c.alacarteInsert(smartcard, channel_id, expiry_date, castype, is.false_isactive);
					c.alacartelogInsert(smartcard, channel_id, expiry_date, castype);
				}
			} else if (castype == pt.fcastype) {
				if (c.alacarteUsed(smartcard, channel_id)) {
					System.out.println("alacarteupdate:" + expiry_date);
					c.alacarteUpdate(smartcard, channel_id, expiry_date, is.false_isactive);
				} else {
					c.alacarteInsert(smartcard, channel_id, expiry_date, castype, is.false_isactive);
				}
			}
		} catch (Exception e) {
			System.out.println("Exception in casapi alacartelog :" + e.getMessage());
		}
	}

//	public String deactivation(String smartcard, int userAgent, String user_agent_remarks, int force_status, int type,
//			String ip, String remarks) {
//		String result = "";
//		SubscriberAccounts sa = c.getSubAccountsDetailsBySmartcard(smartcard);
//		int castype = sa.getCastype();
//		try {
//			System.out.println(" =========== deactivation product remove =====================");
//
//			int packid = c.getexistingpackage_id(smartcard);
//			double amount = 0.00;
//			Double ramount = packagemasterRepository.getCustomerAmount(String.valueOf(packid));
//			if (ramount != null) {
//				amount = ramount;
//			}
//			smartcardRecharge smartinfo = c.getSmartcardInfo(smartcard, userAgent);
//			double dayperview = smartinfo.getNewDayPerView();
//			int viewableDays = (int) Math.round(amount / dayperview);
//			int retailerid = c.getRetailerIdBySmartcardType(smartcard, pt.basetype);
//			List<Integer> addonlist = new ArrayList<>();
//
//			SubscriberInfo subinfo = packobj.firsttimeactivation(smartcard, packid, amount, userAgent, retailerid, type,
//					viewableDays, dayperview, ip, remarks, addonlist);
//
//			int remainingDays = c.getRemainingCardDays(smartcard);
//
//			String old_channellist = "0";
//			int packId = 0;
//			if (remainingDays >= 0) {
//				old_channellist = c.GetCardCurrentChannellist(smartcard, userAgent);
//
//				packId = c.getBasedIdByChannellist(old_channellist, pt.basetype);// pt base type is 1
//
//			}
//
//			double sublco_rate = 0;
//			double sublco_withoutbase = 0;
//
//			if (userAgent == pt.userAgent4 || (retailerid != 0)) {
//				int lco_group_id = c.getlcogroupid(subinfo.getOpId());
//
//				int pack_id = c.getBasedIdByChannellist(old_channellist, pt.basetype);
//
//				int order_id = c.getReferenceIdById(pack_id, pt.basetype);
//
//				int new_package_id = c.getPackageIdByOrderid(order_id);
//
//				sublco_withoutbase = c.getPerdayCustomerAmountWithoutBase(old_channellist, remainingDays);
//				subinfo.setWithoutBaseAmount(sublco_withoutbase);
//
//				sublco_rate = Double.valueOf(df2.format(c.getsublco_rate(subinfo.getOpId(), retailerid, new_package_id,
//						remainingDays, lco_group_id, pack_id)));
//
//			}
//
//			int cas_product_id = c.getcasproductid(packid, castype);//////// casproduct id get frompackage_master table
//			SmartcardAllocation object = smartcardallocationRepository.getBySmartcard(smartcard);
//
//			System.out.println("subinfo.getExpiry_date(): " + subinfo.getExpiryDate());
//			if (castype == pt.rcastype) {
//				int is_log = pt.islog1;
//				if (object.getCastype() == pt.rcastype) {
//					System.out.println("rcas");
//					if (!subinfo.getPackageInfo().isEmpty()) {
//						result = rc.VCSubscription(mso_id, pswd, subinfo, subinfo.getPackageInfo(),
//								subinfo.getRemovePackageInfo(), subtype.DEACTIVATION);
//					}
//
//				} else if (object.getCastype() == pt.fcastype) {
//					System.out.println("fcas");
//					List<Integer> p_list = new ArrayList<>();
//					if (!subinfo.getPackageInfo().isEmpty()) {
//						subinfo.getPackageInfo().forEach((pi) -> {
//							if (pi.getProducttype() == pt.basetype) {
//								p_list.add(pi.getCasproductid());
//							}
//						});
////	                        System.out.println("subinfo.getExpiry_date(): " + subinfo.getExpiry_date());
//						result = rc.F_CAS_PACKAGE_ADD(castype, smartcard, is.intendto, p_list,
//								subinfo.getLastRechargedDate(), subinfo.getExpiryDate(), mso_id, pswd);
//
//					}
//					is_log = pt.islog0;
//				}
//				result = rc.deactivation(castype, smartcard, subinfo.getIntendTo(), is_log, force_status, mso_id, pswd);
//
//			} else if (castype == pt.gocastype) {
////	                System.out.println("deativation gocas NEW");
//				List<SmartcardPackage> list = c.getallProduct_details(smartcard, castype);
//
//				result = gc.deactivation(smartcard, object.getBoxid(), list);
//			} else if (castype == dc.abvcas) {
//				String results = abv.remove_all_product(smartcard);
//				if (results.contains("Success")) {
//					result = abv.smart_card_suspending(smartcard);
//				}
//			} else if (castype == dc.telecas) {
//
//				int cardno = Integer.parseInt(object.getBoxid());
////	                System.out.println("deactivation telecas:" + cardno);
//				int[] proid = { cas_product_id }; // product id
//				List<Integer> list_count = c.getExistActiveaddonPackageIdlist(smartcard, castype);
//
//				List<Integer> alacartelist_productid = c.getAlacarteActiveIdList(smartcard, castype);
//
//				int[] addonprodid = list_count.stream().mapToInt(Integer::intValue).toArray();
//				int[] alacarteprodid = alacartelist_productid.stream().mapToInt(Integer::intValue).toArray();
//				int l1 = proid.length + addonprodid.length + alacarteprodid.length;
//				int l2 = proid.length + addonprodid.length;
//				int[] productid = new int[l1];
//				System.arraycopy(proid, 0, productid, 0, proid.length);
//				System.arraycopy(addonprodid, 0, productid, proid.length, addonprodid.length);
//				System.arraycopy(alacarteprodid, 0, productid, l2, alacarteprodid.length);
////	                for (int element : proid) { // for print in log developer reference
////	                    System.out.println("array:" + element);
////	                }
//				int res = tc.Deactivate(cardno, productid);
//				if (res == 0) {
//					result = " Success in telecas";
//
//				} else {
//					result = "Failed in telecas ";
//				}
//
//			} else if (castype == dc.kvcas) {
//
//				result = kv.delete_all_entitle(Integer.parseInt(smartcard));
//				if (result.contains("Success")) {
//					result = kv.disable_device(Integer.parseInt(smartcard));
//				}
//			} else if (castype == dc.icas) {
////	                System.out.println("DEactivate Called ICAS:");
//				int customer_id = c.getcustomerid(smartcard);
//
//				List<PackageInformation> pack_info = subinfo.getPackageInfo();
//				for (PackageInformation pi : pack_info) {
//					if (pi.getProducttype() == pt.basetype || pi.getProducttype() == pt.addontype) {
//						result = ic.Disable(is.targetlevel, pi.getCasproductid(), smartcard, pt.commandid6);
//
//					} else {
//						result = ic.Disable(is.targetlevel, pi.getCasproductid(), smartcard, pt.commandid10);
//					}
//
//				}
//				List<PackageInformation> pack_info1 = subinfo.getRemovePackageInfo();
//				if (!subinfo.getRemovePackageInfo().isEmpty()) {
//					for (PackageInformation pi : pack_info1) {
//						if (pi.getProducttype() == pt.basetype || pi.getProducttype() == pt.addontype) {
//							result = ic.Disable(is.targetlevel, pi.getCasproductid(), smartcard, pt.commandid6);
//
//						} else {
//							result = ic.Disable(is.targetlevel, pi.getCasproductid(), smartcard, pt.commandid10);
//
//						}
//
//					}
//
//				}
//
//				result = ic.Disable(is.targetlevel, customer_id, smartcard, pt.commandid0);
//			} else if (castype == dc.ensurity) {
//
//				String operator_name = c.getoperatorname(c.getoperatorid(smartcard));
//
//				System.out.println(Integer.parseInt(smartcard) + "," + operator_name + "," + subinfo.getExpiryDate());
//				ResponceObject responce = ec.sendAuthorizationCancel(Integer.parseInt(smartcard), operator_name,
//						subinfo.getPackageInfo(), subinfo.getExpiryDate());
//				result = responce.getResponce();
////	                System.out.println("DEACTIVE sendAuthorization: " + result);
//
//			} else {
//				result = "Not Available in CAS";
//			}
//			if (result.contains("Success")) {
//				result = "Success";
//			}
//
//			if (result.contains("Success")) {
//				//// package remove log
//				boolean isretailer_wallet = is.false_isactive;// false
//				if (userAgent == pt.userAgent4) {
//					isretailer_wallet = c.checkWalletBalance(retailerid);
//
//				}
//
//				c.smartcardRechargeInsert(subinfo, userAgent, user_agent_remarks, pt.deactive);
//
//				if (userAgent == pt.userAgent4 && !(isretailer_wallet)) {
//					if (!subinfo.getLcoIncomes().isEmpty()) {
//						packobj.deactivateproductremove_by_lco_toSublco(smartcard, castype, subinfo.getLcoIncomes(),
//								subinfo.getExpiryDate(), userAgent, user_agent_remarks, retailerid, pt.deactive,
//								is.false_isactive, subinfo, sublco_rate);
//					}
//				} else if (userAgent != pt.userAgent4) {
//					if (!subinfo.getLcoIncomes().isEmpty()) {
//						packobj.deactivateproductremove_by_lco_toSublco(smartcard, castype, subinfo.getLcoIncomes(),
//								subinfo.getExpiryDate(), userAgent, user_agent_remarks, retailerid, pt.deactive,
//								is.false_isactive, subinfo, sublco_rate);
//					}
//				}
//
//				// refund to sub lco
//
////				packobj.recharge_logCreditToretailer(castype, smartcard, subinfo.getExpiryDate(), subinfo.getLcoIncomes(),subinfo,
////						user_agent_remarks + pt.deactive, result, "", 0, 0.0);
//
//				if (!subinfo.getRemovePackageInfo().isEmpty()) {
//					for (PackageInformation sp : subinfo.getRemovePackageInfo()) {
//						String currdate = Dateformat.getcurrentdates();
//						if (sp.getProducttype() == pt.addontype) {
//							addonlog(smartcard, currdate, sp.getPackageid(), object.getCastype());
//						} else if (sp.getProducttype() == pt.channeltype) {
//							alacartelog(smartcard, currdate, sp.getReferenceid(), object.getCastype());
//						}
//					}
//				}
//				if (!subinfo.getPackageInfo().isEmpty()) {
//					for (PackageInformation sp : subinfo.getPackageInfo()) {
//						if (sp.getProducttype() == pt.basetype) {
//							baselog(smartcard, sp.getPackageid(), subinfo.getExpiryDate(), object.getCastype(),
//									pt.deactive, is.initial_value);
//						}
//					}
//				}
//				if (object.getCastype() != pt.fcastype) {
//					/// deactivation log
//					int pacid = c.getexistingpackage_id(smartcard);
//					c.dectivation_log(subinfo.getIntendTo(), smartcard, pacid, castype, sa.getSubid());
//				}
//				c.update_subscriber_accounts_change_base(subinfo);
//				c.update_subscriber_accounts_deactivation(smartcard);
//
//				int check_sublcorate = c.CheckSublcoDiscount(retailerid);
//
//				if ((userAgent == pt.userAgent4 && isretailer_wallet && check_sublcorate == is.sublcorate
//						&& retailerid != 0)) {
////					packobj.recharge_logRefundFromOperator(smartcard, castype, subinfo, subinfo.getExpiryDate(),
////							userAgent, user_agent_remarks, String.valueOf(retailerid), pt.deactive, false, packId);
//				} else if ((retailerid != 0) && isretailer_wallet) {
////					packobj.recharge_logrefund_tolcoTOsublco(smartcard, castype, subinfo.getLcoIncomes(),
////							subinfo.getExpiryDate(), userAgent, user_agent_remarks, String.valueOf(retailerid),
////							pt.deactive, true);
//				}
//
//			}
////	            System.out.println("================="+result);
//
//		} catch (Exception e) {
//			result = "Failed :" + e.getMessage();
//			System.out.print("Exception in cas api deactivation" + e.getMessage());
//		}
//
//		System.out.println("deactivation result:" + result);
//		return result;
//	}

	public String deactivation(String smartcard, int userAgent, String userAgentRemarks, int forceStatus, int type,
			String ip, String remarks, String comments) {
		String result = "Failed: Unknown error";
		try {
			SubscriberAccounts sa = c.getSubAccountsDetailsBySmartcard(smartcard);
			int castype = sa.getCastype();
			System.out.println("Deactivating product...");

// Calculate amounts and package details
			int packid = c.getexistingpackage_id(smartcard);
			double amount = Optional.ofNullable(packagemasterRepository.getCustomerAmount(String.valueOf(packid)))
					.orElse(0.00);
			smartcardRecharge smartinfo = c.getSmartcardInfo(smartcard, userAgent);
			double dayPerView = smartinfo.getNewDayPerView();
			int viewableDays = (int) Math.round(amount / dayPerView);
			int retailerId = c.getRetailerIdBySmartcardType(smartcard, pt.basetype);

			SubscriberInfo subinfo = packobj.firsttimeactivation(smartcard, packid, amount, userAgent, retailerId, type,
					viewableDays, dayPerView, ip, remarks, new ArrayList<>(), is.initial_integer_value,
					is.initial_value);// for
			// deactivation
			// send 0 for
			// plantype // plan is 0 for deactivation

			int remainingDays = c.getRemainingCardDays(smartcard);
			String oldChannelList = remainingDays >= 0 ? c.GetCardCurrentChannellist(smartcard, userAgent) : "0";
			double sublcoRate = calculateSublcoRate(subinfo, retailerId, oldChannelList, remainingDays, userAgent);
			int casProductId = c.getcasproductid(packid, castype);//////// casproduct id get frompackage_master table
			SmartcardAllocation object = smartcardallocationRepository.getBySmartcard(smartcard);

			// new
			double sublco_withoutbase = 0;
//	            int count = Integer.parseInt(rechargelogRepository.getRetailerIdByRechargeDoneByRetailer(smartcard,pt.basetype));
			int pack_id = 0;
			int count = Integer
					.parseInt(rechargelogRepository.getRetailerIdByRechargeDoneByRetailer(smartcard, pt.basetype));
			if (userAgent == 4 || (count != 0)) {
				int checksublcorate = c.CheckSublcoDiscount(retailerId);
				int lco_group_id = operatorRepository.getlcogroupid(subinfo.getOpId());

				pack_id = packagemasterRepository.getBasedIdBychannelist(oldChannelList, pt.basetype);
				PackageMaster pm = packagemasterRepository.getByPackageId(pack_id);
				int order_id = pm != null ? pm.getReferenceid() : 0;
				Packages pk = packRepository.getByOrderid(order_id);
				int new_packag_id = pk != null ? pk.getPackageid() : 0;

				sublco_withoutbase = c.getPerdayMsoAmountWithoutBase(oldChannelList, remainingDays, checksublcorate);
				subinfo.setWithoutBaseAmount(sublco_withoutbase);
				sublcoRate = Double.valueOf(df2.format(c.getSublcoRate(subinfo.getOpId(), count, new_packag_id,
						remainingDays, lco_group_id, pack_id)));

			}

			// end new
			System.out.println("deactivation start************");
			result = handleDeactivationByCastype(castype, smartcard, subinfo, object, retailerId, userAgent,
					userAgentRemarks, forceStatus, casProductId);

			if (result.contains("Success")) {
				processSuccessfulDeactivation(smartcard, userAgent, userAgentRemarks, subinfo, retailerId, sublcoRate,
						object, sa, castype, pack_id, comments, result, String.valueOf(count));

//				handleSuccessfulCancellation( smartcard,  subinfo,  userAgent,
//						 userAgentRemarks,  retailerId,  String.valueOf(count),  castype,  object,
//						 result,  comments,  0,  "0", packid);

				result = "Success";
			}

		} catch (Exception e) {
			result = "Failed: " + e.getMessage();
			System.err.println("Exception in CAS API deactivation: " + e.getMessage());
		}
		System.out.println("Deactivation result: " + result);
		return result;
	}

	private double calculateSublcoRate(SubscriberInfo subinfo, int retailerId, String oldChannelList, int remainingDays,
			int userAgent) {
		double sublcoRate = 0.0;
		if (userAgent == pt.userAgent4 || retailerId != 0) {
			int lcoGroupId = c.getlcogroupid(subinfo.getOpId());
			int packId = c.getBasedIdByChannellist(oldChannelList, pt.basetype);
			int orderId = c.getReferenceIdById(packId, pt.basetype);
			int newPackageId = c.getPackageIdByOrderid(orderId);

			double sublcoWithoutBase = c.getPerdayCustomerAmountWithoutBase(oldChannelList, remainingDays);
			subinfo.setWithoutBaseAmount(sublcoWithoutBase);

			sublcoRate = Double.valueOf(df2.format(
					c.getSublcoRate(subinfo.getOpId(), retailerId, newPackageId, remainingDays, lcoGroupId, packId)));
		}
		return sublcoRate;
	}

	private String handleDeactivationByCastype(int castype, String smartcard, SubscriberInfo subinfo,
			SmartcardAllocation object, int retailerId, int userAgent, String userAgentRemarks, int forceStatus,
			int casproductid) {
		String currentDatetime = Dateformat.getCurrentDatetime();

		if (castype == dc.rcas) {
			if(isiptv) {
				return rdrmapi.Deactivation(smartcard,currentDatetime,false); 
		}else {
		System.out.println("rcasdeactivation***************");
		return handleRcasDeactivation(smartcard, subinfo, object, forceStatus, castype);
		}
		
		} else if (castype == dc.gocas) {

			return gc.deactivation(smartcard, object.getBoxid(), c.getallProduct_details(smartcard, castype));
		} else if (castype == dc.abvcas) {

			return handleAbvDeactivation(smartcard);
		} else if (castype == dc.telecas) {

			return handleTelecasDeactivation(smartcard, object.getBoxid(), castype, casproductid);
		} else if (castype == dc.kvcas) {

			return handleKvcasDeactivation(smartcard);
		} else if (castype == dc.icas) {

			return handleIcasDeactivation(smartcard, subinfo);
		} else if (castype == dc.ensurity) {

			return handleEnsurityDeactivation(smartcard, subinfo);
		} else if (castype == dc.safeview) {
			return handleSafeviewCasDeactivation(smartcard, subinfo, castype);
		}

		else {
			return "Not Available in CAS";
		}

	}

	private String handleRcasDeactivation(String smartcard, SubscriberInfo subinfo, SmartcardAllocation object,
			int forceStatus, int castype) {
		String result = "";
		try {
			System.out.println("handlercasdeactivation*************");
			int islog = 0;
			if (object.getCastype() == pt.rcastype) {
				islog = pt.islog1;
				result = rc.VCSubscription(mso_id, pswd, subinfo, subinfo.getPackageInfo(),
						subinfo.getRemovePackageInfo(), subtype.DEACTIVATION);
			} else if (object.getCastype() == pt.fcastype) {
				List<Integer> pList = subinfo.getPackageInfo().stream().filter(pi -> pi.getProducttype() == pt.basetype)
						.map(PackageInformation::getCasproductid).collect(Collectors.toList());
				islog = pt.islog0;
				result = rc.F_CAS_PACKAGE_ADD(castype, smartcard, is.intendto, pList, subinfo.getLastRechargedDate(),
						subinfo.getExpiryDate(), mso_id, pswd);
			}
			System.out.println("islog:" + islog + "forcestatus:" + forceStatus);
			return rc.deactivation(castype, smartcard, subinfo.getIntendTo(), islog, forceStatus, mso_id, pswd);
		} catch (Exception e) {
			System.out.println("Exception in casapi handleRcasDeactivaion:" + e.getMessage());
			return e.getMessage();
		}
	}

	private String handleAbvDeactivation(String smartcard) {
		String result = "";
		try {
			String results = abv.remove_all_product(smartcard);
			if (results.contains("Success")) {
				result = abv.smart_card_suspending(smartcard);
			}

			return result;
			
//			return "Success";
			
		} catch (Exception e) {
			System.out.println("Exception in casapi handle apbvdeactivaiont:" + e.getMessage());
			return e.getMessage();
		}
	}

	private String handleTelecasDeactivation(String smartcard, String boxid, int castype, int casProductId) {
		String result = "";
		try {
			int cardno = Integer.parseInt(boxid);
//        System.out.println("deactivation telecas:" + cardno);
			int[] proid = { casProductId }; // product id
			List<Integer> list_count = c.getExistActiveaddonPackageIdlist(smartcard, castype);

			List<Integer> alacartelist_productid = c.getAlacarteActiveIdList(smartcard, castype);

			int[] addonprodid = list_count.stream().mapToInt(Integer::intValue).toArray();
			int[] alacarteprodid = alacartelist_productid.stream().mapToInt(Integer::intValue).toArray();
			int l1 = proid.length + addonprodid.length + alacarteprodid.length;
			int l2 = proid.length + addonprodid.length;
			int[] productid = new int[l1];
			System.arraycopy(proid, 0, productid, 0, proid.length);
			System.arraycopy(addonprodid, 0, productid, proid.length, addonprodid.length);
			System.arraycopy(alacarteprodid, 0, productid, l2, alacarteprodid.length);

			int res = tc.Deactivate(cardno, productid);
			if (res == 0) {
				result = " Success in telecas";

			} else {
				result = "Failed in telecas ";
			}
			return result;
		} catch (Exception e) {
			System.out.println("Exception in casapi handle handleTelecasDeactivation:" + e.getMessage());
			return e.getMessage();
		}
	}

	private String handleKvcasDeactivation(String smartcard) {
		String result = "";
		try {
			result = kv.delete_all_entitle(Integer.parseInt(smartcard));
			if (result.contains("Success")) {
				result = kv.disable_device(Integer.parseInt(smartcard));
			}
		} catch (Exception e) {
			System.out.println("Exception in casapi handlekvcasdeactivation" + e.getMessage());
			result = e.getMessage();
		}
		return result;
	}

	private String handleIcasDeactivation(String smartcard, SubscriberInfo subinfo) {
		String result = "";
		try {
			int customer_id = c.getcustomerid(smartcard);

			List<PackageInformation> pack_info = subinfo.getPackageInfo();
			for (PackageInformation pi : pack_info) {
				if (pi.getProducttype() == pt.basetype || pi.getProducttype() == pt.addontype) {
					result = ic.Disable(is.targetlevel, pi.getCasproductid(), smartcard, pt.commandid6);

				} else {
					result = ic.Disable(is.targetlevel, pi.getCasproductid(), smartcard, pt.commandid10);
				}

			}
			List<PackageInformation> pack_info1 = subinfo.getRemovePackageInfo();
			if (!subinfo.getRemovePackageInfo().isEmpty()) {
				for (PackageInformation pi : pack_info1) {
					if (pi.getProducttype() == pt.basetype || pi.getProducttype() == pt.addontype) {
						result = ic.Disable(is.targetlevel, pi.getCasproductid(), smartcard, pt.commandid6);

					} else {
						result = ic.Disable(is.targetlevel, pi.getCasproductid(), smartcard, pt.commandid10);

					}

				}

			}

			result = ic.Disable(is.targetlevel, customer_id, smartcard, pt.commandid0);

		} catch (Exception e) {
			System.out.println("Exception in casapi handleIcasDeactivation" + e.getMessage());
			result = e.getMessage();
		}
		return result;
	}

	private String handleEnsurityDeactivation(String smartcard, SubscriberInfo subinfo) {
		String result = "";
		try {
			String operator_name = c.getoperatorname(c.getoperatorid(smartcard));

			System.out.println(Integer.parseInt(smartcard) + "," + operator_name + "," + subinfo.getExpiryDate());
			ResponceObject responce = ec.sendAuthorizationCancel(Integer.parseInt(smartcard), operator_name,
					subinfo.getPackageInfo(), subinfo.getExpiryDate());
			result = responce.getResponce();
//			                System.out.println("DEACTIVE sendAuthorization: " + result);
		} catch (Exception e) {
			System.out.println("Exception in casapi handleEnsurityDeactivation" + e.getMessage());
			result = e.getMessage();
		}
		return result;
	}

	private String handleSafeviewCasDeactivation(String smartcard, SubscriberInfo subinfo, int castype) {
		String result = svcas.PurchaseOrDeactivation(smartcard, subinfo.getPackageInfo(), castype, 2);// deactivation
		return result;
	}

	private void processSuccessfulDeactivation(String smartcard, int userAgent, String userAgentRemarks,
			SubscriberInfo subinfo, int retailerId, double sublcoRate, SmartcardAllocation object,
			SubscriberAccounts sa, int castype, int packId, String comment, String result, String count) {
		c.smartcardRechargeInsert(subinfo, userAgent, userAgentRemarks, is.deactivationRemarks);

		boolean isRetailerWallet = (userAgent == pt.userAgent4) ? c.checkWalletBalance(retailerId) : is.false_isactive;

		if (userAgent == 4 && !(isRetailerWallet)) {
			if (!subinfo.getLcoIncomes().isEmpty()) {
				packobj.deactivateproductremove_by_lco_toSublco(smartcard, castype, subinfo.getLcoIncomes(),
						subinfo.getExpiryDate(), userAgent, userAgentRemarks, retailerId, is.decRemarks,
						is.false_isactive, subinfo, sublcoRate, comment);
			}
		} else if (userAgent != 4) {
			if (!subinfo.getLcoIncomes().isEmpty()) {
				packobj.deactivateproductremove_by_lco_toSublco(smartcard, castype, subinfo.getLcoIncomes(),
						subinfo.getExpiryDate(), userAgent, userAgentRemarks, retailerId, is.decRemarks,
						is.false_isactive, subinfo, sublcoRate, comment);
			}

		}
		boolean checkdisunderlco = operatorRepository.checkIsDistributorUnderLco(subinfo.getOpId()) > 0;
		System.out.println("checkunderlco*********" + checkdisunderlco);
		if (checkdisunderlco) {
			int distributorid = operatorRepository.getDistributorId(subinfo.getOpId());
			System.out.println("distributorid*********" + distributorid);
			packobj.deactivateproductremove_by_Distributor(smartcard, castype, subinfo.getLcoIncomes(),
					subinfo.getExpiryDate(), userAgent, userAgentRemarks, distributorid, subinfo.getOpId(),
					is.cancelremarks);

		}

// Log removals and deactivation
		logRemovals(subinfo, object, smartcard);
		if (object.getCastype() != pt.fcastype) {
			c.dectivation_log(subinfo.getIntendTo(), smartcard, c.getexistingpackage_id(smartcard), castype,
					sa.getSubid());
		}

		if (!subinfo.getMsoIncomes().isEmpty()) {
			System.out.println("msorechargelogdedectformlco*********");
			packobj.recharge_logDetectFromlco(smartcard, castype, subinfo.getMsoIncomes(), subinfo.getExpiryDate(),
					userAgent, userAgentRemarks, retailerId, is.cancelremarks, is.true_isactive, comment, 0, "0");
		}
		if (userAgent == pt.userAgent4) {

			packobj.recharge_logCreditToretailerTOsublco(castype, smartcard, subinfo.getExpiryDate(),
					subinfo.getLcoIncomes(), subinfo, userAgentRemarks, result, "", retailerId,
					subinfo.getSublcoAmount(), userAgent, comment);

		}

		// new
		int check_sublcorate = c.CheckSublcoDiscount(retailerId);
		if (Integer.parseInt(count) != 0) {
			isRetailerWallet = c.checkWalletBalance(Integer.parseInt(count));
		}

		if ((userAgent == 4 && isRetailerWallet && check_sublcorate == 1 && retailerId != 0)) {
//			packobj.recharge_logRefundFromOperator(smartcard, castype, subinfo, subinfo.getExpiryDate(), userAgent,
//					userAgentRemarks, retailerId, is.decRemarks, is.false_isactive);

			packobj.recharge_logCancelRefundFromOperator(smartcard, castype, subinfo, subinfo.getExpiryDate(),
					userAgent, userAgentRemarks, retailerId, is.decRemarks, is.false_isactive, packId);

		} else if ((retailerId != 0) && isRetailerWallet) {
			packobj.recharge_logrefund_tolcoTOsublco(smartcard, castype, subinfo.getLcoIncomes(),
					subinfo.getExpiryDate(), userAgent, userAgentRemarks, retailerId, is.decRemarks, is.true_isactive);
		}
		c.update_subscriber_accounts_change_base(subinfo);
		c.update_subscriber_accounts_deactivation(smartcard);

		// end new
	}

	private void logRemovals(SubscriberInfo subinfo, SmartcardAllocation object, String smartcard) {
		String currDate = Dateformat.getcurrentdates();
//new
		if (!subinfo.getRemovePackageInfo().isEmpty()) {
			for (PackageInformation sp : subinfo.getRemovePackageInfo()) {
				if (sp.getProducttype() == pt.addontype) {
					addonlog(smartcard, currDate, sp.getPackageid(), object.getCastype());
				} else if (sp.getProducttype() == pt.channeltype) {
					alacartelog(smartcard, currDate, sp.getReferenceid(), object.getCastype());
				}
			}
		}
		if (!subinfo.getPackageInfo().isEmpty()) {
			for (PackageInformation sp : subinfo.getPackageInfo()) {
				if (sp.getProducttype() == pt.basetype) {
					baselog(smartcard, sp.getPackageid(), subinfo.getExpiryDate(), object.getCastype(), pt.deactive,
							is.initial_value);
				}
			}
		}

	}

//	public String blocksmartcard(String smartcard, String intend_to, String expiry_date, int force_status,
//			String remarks, int type, int userAgent, String ip) {
//		String result = "";
//		int castype = c.getSubAccountsDetailsBySmartcard(smartcard).getCastype();
//		try {
//			String boxid = c.getSmartcardAllocationBySmartcard(smartcard).getBoxid();
//
//			if (castype == dc.rcas) {
//
//				result = deactivation(smartcard, userAgent, remarks, force_status, type, ip, remarks);
//				if (result.contains("Success")) {
//
//					result = rc.blocksmartcard(castype, smartcard, intend_to, mso_id, pswd);
//				}
//
//			} else if (castype == dc.telecas) {
//
//				int cardno = Integer.parseInt(boxid);
//
//				int res = tc.AddToBlock(cardno);
//				if (res == 0) {
//					result = "Success in Telecas ";
//				} else {
//					result = "Failed in telecas ";
//				}
//			} else if (castype == dc.gocas) {
//				int blockstatus = 0;// for block the card and 2 to unblock the card
//				result = gc.COMMAND_44(Integer.parseInt(smartcard), blockstatus);
//			} else if (castype == dc.abvcas) {
//
//				result = abv.InsertSTBBlacklist(boxid);
//			} else if (castype == dc.kvcas) {
//				result = kv.add_blacklist(Integer.parseInt(smartcard));
//			} else if (castype == dc.icas) {
//				int customer_id = c.getcustomerid(smartcard);
//
//				result = ic.SpecialCommands(is.targetlevel, customer_id, pt.commandid3);// 3 for block
//			}
//
//			if (result.contains("Success")) {
//
//				c.insert_block_history(smartcard, remarks);
//				c.update_sub_acc_block(smartcard);
//
//			}
//		} catch (Exception e) {
//			result = "Failed :" + e.getMessage();
//			System.out.print("Exception in cas api block smartcard:" + e.getMessage());
//		}
//		return result;
//	}

	public String blockSmartcard(String smartcard, String intendTo, String expiryDate, int forceStatus, String remarks,
			int type, int userAgent, String ip) {
		String result = "";
		int castype = c.getSubAccountsDetailsBySmartcard(smartcard).getCastype();

		try {
			String boxid = c.getSmartcardAllocationBySmartcard(smartcard).getBoxid();

			if (castype == dc.rcas) {
				if(isiptv) {
					
					result=rdrmapi.Block(smartcard,expiryDate);
					
			}else {
				result = deactivateAndBlock(smartcard, userAgent, remarks, forceStatus, type, ip, castype, intendTo);
			}
			}

			else if (castype == dc.telecas) {

				result = blockTelecas(boxid);
			} else if (castype == dc.gocas) {

				result = blockGocas(smartcard);
			} else if (castype == dc.abvcas) {
				result = abv.InsertSTBBlacklist(boxid);
				

			} else if (castype == dc.kvcas) {

				result = kv.add_blacklist(Integer.parseInt(smartcard));
			} else if (castype == dc.icas) {

				result = blockIcas(smartcard);
			} else {
				result = "Unsupported CAS type";

			}
			if (result.contains("Success")) {

				c.insert_block_history(smartcard, remarks);

				c.update_sub_acc_block(smartcard);

			}
		} catch (Exception e) {
			result = "Failed: " + e.getMessage();
// Replace with proper logging framework
			System.err.println("Exception in blockSmartcard: " + e.getMessage());
		}
		return result;
	}

	private String deactivateAndBlock(String smartcard, int userAgent, String remarks, int forceStatus, int type,
			String ip, int castype, String intendTo) {
		String result = "";
		try {
			String comments = "No Comments";
			result = deactivation(smartcard, userAgent, remarks, forceStatus, type, ip, remarks, comments);
			if (result.contains("Success")) {
				result = rc.blocksmartcard(castype, smartcard, intendTo, mso_id, pswd);
			}
		} catch (Exception e) {
			System.out.println("Exception in casapi:" + e.getMessage());
		}
		return result;
	}

	private String blockTelecas(String boxid) {
		int cardNo = Integer.parseInt(boxid);
		int res = tc.AddToBlock(cardNo);
		return (res == 0) ? "Success in Telecas" : "Failed in Telecas";
	}

	private String blockGocas(String smartcard) {
		try {
			int blockStatus = 0; // 0 for block the card
			return gc.COMMAND_44(Integer.parseInt(smartcard), blockStatus);
		} catch (Exception e) {
			return e.getMessage();
		}
	}

	private String blockIcas(String smartcard) {
		int customerId = c.getcustomerid(smartcard);
		return ic.SpecialCommands(is.targetlevel, customerId, pt.commandid3); // 3 for block
	}

//	public String CancelSubscription(String smartcard, int newPackageId, SubscriberInfo subinfo, int userAgent,
//			String userAgentRemarks, int retailerid, boolean isEmi) {
//		String result = "";
//		try {
//			int castype = subscriberaccountsRepository.findBySmartcard(smartcard).getCastype();
//			SmartcardAllocation object = smartcardallocationRepository.findSmartcardAllocationBySmartcard(smartcard);
//			if (isEmi) {
//				String expiryDate = rechargelogRepository.GetExpiryDateInRechargeLog(smartcard);
//				String check_date = Dateformat.getCurrentDatetime();
//
//				if (expiryDate.compareTo(check_date) > 0) {
//					result = "Not Available";
//				} else {
//					result = processCancel(smartcard, newPackageId, subinfo, castype, object);
//				}
//			} else {
//				result = processCancel(smartcard, newPackageId, subinfo, castype, object);
//			}
//			String count = rechargelogRepository.getRetailerIdByRechargeDoneByRetailer(smartcard, pt.basetype);
//
//			if (result.contains("Success")) {
//				c.smartcardRechargeInsert(subinfo, userAgent, userAgentRemarks, is.cancelremarks);
//				boolean isretailerwallet = false;
//				if (userAgent == pt.userAgent4) {
//					isretailerwallet = c.checkWalletBalance(retailerid);
//				}
//				if (userAgent == pt.userAgent4 && !(isretailerwallet)) {
//					if (!subinfo.getLcoIncomes().isEmpty()) {
//						packobj.deactivateproductremove_by_lco_toSublco(smartcard, castype, subinfo.getLcoIncomes(),
//								subinfo.getExpiryDate(), userAgent, userAgentRemarks, Integer.parseInt(count),
//								is.cancelremarks, false, subinfo, subinfo.getSublcoAmount());
//					}
//				} else if (userAgent != pt.userAgent4) {
//					if (!subinfo.getLcoIncomes().isEmpty()) {
//						packobj.deactivateproductremove_by_lco_toSublco(smartcard, castype, subinfo.getLcoIncomes(),
//								subinfo.getExpiryDate(), userAgent, userAgentRemarks, Integer.parseInt(count),
//								is.cancelremarks, false, subinfo, subinfo.getSublcoAmount());
//					}
//				}
//				if (userAgent == pt.userAgent4) {
//					packobj.recharge_logCreditToretailerTOsublco(castype, smartcard, subinfo.getExpiryDate(),
//							subinfo.getLcoIncomes(), subinfo, userAgentRemarks + is.cancelremarks, result, "",
//							retailerid, subinfo.getSublcoAmount());
//				}
//
//				if (!subinfo.getMsoIncomes().isEmpty()) {
//					packobj.recharge_logDetectFromlco(smartcard, castype, subinfo.getMsoIncomes(),
//							subinfo.getExpiryDate(), userAgent, userAgentRemarks, retailerid, is.cancelremarks,
//							is.true_isactive, is.comment);
//				}
//
//				int check_sublcorate = 0;
//				RetailerMaster rm = retailermasterRepository.getByRetailerId(retailerid);
//				if (rm != null) {
//					check_sublcorate = rm.getSublcoDiscount();
//				}
//
//				if ((userAgent == pt.userAgent4 && isretailerwallet && check_sublcorate == is.sublcorate
//						&& Integer.parseInt(count) != 0)) {
//					packobj.recharge_logRefundFromOperator(smartcard, castype, subinfo, subinfo.getExpiryDate(),
//							userAgent, userAgentRemarks, retailerid, is.cancelremarks, is.false_isactive);
//				} else if ((Integer.parseInt(count) != 0) && isretailerwallet) {
//					packobj.rechargeLogRefundToLcoToSubLco(smartcard, castype, subinfo.getLcoIncomes(),
//							subinfo.getExpiryDate(), userAgent, userAgentRemarks, Integer.parseInt(count),
//							is.cancelremarks, is.true_isactive);
//				}
//				if (!subinfo.getRemovePackageInfo().isEmpty()) {
//					for (PackageInformation sp : subinfo.getRemovePackageInfo()) {
//						switch (sp.getProducttype()) {
//						case 2:
//							addonlog(smartcard, subinfo.getLastUpdatedDate(), sp.getPackageid(), object.getCastype());
//							break;
//						case 3:
//							alacartelog(smartcard, subinfo.getLastUpdatedDate(), sp.getReferenceid(),
//									object.getCastype());
//							break;
//						default:
//							break;
//						}
//					}
//				}
//				if (!subinfo.getPackageInfo().isEmpty()) {
//					for (PackageInformation sp : subinfo.getPackageInfo()) {
//						switch (sp.getProducttype()) {
//
//						case 1:
//							baselog(smartcard, sp.getPackageid(), subinfo.getLastUpdatedDate(), object.getCastype(),
//									is.cancelremarks, is.initial_value);
//							break;
//						default:
//							break;
//						}
//					}
//				}
//
//				// icas deactive command send
//				if (castype == pt.icastype) {
//					subscriberaccountsRepository.update_subscriber_accounts_deactivation(smartcard);
//				}
//
//				c.update_subscriber_accounts_change_base(subinfo);
//			}
//			System.out.println("result in last --" + result);
//		}
//
//		catch (Exception e) {
//			System.out.println("Exception in cancel subscription :" + e.getMessage());
//		}
//
//		return result;
//	}

	public String cancelSubscription(String smartcard, int newPackageId, SubscriberInfo subinfo, int userAgent,
			String userAgentRemarks, int retailerId, boolean isEmi, String comment, int plantype, String plan) {
		String result = "";
		try {

			System.out.println("retaielrid:" + retailerId + "plantype:" + plantype + "plan:" + plan);

			int castype = subscriberaccountsRepository.findBySmartcard(smartcard).getCastype();
			SmartcardAllocation object = smartcardallocationRepository.findSmartcardAllocationBySmartcard(smartcard);

			if (isEmi) {
				String expiryDate = rechargelogRepository.GetExpiryDateInRechargeLog(smartcard);
				String currentDate = Dateformat.getCurrentDatetime();
				System.out.println("expirydatecancelsubscription:" + expiryDate);

				if (expiryDate.compareTo(currentDate) > 0) {
					return "Not Available";
				}
			}
			// new
			double sublco_withoutbase = 0;
			double sublcoRate = 0;
			int remainingDays = c.getRemainingCardDays(smartcard);
			String oldChannelList = remainingDays >= 0 ? c.GetCardCurrentChannellist(smartcard, userAgent) : "0";
			int count = Integer
					.parseInt(rechargelogRepository.getRetailerIdByRechargeDoneByRetailer(smartcard, pt.basetype));
			int pack_id = 0;
			if (userAgent == 4 || (count != 0)) {

				int checksublcorate = c.CheckSublcoDiscount(count);
				int lco_group_id = operatorRepository.getlcogroupid(subinfo.getOpId());

				pack_id = packagemasterRepository.getBasedIdBychannelist(oldChannelList, pt.basetype);
				PackageMaster pm = packagemasterRepository.getByPackageId(pack_id);
				int order_id = pm != null ? pm.getReferenceid() : 0;
				Packages pk = packRepository.getByOrderid(order_id);
				int new_packag_id = pk != null ? pk.getPackageid() : 0;

//				sublco_withoutbase = c.getPerdayCustomerAmountWithoutBase(oldChannelList, remainingDays);

				sublco_withoutbase = c.getPerdayMsoAmountWithoutBase(oldChannelList, remainingDays, checksublcorate);
				subinfo.setWithoutBaseAmount(sublco_withoutbase);
				sublcoRate = Double.valueOf(df2.format(c.getSublcoRate(subinfo.getOpId(), count, new_packag_id,
						remainingDays, lco_group_id, pack_id)));
				System.out.println("sublcoRate:" + sublcoRate);

			}

			// end new

			System.out.println("cancelsmartcard:************" + smartcard);
			result = processCancel(smartcard, newPackageId, subinfo, castype, object, userAgent);
			System.out.println("cancel result**************:" + result);
//			String count = rechargelogRepository.getRetailerIdByRechargeDoneByRetailer(smartcard, pt.basetype);

			if (result.contains("Success")) {
				System.out.println("cancelsubscription:");
				handleSuccessfulCancellation(smartcard, subinfo, userAgent, userAgentRemarks, retailerId,
						String.valueOf(count), castype, object, result, comment, plantype, plan, newPackageId);
			}

			System.out.println("Result in last: " + result);
		} catch (Exception e) {
			System.err.println("Exception in cancel subscription: " + e.getMessage());
		}
		return result;
	}

	private void handleSuccessfulCancellation(String smartcard, SubscriberInfo subinfo, int userAgent,
			String userAgentRemarks, int retailerId, String count, int castype, SmartcardAllocation object,
			String result, String comment, int plantype, String plan, int packid) {
		c.smartcardRechargeInsert(subinfo, userAgent, userAgentRemarks, is.cancelremarks);
		System.out.println("usergent******:" + userAgent + "subinfo:" + subinfo);
		boolean isRetailerWallet = (userAgent == pt.userAgent4) && c.checkWalletBalance(retailerId);
		System.out.println("log canel successful isRetilawallet:" + isRetailerWallet);
		System.out.println("sublcoinformes:" + subinfo.getLcoIncomes());
		System.out.println("submsoincomes:" + subinfo.getMsoIncomes());
		if (userAgent == pt.userAgent4 && !isRetailerWallet) {
			if (!subinfo.getLcoIncomes().isEmpty()) {
				System.out.println("cancellog deactivateproductremovebylcotosublco*********");
				packobj.deactivateproductremove_by_lco_toSublco(smartcard, castype, subinfo.getLcoIncomes(),
						subinfo.getExpiryDate(), userAgent, userAgentRemarks, Integer.parseInt(count), is.cancelremarks,
						false, subinfo, subinfo.getSublcoAmount(), comment);
			}
		} else if (userAgent != 4) {
			if (!subinfo.getLcoIncomes().isEmpty()) {
				System.out.println("cancellog deactivateproductremovebylcotosublco*********");
				packobj.deactivateproductremove_by_lco_toSublco(smartcard, castype, subinfo.getLcoIncomes(),
						subinfo.getExpiryDate(), userAgent, userAgentRemarks, Integer.parseInt(count), is.cancelremarks,
						false, subinfo, subinfo.getSublcoAmount(), comment);
			}
		}
		System.out.println("suninfoopid:" + subinfo.getOpId());
		boolean checkdisunderlco = operatorRepository.checkIsDistributorUnderLco(subinfo.getOpId()) > 0;
		System.out.println("checkunderlco*********" + checkdisunderlco);
		if (checkdisunderlco) {
			int distributorid = operatorRepository.getDistributorId(subinfo.getOpId());
			System.out.println("distributorid*********" + distributorid);
			packobj.deactivateproductremove_by_Distributor(smartcard, castype, subinfo.getLcoIncomes(),
					subinfo.getExpiryDate(), userAgent, userAgentRemarks, distributorid, subinfo.getOpId(),
					is.cancelremarks);

		}

//		  if (!subinfo.getMsoIncomes().isEmpty()) {
//			  packobj.recharge_logDetectFromlco(smartcard, castype, subinfo.getMsoIncomes(), subinfo.getExpiryDate(), userAgent, userAgentRemarks, retailerId, "CANCEL SUBSCRIPTION", true, comment,0,"0");
//          }
//		

		if (userAgent == pt.userAgent4) {

			packobj.recharge_logCreditToretailerTOsublco(castype, smartcard, subinfo.getExpiryDate(),
					subinfo.getLcoIncomes(), subinfo, userAgentRemarks+ "_CANCEL SUBSCRIPTION", result, "", retailerId,
					subinfo.getSublcoAmount(), userAgent, comment);

		}
		// ICAS deactivation command send
		if (castype == pt.icastype) {
			subscriberaccountsRepository.update_subscriber_accounts_deactivation(smartcard);
		}
		System.out.println("subscriberaccounts before update:" + subinfo);

		handleRetailerTransactions(userAgent, smartcard, subinfo, userAgentRemarks, retailerId, castype, count,
				isRetailerWallet, packid);

		if (!subinfo.getMsoIncomes().isEmpty()) {
			System.out.println("msorechargelogdedectformlco*********");
			packobj.recharge_logDetectFromlco(smartcard, castype, subinfo.getMsoIncomes(), subinfo.getExpiryDate(),
					userAgent, userAgentRemarks, retailerId, is.cancelremarks, is.true_isactive, comment, plantype,
					plan);
		}
		c.update_subscriber_accounts_change_base(subinfo);
		processPackageInformation(smartcard, subinfo, object);

	}

	private void handleRetailerTransactions(int useragent, String smartcard, SubscriberInfo subinfo,
			String userAgentRemarks, int retailerId, int castype, String count, boolean isRetailerWallet, int packid) {
		System.out.println("handleretailertransactions*********");
		System.out.println("isretailerwallet*********" + isRetailerWallet + "count:" + count);
		int check_sublcorate = retailermasterRepository.checkIsSublcoDiscount(retailerId);
		System.out.println("sublcorate:" + check_sublcorate);
		if (Integer.parseInt(count) != 0) {
			isRetailerWallet = c.checkWalletBalance(Integer.parseInt(count));
		}
		if (useragent == 4 && isRetailerWallet && !count.equals("0") && check_sublcorate == 1) {
			System.out.println("rechargelogrefundfromoperator*********");

			packobj.recharge_logCancelRefundFromOperator(smartcard, castype, subinfo, subinfo.getExpiryDate(),
					useragent, userAgentRemarks, retailerId, is.cancelremarks, is.false_isactive, packid);

		} else if (!count.equals("0") && isRetailerWallet) {
			System.out.println("rechrgelogrefundtolcotosublco*********");
			packobj.rechargeLogRefundToLcoToSubLco(smartcard, castype, subinfo.getLcoIncomes(), subinfo.getExpiryDate(),
					useragent, userAgentRemarks, Integer.parseInt(count), is.cancelremarks, is.true_isactive);
		}
	}

	private void processPackageInformation(String smartcard, SubscriberInfo subinfo, SmartcardAllocation object) {
// Process removed packages
		if (!subinfo.getRemovePackageInfo().isEmpty()) {
			for (PackageInformation sp : subinfo.getRemovePackageInfo()) {
				switch (sp.getProducttype()) {
				case 2:
					addonlog(smartcard, subinfo.getLastUpdatedDate(), sp.getPackageid(), object.getCastype());
					break;
				case 3:
					alacartelog(smartcard, subinfo.getLastUpdatedDate(), sp.getReferenceid(), object.getCastype());
					break;
				default:
					break;
				}
			}
		}

// Process active packages
		if (!subinfo.getPackageInfo().isEmpty()) {
			for (PackageInformation sp : subinfo.getPackageInfo()) {
				if (sp.getProducttype() == 1) {
					baselog(smartcard, sp.getPackageid(), subinfo.getLastUpdatedDate(), object.getCastype(),
							is.cancelremarks, is.initial_value);
				}
			}
		}
	}

//	private String processCancel(String smartcard, int newPackageId, SubscriberInfo subinfo, int castype,
//			SmartcardAllocation object) {
//		String result = "";
//		try {
//			String currentdatetime = Dateformat.getCurrentDatetime();
//			List<PackageInformation> packinfo = subinfo.getPackageInfo();
//			List<PackageInformation> removeinfo = subinfo.getRemovePackageInfo();
//			SubscriberAccounts sa = c.getSubAccountsDetailsBySmartcard(smartcard);
//			SubscriberMst sm = c.getSubscriberMstDetailsbySubId(sa.getSubid());
//			switch (castype) {
//			case 1: // rcas
//				if (object.getCastype() == pt.rcastype) {
//					result = rc.VCSubscription(mso_id, pswd, subinfo, subinfo.getPackageInfo(),
//							subinfo.getRemovePackageInfo(), subtype.SUBSCRIPTION_CHANGE);
//				} else if (object.getCastype() == 8) {
//					List<Integer> p_list = new ArrayList<>();
//					if (!subinfo.getPackageInfo().isEmpty()) {
//						subinfo.getPackageInfo().forEach((pi) -> {
//							p_list.add(pi.getCasproductid());
//						});
//						result = rc.F_CAS_PACKAGE_ADD(pt.fcastype, smartcard, is.intendto, p_list,
//								subinfo.getLastRechargedDate(), subinfo.getExpiryDate(), mso_id, pswd);
//					}
//				}
//				break;
//			case 2: // gocas
//				List<SmartcardPackage> pack_remove = new ArrayList<>();
//				pack_remove = smartcardpackageRepository.getallactivepackdetails(smartcard);
//				result = gc.entitlementCancel(smartcard, pack_remove);
//				break;
//			case 3: // abv cas
//				String ppid = masterRepository.findByCastype(castype).getGroupId();// for default value program provider
//																					// id for saitv
//				abv.smart_card_resuming(smartcard);
//				String startdate = currentdatetime;
//				result = abv.EntitleUpdation(ppid, smartcard, startdate, subinfo.getExpiryDate(),
//						subinfo.getExpiryDate(), subinfo.getPackageInfo());
//				for (PackageInformation pi : packinfo) {
//					result = abv.EntitleCancel(ppid, smartcard, startdate, startdate, pi.getCasproductid());
//					if (result.contains(is.pausedremarks)) {
//						result = abv.smart_card_resuming(smartcard);
//						result = abv.EntitleCancel(ppid, smartcard, startdate, startdate, pi.getCasproductid());
//					}
//				}
//				for (PackageInformation pi : removeinfo) {
//					result = abv.EntitleCancel(ppid, smartcard, startdate, startdate, pi.getCasproductid());
//					if (result.contains(is.pausedremarks)) {
//						result = abv.smart_card_resuming(smartcard);
//						result = abv.EntitleCancel(ppid, smartcard, startdate, startdate, pi.getCasproductid());
//					}
//				}
//				break;
//			case 4:// telecas
//				int cardno = Integer.parseInt(object.getBoxid());
//				int[] proid = new int[subinfo.getPackageInfo().size() + subinfo.getRemovePackageInfo().size()];
//				int j = 0;
//				if (subinfo.getPackageInfo().size() > 0) {
//					for (PackageInformation s : subinfo.getPackageInfo()) {
//						proid[j] = s.getCasproductid();
//						j++;
//					}
//
//				}
//				if (subinfo.getRemovePackageInfo().size() > 0) {
//					for (PackageInformation s : subinfo.getRemovePackageInfo()) {
//						System.out.println("s.getCas_product_id(): " + s.getCasproductid());
//						proid[j] = s.getCasproductid();
//						j++;
//					}
//
//				}
//				int res = tc.Deactivate(cardno, proid);
//				if (res == 0) {
//					result = "Success";
//				} else {
//					result = "Failed in Telecas ";
//				}
//				break;
//			case 5: // KVCAS
//
//				result = kv.delete_all_entitle(Integer.parseInt(smartcard));
//
//				break;
//			case 6:// ICAS
//
//				String customer_id = sa.getCustomerid();
//				for (PackageInformation pi : packinfo) {
//					if (pi.getProducttype() == pt.basetype || pi.getProducttype() == pt.addontype) {
//						result = ic.Disable(is.targetlevel, pi.getCasproductid(), smartcard, pt.commandid6);
//					} else {
//						result = ic.Disable(is.targetlevel, pi.getCasproductid(), smartcard, pt.commandid10);
//					}
//				}
//				for (PackageInformation pi : removeinfo) {
//					if (pi.getProducttype() == pt.basetype || pi.getProducttype() == pt.addontype) {
//						result = ic.Disable(is.targetlevel, pi.getCasproductid(), smartcard, pt.commandid6);
//					} else {
//						result = ic.Disable(is.targetlevel, pi.getCasproductid(), smartcard, pt.commandid10);
//					}
//				}
//				result = ic.Disable(is.targetlevel, Integer.parseInt(customer_id), smartcard, pt.commandid0);
//				break;
//			case 7: // ensurity cas
//
//				String operator_name = c.getoperatorname(sm.getOperatorid());
//
//				ResponceObject responce = ec.sendAuthorizationCancel(Integer.parseInt(smartcard), operator_name,
//						subinfo.getPackageInfo(), subinfo.getExpiryDate());
//				result = responce.getResponce();
//				break;
//			default:
//				result = "Not Availble for this CAS";
//				break;
//			}
//			if (result.contains("Success")) {
//				result = "Success";
//			}
//		} catch (Exception e) {
//			System.out.println("Exception in process cancel API: " + e.getMessage());
//		}
//		return result;
//	}
	private String processCancel(String smartcard, int newPackageId, SubscriberInfo subinfo, int castype,
			SmartcardAllocation object, int useragent) {
		String result = "";
		try {
			String currentDatetime = Dateformat.getCurrentDatetime();
			List<PackageInformation> packInfo = subinfo.getPackageInfo();
			List<PackageInformation> removeInfo = subinfo.getRemovePackageInfo();
			SubscriberAccounts sa = c.getSubAccountsDetailsBySmartcard(smartcard);
			SubscriberMst sm = c.getSubscriberMstDetailsbySubId(sa.getSubid());

			switch (castype) {
			case 1: // RCAS
				if(isiptv) {
					result=rdrmapi.Deactivation(smartcard,currentDatetime,true); 
					System.out.println("rcascancel result:************" + result);

			}else {
				result = handleRcas(smartcard, subinfo, object);
				System.out.println("rcascancel result:************" + result);
			}
				break;
			case 2: // GOCAS
				result = handleGocas(smartcard);
				break;
			case 3: // ABV CAS
				result = handleAbvCas(smartcard, subinfo, currentDatetime, castype);
				break;
			case 4: // Telecas
				result = handleTelecas(smartcard, subinfo, object);
				break;
			case 5: // KVCAS
				result = kv.delete_all_entitle(Integer.parseInt(smartcard));
				break;
			case 6: // ICAS
				result = handleIcas(smartcard, packInfo, removeInfo, sa);
				break;
			case 7: // Ensurity CAS
				result = handleEnsurityCas(smartcard, sm, subinfo);
				break;

			case 9:// safeview cas
				result = handleSafeviewCas(smartcard, sm, subinfo, useragent, castype);
				break;
			default:
				result = "Not Available for this CAS";
				break;
			}

			if (result.contains("Success")) {
				result = "Success";
			}
		} catch (Exception e) {
			System.err.println("Exception in process cancel API: " + e.getMessage());
		}
		return result;
	}

	private String handleRcas(String smartcard, SubscriberInfo subinfo, SmartcardAllocation object) {
		if (object.getCastype() == pt.rcastype) {
			return rc.VCSubscription(mso_id, pswd, subinfo, subinfo.getPackageInfo(), subinfo.getRemovePackageInfo(),
					subtype.SUBSCRIPTION_CHANGE);
		} else if (object.getCastype() == pt.fcastype) {
			List<Integer> p_list = subinfo.getPackageInfo().stream().map(PackageInformation::getCasproductid)
					.collect(Collectors.toList());
			return rc.F_CAS_PACKAGE_ADD(pt.fcastype, smartcard, is.intendto, p_list, subinfo.getLastRechargedDate(),
					subinfo.getExpiryDate(), mso_id, pswd);
		}
		return "No action taken for RCAS";
	}

	private String handleGocas(String smartcard) {
		List<SmartcardPackage> pack_remove = smartcardpackageRepository.getallactivepackdetails(smartcard);
		return gc.entitlementCancel(smartcard, pack_remove);
	}

	private String handleAbvCas(String smartcard, SubscriberInfo subinfo, String currentDatetime, int castype) {
		String result = "";
		try {
			String ppid = masterRepository.findByCastype(castype).getGroupId(); // Assuming 3 is for ABV
			abv.smart_card_resuming(smartcard);
			String startdate = currentDatetime;

			result = cancelEntitlements(ppid, smartcard, startdate, subinfo.getPackageInfo(), result);
			result = cancelEntitlements(ppid, smartcard, startdate, subinfo.getRemovePackageInfo(), result);
			
			
//			result="Success";
		} catch (Exception e) {
			System.out.println("Exception casapi process cancel:" + e.getMessage());
		}
		return result;
	}

	private String cancelEntitlements(String ppid, String smartcard, String startdate,
			List<PackageInformation> packages, String result) {

		try {
			for (PackageInformation pi : packages) {
				result = abv.EntitleCancel(ppid, smartcard, startdate, startdate, pi.getCasproductid());
				if (result.contains(is.pausedremarks)) {
					result = abv.smart_card_resuming(smartcard);
					result = abv.EntitleCancel(ppid, smartcard, startdate, startdate, pi.getCasproductid());
				}
			}
		} catch (Exception e) {
			System.out.println("Exception casapi cancel entitlements:" + e.getMessage());
		}
		return result;
	}

	private String handleTelecas(String smartcard, SubscriberInfo subinfo, SmartcardAllocation object) {
		int cardno = Integer.parseInt(object.getBoxid());
		List<Integer> proid = new ArrayList<>();

		subinfo.getPackageInfo().forEach(pkg -> proid.add(pkg.getCasproductid()));
		subinfo.getRemovePackageInfo().forEach(pkg -> proid.add(pkg.getCasproductid()));

		int[] productIds = proid.stream().mapToInt(i -> i).toArray();
		int res = tc.Deactivate(cardno, productIds);
		return (res == 0) ? "Success" : "Failed in Telecas";
	}

	private String handleIcas(String smartcard, List<PackageInformation> packInfo, List<PackageInformation> removeInfo,
			SubscriberAccounts sa) {
//		String customer_id = subscriberaccountsRepository.getcustomeridBySmartcard(smartcard);
		String result = "";

		result = disablePackages(smartcard, packInfo, result);
		result = disablePackages(smartcard, removeInfo, result);
		return result;
//		return ic.Disable(is.targetlevel, Integer.parseInt(customer_id), smartcard, pt.commandid0);
	}

	private String disablePackages(String smartcard, List<PackageInformation> packages, String result) {
		for (PackageInformation pi : packages) {
			int commandId = (pi.getProducttype() == pt.basetype || pi.getProducttype() == pt.addontype) ? pt.commandid6
					: pt.commandid10;
			result = ic.Disable(is.targetlevel, pi.getCasproductid(), smartcard, commandId);
		}
		return result;
	}

	private String handleEnsurityCas(String smartcard, SubscriberMst sm, SubscriberInfo subinfo) {
		String operator_name = c.getoperatorname(sm.getOperatorid());
		ResponceObject response = ec.sendAuthorizationCancel(Integer.parseInt(smartcard), operator_name,
				subinfo.getPackageInfo(), subinfo.getExpiryDate());
		return response.getResponce();
	}

	private String handleSafeviewCas(String smartcard, SubscriberMst sm, SubscriberInfo subinfo, int useragent,
			int castype) {
		String result = "";
		try {

			System.out.println("safe view cancel---");

			String productList = "";
			smartcardRecharge smart_info = c.getSmartcardInfo(smartcard, useragent);

			int base = smart_info.getNewBase();
			if (base == 0) {
				productList = c.GetCardoldChannellist(smartcard);

			} else {
				productList = c.GetCardCurrentChannellist(smartcard, useragent);

			}

			System.out.println("product list " + productList);
			String[] pac = productList.split(",");
			List<Integer> plist = new ArrayList<>();
			for (String s : pac) {
				int value = Integer.parseInt(s);

				// Only add to plist if the value is not 0
				if (value != 0) {
					plist.add(value);
				}
			}

			result = svcas.Deactivation(smartcard, plist, castype, 2);
		} catch (Exception e) {
			System.out.println("Exception in casapi handlesafeview cas:" + e.getMessage());
		}
		return result;
	}

//	public String Smartcard_Refresh(String smartcard, int retailerid, int type, String role, String ip,
//			String remarks) {//
//		String result = "";
//		try {
//			SubscriberAccounts sa = c.getSubAccountsDetailsBySmartcard(smartcard);
//			SubscriberMst sm = c.getSubscriberDetailsforInsertSmartcard(sa.getSubid());
//			int castype = sa.getCastype();
//			SubscriberInfo subinfo = packobj.getSubscriberInfo(smartcard, role, retailerid, type, ip, remarks);
//
//			String intend_to = is.intendto;
//			int is_log = pt.islog0;
//			int package_id = c.getexistingpackage_id(smartcard);
//			int cas_product_id = c.getcasproductid(package_id, castype);
//			String expiry_date = c.getexistingPackageExpiryDate(smartcard);
//
//			int status = sa.getStatus();
//
//			SmartcardAllocation object = c.getSmartcardAllocationBySmartcard(smartcard);
//
//			switch (castype) {
//
//			case 1:
//
//				// ============================================rcas
//				// ====================================================
//				if (object.getCastype() == pt.rcastype) {
//					if (status == pt.activestatus) {
//						result = rc.VCSubscription(mso_id, pswd, subinfo, subinfo.getPackageInfo(),
//								subinfo.getRemovePackageInfo(), subtype.REFRESH);
//					} else {
//						result = "Success";
//					}
//				} else if (object.getCastype() == pt.fcastype) {
//					if (status == pt.activestatus) {
////	                            result = rc.VCSubscription(mso_id, pswd, subinfo, subinfo.getPackageInfo(), subinfo.getRemovepackageInfo(), REFREASH);
//						List<Integer> p_list = new ArrayList<>();
//						if (!subinfo.getPackageInfo().isEmpty()) {
//							subinfo.getPackageInfo().forEach((pi) -> {
//								p_list.add(pi.getCasproductid());
//							});
//							result = rc.F_CAS_PACKAGE_ADD(8, smartcard, intend_to, p_list,
//									subinfo.getLastRechargedDate(), subinfo.getExpiryDate(), mso_id, pswd);
//						}
//					} else {
//						result = "Success";
//					}
//				}
//
//				subinfo.setExpiryDate(expiry_date);
//
//				break;
//			case 2:
//
//				List<SmartcardPackage> pack_remove = new ArrayList<>();
//				pack_remove = smartcardpackageRepository.getallactivepackdetails(smartcard);
//
//				System.out.println("status for referesh command==" + status);
//				if (status == pt.deactivestatus) {
//					result = gc.deactivation(smartcard, object.getBoxid(), pack_remove);
//				} else {
//					result = gc.deactivation(smartcard, object.getBoxid(), pack_remove);
//					result = gc.activation(smartcard, object.getBoxid(), subinfo);
//				}
//				break;
//			case 3:
//
//				String ppid = c.getmaster(castype).getGroupId();// for default value program provider id for saitv
//
//				String startdate = c.getcurrentdatetime();
//				result = abv.EntitleUpdation(ppid, smartcard, startdate, subinfo.getExpiryDate(),
//						subinfo.getExpiryDate(), subinfo.getPackageInfo());
//
//				if (result.contains(is.pausedremarks)) {
//					result = abv.smart_card_resuming(smartcard);
//				}
//
////	                    }
//				break;
//			case 4:
//
//				int cardno = Integer.parseInt(object.getBoxid());
//
//				byte areacode = pt.areacode;
//
//				if (status == pt.activestatus) {
//					int res1 = tc.Activation(cardno, areacode);
//					if (res1 == 0) {
//						package_id = 0;
////	                            System.out.println("telecas resend : " + boxid);
//						int res2 = tc.AddPackage(cardno, cas_product_id, expiry_date);
//
//						int[] proid = { cas_product_id }; // product id
//						List<Integer> list_count = c.getExistActiveaddonPackageIdlist(smartcard, castype); /// order id
//																											/// for
//																											/// active
//																											/// addonpackages
//																											/// by
//																											/// smartcard
//																											/// from
//																											/// package_master
////	                            System.out.println("active addonlist count:" + list_count.size());
//						if (list_count.size() > 0) {
//							for (int i = 0; i < list_count.size(); i++) {
////	                                    System.out.println("addonpackage  productid:" + list_count.get(i));
//
//								int pack_id = c.getPackageidFromPackageMaster(list_count.get(i), castype, pt.addontype);
//
//								String add_exp_date = c.getexpiry_date_Addonpackage(smartcard, pack_id);
////	                                    System.out.println("Addon expiry_date:" + add_exp_date);
//								int[] addproid = { list_count.get(i) };
//								tc.addEntitlement(cardno, addproid, add_exp_date);
//							}
//						}
//						List<Integer> alacartelist_productid = c.getAlacarteActiveIdList(smartcard, castype);// product
//																												// id
//																												// for
//																												// active
//																												// alacrte
//																												// by
//																												// smartcard
//																												// from
//																												// package_master
//
////	                        System.out.println("active alacarte count:" + alacartelist_productid.size());
//						if (alacartelist_productid.size() > 0) {
//							for (int i = 0; i < alacartelist_productid.size(); i++) {
//								int pack_id = c.getPackageidFromPackageMaster(alacartelist_productid.get(i), castype,
//										pt.channeltype);
//								// System.out.println("alacarte productid:" + alacartelist_productid.get(i));
//								String al_exp_date = c.getExpiryDateOfAlacarte(smartcard, pack_id);
//
////	                                    System.out.println("Addon expiry_date:" + al_exp_date);
//
//								int[] addproid = { alacartelist_productid.get(i) };
//								tc.addEntitlement(cardno, addproid, al_exp_date);
//							}
//						}
//
//						if (res2 == 0) {
//							result = "Success in Telecas";
//						} else {
//							result = "Failed in Telecas";
//						}
//					} else {
//						result = "Telecas Reactivation Failed";
//					}
//				} else if (status == 2) {
////	                        System.out.println("deactivation telecas:" + cardno);
//					int[] proid = { cas_product_id }; // product id
//					List<Integer> list_count = c.getExistActiveaddonPackageIdlist(smartcard, castype); /// order id for
//																										/// active
//																										/// addonpackages
//																										/// by smartcard
//																										/// from
//																										/// package_master
//
//					List<Integer> alacartelist_productid = c.getAlacarteActiveIdList(smartcard, castype); // product id
//																											// for
//																											// active
//																											// alacrte
//																											// by
//																											// smartcard
//																											// from
//																											// package_master
//
//					int[] addonprodid = list_count.stream().mapToInt(Integer::intValue).toArray();
//					int[] alacarteprodid = alacartelist_productid.stream().mapToInt(Integer::intValue).toArray();
//					int l1 = proid.length + addonprodid.length + alacarteprodid.length;
//					int l2 = proid.length + addonprodid.length;
//					int[] productid = new int[l1];
//					System.arraycopy(proid, 0, productid, 0, proid.length);
//					System.arraycopy(addonprodid, 0, productid, proid.length, addonprodid.length);
//					System.arraycopy(alacarteprodid, 0, productid, l2, alacarteprodid.length);
//
//					int res1 = tc.Deactivate(cardno, productid);
//					if (res1 == 0) {
//						result = "Success in Telecas";
////	                        System.out.println("TELECAST CARD RE-ACTIVATION SUCCESS");
//					} else {
//						result = "Failed in Telecas";
////	                        System.out.println("PACKAGE RE-ADDED FAILD IN TELECAST API");
//					}
//				}
//				break;
//			case 5: // kvcas
//				result = kv.refresh_entitlement(Integer.parseInt(smartcard));
//				break;
//			case 6:
//				int subid = sa.getSubid();
//
//				int group_id = Integer.parseInt(sm.getCasformid());
//				if (group_id == 0) {
//					result = ic.enableGroup(sm.getOperatorname());
//					if (Integer.parseInt(result) != 0) {
//						if (c.updateoperatorGroupId(result, sm.getOperatorid()) > 0) {
//							sm = c.getSubscriberDetailsforInsertSmartcard(subid);
//
//						}
//					}
//				}
//				result = ic.enableRegion(sm.getAreaname(), String.valueOf(sm.getAreaid()));
//				if (result.equalsIgnoreCase("Success")) {
//
//					result = ic.updateUser(sa.getCustomerid(), String.valueOf(sa.getSubid()), sm.getCustomername(),
//							sm.getCustomernamelast(), smartcard, sm.getMobileno(), String.valueOf(sm.getAreaid()),
//							String.valueOf(sm.getCasformid()), is.isenable);
//					if (result.equalsIgnoreCase("Success")) {
//						result = "Success";
//					} else {
//						result = "Failed";
//					}
//				}
//				int user_id = c.getcustomerid(smartcard);
//				int transaction_id = c.getTransactionIdBySmartcard(smartcard);
//
////	                    if (transaction_id > 0 && user_id > 0) {
//				if (user_id > 0) {
//					result = ic.Resend(is.targetlevel, user_id, transaction_id, pt.commandid6);
//					if (result.equalsIgnoreCase("Failed")) {
//						result = "Failed";
//					} else {
//						result = "Success";
//					}
//				} else {
////	                        result = "Give cancel subscription and again recharge";
//					result = "User ID not found";
//				}
//				break;
//			case 7: // ensurity cas
//				int flag = pt.islog1;
//				String operator_name = c.getoperatorname(sm.getOperatorid());
//				// System.out.println(Integer.parseInt(smartcard) + "," + operator_name + "," +
//				// expiry_date + "," + flag);
//				ResponceObject response = ec.sendAuthorization(Integer.parseInt(smartcard), operator_name,
//						subinfo.getPackageInfo(), expiry_date, flag);
//				result = response.getResponce();
////	                    System.out.println("REFRESH sendAuthorization: " + result);
//				break;
//			default:
//				result = "Not Availble for this CAS";
//			}
//		} catch (Exception e) {
//			result = "Failed:" + e.getMessage();
//			System.out.print("Exception in casapi refresh smartcard:" + e.getMessage());
//		}
//		return result;
//	}
	public String Smartcard_Refresh(String smartcard, int retailerid, int type, String role, String ip,
			String remarks) {
		String result = "";
		try {
			int useragent = c.getUseragentByRole(role);
			SubscriberAccounts sa = c.getSubAccountsDetailsBySmartcard(smartcard);
			if (sa == null) {
				return "Subscriber account not found.";
			}

			SubscriberMst sm = c.getSubscriberDetailsforInsertSmartcard(sa.getSubid());
			if (sm == null) {
				return "Subscriber master not found.";
			}

			int castype = sa.getCastype();
			SubscriberInfo subinfo = packobj.getSubscriberInfo(smartcard, role, retailerid, type, ip, remarks);

			String intend_to = is.intendto;
			int is_log = pt.islog0;
			int package_id = c.getexistingpackage_id(smartcard);
			int cas_product_id = c.getcasproductid(package_id, castype);
			String expiry_date = c.getexistingPackageExpiryDate(smartcard);
			int status = sa.getStatus();
			SmartcardAllocation object = c.getSmartcardAllocationBySmartcard(smartcard);

			switch (castype) {
			case 1:
				// Handling for rcas
				if (object.getCastype() == pt.rcastype) {
					result = (status == pt.activestatus) ? rc.VCSubscription(mso_id, pswd, subinfo,
							subinfo.getPackageInfo(), subinfo.getRemovePackageInfo(), subtype.REFRESH) : "Success";
				} else if (object.getCastype() == pt.fcastype) {
					if (status == pt.activestatus) {
						List<Integer> p_list = new ArrayList<>();
						subinfo.getPackageInfo().forEach(pi -> p_list.add(pi.getCasproductid()));
						if (!p_list.isEmpty()) {
							result = rc.F_CAS_PACKAGE_ADD(8, smartcard, intend_to, p_list,
									subinfo.getLastRechargedDate(), subinfo.getExpiryDate(), mso_id, pswd);
						}
					} else {
						result = "Success";
					}
				}
				subinfo.setExpiryDate(expiry_date);
				break;

			case 2:
				List<SmartcardPackage> pack_remove = smartcardpackageRepository.getallactivepackdetails(smartcard);
				result = gc.deactivation(smartcard, object.getBoxid(), pack_remove);
				if (status != pt.deactivestatus) {
					result = gc.activation(smartcard, object.getBoxid(), subinfo);
				}
				break;

			case 3:
				String ppid = c.getmaster(castype).getGroupId();
				String startdate = c.getcurrentdatetime();
				result = abv.EntitleUpdation(ppid, smartcard, startdate, subinfo.getExpiryDate(),
						subinfo.getExpiryDate(), subinfo.getPackageInfo());
				if (result.contains(is.pausedremarks)) {
					result = abv.smart_card_resuming(smartcard);
				}
//				result="Success";
				
				break;

			case 4:
				int cardno = Integer.parseInt(object.getBoxid());
				byte areacode = pt.areacode;

				if (status == pt.activestatus) {
					if (tc.Activation(cardno, areacode) == 0) {
						int res2 = tc.AddPackage(cardno, cas_product_id, expiry_date);
						result = (res2 == 0) ? "Success in Telecas" : "Failed in Telecas";
					} else {
						result = "Telecas Reactivation Failed";
					}
				} else if (status == pt.deactivestatus) {
					int[] productid = getAllProductIds(smartcard, castype, cas_product_id);
					if (tc.Deactivate(cardno, productid) == 0) {
						result = "Success in Telecas";
					} else {
						result = "Failed in Telecas";
					}
				}
				break;

			case 5: // kvcas
				result = kv.refresh_entitlement(Integer.parseInt(smartcard));
				break;

			case 6:
				result = handleCaseSix(sa, sm, smartcard);
				break;

			case 7: // ensurity cas
				int flag = pt.islog1;
				String operator_name = c.getoperatorname(sm.getOperatorid());
				ResponceObject response = ec.sendAuthorization(Integer.parseInt(smartcard), operator_name,
						subinfo.getPackageInfo(), expiry_date, flag);
				result = response.getResponce();
				break;

			case 9:// safeview cas

				String productList = "";
				smartcardRecharge smart_info = c.getSmartcardInfo(smartcard, useragent);

				int base = smart_info.getNewBase();
				if (base == 0) {
					productList = c.GetCardoldChannellist(smartcard);

				} else {
					productList = c.GetCardCurrentChannellist(smartcard, useragent);

				}

				System.out.println("product list " + productList);
				String[] pac = productList.split(",");
				List<Integer> plist = new ArrayList<>();
				for (String s : pac) {
					int value = Integer.parseInt(s);
					// Only add to plist if the value is not 0
					if (value != 0) {
						plist.add(value);
					}
				}
				result = svcas.Deactivation(smartcard, plist, castype, 2);// deactivation
				if (c.checkSmartcardExpiryStatus(smartcard)) {
					Thread.sleep(5000);

					if (result.equalsIgnoreCase("Success")) {
						System.out.println("if success -----------------------------");
						result = svcas.PurchaseOrDeactivation(smartcard, subinfo.getPackageInfo(), castype, 0);// deactivation

					}
				} else {
					result = result;
				}
//                result = sv.refreshSA(smartcard, castype);//activation
				break;

			default:
				result = "Not Available for this CAS";
			}
		} catch (Exception e) {
			result = "Failed: " + e.getMessage();
			System.err.println("Exception in CAS API refresh smartcard: " + e.getMessage());
		}
		return result;
	}

	// Helper method to get all product IDs
	private int[] getAllProductIds(String smartcard, int castype, int cas_product_id) {
		List<Integer> addonProductIds = c.getExistActiveaddonPackageIdlist(smartcard, castype);
		List<Integer> alacarteProductIds = c.getAlacarteActiveIdList(smartcard, castype);
		int[] productIds = new int[1 + addonProductIds.size() + alacarteProductIds.size()];
		productIds[0] = cas_product_id;
		for (int i = 0; i < addonProductIds.size(); i++) {
			productIds[i + 1] = addonProductIds.get(i);
		}
		for (int i = 0; i < alacarteProductIds.size(); i++) {
			productIds[i + 1 + addonProductIds.size()] = alacarteProductIds.get(i);
		}
		return productIds;
	}

	// Handling logic for case 6
	private String handleCaseSix(SubscriberAccounts sa, SubscriberMst sm, String smartcard) {
		String result = "";
		try {
			int subid = sa.getSubid();

			int group_id = Integer.parseInt(sm.getGroupid());
			if (group_id == 0) {
				result = ic.enableGroup(sm.getOperatorname());
				if (Integer.parseInt(result) != 0) {
					if (c.updateoperatorGroupId(result, sm.getOperatorid()) > 0) {
						sm = c.getSubscriberDetailsforInsertSmartcard(subid);

					}
				}
			}
			result = ic.enableRegion(sm.getAreaname(), String.valueOf(sm.getPincode()));
			if (result.equalsIgnoreCase("Success")) {

				result = ic.updateUser(sa.getCustomerid(), String.valueOf(sa.getSubid()), sm.getCustomername(),
						sm.getCustomernamelast(), smartcard, sm.getMobileno(), String.valueOf(sm.getPincode()),
						String.valueOf(sm.getGroupid()), is.isenable);
				if (result.equalsIgnoreCase("Success")) {
					result = "Success";
				} else {
					result = "Failed";
					
				}
			}
			int user_id = c.getcustomerid(smartcard);
			int transaction_id = c.getTransactionIdBySmartcard(smartcard);

			if (user_id > 0) {
				result = ic.Resend(is.targetlevel, user_id, transaction_id, pt.commandid6);
				if (result.equalsIgnoreCase("Failed")) {
//					result = "Failed";
					result = result;
				} else {
					result = "Success";
				}
			} else {
				result = "User ID not found";
			}
		} catch (Exception e) {
			System.out.println("Exception in casapi smartcard refresh handle cas six:" + e.getMessage());
		}
		return result;
	}

//	public String pinchange(String smartcard, String pinnumber, String intend_to, int castype, int subid, int type,
//			int retailerid, String role, String ip, String remarks) {
//
//		String result = "";
//		try {
//			SubscriberMst sm = c.getSubscriberMstDetailsbySubId(subid);
//
//			String ppid = pt.ppid;
//			// **********************************rcas******************************
//			if (castype == dc.rcas) {
//				result = rc.pinChange(castype, smartcard, intend_to, pinnumber, mso_id, pswd);
//			}
//			// **********************************gocas******************************
//			else if (castype == dc.gocas) {
//				result = gc.COMMAND_3(Integer.parseInt(smartcard));
//			}
//			// **********************************abvcas******************************
//			else if (castype == dc.abvcas) {
//				result = abv.smartcard_pinreset(smartcard, ppid, pinnumber);
//			}
//			// **********************************kvcas******************************
//			else if (castype == dc.kvcas) {
//				result = kv.rest_PIN(Integer.parseInt(smartcard));
//			} // **********************************other cas******************************
//
//			else {
//				result = "Not Available in Telecas";
//			}
//
//			if (result.contains("Success")) {
//				if (castype == dc.rcas) {
//
//					int is_log = pt.islog0;
//					int package_id = c.getexistingpackage_id(smartcard);
//					String expiry_date = c.getexistingPackageExpiryDate(smartcard);
//
//					Thread.sleep(500);
//					int cas_product_id = c.getcasproductid(package_id, castype);
//					int lcoid = sm.getOperatorid();
//
//					result = rc.activation1(castype, smartcard, intend_to, cas_product_id, expiry_date, is_log, lcoid,
//							mso_id, pswd);
//
//					SubscriberInfo subinfo = packobj.getSubscriberInfo(smartcard, role, retailerid, type, ip, remarks);
//					result = rc.VCSubscription(mso_id, pswd, subinfo, subinfo.getPackageInfo(),
//							subinfo.getRemovePackageInfo(), subtype.REFRESH);
//				}
//				c.pinchange_update(smartcard, pinnumber);
//			}
//
//		} catch (Exception e) {
//			result = "Failed:" + e.getMessage();
//			System.out.print("Exception in pin change:" + e.getMessage());
//		}
//
//		return result;
//	}

	public String pinchange(String smartcard, String pinnumber, String intend_to, int castype, int subid, int type,
			int retailerid, String role, String ip, String remarks) {
		String result = "";
		try {
			SubscriberMst sm = c.getSubscriberMstDetailsbySubId(subid);
			if (sm == null) {
				return "Subscriber not found.";
			}

			String ppid = pt.ppid;

// **********************************rcas******************************
			if (castype == dc.rcas) {
				result = rc.pinChange(castype, smartcard, intend_to, pinnumber, mso_id, pswd);
			}
// **********************************gocas******************************
			else if (castype == dc.gocas) {
				try {
					result = gc.COMMAND_3(Integer.parseInt(smartcard));
				} catch (NumberFormatException e) {
					return "Invalid smartcard format.";
				}
			}
// **********************************abvcas******************************
			else if (castype == dc.abvcas) {
				result = abv.smartcard_pinreset(smartcard, ppid, pinnumber);
			}
// **********************************kvcas******************************
			else if (castype == dc.kvcas) {
				result = kv.rest_PIN(Integer.parseInt(smartcard));
			}
// **********************************other cas******************************
			else {
				result = "Not Available in Telecas";
			}

			if (result.contains("Success")) {
				if (castype == dc.rcas) {
					int is_log = pt.islog0;
					int package_id = c.getexistingpackage_id(smartcard);
					String expiry_date = c.getexistingPackageExpiryDate(smartcard);

					// Instead of Thread.sleep, consider asynchronous processing
					Thread.sleep(500);

					int cas_product_id = c.getcasproductid(package_id, castype);
					int lcoid = sm.getOperatorid();

					result = rc.activation1(castype, smartcard, intend_to, cas_product_id, expiry_date, is_log, lcoid,
							mso_id, pswd);

					SubscriberInfo subinfo = packobj.getSubscriberInfo(smartcard, role, retailerid, type, ip, remarks);
					result = rc.VCSubscription(mso_id, pswd, subinfo, subinfo.getPackageInfo(),
							subinfo.getRemovePackageInfo(), subtype.REFRESH);
				}
				c.pinchange_update(smartcard, pinnumber);
			}

		} catch (Exception e) {
			result = "Failed: " + e.getMessage();
			System.err.println("Exception in pin change: " + e.getMessage());
		}

		return result;
	}

//	public String pvrupdate(String smartcard, boolean pvrsupport, String role, int retailerid, int type, String ip,
//			String remarks) {
//
//		String result = "";
//		try {
//			SubscriberAccounts sa = c.getSubAccountsDetailsBySmartcard(smartcard);
//			int castype = sa.getCastype();
//
//			// **********************************rcas*************************
//			if (castype == dc.rcas) {
//				System.out.println("pvr status:" + pvrsupport);
//
//				result = rc.SendPVR(castype, smartcard, pvrsupport, mso_id, pswd);
//
//			}
//			// **********************************gcas*************************
//			else if (castype == dc.gocas) {
//
//				String boxid = sa.getBoxid();
//				SmartcardPackage sp = c.getSmartcardPackage(smartcard);
//
//				PackageMaster pm = c.getPackageMasterByBase(sp.getPackageid());
//
//				Packages p = c.getPacakgesByOrderId(pm.getReferenceid());
//
//				String channellist = p.getChannellist();
//				String[] chanid = {};
//				if (channellist != null) {
//					chanid = channellist.split(",");
//				}
//				int service_id = Integer.parseInt(chanid[0]);
//				int box_id = Integer.parseInt(boxid, 16);
//				result = gc.COMMAND_38(box_id, service_id, sp.getExpirydate());
//			} // **********************************kvcas*************************
//			else if (castype == dc.kvcas) {
//
//				result = kv.pvr_control(Integer.parseInt(smartcard));
//			}
//			// **********************************other cas*************************
//			else {
//				System.out.println("result :" + result);
//				result = "This CAS Not available";
//			}
//			if (result.contains("Success")) {
//
//				c.PVR_insert_update(smartcard, pvrsupport);
//
//				if (castype == dc.rcas) {
//
//					SubscriberInfo subinfo = packobj.getSubscriberInfo(smartcard, role, retailerid, type, ip, remarks);
//
//					result = rc.VCSubscription(mso_id, pswd, subinfo, subinfo.getPackageInfo(),
//							subinfo.getRemovePackageInfo(), subtype.REFRESH);
//
//				}
//			}
//
//		} catch (Exception e) {
//			result += "Failed:" + e.getMessage();
//			System.out.print("Exception in pvr update:" + e.getMessage());
//		}
//
//		return result;
//	}

	public String pvrupdate(String smartcard, boolean pvrsupport, String role, int retailerid, int type, String ip,
			String remarks) {
		String result = "";
		try {
			SubscriberAccounts sa = c.getSubAccountsDetailsBySmartcard(smartcard);
			if (sa == null) {
				return "Subscriber account not found.";
			}

			int castype = sa.getCastype();
			System.out.println("pvr status:" + pvrsupport);

			if (castype == dc.rcas) {
				result = rc.SendPVR(castype, smartcard, pvrsupport, mso_id, pswd);
			} else if (castype == dc.gocas) {
				String boxid = sa.getBoxid();
				SmartcardPackage sp = c.getSmartcardPackage(smartcard);
				if (sp == null) {
					return "Smartcard package not found.";
				}

				PackageMaster pm = c.getPackageMasterByBase(sp.getPackageid());
				Packages p = c.getPacakgesByOrderId(pm.getReferenceid());
				String channellist = p.getChannellist();
				String[] chanid = (channellist != null) ? channellist.split(",") : new String[0];

				int service_id = (chanid.length > 0) ? Integer.parseInt(chanid[0]) : 0;
				int box_id = Integer.parseInt(boxid, is.boxidlength);
				result = gc.COMMAND_38(box_id, service_id, sp.getExpirydate());
			} else if (castype == dc.kvcas) {
				result = kv.pvr_control(Integer.parseInt(smartcard));
			} else {
				result = "This CAS Not available";
			}

			if (result.contains("Success")) {
				c.PVR_insert_update(smartcard, pvrsupport);
				if (castype == dc.rcas) {
					SubscriberInfo subinfo = packobj.getSubscriberInfo(smartcard, role, retailerid, type, ip, remarks);
					result = rc.VCSubscription(mso_id, pswd, subinfo, subinfo.getPackageInfo(),
							subinfo.getRemovePackageInfo(), subtype.REFRESH);
				}
			}

		} catch (Exception e) {
			result += "Failed: " + e.getMessage();
			System.err.println("Exception in pvr update: " + e.getMessage());
		}

		return result;
	}

	public String change_Box_to_lco(String smartcard, String box_id, String role, int retailerid, int type, String ip,
			String remarks) throws ClassNotFoundException {

		String result = "failed";

		SubscriberInfo subinfo = packobj.getSubscriberInfo(smartcard, role, retailerid, type, ip, remarks);

		List<PackageInformation> pack_info = subinfo.getPackageInfo();
		List<PackageInformation> pack_info1 = subinfo.getRemovePackageInfo();
		SmartcardAllocation object = c.getSmartcardAllocationBySmartcard(smartcard);
		SubscriberMst obj = c.getSubscriberMstDetailsbySubId(object.getSubid());
		System.out.println("smartcard --" + smartcard + "box id --" + box_id + " old box id  " + object.getBoxid());
		try {
			int castype = object.getCastype();

			if (castype == dc.abvcas) {
				String startdate = Dateformat.getcurrentdatetime();
				String ppid = c.getmaster(castype).getGroupId();

				result = abv.remove_all_product(smartcard);
				System.out.println("REMOVE ALL RESPONSE: " + result);
				if (result.contains("paused")) {
					result = abv.smart_card_resuming(smartcard);
					System.out.println("RESUMING RESPONSE: " + result);
					result = abv.remove_all_product(smartcard);
					System.out.println("REMOVE ALL RESPONSE: " + result);
				}

				System.out.println("startdate: " + startdate + " ppid: " + ppid);

				if (result.contains("Success")) {
					result = abv.smart_card_unbinding(smartcard, ppid);
					System.out.println("UNBINDING RESPONSE: " + result);
					if (result.contains("Success")) {
						result = abv.smart_card_binding(smartcard, box_id, ppid);
						System.out.println("BINDING RESPONSE: " + result);
						if (result.contains("paused")) {
							result = abv.smart_card_resuming(smartcard);
							System.out.println("RESUMING RESPONSE: " + result);
							result = abv.smart_card_binding(smartcard, box_id, ppid);
							System.out.println("BINDING RESPONSE: " + result);
						}

						if (result.contains("deleted") || result.contains("This card is not exit")) {

							int cardtype = pt.abvastype;
							result = abv.smart_card_adding(smartcard, box_id, obj.getCustomername(), obj.getMobileno(),
									obj.getMobileno(), obj.getAddress(), obj.getInstalladdress(), obj.getEmail(),
									cardtype, obj.getAddressproof());
							System.out.println("SMART ADDING RESPONSE: " + result);
							result = abv.smart_card_areaChange(smartcard, 605001, ppid);
							System.out.println("SMART AREA CHANGE RESPONSE: " + result);
							if (c.checkSmartcardExpiryStatus(smartcard)) {
								result = abv.EntitleUpdation(ppid, smartcard, startdate, subinfo.getExpiryDate(),
										subinfo.getExpiryDate(), subinfo.getPackageInfo());
								System.out.println("ENTITLEMENT UPDATE RESPONSE: " + result);
							}
						} else {
							result = abv.smart_card_areaChange(smartcard, 605001, ppid);
							System.out.println("SMART AREA CHANGE RESPONSE: " + result);
							if (c.checkSmartcardExpiryStatus(smartcard)) {
								result = abv.EntitleUpdation(ppid, smartcard, startdate, subinfo.getExpiryDate(),
										subinfo.getExpiryDate(), subinfo.getPackageInfo());
								System.out.println("ENTITLEMENT UPDATE RESPONSE: " + result);
							}
						}
					}
				}
				
				
				
			} else if (castype == dc.ensurity) {

				String ppid = c.getmaster(castype).getGroupId();// for default value program provider id for saitv

				String startdate = Dateformat.getcurrentdatetime();

				for (PackageInformation pi : pack_info) {
					result = abv.EntitleCancel(ppid, smartcard, startdate, startdate, pi.getCasproductid());
					if (result.contains("paused")) {
						result = abv.smart_card_resuming(smartcard);
						result = abv.EntitleCancel(ppid, smartcard, startdate, startdate, pi.getCasproductid());
					}

				}

				for (PackageInformation pi : pack_info1) {
					result = abv.EntitleCancel(ppid, smartcard, startdate, startdate, pi.getCasproductid());
					if (result.contains("paused")) {
						result = abv.smart_card_resuming(smartcard);
						result = abv.EntitleCancel(ppid, smartcard, startdate, startdate, pi.getCasproductid());
					}
				}
				System.out.println("smartcard change ===" + smartcard);
				int smart_card = Integer.parseInt(smartcard);

				if (box_id.length() == 16) {
					//
					System.out.println(smart_card + "," + 1 + "," + box_id + "," + obj.getOperatorname());
					ResponceObject responce = ec.pairUnpair(smart_card, 0, box_id, obj.getOperatorname());
					result = responce.getResponce();
					System.out.println("pairUnpair: " + result);
					System.out.println(smart_card + "," + obj.getOperatorid() + "," + obj.getStreetid() + ","
							+ obj.getAreaid() + "," + obj.getOperatorid() + ",1,1," + box_id + "," + obj.getId() + ","
							+ obj.getOperatorname());
					responce = ec.sendUpdateCardInformation(smart_card, obj.getOperatorid(), obj.getStreetid(),
							obj.getAreaid(), obj.getOperatorid(), 1, 1, box_id, obj.getId(), obj.getOperatorname());

					result = responce.getResponce();
					System.out.println("sendUpdateCardInformation: " + result);

					if (result.equalsIgnoreCase("Success")) {
						System.out.println(smart_card + "," + 1 + "," + box_id + "," + obj.getOperatorname());
						responce = ec.pairUnpair(smart_card, 1, box_id, obj.getOperatorname());
						result = responce.getResponce();
						System.out.println("pairUnpair: " + result);
					}

				} else {
					result = "Box length should be 16";
					System.out.println("Not available this cas in sms");
				}
			} else {
				result = "This operation Not available for this castype";
			}
			if (result.contains("Success")) {
				c.insert_box_update_history(object.getBoxid(), box_id, smartcard);
				smartcardallocationRepository.ReplaceBoxId(box_id, smartcard, object.getBoxid());
				subscriberaccountsRepository.ReplaceBoxId(box_id, smartcard, object.getBoxid());

			}
		} catch (Exception e) {
			result = "Failed :" + e.getMessage();
			System.out.print("Exception in change box to lco" + e.getMessage());
		}
		return result;
	}

	private String Suspend(String smartcard, SubscriberInfo subinfo, int castype, SmartcardAllocation object,
			boolean islog) {
		String result = "";
		try {
//			String currentdatetime = Dateformat.getCurrentDatetime();
			SubscriberAccounts sa = c.getSubAccountsDetailsBySmartcard(smartcard);
			SubscriberMst sub = c.getSubscriberMstDetailsbySubId(sa.getSubid());
			System.out.println("packageinfo:****" + subinfo.getPackageInfo());
			switch (castype) {
			case 1: // rcas
				if(isiptv) {
					result=rdrmapi.Suspend(smartcard,subinfo.getExpiryDate());
					}else {	
				if (object.getCastype() == pt.rcastype) {
					if (islog) {
						result = rc.VCSubscription(mso_id, pswd, subinfo, subinfo.getPackageInfo(),
								subinfo.getRemovePackageInfo(), subtype.SUSPEND);
					} else {
						result = rc.VCSubscription(mso_id, pswd, subinfo, subinfo.getPackageInfo(),
								subinfo.getRemovePackageInfo(), subtype.RESUSPEND);
					}
				} else if (object.getCastype() == 8) {
					List<Integer> p_list = new ArrayList<>();
					if (!subinfo.getPackageInfo().isEmpty()) {
						subinfo.getPackageInfo().forEach((pi) -> {
							if (pi.getProducttype() == pt.basetype) {
								p_list.add(pi.getCasproductid());
							}
						});
						result = rc.F_CAS_PACKAGE_ADD(pt.fcastype, smartcard, "cardonly", p_list,
								subinfo.getLastRechargedDate(), subinfo.getExpiryDate(), mso_id, pswd);
					}
				}
					}
				break;
			case 2: // gocas
				List<SmartcardPackage> pack_remove1 = new ArrayList<>();
				pack_remove1 = c.getallactiveBasepackdetailsforabv(smartcard, castype);
				result = gc.deactivation(smartcard, object.getBoxid(), pack_remove1);
				break;
			case 3: // abv cas
				result = abv.smart_card_suspending(smartcard);
//				result="Success";
				
				break;
			case 4:// telecas
				int cardno = Integer.parseInt(object.getBoxid());

				int[] proid = new int[subinfo.getPackageInfo().size()];
				int j = 0;
				if (subinfo.getPackageInfo().size() > 0) {
					for (PackageInformation s : subinfo.getPackageInfo()) {
						proid[j] = s.getCasproductid();
						j++;
					}

				}
				int res = tc.Deactivate(cardno, proid);

				if (res == 0) {
					result = "Success";
				} else {
					result = "Failed in Telecas ";
				}
				break;

			case 5: // KVCAS

				result = kv.suspend_entitlement(Integer.parseInt(smartcard));
				break;
			case 6:// ICAS
				result = ic.SuspendResume(1, smartcard, 0, 1);
				break;
			case 7: // ensurity cas
				String operator_name = c.getoperatorname(sub.getOperatorid());

				ResponceObject responce = ec.sendAuthorizationCancel(Integer.parseInt(smartcard), operator_name,
						subinfo.getPackageInfo(), subinfo.getExpiryDate());
				result = responce.getResponce();
				break;
			default:
				result = "Not Avilable for this CAS";
				break;
			}

			if (islog) {
				if (result.contains("Success")) {
					result = "Success";
				}
			}
		} catch (Exception e) {
			System.out.println("suspend cas api " + e.getMessage());
		}
		return result;
	}

	private String Resume(String smartcard, SubscriberInfo subinfo, int castype, SmartcardAllocation object) {
		String result = "";
		try {
			System.out.println("castype:" + castype);
			SubscriberAccounts sub = c.getSubAccountsDetailsBySmartcard(smartcard);
			switch (castype) {
			case 1: // rcas
				if(isiptv) {
					result=rdrmapi.Resume(smartcard,subinfo.getExpiryDate());
					if(result.contains("Success")) {
						result=rdrmapi.updatePackageToVC(subinfo.getNewProductList(),smartcard,subinfo.getExpiryDate());

					}
					}else {
				if (object.getCastype() == 1) {
					result = rc.VCSubscription(mso_id, pswd, subinfo, subinfo.getPackageInfo(),
							subinfo.getRemovePackageInfo(), subtype.RESUME);
					if (result.contains("error")) {
						rc.VCSubscription(mso_id, pswd, subinfo, subinfo.getPackageInfo(),
								subinfo.getRemovePackageInfo(), subtype.SUSPEND);
						result = rc.VCSubscription(mso_id, pswd, subinfo, subinfo.getPackageInfo(),
								subinfo.getRemovePackageInfo(), subtype.RESUME);
					}
				} else if (object.getCastype() == 8) {
					List<Integer> p_list = new ArrayList<>();
					if (!subinfo.getPackageInfo().isEmpty()) {
						subinfo.getPackageInfo().forEach((pi) -> {
							p_list.add(pi.getCasproductid());
						});
						result = rc.F_CAS_PACKAGE_ADD(8, smartcard, "cardonly", p_list, subinfo.getLastRechargedDate(),
								subinfo.getExpiryDate(), mso_id, pswd);
					}
				}
					}
				break;
			case 2: // gocas
//				result = gc.activation(smartcard, object.getBoxid(), subinfo);
				result="Success";
				break;
			case 3: // abv cas
				result = abv.smart_card_resuming(smartcard);

				if (result.contains("use")) {
					result = "Success";
				}
				break;
			case 4:// telecas
				int cardno = Integer.parseInt(object.getBoxid());
				int res = tc.addEntitlement6_0(cardno, subinfo.getPackageInfo(), subinfo.getExpiryDate());
				if (res == 0) {
					result = "Success";
				} else {
					result = "Failed in Telecas";
				}
				break;

			case 5: // KVCAS
				result = kv.resume_entitlement(Integer.parseInt(smartcard));
				break;
			case 6: // ICAS
				result = ic.SuspendResume(1, smartcard, 0, 2);
				break;
			case 7: // ensurity cas
				int flag = 1;
				String operator_name = c.getSubscriberDetailsforInsertSmartcard(sub.getSubid()).getOperatorname();

				ResponceObject responce = ec.sendAuthorization(Integer.parseInt(smartcard), operator_name,
						subinfo.getPackageInfo(), subinfo.getExpiryDate(), flag);
				result = responce.getResponce();
				break;
			default:
				result = "Not Avilable for this CAS";
				break;

			}

			if (result.contains("Success")) {
				result = "Success";
			}
		} catch (Exception e) {
			System.out.println("Exception in suspend cas api" + e.getMessage());
		}
		return result;
	}

	public String Smartcard_Resume(String smartcard, String role, int useragent, String user_agent_remarks,
			int retailerid, int type, String ip) {
		String result = "";
		try {

			SubscriberInfo subinfo = packobj.getSubscriberInfo(smartcard, role, retailerid, type, ip,
					user_agent_remarks);

			int status = 0;
			if (useragent == 9) {
				status = 0;
			} else {
				status = c.getBulkStatus(subinfo.getOpId());
			}
			if (status == 1) {
				result = "Contact Your MSO";

			} else {
				SmartcardAllocation object = smartcardallocationRepository
						.findSmartcardAllocationBySmartcard(smartcard);
				int castype = subinfo.getCasType();
				result = Resume(smartcard, subinfo, castype, object);

				if (result.contains("Success")) {
					c.smartcardRechargeInsert(subinfo, useragent, user_agent_remarks, is.resumeremarks);
					if (!subinfo.getPackageInfo().isEmpty()) {
						for (PackageInformation sp : subinfo.getPackageInfo()) {
							switch (sp.getProducttype()) {
							case 1:
								baselog(smartcard, sp.getPackageid(), subinfo.getExpiryDate(), object.getCastype(),
										is.resumeremarks, "0");
								break;
							case 2:
								addonlog(smartcard, subinfo.getExpiryDate(), sp.getPackageid(), object.getCastype());
								break;
							case 3:
								alacartelog(smartcard, subinfo.getExpiryDate(), sp.getReferenceid(),
										object.getCastype());
								break;
							default:
								break;
							}
						}
					}

					c.update_subscriber_accounts_Resume(subinfo);
					c.UpdateResumeLog(subinfo);

				}
			}
		} catch (Exception e) {
			result += e.getMessage();
			System.out.println("CAS_API.Smartcard_Resume Exception:" + e.getMessage());
		}
		return result;
	}

	public String Suspend(String smartcard, String role, int useragent, String userAgentRemarks, int retailerid,
			String ip, boolean islog, int type) {
		String result = "";
		try {
			int castype = subscriberaccountsRepository.findBySmartcard(smartcard).getCastype();
			SmartcardAllocation object = smartcardallocationRepository.findSmartcardAllocationBySmartcard(smartcard);
			SubscriberInfo subinfo = packobj.getSubscriberInfo(smartcard, role, retailerid, type, ip, userAgentRemarks);
			result = Suspend(smartcard, subinfo, castype, object, islog);
			if (result.contains("Success")) {
				c.smartcardRechargeInsert(subinfo, useragent, userAgentRemarks, is.suspendremarks);

				if (!subinfo.getRemovePackageInfo().isEmpty()) {

					for (PackageInformation sp : subinfo.getRemovePackageInfo()) {
						String currentdatetime = Dateformat.getCurrentDatetime();
						switch (sp.getProducttype()) {
						case 1:
							baselog(smartcard, sp.getPackageid(), currentdatetime, object.getCastype(),
									is.suspendremarks, "0");
							break;
						case 2:
							addonlog(smartcard, currentdatetime, sp.getPackageid(), object.getCastype());
							break;
						case 3:
							alacartelog(smartcard, currentdatetime, sp.getReferenceid(), object.getCastype());
							break;
						default:
							break;
						}
					}
				}
				if (!subinfo.getPackageInfo().isEmpty()) {
					for (PackageInformation sp : subinfo.getPackageInfo()) {
						switch (sp.getProducttype()) {
						case 1:
							baselog(smartcard, sp.getPackageid(), subinfo.getExpiryDate(), object.getCastype(),
									is.suspendremarks, "0");
							break;
						case 2:
							addonlog(smartcard, subinfo.getExpiryDate(), sp.getPackageid(), object.getCastype());
							break;
						case 3:
							alacartelog(smartcard, subinfo.getExpiryDate(), sp.getReferenceid(), object.getCastype());
							break;
						default:
							break;
						}
					}
				}
				c.update_subscriber_accounts_suspend(subinfo);

				c.InsertsmartcardSuspend(subinfo, object.getCastype());

			}
		}

		catch (Exception e) {
			System.out.println("Exception in cas api suspend:" + e.getMessage());
		}

		return result;
	}

	public String SmartcardReactivation(String smartcard, String role, int retailerid, int type, String ip,
			String remarks) { // dummy reactivation
		String result = "";
		String transaction_id = "0";

		try {

			SubscriberAccounts sub = c.getSubAccountsDetailsBySmartcard(smartcard);
			SubscriberInfo subinfo = packobj.getSubscriberInfo(smartcard, role, retailerid, type, ip, remarks);
			SubscriberMst obj = c.getSubscriberMstDetailsbySubId(sub.getSubid());
			int castype = subinfo.getCasType();
			int package_id = c.getexistingpackage_id(smartcard);
			int cas_product_id = c.getcasproductid(package_id, castype);
			String expiry_date = c.getExpiryDatePackage(smartcard, package_id);

			SmartcardAllocation object = c.getSmartcardAllocationBySmartcard(smartcard);
			if (castype == dc.rcas) {
				int is_log = 0;
				int lco_id = subscriberaccountsRepository.getOperatoridBySmartcard(smartcard);

				result = rc.activation1(castype, smartcard, subinfo.getIntendTo(), cas_product_id,
						subinfo.getExpiryDate(), is_log, lco_id, mso_id, pswd);
				Thread.sleep(1000);
				if (object.getCastype() == 1) {
					result = rc.VCSubscription(mso_id, pswd, subinfo, subinfo.getPackageInfo(),
							subinfo.getRemovePackageInfo(), subtype.REFRESH);
				} else if (object.getCastype() == 8) {
					List<Integer> p_list = new ArrayList<>();
					if (!subinfo.getPackageInfo().isEmpty()) {
						subinfo.getPackageInfo().forEach((pi) -> {
							p_list.add(pi.getCasproductid());
						});
						result = rc.F_CAS_PACKAGE_ADD(8, smartcard, "cardonly", p_list, subinfo.getLastRechargedDate(),
								subinfo.getExpiryDate(), mso_id, pswd);
					}
				}
			} else if (castype == dc.gocas) {

				List<SmartcardPackage> pack_remove = new ArrayList<>();
				pack_remove = c.getallProduct_details(smartcard, castype);

				int status = c.getStatusBySmartcard(smartcard);

				if (status == 2) {
					result = gc.deactivation(smartcard, object.getBoxid(), pack_remove);

				} else {
					result = gc.deactivation(smartcard, object.getBoxid(), pack_remove);
					result = gc.activation(smartcard, object.getBoxid(), subinfo);
				}
			} else if (castype == dc.abvcas) { // no need

				String startdate = Dateformat.getcurrentdatetime();
				String ppid = c.getmaster(castype).getGroupId();

				result = abv.remove_all_product(smartcard);
				System.out.println("REMOVE ALL RESPONSE: " + result);
				if (result.contains("paused")) {
					result = abv.smart_card_resuming(smartcard);
					System.out.println("RESUMING RESPONSE: " + result);
					result = abv.remove_all_product(smartcard);
					System.out.println("REMOVE ALL RESPONSE: " + result);
				}

			
				if (result.contains("Success")) {
					result = abv.smart_card_unbinding(smartcard, ppid);
					System.out.println("UNBINDING RESPONSE: " + result);
					if (result.contains("Success")) {
						result = abv.smart_card_binding(smartcard, object.getBoxid(), ppid);
						System.out.println("BINDING RESPONSE: " + result);
						if (result.contains("paused")) {
							result = abv.smart_card_resuming(smartcard);
							System.out.println("RESUMING RESPONSE: " + result);
							result = abv.smart_card_binding(smartcard, object.getBoxid(), ppid);
							System.out.println("BINDING RESPONSE: " + result);
						}

						if (result.contains("deleted") || result.contains("This card is not exit")) {

							int cardtype = pt.abvastype;
							result = abv.smart_card_adding(smartcard, object.getBoxid(), obj.getCustomername(),
									obj.getMobileno(), obj.getMobileno(), obj.getAddress(), obj.getInstalladdress(),
									obj.getEmail(), cardtype, obj.getAddressproof());
							System.out.println("SMART ADDING RESPONSE: " + result);
							result = abv.smart_card_areaChange(smartcard, 605001, ppid);
							System.out.println("SMART AREA CHANGE RESPONSE: " + result);
							if (c.checkSmartcardExpiryStatus(smartcard)) {
								result = abv.EntitleUpdation(ppid, smartcard, startdate, subinfo.getExpiryDate(),
										subinfo.getExpiryDate(), subinfo.getPackageInfo());
								System.out.println("ENTITLEMENT UPDATE RESPONSE: " + result);
							}
						} else {
							result = abv.smart_card_areaChange(smartcard, 605001, ppid);
							System.out.println("SMART AREA CHANGE RESPONSE: " + result);
							if (c.checkSmartcardExpiryStatus(smartcard)) {
								result = abv.EntitleUpdation(ppid, smartcard, startdate, subinfo.getExpiryDate(),
										subinfo.getExpiryDate(), subinfo.getPackageInfo());
								System.out.println("ENTITLEMENT UPDATE RESPONSE: " + result);
							}
						}
					}
				}
//				result="Success";
				
				

			} else if (castype == dc.telecas) {

				int cardno = Integer.parseInt(object.getBoxid());
				byte areacode = 1;
				int responce = tc.Activation(cardno, areacode);
				if (responce == 0) {
					result = "Success";

				}

			} else if (castype == dc.kvcas) {

				result = kv.refresh_entitlement(Integer.parseInt(smartcard));

			} else if (dc.icas == castype) {///

				int customer_id = c.getcustomerid(smartcard);

				result = ic.Disable(1, customer_id, smartcard, 0);// only indian digital network

				String b_id = object.getBoxid();

				String enableSTBActivation = ic.enableSTBActivation(smartcard, b_id);
//	                System.out.println("enableSTBActivation: " + enableSTBActivation);

				if (enableSTBActivation.equalsIgnoreCase("Success")) {

					for (PackageInformation pi : subinfo.getPackageInfo()) {
						switch (pi.getProducttype()) {

						case 1:

							result = ic.Disable(1, pi.getCasproductid(), smartcard, 6);
							if (result.equals("Success")) {

								transaction_id = ic.enablePackageSubscription(String.valueOf(customer_id),
										String.valueOf(pi.getCasproductid()), subinfo.getExpiryDate());
								System.out.println("Icastransaction_id: " + transaction_id);
								if (!transaction_id.equalsIgnoreCase("Failed")) {
									result = "Success";
								} else {
									result = transaction_id;
									transaction_id = "0";
//									result = "Failed";
									
								}
							}
							break;

						case 2:

							result = ic.Disable(1, pi.getCasproductid(), smartcard, 6);
							if (result.equals("Success")) {

								result = ic.enablePackageSubscription(String.valueOf(customer_id),
										String.valueOf(pi.getCasproductid()), subinfo.getExpiryDate());
								if (!result.equalsIgnoreCase("Failed")) {
									result = "Success";
								} else {
//									result = "Failed";
									result = result;
								}
							}
							break;

						case 3:
							result = ic.Disable(1, pi.getCasproductid(), smartcard, 10);
							if (result.equals("Success")) {
								result = ic.enableProductSubscription(String.valueOf(customer_id),
										String.valueOf(pi.getCasproductid()), subinfo.getExpiryDate());
							}
							break;
						}
					}
				}
			} else if (dc.ensurity == castype) {// ensurity cas
				int flag = 1;
				String operator_name = obj.getOperatorname();
				ResponceObject response = ec.sendAuthorization(Integer.parseInt(smartcard), operator_name,
						subinfo.getPackageInfo(), expiry_date, flag);
				result = response.getResponce();

			} else {
				result = " Not Available for this CAS";
			}

		} catch (Exception e) {
			result = "Failed:" + e.getMessage();
			System.out.print("Exception in cas api reactivation" + e.getMessage());
		}

		return result;
	}

	public String smartcardUnpair(String smartcard, String box_id) throws ClassNotFoundException {
		// this method smartcard unpair
		String result = "failed";

		SmartcardAllocation object = c.getSmartcardAllocationByBoxid(box_id);
		SubscriberMst subscriber = c.getSubscriberMstDetailsbySubId(object.getSubid());
		try {
			int castype = object.getCastype();
			if (castype == dc.abvcas) {
				String startdate = Dateformat.getCurrentDatetime();

				String ppid = c.getmaster(castype).getGroupId();

				result = abv.smart_card_unbinding(smartcard, ppid);
//				result = "Success";
				System.out.println("UNBINDING RESPONSE: " + result);

			} else if (castype == dc.ensurity) {

				String ppid = c.getmaster(castype).getGroupId();
				// for default value program provider id for saitv

				String startdate = c.getcurrentdatetime();

				System.out.println("smartcard change ===" + smartcard);
				int smart_card = Integer.parseInt(smartcard);

				if (box_id.length() == 16) {

//	                       
					System.out.println(smart_card + "," + 1 + "," + box_id + "," + subscriber.getOperatorname());
					ResponceObject responce = ec.pairUnpair(smart_card, 0, box_id, subscriber.getOperatorname());
					result = responce.getResponce();
//	                    result = "Success";
					System.out.println("pairUnpair: " + result);
					System.out.println(smart_card + "," + subscriber.getOperatorid() + "," + subscriber.getStreetid()
							+ "," + subscriber.getAreaid() + "," + subscriber.getOperatorid() + ",1,1," + box_id + ","
							+ subscriber.getId() + "," + subscriber.getOperatorname());

				} else {
					result = "Box length should be 16";
					System.out.println("Not available this cas in sms");
				}
			} else if (castype == dc.gocas) {
				result = gc.COMMAND_36_DEPAIR(Integer.parseInt(smartcard), Integer.parseInt(box_id, 16));
				System.out.println("COMMAND_36_DEPAIR: " + result);

			} else if (castype == dc.icas) {
				result = "Smartcard Unpair not available in ICAS";

			} else if (castype == dc.rcas) {
				result = "Smartcard Unpair not available in RCAS";

			}

			if (result.contains("Success")) {
				System.out.println("insert start smartcard_update_history");

				c.InsertSmartcardPairHistory(smartcard, subscriber.getId(), pt.unpairsmartcard, is.true_isactive);
				System.out.println("############");

				c.InsertSmartcardUpdateHisotry(smartcard, smartcard, box_id, subscriber.getId());

				System.out.println("!!!!!!!!!!!!!!!!!!!!!!11111");
				c.UpdateUnpairSmartcardAllocation(smartcard, box_id);

				System.out.println("@@@@@@@@@@@@@@@@@222");
				c.UpdateUnpairSmartcardSubscriberAccounts(smartcard, box_id);

				System.out.println("$$$$$$$$$$$$$$$$$$$$");

			}
		} catch (Exception e) {
			result = "Failed :" + e.getMessage();
			System.out.print("Exception in cas api unpair box is" + e.getMessage());
		}
		return result;
	}

	public String BoxIdUnpair(String smartcard, String box_id) throws ClassNotFoundException {
		// this method is box_id unpair
		String result = "failed";
		SmartcardAllocation object = c.getSmartcardAllocationBySmartcard(smartcard);
		SubscriberMst subscriber = c.getSubscriberMstDetailsbySubId(object.getSubid());

		System.out.println("smartcard --" + smartcard + "box id --" + box_id + " old box id  " + object.getBoxid());

		try {
			int castype = object.getCastype();

			if (castype == dc.abvcas) {
				String startdate = Dateformat.getCurrentDatetime();

				String ppid = c.getmaster(castype).getGroupId();

				result = abv.smart_card_unbinding(smartcard, ppid);
//				result = "Success";
				System.out.println("UNBINDING RESPONSE: " + result);

			} else if (castype == dc.ensurity) {

				String ppid = c.getmaster(castype).getGroupId();
				// for default value program provider id for saitv

				String startdate = Dateformat.getCurrentDatetime();

				System.out.println("smartcard change ===" + smartcard);
				int smart_card = Integer.parseInt(smartcard);

				if (box_id.length() == 16) {

					System.out.println(smart_card + "," + 1 + "," + box_id + "," + subscriber.getOperatorname());
					ResponceObject responce = ec.pairUnpair(smart_card, 0, box_id, subscriber.getOperatorname());
					result = responce.getResponce();// modified
//	                    result = "Success";
					System.out.println("pairUnpair: " + result);
					System.out.println(smart_card + "," + subscriber.getOperatorid() + "," + subscriber.getStreetid()
							+ "," + subscriber.getAreaid() + "," + subscriber.getOperatorid() + ",1,1," + box_id + ","
							+ subscriber.getId() + "," + subscriber.getOperatorname());

				} else {
					result = "Box length should be 16";
					System.out.println("Not available this cas in sms");
				}
			} else if (castype == dc.gocas) {
				result = gc.COMMAND_36_DEPAIR(Integer.parseInt(smartcard), Integer.parseInt(box_id, 16));
				System.out.println("COMMAND_36_DEPAIR: " + result);

			} else if (castype == dc.icas) {
				result = "UnPair boxID not available in ICAS";

			} else if (castype == dc.rcas) {
				result = "UnPair boxID not available in RCAS";

			}
			if (result.contains("Success")) {

				c.InsertSmartcardPairHistory(box_id, subscriber.getId(), pt.unpairboxid, is.true_isactive);
				System.out.println("####!@#");
				c.insert_box_update_history(box_id, box_id, smartcard);

				c.UpdateUnpairBoxidAllocation(smartcard, box_id);
				c.UpdateUnpairBoxidSubscriberAccounts(smartcard, box_id);

			}
		} catch (Exception e) {
			result = "Failed :" + e.getMessage();
			System.out.print("Exception in cas api unpair boxid:" + e.getMessage());
		}
		return result;
	}

	public String smartcardPair(String smartcard, String box_id, String role, int retailerid, int type, String ip,
			String remarks) throws ClassNotFoundException {
		// this method is smartcard pair
		System.out.println("smartcard-----" + smartcard);
		System.out.println("this method is smartcard pair---");
		String result = "failed";

		int status = c.getStatusBySmartcard(smartcard);

		if (status != 0) {
			SubscriberInfo subinfo = packobj.getSubscriberInfo(smartcard, role, retailerid, type, ip, remarks);

			List<PackageInformation> pack_info = subinfo.getPackageInfo();
			List<PackageInformation> pack_info1 = subinfo.getRemovePackageInfo();
		}

		SmartcardAllocation object = c.getSmartcardAllocationByBoxid(box_id);
		SubscriberMst subscriber = c.getSubscriberMstDetailsbySubId(object.getSubid());
		System.out
				.println("smartcard --" + smartcard + "old_smartcard--" + object.getSmartcard() + " box id  " + box_id);
		try {

			int castype = object.getCastype();

			if (castype == dc.abvcas) {
				String startdate = Dateformat.getcurrentdatetime();

				String ppid = c.getmaster(castype).getGroupId();

				System.out.println("startdate: " + startdate + " ppid: " + ppid);

				result = abv.smart_card_binding(smartcard, box_id, ppid);
				System.out.println("BINDING RESPONSE: " + result);
				if (result.contains("paused")) {
					result = abv.smart_card_resuming(smartcard);
					System.out.println("RESUMING RESPONSE: " + result);
					result = abv.smart_card_binding(smartcard, box_id, ppid);
					System.out.println("BINDING RESPONSE: " + result);
				}
//				result = "Success";

			} else if (castype == dc.ensurity) {

				String ppid = c.getmaster(castype).getGroupId();// for default value program provider id for saitv

				String startdate = Dateformat.getCurrentDatetime();

				System.out.println("smartcard change ===" + smartcard);
				int smart_card = Integer.parseInt(smartcard);

				if (box_id.length() == 16) {

					ResponceObject responce = ec.sendUpdateCardInformation(smart_card, subscriber.getOperatorid(),
							subscriber.getStreetid(), subscriber.getAreaid(), subscriber.getOperatorid(), 1, 1, box_id,
							subscriber.getId(), subscriber.getOperatorname());

					result = responce.getResponce();
					System.out.println("sendUpdateCardInformation: " + result);
					if (result.equalsIgnoreCase("Success")) {
						System.out.println(smart_card + "," + 1 + "," + box_id + "," + subscriber.getOperatorname());
						responce = ec.pairUnpair(smart_card, 1, box_id, subscriber.getOperatorname());
						result = responce.getResponce();
						System.out.println("pairUnpair: " + result);
					}
				} else {
					result = "BoxId length should be 16";
					System.out.println("Not available this cas in sms");
				}
			} else if (castype == dc.gocas) {
				String endDate = Dateformat.getcurrentdatetime();

				result = gc.COMMAND_36(Integer.parseInt(smartcard), Integer.parseInt(box_id, 16), endDate);
				System.out.println("GOCAS_COMMAND_36: " + result);

			} else if (castype == dc.icas) {
				result = "Pair smartcard not available in ICAS";

			} else if (castype == dc.rcas) {
				System.out.println("Pair smartcard not available in RCAS");

			} else if (castype == dc.safeview) {
				result = svcas.SmartcardUnpair(smartcard, 0, castype);
				if (result.contains("Success")) {
					result = svcas.SmartcardPair(smartcard, box_id, castype);

				}
			}

			if (result.contains("Success")) {

				c.UpdateSmartcardPair(smartcard, pt.unpairsmartcard);
				c.InsertSmartcardUpdateHisotry(object.getSmartcard(), smartcard, box_id, castype);
				c.DeleteSmartcardAllocationSmartcard(smartcard);
				c.DeleteSmartcardInSubscriberAccounts(smartcard);

				c.ReplaceSmartcardInSmartcardAlloc(smartcard, box_id);

				c.ReplaceSmartcardInSubscriberAccounts(smartcard, box_id);

			}
		} catch (Exception e) {
			result = "Failed :" + e.getMessage();
			System.out.print("Exception in cas api pair smartcard" + e.getMessage());
		}
		return result;
	}

	public String BoxidPair(String smartcard, String box_id, String role, int retailerid, int type, String ip,
			String remarks) throws ClassNotFoundException {
		System.out.println("new smartcard:" + smartcard + "box_id::" + box_id);
		// this method id box_id paired
		System.out.println("this method id box_id paired");
		String result = "failed";

//	        int status = c.getSubAccountsDetailsByBoxid(box_id).getStatus();
//	        		
//	        if (status != 0) {
//	            System.out.println("cancel call-----------");
//	           
//	            SubscriberInfo subinfo = packobj.getSubscriberInfo(smartcard, role, retailerid, type, ip, remarks);
//	            		
//	            List<PackageInformation> pack_info = subinfo.getPackageInfo();
//	            List<PackageInformation> pack_info1 = subinfo.getRemovePackageInfo();
//	        }

		SmartcardAllocation object = c.getSmartcardAllocationBySmartcard(smartcard);
		SubscriberMst subscriber = c.getSubscriberMstDetailsbySubId(object.getSubid());

		System.out.println("smartcard --" + smartcard + "box id --" + box_id + " old box id  " + object.getBoxid());
		try {
			int castype = object.getCastype();

			if (castype == dc.abvcas) {
				String startdate = Dateformat.getcurrentdatetime();

				String ppid = c.getmaster(castype).getGroupId();

				System.out.println("startdate: " + startdate + " ppid: " + ppid);

				result = abv.smart_card_binding(smartcard, box_id, ppid);
				System.out.println("BINDING RESPONSE: " + result);
				if (result.contains("paused")) {
					result = abv.smart_card_resuming(smartcard);
					System.out.println("RESUMING RESPONSE: " + result);
					result = abv.smart_card_binding(smartcard, box_id, ppid);
					System.out.println("BINDING RESPONSE: " + result);
				}
//				result = "Success";

			} else if (castype == dc.ensurity) {

				String ppid = c.getmaster(castype).getGroupId();
				// for default value program provider id for saitv

				String startdate = Dateformat.getcurrentdatetime();

				System.out.println("smartcard change ===" + smartcard);
				int smart_card = Integer.parseInt(smartcard);

				if (box_id.length() == 16) {

					ResponceObject responce = ec.sendUpdateCardInformation(smart_card, subscriber.getOperatorid(),
							subscriber.getStreetid(), subscriber.getAreaid(), subscriber.getOperatorid(), 1, 1, box_id,
							subscriber.getId(), subscriber.getOperatorname());

					result = responce.getResponce();

					System.out.println("sendUpdateCardInformation: " + result);
					if (result.equalsIgnoreCase("Success")) {
						System.out.println(smart_card + "," + 1 + "," + box_id + "," + subscriber.getOperatorname());
						responce = ec.pairUnpair(smart_card, 1, box_id, subscriber.getOperatorname());
						result = responce.getResponce();
//	          result="Success";
						System.out.println("pairUnpair: " + result);
					}

				} else {
					result = "BoxId length should be 16";
					System.out.println("Not available this cas in sms");
				}
			} else if (castype == dc.gocas) {
				String endDate = Dateformat.getcurrentdatetime();

				result = gc.COMMAND_36(Integer.parseInt(smartcard), Integer.parseInt(box_id, 16), endDate);
				System.out.println("GOCAS_COMMAND_36: " + result);

			} else if (castype == dc.icas) {
				result = "Pair boxID not available in ICAS";

			} else if (castype == dc.rcas) {
				result = "Pair boxID not available in RCAS";

			}
			if (result.contains("Success")) {
				c.UpdateSmartcardPair(box_id, pt.unpairboxid);

				System.out.println("12345");
				c.insert_box_update_history(object.getBoxid(), box_id, smartcard);
				System.out.println("111111111111111111111111111111111");
				c.ReplaceBoxidInSmartcardAlloc(smartcard, box_id);
				System.out.println("22222222222222222222222222222222222222");
				c.ReplaceBoxidInSubscriberAccounts(smartcard, box_id);

				System.out.println("33333333333333333333333333333333333333");

			}
		} catch (Exception e) {
			result = "Failed :" + e.getMessage();
			System.out.print("Exception in cas api boxid pair:" + e.getMessage());
		}
		return result;
	}

	public String product_add_activestatus(String smartcard, List<Integer> addonlist, double amount, int useragent,
			String user_agent_remarks, int retailerid, boolean iscollected, String ip, int type, double dueamount,
			double paidamount, String comment, int billtype, int plantype, String plan) {
		String result = "Failed";
		try {
			int castype = subscriberaccountsRepository.findBySmartcard(smartcard).getCastype();
			SmartcardAllocation object = smartcardallocationRepository.findSmartcardAllocationBySmartcard(smartcard);
			SubscriberInfo subinfo = packobj.Product_Add_Active_status(smartcard, addonlist, amount, useragent,
					retailerid, type, ip);
			System.out.println("before calling prodcuadd casapi subinfo***************" + subinfo);
			System.out
					.println("before calling prodcuadd casapi subinfo***************" + subinfo.getNewProductListLog());
			System.out.println("before calling prodcuadd productlist subinfo***************" + subinfo.getMsoIncomes());
			System.out.println("before calling prodcuadd productlist subinfo***************" + subinfo.getLcoIncomes());
			boolean isretailer_wallet = false;
			if (useragent == 4) {
				System.out.println("retailer id --" + retailerid);
				isretailer_wallet = c.checkWalletBalance(retailerid);

			}
			String list = "";
			for (Integer s : addonlist) {
				list += String.valueOf(s) + ",";
			}
			list = list.replaceAll(",$", "");
			System.out.println("list:" + list);
			list = list == null ? "0" : list;
			
			
//			boolean checkbalance = c.checkOperatorBalanceForUpdation(subinfo.getOpId(), subinfo.getMsoAmount());
			
			boolean checkbalance = c.checkUseragentBalance(useragent, smartcard, list, retailerid,
					subinfo);
			
			if (checkbalance) {
				result = ProductAddCasAPI(smartcard, subinfo, castype, object, addonlist, useragent);

			} else {
				result = "Please Recharge";
			}

			if (result.contains("Success")) {
				System.out.println("subinfo.getLcoIncomes():" + subinfo.getLcoIncomes().size());
				if (useragent == 4 && !(isretailer_wallet)) {

					if (!subinfo.getLcoIncomes().isEmpty()) {
						System.out.println("rechargelogrefundtolco is start***********************");
						packobj.rechargeLogRefundToLco(smartcard, castype, subinfo.getLcoIncomes(),
								subinfo.getExpiryDate(), useragent, user_agent_remarks + " Emp()", retailerid,
								is.remarkproductadd, iscollected, is.initial_integer_value, is.initial_value);// plantype
																												// 0 and
																												// plan
																												// is 0
																												// for
																												// product
																												// add
					}
					System.out.println("subinfo.getMsoIncomes():" + subinfo.getMsoIncomes().size());
					if (!subinfo.getMsoIncomes().isEmpty()) {
						System.out.println("rechargeloginsert start***********************");
						packobj.recharge_logDetectFromlco(smartcard, castype, subinfo.getMsoIncomes(),
								subinfo.getExpiryDate(), useragent, user_agent_remarks + " Emp()", retailerid,
								is.remarkproductadd, iscollected, comment, plantype, plan);
					}

				}
//new
				else if (useragent != 4) {

					if (!subinfo.getLcoIncomes().isEmpty()) {
						System.out.println("rechargelogrefundtolco is start***********************");
						packobj.rechargeLogRefundToLco(smartcard, castype, subinfo.getLcoIncomes(),
								subinfo.getExpiryDate(), useragent, user_agent_remarks, retailerid, is.remarkproductadd,
								iscollected, is.initial_integer_value, is.initial_value);// plantype 0 and plan 0
					}
					System.out.println("subinfo.getMsoIncomes():" + subinfo.getMsoIncomes().size());
					if (!subinfo.getMsoIncomes().isEmpty()) {
						System.out.println("rechargeloginsert start***********************");
						packobj.recharge_logDetectFromlco(smartcard, castype, subinfo.getMsoIncomes(),
								subinfo.getExpiryDate(), useragent, user_agent_remarks, retailerid, is.remarkproductadd,
								iscollected, comment, plantype, plan);
					}

				}
				// new
				boolean checkdisunderlco = operatorRepository.checkIsDistributorUnderLco(subinfo.getOpId()) > 0;
				System.out.println("checkunderlco*********" + checkdisunderlco);
				if (checkdisunderlco) {
					int distributorid = operatorRepository.getDistributorId(subinfo.getOpId());
					System.out.println("distributorid*********" + distributorid);
					packobj.deactivateproductremove_by_Distributor(smartcard, castype, subinfo.getMsoIncomes(),
							subinfo.getExpiryDate(), useragent, user_agent_remarks, distributorid, subinfo.getOpId(),
							is.remarkproductadd);

				}
//end new

				c.smartcardRechargeInsert(subinfo, useragent, user_agent_remarks, is.productremarks);
				c.insert_bill_log(smartcard, (int) subinfo.getSubscriberId(), subinfo.getOpId(),
						BigDecimal.valueOf(dueamount), BigDecimal.valueOf(paidamount), subinfo.getNewProductList(),
						subinfo.getExpiryDate(), billtype, useragent, user_agent_remarks, retailerid,
						is.productremarks);
				for (PackageInformation sp : subinfo.getMsoIncomes()) {
					if (sp.getProducttype() == pt.addontype) {
						addonlog(smartcard, subinfo.getExpiryDate(), sp.getPackageid(), object.getCastype());
					} else if (sp.getProducttype() == pt.channeltype) {
						alacartelog(smartcard, subinfo.getExpiryDate(), sp.getReferenceid(), object.getCastype());
					}
				}
				System.out.println("lcoincome****:" + subinfo.getLcoIncomes());
				for (PackageInformation sp : subinfo.getLcoIncomes()) {
					if (sp.getProducttype() == pt.addontype) {
						addonlog(smartcard, subinfo.getExpiryDate(), sp.getPackageid(), object.getCastype());
					} else if (sp.getProducttype() == pt.channeltype) {
						alacartelog(smartcard, subinfo.getExpiryDate(), sp.getReferenceid(), object.getCastype());
					}
				}

				if (useragent == 5) {
					packobj.insertSubscriberRechargeLogPackage(castype, smartcard, subinfo.getExpiryDate(),
							subinfo.getMsoIncomes(), user_agent_remarks, result, "", subinfo.getCustomerPayAmount(),retailerid,plantype,plan,useragent);
				}

				if (useragent == 4 && isretailer_wallet) {

					packobj.recharge_logDetectFromretailerWithAll(castype, smartcard, subinfo.getExpiryDate(), subinfo,
							user_agent_remarks, result, "", retailerid, subinfo.getSublcoAmount(),plantype,plan,useragent);
				}
				// new
				int check_sublcorate = c.CheckSublcoDiscount(retailerid);

				if (useragent == 4 && isretailer_wallet && check_sublcorate == 1) {
					packobj.recharge_logDetectFromOperatortoProductAdd(smartcard, castype, subinfo,
							subinfo.getExpiryDate(), useragent, user_agent_remarks, String.valueOf(retailerid),
							is.productremarks, iscollected, 0, comment);
				} else if (useragent == 4 && isretailer_wallet && check_sublcorate == 0) {
					packobj.recharge_logDetectFromOperatortoProductAddCus(smartcard, castype, subinfo,
							subinfo.getExpiryDate(), useragent, user_agent_remarks, String.valueOf(retailerid),
							is.productremarks, iscollected, 0, comment);

				}
				c.update_subscriber_accounts_change_base(subinfo);
			}
		} catch (Exception e) {
			System.out.println("Exception product add active " + e.getMessage());
		}
		return result;
	}

	public String productremove(String smartcard, List<Integer> removelist, int useragent, String user_agent_remarks,
			int retailer_id, boolean iscollected, String ip, int type, String comment, int plantype, String plan,
			int billtype) {
		String result = "Failed";
		try {
			int castype = subscriberaccountsRepository.findBySmartcard(smartcard).getCastype();
			SmartcardAllocation object = smartcardallocationRepository.findSmartcardAllocationBySmartcard(smartcard);
			SubscriberInfo subinfo = packobj.Product_Remove(smartcard, removelist, useragent, type, ip, retailer_id,
					user_agent_remarks);

			System.out.println("lastupdateddate:" + subinfo.getLastUpdatedDate());
			result = productremoveCASAPI(smartcard, subinfo, castype, object, removelist, useragent);
			if (result.contains("Success")) {
				c.smartcardRechargeInsert(subinfo, useragent, user_agent_remarks, is.removeRemarks);
				boolean isretailer_wallet = is.false_isactive;// false
				if (useragent == 4) {
					isretailer_wallet = c.checkWalletBalance(retailer_id);

				}
				String currdate = Dateformat.getcurrentdates();

				if (useragent == 4 && !(isretailer_wallet)) {
					if (!subinfo.getLcoIncomes().isEmpty()) {
						packobj.rechargeLogRefundToLco(smartcard, castype, subinfo.getLcoIncomes(), currdate, useragent,
								user_agent_remarks + " Emp()", retailer_id, is.removeRemarks, iscollected,
								is.initial_integer_value, is.initial_value);// plantype 0 and plan 0
					}
					if (!subinfo.getMsoIncomes().isEmpty()) {
						packobj.recharge_logDetectFromlco(smartcard, castype, subinfo.getMsoIncomes(),
								subinfo.getExpiryDate(), useragent, user_agent_remarks + " Emp()", retailer_id,
								is.removeRemarks, iscollected, comment, plantype, plan);
					}
				} else if (useragent != 4) {
					if (!subinfo.getLcoIncomes().isEmpty()) {
						packobj.rechargeLogRefundToLco(smartcard, castype, subinfo.getLcoIncomes(), currdate, useragent,
								user_agent_remarks, retailer_id, is.removeRemarks, iscollected,
								is.initial_integer_value, is.initial_value);// plantype 0 and plan 0
					}
					if (!subinfo.getMsoIncomes().isEmpty()) {
						packobj.recharge_logDetectFromlco(smartcard, castype, subinfo.getMsoIncomes(),
								subinfo.getExpiryDate(), useragent, user_agent_remarks, retailer_id, is.removeRemarks,
								iscollected, comment, plantype, plan);
					}
				}

				if (!subinfo.getRemovePackageInfo().isEmpty()) {
					for (PackageInformation sp : subinfo.getRemovePackageInfo()) {
						switch (sp.getProducttype()) {
						case 2:
							addonlog(smartcard, subinfo.getLastUpdatedDate(), sp.getPackageid(), object.getCastype());
							break;
						case 3:
							alacartelog(smartcard, subinfo.getLastUpdatedDate(), sp.getReferenceid(),
									object.getCastype());
							break;
						default:
							break;
						}
					}
				}

				c.insert_bill_log(smartcard, (int) subinfo.getSubscriberId(), subinfo.getOpId(),
						BigDecimal.valueOf(0.00), BigDecimal.valueOf(subinfo.getCustomerPayRate()),
						subinfo.getRemoveProductList(), subinfo.getExpiryDate(), billtype, useragent,
						user_agent_remarks, retailer_id, is.productRemoveRemarks);

				if (useragent == 5) {
					packobj.insert_subscriber_recharge_log_package_refund(castype, smartcard, subinfo.getExpiryDate(),
							subinfo.getMsoIncomes(), user_agent_remarks + "_PRODUCT REMOVED", result);
				}
				if (useragent == 4) {
					packobj.recharge_logCreditToretailer(castype, smartcard, subinfo.getExpiryDate(),
							subinfo.getLcoIncomes(), subinfo, user_agent_remarks + "DEACTIVATION", result, "",
							retailer_id, subinfo.getSublcoAmount());
				}
				int check_sublcorate = c.CheckSublcoDiscount(retailer_id);
				if (useragent == 4 && isretailer_wallet && check_sublcorate == 1) {
					packobj.recharge_logRefundFromOperatortoProductAdd(smartcard, castype, subinfo,
							subinfo.getExpiryDate(), useragent, user_agent_remarks, retailer_id,
							is.productRemoveRemarks, iscollected, 0);
				}
				c.update_subscriber_accounts_change_base(subinfo);
			}
		} catch (Exception e) {
			System.out.println("Exception remove product " + e.getMessage());
		}
		return result;

	}

	public String changeBaseNotExpiry(String smartcard, int newPackageId, int userAgent, String user_agentremarks,
			int retailer_id, double paidamount, double dueamount, int billtype, String ip, int type, String comment,
			int plantype, String plan, boolean iscollected) {
		String result = "";
		try {
			int castype = subscriberaccountsRepository.findBySmartcard(smartcard).getCastype();
			SmartcardAllocation object = smartcardallocationRepository.findSmartcardAllocationBySmartcard(smartcard);
			SubscriberInfo subinfo = packobj.changeBasePackagenew(smartcard, newPackageId, userAgent, retailer_id, type,
					ip);
			System.out.println("expirydate in changebase not expiry:" + subinfo.getExpiryDate() + "remarks:"
					+ subinfo.getRemarks());
			boolean checkBal = false;
			String wallet_responce = "";
			boolean isretailer_wallet = false;
			int subid = subscriberaccountsRepository.getSubIdBySmartcard(smartcard);
			if (userAgent == 4) {
				isretailer_wallet = c.checkWalletBalance(retailer_id);
			}
			int check_sublcorate = 0;
//			// new
//			List<Double> discount_amounts = c.GET_DISCOUNT_DETAILS(subinfo.getOpId(), smartcard,
//					String.valueOf(newPackageId), 0, 0, "0", retailer_id,userAgent);
//			subinfo.setBasePackCusAmount(discount_amounts.get(0));
//			subinfo.setCustomerPayAmount(discount_amounts.get(1));
//			subinfo.setSublcoAmount(discount_amounts.get(4));
//
//			if (userAgent == 4) {
//				discount_amounts = c.GET_DISCOUNT_DETAILS(subinfo.getOpId(), smartcard, String.valueOf(newPackageId), 0,
//						0, "0", retailer_id,userAgent);
//				subinfo.setDiscountCusAmount(discount_amounts.get(2));
//
//			}
////end new
			if (userAgent == 5) {
				checkBal = c.checkSubscriberBalanceforUpdation(subid, subinfo.getBasePackCusAmount());

				if (!checkBal) {
					wallet_responce = "Please Recharge";
				}
			} else if (userAgent == 4 && isretailer_wallet) {
				double sublco_rate = subinfo.getSublcoAmount();
				check_sublcorate = c.CheckSublcoDiscount(retailer_id);
				if (check_sublcorate == 0) {
					checkBal = c.checkBalanceRetailer(retailer_id, subinfo.getCustomerPayAmount());

				} else {
					checkBal = c.checkBalanceRetailer(retailer_id, sublco_rate);

				}

				if (checkBal) {
					wallet_responce = "Please recharge";
				}

			} else {
				checkBal = c.checkOperatorBalanceForUpdation(subinfo.getOpId(), subinfo.getMsoAmount());
				if (!checkBal) {
					wallet_responce = "Please recharge";
				}
			}
			String transaction_id = "0";

			if (checkBal) {
//								 result =ChangeBaseCASAPI(smartcard,subinfo,castype,object,userAgent); 
				switch (castype) {
				case 1: // rcas

					if(isiptv) {
						result=rdrmapi.updatePackageToVC(subinfo.getNewProductList(),smartcard,subinfo.getExpiryDate());

					}else {
					if (object.getCastype() == 1) {
						String new_expiry_date = subinfo.getExpiryDate();
						System.out.println("newexpirydate:" + new_expiry_date + "smartcard:" + smartcard);
						subinfo.setExpiryDate(Dateformat.getcurrentdatetime());
						rc.VCSubscription(mso_id, pswd, subinfo, subinfo.getLogPackInfo(),
								subinfo.getRemovePackageInfo(), subtype.SUBSCRIPTION_CHANGE);
						subinfo.setExpiryDate(new_expiry_date);
//						Thread.sleep(1000);
						result = rc.VCSubscription(mso_id, pswd, subinfo, subinfo.getPackageInfo(),
								subinfo.getRemovePackageInfo(), subtype.SUBSCRIPTION_CHANGE);

					} else if (object.getCastype() == 8) {
						List<Integer> p_list = new ArrayList<>();
						if (!subinfo.getPackageInfo().isEmpty()) {
							subinfo.getPackageInfo().forEach((pi) -> {
								p_list.add(pi.getCasproductid());
							});
							result = rc.F_CAS_PACKAGE_ADD(8, smartcard, "cardonly", p_list,
									subinfo.getLastRechargedDate(), subinfo.getExpiryDate(), mso_id, pswd);
						}
					}
					}
					break;
				case 2: // gocas
					List<SmartcardPackage> packremove = new ArrayList<>();
					packremove = smartcardpackageRepository.getallactivepackdetails(smartcard);
					result = gc.entitlementUpdate(smartcard, packremove, subinfo);
					break;
				case 3: // abv cas
					String ppid = c.getmaster(castype).getGroupId();/// for default value program provider id for saitv
					abv.smart_card_resuming(smartcard);
					List<SmartcardPackage> pack_remove = new ArrayList<SmartcardPackage>();
					pack_remove = c.getallactiveBasepackdetailsforabv(smartcard, userAgent);
					for (SmartcardPackage pack : pack_remove) {
						abv.EntitleCancel(ppid, smartcard, pack.getUpdateddate(), pack.getExpirydate(),
								pack.getCasproductid());
					}
					String startdate = c.getcurrentdatetime();
					result = abv.EntitleUpdation(ppid, smartcard, startdate, subinfo.getExpiryDate(),
							subinfo.getExpiryDate(), subinfo.getMsoIncomes());
					
					
//					result="Success";

					break;
				case 4:// telecas
					int cardno = Integer.parseInt(object.getBoxid());
					int res = tc.addEntitlement6_0(cardno, subinfo.getPackageInfo(), subinfo.getExpiryDate());
//				                    System.out.println("telecas package_add reslut:" + res);
					if (res == 0) {
						result = "Success";
//				                        System.out.println("Successfully activated Telecast Box");
					} else {
						result = "Failed in Telecas ";
					}
					break;
				case 5:
					for (PackageInformation p : subinfo.getRemovePackageInfo()) {
						result = kv.delete_entitlement(Integer.parseInt(smartcard), p.getCasproductid());
					}
					result = kv.add_entitle(Integer.parseInt(smartcard), subinfo.getPackageInfo(),
							subinfo.getExpiryDate());

					break;

				case 6:
					String cus_id = subscriberaccountsRepository.findBySmartcard(smartcard).getCustomerid();

					List<PackageInformation> pack_info = subinfo.getLogPackInfo();
					for (PackageInformation pi : pack_info) {
						result = ic.Disable(1, pi.getCasproductid(), smartcard, 6);
					}
//				                    System.out.println("Old Package Removed ICAS:" + result);
					for (PackageInformation pi : subinfo.getPackageInfo()) {
						result = "";
						switch (pi.getProducttype()) {
						case 1:
							transaction_id = ic.enablePackageSubscription(String.valueOf(cus_id),
									String.valueOf(pi.getCasproductid()), subinfo.getExpiryDate());
							if (!transaction_id.equalsIgnoreCase("Failed")) {
								result = "Success";
							} else {
								result = transaction_id;
								transaction_id = "0";
//								result = "Failed";
							}
							break;
						case 2:
							result = ic.enablePackageSubscription(String.valueOf(cus_id),
									String.valueOf(pi.getCasproductid()), subinfo.getExpiryDate());
							if (!result.equalsIgnoreCase("Failed")) {
								result = "Success";
							} else {
//								result = "Failed";
								result = result;
								
							}
							break;
						case 3:
							result = ic.enableProductSubscription(String.valueOf(cus_id),
									String.valueOf(pi.getCasproductid()), subinfo.getExpiryDate());
							break;
						}
					}
					break;
				case 7: // ensurity cas
					int flag = 1;
					String operator_name = smartcardallocationRepository.getOperatorName(smartcard);
					ResponceObject responce = ec.sendAuthorization(Integer.parseInt(smartcard), operator_name,
							subinfo.getPackageInfo(), subinfo.getExpiryDate(), flag);
					result = responce.getResponce();
					break;

				case 9:

					if (c.checkSmartcardExpiryStatus(smartcard)) {

						String productList = "";
						smartcardRecharge smart_info = c.getSmartcardInfo(smartcard, userAgent);

						int base = smart_info.getNewBase();
						if (base == 0) {
							productList = c.GetCardoldChannellist(smartcard);

						} else {
							productList = c.GetCardCurrentChannellist(smartcard, userAgent);

						}

						System.out.println("product list " + productList);
						String[] pac = productList.split(",");
						List<Integer> plist = new ArrayList<>();
						for (String s : pac) {
							int value = Integer.parseInt(s);

							// Only add to plist if the value is not 0
							if (value != 0) {
								plist.add(value);
							}
						}

						result = svcas.Deactivation(smartcard, plist, castype, 2);// deactivation
						Thread.sleep(5000);
					} else {
						result = "Success";
					}

					if (result.equalsIgnoreCase("Success")) {
						System.out.println("if success -----------------------------");
						result = svcas.PurchaseOrDeactivation(smartcard, subinfo.getPackageInfo(), castype, 0);// deactivation

					}

					break;

				default:
					result = "Not Available for This CAS";
					break;

				}
				if (result.contains("Success")) {
					result = "Success";
				}
			} else {
				result = "Please Recharge";
			}

			if (result.contains("Success")) {
				c.smartcardRechargeInsert(subinfo, userAgent, user_agentremarks, is.changeremarks);
				String cur_date = Dateformat.getCurrentDatetime();

				if (userAgent == 4 && !(isretailer_wallet)) {
					if (!subinfo.getMsoIncomes().isEmpty()) {
						packobj.recharge_logDetectFromlco(smartcard, castype, subinfo.getMsoIncomes(),
								subinfo.getExpiryDate(), userAgent, user_agentremarks + "  (Emp)", retailer_id,
								is.change, iscollected, comment, plantype, plan);
					}

					if (!subinfo.getLcoIncomes().isEmpty()) {
						packobj.rechargeLogRefundToLco(smartcard, castype, subinfo.getLcoIncomes(), cur_date, userAgent,
								user_agentremarks + "  (Emp)", retailer_id, is.change, iscollected, plantype, plan);
					}

				} else if (userAgent != 4) {
					if (!subinfo.getMsoIncomes().isEmpty()) {
						packobj.recharge_logDetectFromlco(smartcard, castype, subinfo.getMsoIncomes(),
								subinfo.getExpiryDate(), userAgent, user_agentremarks, retailer_id, is.change,
								iscollected, comment, plantype, plan);
					}
					if (!subinfo.getLcoIncomes().isEmpty()) {
						packobj.rechargeLogRefundToLco(smartcard, castype, subinfo.getLcoIncomes(), cur_date, userAgent,
								user_agentremarks, retailer_id, is.change, iscollected, plantype, plan);
					}
				}

				boolean checkdisunderlco = operatorRepository.checkIsDistributorUnderLco(subinfo.getOpId()) > 0;
				if (checkdisunderlco) {
					int distributorid = operatorRepository.getDistributorId(subinfo.getOpId());

					packobj.recharge_logDetectFromDistributor(smartcard, castype, subinfo.getMsoIncomes(),
							subinfo.getExpiryDate(), userAgent, user_agentremarks, distributorid, subinfo.getOpId(),
							is.change);

					packobj.deactivateproductremove_by_Distributor(smartcard, castype, subinfo.getLcoIncomes(),
							cur_date, userAgent, user_agentremarks, distributorid, subinfo.getOpId(), is.change);

				}

				for (PackageInformation sp1 : subinfo.getLogPackInfo()) {
					if (sp1.getProducttype() == 1) {
						baselog(smartcard, sp1.getPackageid(), subinfo.getExpiryDate(), object.getCastype(),
								is.lcoReactivationRemarks, transaction_id);
					}
				}
				c.insert_bill_log(smartcard, (int) subinfo.getSubscriberId(), subinfo.getOpId(),
						BigDecimal.valueOf(dueamount), BigDecimal.valueOf(paidamount), subinfo.getNewProductList(),
						subinfo.getExpiryDate(), billtype, userAgent, user_agentremarks, retailer_id,
						is.changeChangeRemarks);
				for (PackageInformation sp : subinfo.getPackageInfo()) {
					switch (sp.getProducttype()) {
					case 1:
						baselog(smartcard, sp.getPackageid(), subinfo.getExpiryDate(), object.getCastype(),
								is.lcoReactivationRemarks, transaction_id);

						break;
					case 2:
						addonlog(smartcard, subinfo.getExpiryDate(), sp.getPackageid(), object.getCastype());
						break;
					case 3:
						alacartelog(smartcard, subinfo.getExpiryDate(), sp.getReferenceid(), object.getCastype());
						break;
					default:
						break;
					}
				}

				Thread.sleep(1000);

				if (!(retailer_id == 0)) {
					packobj.recharge_logCreditToretailer(castype, smartcard, subinfo.getExpiryDate(),
							subinfo.getLcoIncomes(), subinfo, user_agentremarks + is.changeremarks, result, "",
							retailer_id, subinfo.getSublcoAmount());

				}
				if (userAgent == 5) {
					packobj.insertSubscriberRechargeLogPackage(castype, smartcard, subinfo.getExpiryDate(),
							subinfo.getLcoIncomes(), user_agentremarks, result, is.changeremarks,
							subinfo.getCustomerPayAmount(),retailer_id,plantype,plan,userAgent);
				} else if (userAgent == 4 && isretailer_wallet) {
					packobj.recharge_logDetectFromretailer(castype, smartcard, subinfo.getExpiryDate(), subinfo,
							user_agentremarks, result, is.changeremarks, retailer_id, subinfo.getSublcoAmount(),plantype,plan,userAgent);
				}

				if (userAgent == 4 && check_sublcorate == 1 && isretailer_wallet) {
					packobj.recharge_logDetectFromOperator(smartcard, castype, subinfo, subinfo.getExpiryDate(),
							userAgent, user_agentremarks, retailer_id, is.changeremarks, iscollected, newPackageId,
							comment);
				}
				c.update_subscriber_accounts_change_base(subinfo);
				System.out.println("result: " + result);

			}

		} catch (Exception e) {
			System.out.println("Exception change base active " + e.getMessage());
		}
		return result;

	}

	public String changeBaseExpiry(String smartcard, int packageid, int userAgent, String useragentremarks,
			int retailer_id, int type, HttpServletRequest httprequest, double amount, double paid_amount,
			double due_amount, int billtype, int plantype, String plan, String comment, boolean iscollected) {
		String result = "";
		try {
			int castype = subscriberaccountsRepository.findBySmartcard(smartcard).getCastype();
			SmartcardAllocation object = smartcardallocationRepository.findSmartcardAllocationBySmartcard(smartcard);
			SubscriberInfo subinfo = packobj.activationbasechange(smartcard, packageid, userAgent, retailer_id, type,
					httprequest.getRemoteAddr(), amount);
			System.out.println("packageidsubinfo*****" + subinfo.getPackageInfo());
			System.out.println("expirydate subinfo*****" + subinfo.getExpiryDate());
			boolean checkBal = false;
			String wallet_responce = "";
			boolean isretailer_wallet = false;
			int subid = subscriberaccountsRepository.getSubIdBySmartcard(smartcard);
			if (userAgent == 4) {
				isretailer_wallet = c.checkWalletBalance(retailer_id);
			}
			int check_sublcorate = 0;
			// new
			if (plantype == 1) {
				List<Double> discount_amounts = c.GET_DISCOUNT_DETAILS(subinfo.getOpId(), smartcard,
						String.valueOf(packageid), 0, plantype, plan, retailer_id, userAgent, 0);
				subinfo.setBasePackCusAmount(discount_amounts.get(0));
				subinfo.setCustomerPayAmount(discount_amounts.get(1));
				subinfo.setSublcoAmount(discount_amounts.get(4));

			}
			if (userAgent == 4) {
				List<Double> discount_amounts = c.GET_DISCOUNT_DETAILS(subinfo.getOpId(), smartcard,
						String.valueOf(packageid), 0, plantype, plan, retailer_id, userAgent, 0);
				subinfo.setDiscountCusAmount(discount_amounts.get(2));

			}

			// end new

			if (userAgent == 5) {
				checkBal = c.checkSubscriberBalanceforUpdation(subid, subinfo.getBasePackCusAmount());
				System.out.println("checkbalinusragen5:" + checkBal);
				if (!checkBal) {
					wallet_responce = "Please Recharge";
				}
			} else if (userAgent == 4 && isretailer_wallet) {
				double sublco_rate = subinfo.getSublcoAmount();
				check_sublcorate = c.CheckSublcoDiscount(retailer_id);
				if (check_sublcorate == 0) {
					checkBal = c.checkBalanceRetailer(retailer_id, subinfo.getCustomerPayAmount());

				} else {
					checkBal = c.checkBalanceRetailer(retailer_id, sublco_rate);

				}

				if (checkBal) {
					wallet_responce = "Please recharge";
				}

			} else {
				checkBal = c.checkOperatorBalanceForUpdation(subinfo.getOpId(), subinfo.getMsoAmount());
				if (!checkBal) {
					wallet_responce = "Please recharge";
				}
			}
			String transaction_id = "0";

			if (checkBal) {
//								 result =ChangeBaseCASAPI(smartcard,subinfo,castype,object,userAgent); 
				switch (castype) {
				case 1: // rcas
					int cas_product_id1 = c.getcasproductid(packageid, castype);

					if(isiptv) {
						result=rdrmapi.BaseChange(smartcard,subinfo.getExpiryDate(),Dateformat.getcurrentdate_ymd(),cas_product_id1);

					}else {
					if (subscriberaccountsRepository.findBySmartcard(smartcard).getStatus() == 2) {
						int is_log = 1;
						result = rc.activation1(castype, smartcard, subinfo.getIntendTo(), cas_product_id1,
								subinfo.getExpiryDate(), is_log, subinfo.getOpId(), mso_id, pswd);
					}
					if (object.getCastype() == 1) {
						result = rc.VCSubscription(mso_id, pswd, subinfo, subinfo.getPackageInfo(),
								subinfo.getRemovePackageInfo(), subtype.SUBSCRIPTION_CHANGE);
					} else if (object.getCastype() == 8) {
						List<Integer> p_list = new ArrayList<>();
						if (!subinfo.getPackageInfo().isEmpty()) {
							subinfo.getPackageInfo().forEach((pi) -> {
								p_list.add(pi.getCasproductid());
							});
							result = rc.F_CAS_PACKAGE_ADD(8, smartcard, "cardonly", p_list,
									subinfo.getLastRechargedDate(), subinfo.getExpiryDate(), mso_id, pswd);
						}
					}
					}
					break;
				case 2: // gocas
					List<SmartcardPackage> packremove = new ArrayList<>();
					packremove = smartcardpackageRepository.getallactivepackdetails(smartcard);
					result = gc.entitlementUpdate(smartcard, packremove, subinfo);
					break;
				case 3: // abv cas
					String ppid = c.getmaster(castype).getGroupId();/// for default value program provider id for saitv
					abv.smart_card_resuming(smartcard);
					String startdate = c.getcurrentdatetime();
					result = abv.EntitleUpdation(ppid, smartcard, startdate, subinfo.getExpiryDate(),
							subinfo.getExpiryDate(), subinfo.getMsoIncomes());
//					result="Success";
					

					break;
				case 4:// telecas
					int cardno = Integer.parseInt(object.getBoxid());
					int res = tc.addEntitlement6_0(cardno, subinfo.getPackageInfo(), subinfo.getExpiryDate());
					if (res == 0) {
						result = "Success";
					} else {
						result = "Failed in Telecas ";
					}
					break;
				case 5:
					String add_device_result = kv.add_device(Integer.parseInt(smartcard),
							Integer.parseInt(object.getBoxid()), subinfo.getOpId());

					result = kv.add_entitle(Integer.parseInt(smartcard), subinfo.getPackageInfo(),
							subinfo.getExpiryDate());

					break;

				case 6:
					String cus_id = subscriberaccountsRepository.findBySmartcard(smartcard).getCustomerid();

					for (PackageInformation pi : subinfo.getPackageInfo()) {
						switch (pi.getProducttype()) {
						case 1:
							transaction_id = ic.enablePackageSubscription(String.valueOf(cus_id),
									String.valueOf(pi.getCasproductid()), subinfo.getExpiryDate());
							if (!transaction_id.equalsIgnoreCase("Failed")) {
								result = "Success";
							} else {
								result = transaction_id;
								transaction_id = "0";
//								result = "Failed";
							}
							break;
						case 2:
							result = ic.enablePackageSubscription(String.valueOf(cus_id),
									String.valueOf(pi.getCasproductid()), subinfo.getExpiryDate());
							if (!result.equalsIgnoreCase("Failed")) {
								result = "Success";
							} else {
//								result = "Failed";
								result = result;
							}
							break;
						case 3:
							result = ic.enableProductSubscription(String.valueOf(cus_id),
									String.valueOf(pi.getCasproductid()), subinfo.getExpiryDate());
							break;
						}
					}

					break;
				case 7: // ensurity cas
					int flag = 1;
					String operator_name = smartcardallocationRepository.getOperatorName(smartcard);
					ResponceObject responce = ec.sendAuthorization(Integer.parseInt(smartcard), operator_name,
							subinfo.getPackageInfo(), subinfo.getExpiryDate(), flag);
					result = responce.getResponce();
					break;

				case 9:
					if (c.checkSmartcardExpiryStatus(smartcard)) {

						String productList = "";
						smartcardRecharge smart_info = c.getSmartcardInfo(smartcard, userAgent);

						int base = smart_info.getNewBase();
						if (base == 0) {
							productList = c.GetCardoldChannellist(smartcard);

						} else {
							productList = c.GetCardCurrentChannellist(smartcard, userAgent);

						}

						System.out.println("product list " + productList);
						String[] pac = productList.split(",");
						List<Integer> plist = new ArrayList<>();
						for (String s : pac) {
							int value = Integer.parseInt(s);

							// Only add to plist if the value is not 0
							if (value != 0) {
								plist.add(value);
							}
						}

						result = svcas.Deactivation(smartcard, plist, castype, 2);// deactivation
						Thread.sleep(5000);
					} else {
						result = "Success";
					}

					if (result.equalsIgnoreCase("Success")) {
						System.out.println("if success -----------------------------");
						result = svcas.PurchaseOrDeactivation(smartcard, subinfo.getPackageInfo(), castype, 0);// deactivation

					}

					break;

				default:
					result = "Not Available for This CAS";
					break;

				}
				if (result.contains("Success")) {
					result = "Success";
				}
			} else {
				result = "Please Recharge";
			}

			if (result.contains("Success")) {
				c.smartcardRechargeInsert(subinfo, userAgent, useragentremarks, is.basechangeremarks);
				String cur_date = Dateformat.getcurrentdate_ymd();

				if (userAgent == 4 && !(isretailer_wallet)) {
					if (!subinfo.getMsoIncomes().isEmpty()) {
						packobj.recharge_logDetectFromlco(smartcard, castype, subinfo.getMsoIncomes(),
								subinfo.getExpiryDate(), userAgent, useragentremarks + "  (Emp)", retailer_id,
								is.afterchange, iscollected, comment, plantype, plan);
					}
					if (!subinfo.getLcoIncomes().isEmpty()) {
						packobj.rechargeLogRefundToLco(smartcard, castype, subinfo.getLcoIncomes(), cur_date, userAgent,
								useragentremarks + "  (Emp)", retailer_id, is.afterchange, iscollected, plantype,
								plan);
					}

				} else if (userAgent != 4) {
					if (!subinfo.getMsoIncomes().isEmpty()) {
						packobj.recharge_logDetectFromlco(smartcard, castype, subinfo.getMsoIncomes(),
								subinfo.getExpiryDate(), userAgent, useragentremarks, retailer_id, is.afterchange,
								iscollected, comment, plantype, plan);
					}
					if (!subinfo.getLcoIncomes().isEmpty()) {
						packobj.rechargeLogRefundToLco(smartcard, castype, subinfo.getLcoIncomes(), cur_date, userAgent,
								useragentremarks, retailer_id, is.afterchange, iscollected, plantype, plan);
					}
				}

				boolean checkdisunderlco = operatorRepository.checkIsDistributorUnderLco(subinfo.getOpId()) > 0;
				if (checkdisunderlco) {
					int distributorid = operatorRepository.getDistributorId(subinfo.getOpId());

					packobj.recharge_logDetectFromDistributor(smartcard, castype, subinfo.getMsoIncomes(),
							subinfo.getExpiryDate(), userAgent, useragentremarks, distributorid, subinfo.getOpId(),
							is.afterchange);
				}

				for (PackageInformation sp : subinfo.getPackageInfo()) {
					switch (sp.getProducttype()) {
					case 1:
						if (userAgent == 4 && isretailer_wallet) {
							baselog(smartcard, sp.getPackageid(), subinfo.getExpiryDate(), object.getCastype(),
									is.basechangeremarks, transaction_id);

						} else {
							baselog(smartcard, sp.getPackageid(), subinfo.getExpiryDate(), object.getCastype(),
									is.basechangeremarks + " " + is.remarkproductadd, transaction_id);

						}
						break;
					case 2:
						addonlog(smartcard, subinfo.getExpiryDate(), sp.getPackageid(), object.getCastype());
						break;
					case 3:
						alacartelog(smartcard, subinfo.getExpiryDate(), sp.getReferenceid(), object.getCastype());
						break;
					default:
						break;
					}
				}

				if (subscriberaccountsRepository.findBySmartcard(smartcard).getStatus() == 2) {
					if (castype != pt.fcastype) {
						c.ActivationLog(smartcard, subinfo.getIntendTo(), is.activation_servicetype, packageid, castype,
								useragentremarks);
					}
					c.update_subscriber_accounts_activation(smartcard);
				}

				c.insert_bill_log(smartcard, (int) subinfo.getSubscriberId(), subinfo.getOpId(),
						BigDecimal.valueOf(due_amount), BigDecimal.valueOf(paid_amount), subinfo.getNewProductList(),
						subinfo.getExpiryDate(), billtype, userAgent, useragentremarks, retailer_id,
						is.baseChangeExpRemarks);

				if (userAgent == 5) {

					packobj.insertSubscriberRechargeLogPackage(castype, smartcard, subinfo.getExpiryDate(),
							subinfo.getLcoIncomes(), useragentremarks, result, is.PackUpRemarks,
							subinfo.getCustomerPayAmount(),retailer_id,plantype,plan,userAgent);

				} else if (userAgent == 4 && isretailer_wallet) {
					packobj.recharge_logDetectFromretailer(castype, smartcard, subinfo.getExpiryDate(), subinfo,
							useragentremarks, result, is.changeremarks, retailer_id, subinfo.getSublcoAmount(),plantype,plan,userAgent);

				}

				if (userAgent == 4 && check_sublcorate == 1 && isretailer_wallet) {
					packobj.recharge_logDetectFromOperator(smartcard, castype, subinfo, subinfo.getExpiryDate(),
							userAgent, useragentremarks, retailer_id, is.changeremarks, iscollected, packageid,
							comment);
				} else if (userAgent == 4 && isretailer_wallet && check_sublcorate == 0) {
					packobj.recharge_logDetectFromOperatortoProductAddCus(smartcard, castype, subinfo,
							subinfo.getExpiryDate(), userAgent, useragentremarks, String.valueOf(retailer_id),
							is.changeremarks, iscollected, packageid, comment);

				}
				c.update_subscriber_accounts_change_base(subinfo);

			}

		} catch (Exception e) {
			System.out.println("Exception change base active " + e.getMessage());
		}
		return result;

	}

	public String productremoveCASAPI(String smartcard, SubscriberInfo subinfo, int castype, SmartcardAllocation object,
			List<Integer> addonlist, int useragent) {
		String result = "Failed";
		try {
			switch (castype) {
			case 1: // rcas
				if(isiptv) {
					String addonString = addonlist.stream()
					        .map(String::valueOf)
					        .collect(Collectors.joining(","));
					String currentdatetime = Dateformat.getCurrentDatetime();

					result=rdrmapi.AddRemoveProduct(addonString, smartcard,currentdatetime);
				}else {
				if (object.getCastype() == 1) {
					result = rc.VCSubscription(mso_id, pswd, subinfo, subinfo.getPackageInfo(),
							subinfo.getRemovePackageInfo(), subtype.SUBSCRIPTION_CHANGE);
				} else if (object.getCastype() == 8) {
					List<Integer> p_list = new ArrayList<>();
					if (!subinfo.getPackageInfo().isEmpty()) {
						subinfo.getPackageInfo().forEach((pi) -> {
							p_list.add(pi.getCasproductid());
						});
						result = rc.F_CAS_PACKAGE_ADD(8, smartcard, "cardonly", p_list, subinfo.getLastRechargedDate(),
								subinfo.getExpiryDate(), mso_id, pswd);
					}
				}
				}
				break;
			case 2: // gocas
				result = gc.productRemoval(smartcard, subinfo.getRemovePackageInfo(), subinfo.getExpiryDate());
				break;
			case 3: // abv cas
				String ppid = c.getmaster(castype).getGroupId();// for default value program provider id for saitv

				List<SmartcardPackage> pack_remove = new ArrayList<SmartcardPackage>();
				pack_remove = c.getallactiveBasepackdetailsforabv(smartcard, useragent);
				for (SmartcardPackage pack : pack_remove) {

					result = abv.EntitleCancel(ppid, smartcard, pack.getUpdateddate(), pack.getExpirydate(),
							pack.getCasproductid());
				}
				String startdate = c.getcurrentdatetime();

				result = abv.EntitleUpdation(ppid, smartcard, startdate, subinfo.getExpiryDate(),
						subinfo.getExpiryDate(), subinfo.getPackageInfo());
				
				
//				result="Success";
				

				break;
			case 4:// telecas
				int cardno = Integer.parseInt(object.getBoxid());

				int[] proid = new int[subinfo.getRemovePackageInfo().size()];
				int j = 0;
				if (subinfo.getRemovePackageInfo().size() > 0) {
					for (PackageInformation s : subinfo.getRemovePackageInfo()) {
						proid[j] = Integer.valueOf(s.getCasproductid());
						j++;
					}
				}
				int res = tc.Deactivate(cardno, proid);

				if (res == 0) {
					result = "Success";
				} else {
					result = "Failed in Telecas ";
				}
				break;
			case 5: // KVCAS
				for (PackageInformation p : subinfo.getRemovePackageInfo()) {
					result = kv.delete_entitlement(Integer.parseInt(smartcard), p.getCasproductid());
				}

				break;
			case 6: // ICAS
				List<PackageInformation> pack_info = subinfo.getRemovePackageInfo();
				for (PackageInformation pi : pack_info) {
//	                      System.out.println("PRODUCTTYPE" + pi.getProduct_type());
					if (pi.getProducttype() == 2) {
						result = ic.Disable(1, pi.getCasproductid(), smartcard, 6);
					} else if (pi.getProducttype() == 3) {
						result = ic.Disable(1, pi.getCasproductid(), smartcard, 10);
					}

				}
				break;
			case 7: // ensurity cas
				String operator_name = smartcardallocationRepository.getOperatorName(smartcard);
				String expirydate = subinfo.getExpiryDate().substring(0, 19);
				System.out.println(
						"expirydate: " + expirydate + " subinfo.getPackageInfo(): " + subinfo.getPackageInfo().size());
				ResponceObject responce = ec.sendAuthorizationRemove(Integer.parseInt(smartcard), operator_name,
						subinfo.getPackageInfo(), expirydate);
				result = responce.getResponce();
				break;

			case 9:// safeview cas
				result = svcas.PurchaseOrDeactivation(smartcard, subinfo.getRemovePackageInfo(), castype, 2);// deactivation
				break;

			default:
				result = "Not Availble for this CAS";
				break;

			}

			System.out.println("responce is -------" + result);
			if (result.contains("Success")) {
				result = "Success";
			}
		} catch (Exception e) {
			System.out.println("product add cas api " + e.getMessage());
		}
		return result;
	}

	public String ProductAddCasAPI(String smartcard, SubscriberInfo subinfo, int castype, SmartcardAllocation object,
			List<Integer> addonlist, int useragent) {
		String result = "Failed";
		try {
			System.out.println("subinfoproductadd:******" + subinfo);
			String p_list = "";
			switch (castype) {
			case 1: // rcas
				if(isiptv) {
					result=rdrmapi.AddRemoveProduct(subinfo.getNewProductList(), smartcard,subinfo.getExpiryDate());
				}else {
				if (object.getCastype() == 1) {
					result = rc.VCSubscription(mso_id, pswd, subinfo, subinfo.getPackageInfo(),
							subinfo.getRemovePackageInfo(), subtype.SUBSCRIPTION_CHANGE);
//	                result="Success";
					System.out.println("result:" + result);
				} else if (object.getCastype() == pt.fcastype) {
					System.out.println("subinfo pack id " + subinfo.getPackageInfo());
					List<Integer> plist = new ArrayList<>();
					if (!subinfo.getPackageInfo().isEmpty()) {
						subinfo.getPackageInfo().forEach((pi) -> {
							plist.add(pi.getCasproductid());
						});
						result = rc.F_CAS_PACKAGE_ADD(castype, smartcard, is.intendto, plist,
								subinfo.getLastRechargedDate(), subinfo.getExpiryDate(), mso_id, pswd);
					}
				}
				}
				break;
			case 2: // gocas
				List<SmartcardPackage> pack_remove = new ArrayList<>();
				pack_remove = smartcardpackageRepository.getallactivepackdetails(smartcard);
				result = gc.entitlementUpdate(smartcard, pack_remove, subinfo);
				break;
			case 3: // abv cas
				String ppid = c.getmaster(castype).getGroupId();// for default value program provider id for saitv
				String startdate = c.getcurrentdatetime();
				result = abv.EntitleUpdation(ppid, smartcard, startdate, subinfo.getExpiryDate(),
						subinfo.getExpiryDate(), subinfo.getMsoIncomes());
				
//				result="Success";
				
				break;
			case 4:// telecas
				int cardno = Integer.parseInt(object.getBoxid());
				int res = tc.addEntitlement6_0(cardno, subinfo.getPackageInfo(), subinfo.getExpiryDate());
				if (res == 0) {
					result = "Success";
				} else {
					result = "Failed in Telecas ";
				}
				break;
			case 5: // KVCAS

				for (Integer s : addonlist) {
					p_list += String.valueOf(s) + ",";
				}
				p_list = p_list.endsWith(",") ? p_list.substring(0, p_list.length() - 1) : p_list;
				List<Integer> productlist = packagemasterRepository.getCasProductList(p_list, castype);
				result = kv.add_product(Integer.parseInt(smartcard), productlist, subinfo.getExpiryDate());

				break;

			case 6: // ICAS
				List<PackageInformation> pack_info = subinfo.getPackageInfo();
				String cus_id = subscriberaccountsRepository.findBySmartcard(smartcard).getCustomerid();
				String transaction_id = "0";
				for (PackageInformation pi : pack_info) {
					if (pi.getProducttype() == 1 || pi.getProducttype() == 2) {
						transaction_id = ic.enablePackageSubscription(String.valueOf(cus_id),
								String.valueOf(pi.getCasproductid()), subinfo.getExpiryDate());
						if (!transaction_id.equalsIgnoreCase("Failed")) {
							result = "Success";
						} else {
							result = transaction_id;
							transaction_id = "0";
//							result = "Failed";
						}
					} else {
						result = ic.enableProductSubscription(String.valueOf(cus_id),
								String.valueOf(pi.getCasproductid()), subinfo.getExpiryDate());
					}
				}
				break;
			case 7: // ensurity cas
				String current_product_list = c.GetCardCurrentChannellist(smartcard, useragent);
				p_list = addonlist.stream().map((s) -> String.valueOf(s) + ",").reduce(p_list, String::concat);
				p_list = p_list.replaceAll(",$", "");
				current_product_list += p_list;
				List<PackageInformation> content = packagemasterRepository.getPackageInfo(current_product_list,
						castype);
				int flag = 1;
				String operator_name = smartcardallocationRepository.getOperatorName(smartcard);
				String expiry_date = Dateformat.ymdhmss(subinfo.getExpiryDate());
				ResponceObject responce = ec.sendAuthorization(Integer.parseInt(smartcard), operator_name, content,
						expiry_date, flag);
				result = responce.getResponce();
				break;

			case 9:// safeview cas
				result = svcas.PurchaseOrDeactivation(smartcard, subinfo.getPackageInfo(), castype, 0);// activation
				break;

			default:
				result = "Not Availble for this CAS";
				break;
			}
			System.out.println("responce is -------" + result);
			if (result.contains("Success")) {
				result = "Success";
			}
		} catch (Exception e) {
			System.out.println("product add cas api " + e.getMessage());
		}
		return result;
	}

//		public void productrefresh(int type,String smartcard,int userAgent,int packageid) {
//			try {
//				
//				
//				SmartcardAllocation object=c.getSmartcardAllocationBySmartcard(smartcard);
//						
//				switch(type) {
//				case 4:
//					  String productlist =c.GetCardCurrentChannellist(smartcard,userAgent);
//					  List<SmartcardPackageDTO>removed_products_list=new ArrayList<>();
//	                  int days = c.getRemainingCardDays(smartcard);
//	                  
//	                  int opid =object.getOperatorid();
//	                  
//	                  if (!productlist.equals("0")) {
//
//	                      if (c.checkIsFullRefund(opid)) {
//	                          days++;
//	                      }
//	                      removed_products_list =smartcardpackageRepository.removePackageIdBysmartcard(object.getCastype(),smartcard);
//	                  }
//	                  break;
//				case 6:
//	               
//
//					Map<String, Integer> pack_list = new HashMap<>();
//					String productlst=c.getAvailableProduct(object.getOperatorid(),pt.basetype,object.getCastype(),smartcard,packageid);
//					List<PackageMaster> packobj = packagemasterRepository.getAllBaseByCastypeTypeAndProductList(object.getCastype(),pt.basetype,productlst);
//					for (PackageMaster p : packobj) {
//	                     pack_list.put(p.getProductname() + "(" + p.getReferenceid() + ")", p.getId());
//	                 }
//	                break;
//				}
//				
//			}catch(Exception e) {
//				System.out.println("smartcard confirmation  "+e.getMessage());
//			}
//		}

	// manage package not expiry package updation
	public String NotExpiryManagagePackageUpdation(String smartcard, List<Integer> channellist, double amount,
			int useragent, String remarks, int retailer_id, int type, boolean iscollected, String ip, double dayperview,
			int viewabledays, int user_id, int plantype, String plan, String comment, double dueamount,
			double paidamount, int billtype, Long userid, String username) {
		String result = "";

		try {
			System.out.println("smartcard:" + smartcard + "channellist:" + channellist + "amount:" + amount
					+ "useragent:" + useragent + "remarks:" + remarks + "retaielrid:" + retailer_id + "iscollected:"
					+ iscollected + "ip:" + ip + "dayperview:" + dayperview + "viewabledays:" + viewabledays + "user_id"
					+ user_id);
			SubscriberAccountsDTO sub = c.getSubscriberAccount(smartcard);

			int castype = sub.getCastype();
			SubscriberInfo subinfo = new SubscriberInfo();// pobj.addAddonPackagenew(smartcard, addonlist, amount,
															// useragent);
			subinfo = packobj.firsttimeactivation(smartcard, is.initial_integer_value, amount, useragent, retailer_id,
					type, viewabledays, dayperview, ip, remarks, channellist, plantype, plan);// this
			// calculation
			// is based on
			// channellist so packaged id passed
			// to 0
			System.out.println("subinfomanagepackagenotexpiry:" + subinfo);
			boolean isEmi = c.checkEmiStatus(smartcard);
			SmartcardAllocation object = c.getSmartcardAllocationBySmartcard(smartcard);
			int sub_id = c.getSubId_By_Smartcard(smartcard);
			SubscriberAccountsDTO sut = c.getSubscriberAccount(smartcard);
			int cus_id = sut.getCustomerid() != null && !sut.getCustomerid().equals("NULL")
					? Integer.parseInt(sut.getCustomerid())
					: 0;

			String operator_name = c.getSubscriberMstDetailsbySubId(sub_id).getOperatorname();
			String newpackagelist = "";
			for (Integer i : channellist) {
				newpackagelist += i + ",";
			}
			newpackagelist = newpackagelist.endsWith(",") ? newpackagelist.substring(0, newpackagelist.length() - 1)
					: newpackagelist;

			boolean checkBal = false;

			checkBal = c.checkUseragentBalance(useragent, smartcard, newpackagelist, retailer_id, subinfo);

			if (plantype == 1) {
				List<Double> discount_amounts = c.GET_DISCOUNT_DETAILS(subinfo.getOpId(), smartcard,
						String.valueOf(subinfo.getNewProductList()), 0, plantype, plan, retailer_id, useragent, 0);
				subinfo.setBasePackCusAmount(discount_amounts.get(0));
				subinfo.setCustomerPayAmount(discount_amounts.get(1));
			}
			if (useragent == 4) {
				List<Double> discount_amounts = c.GET_DISCOUNT_DETAILS(subinfo.getOpId(), smartcard,
						String.valueOf(subinfo.getNewProductList()), 0, plantype, plan, retailer_id, useragent, 0);
				subinfo.setDiscountCusAmount(discount_amounts.get(2));

			}

			if (isEmi) {
				double Olddue_amount = 0;

				double emi_amt = 0;
				String EMIAmt = df3.format(c.getPerDayEMIAmt(smartcard) * subinfo.getDays());
				emi_amt = Double.valueOf(EMIAmt);
				System.out.println(" emi amount iss" + emi_amt);
				Olddue_amount = c.getDueAmount(smartcard);

				if (emi_amt <= Olddue_amount) {

					if (checkBal) {

						result = NotExpiryManagePackageProcess(castype, smartcard, subinfo, object, sut, amount,
								retailer_id, cus_id, operator_name, useragent, remarks, iscollected, sub_id, user_id,
								comment, plantype, plan, dueamount, paidamount, billtype, ip, userid, username);

					} else {
						result = "Please Recharge";
					}
				} else {
					double perDayAmt = pt.bulkperdayemiAmount;
					double activateDays = Olddue_amount / perDayAmt;
					int days = (int) activateDays;
					result = "Activate For  " + days + " Days Only";
				}
			} else {

				if (checkBal) {

					result = NotExpiryManagePackageProcess(castype, smartcard, subinfo, object, sut, amount,
							retailer_id, cus_id, operator_name, useragent, remarks, iscollected, sub_id, user_id,
							comment, plantype, plan, dueamount, paidamount, billtype, ip, userid, username);

				} else {
					result = "Please Recharge";
				}
			}
		} catch (Exception e) {
			result = e.getMessage();
			System.out.println("Exception in CAS_API.manage package not expiry recharge:" + e.getMessage());
		}
		return result;
	}

	private String NotExpiryManagePackageProcess(int castype, String smartcard, SubscriberInfo subinfo,
			SmartcardAllocation object, SubscriberAccountsDTO sub, double amount, int retailer_id, int cus_id,
			String operator_name, int useragent, String remarks, boolean iscollected, int sub_id, int user_id,
			String comment, int plantype, String plan, double dueamount, double paidamount, int billtype, String ip,
			Long userid, String username) {
		String result = "";
		String transaction_id = "0";
		try {

			boolean isretailer_wallet = false;
			if (useragent == 4) {
				System.out.println("retailer id --" + retailer_id);
				isretailer_wallet = c.checkWalletBalance(retailer_id);

			}

			switch (castype) {
			case 1: // rcas
if(isiptv) {
					
					result=rdrmapi.updatePackageToVC(subinfo.getNewProductList(),smartcard,subinfo.getExpiryDate());

					}else {
				if (object.getCastype() == 1) {
					System.out.println("11 cas");
					result = rc.VCSubscription(mso_id, pswd, subinfo, subinfo.getPackageInfo(),
							subinfo.getRemovePackageInfo(), subtype.SUBSCRIPTION_CHANGE);
				} else if (object.getCastype() == 8) {
					List<Integer> p_list = new ArrayList<>();
					if (!subinfo.getPackageInfo().isEmpty()) {
						subinfo.getPackageInfo().forEach((pi) -> {
							p_list.add(pi.getCasproductid());
						});
						result = rc.F_CAS_PACKAGE_ADD(8, smartcard, "cardonly", p_list, subinfo.getLastRechargedDate(),
								subinfo.getExpiryDate(), mso_id, pswd);
					}
				}
					}
				break;
			case 2: // gocas

				List<SmartcardPackage> pack_remove = new ArrayList<>();
				pack_remove = c.getallProduct_details(smartcard, castype);

				result = gc.entitlementUpdate(smartcard, pack_remove, subinfo);
				break;
			case 3: // abv cas
				String ppid = c.getmaster(castype).getGroupId();
				
				pack_remove = c.getallactiveBasepackdetailsforabv(smartcard, castype);

				for (SmartcardPackage pack : pack_remove) {

					abv.EntitleCancel(ppid, smartcard, pack.getUpdateddate(), pack.getExpirydate(),
							pack.getCasproductid());
				}

				String startdate = Dateformat.getcurrentdatetime();

				result = abv.EntitleUpdation(ppid, smartcard, startdate, subinfo.getExpiryDate(),
						subinfo.getExpiryDate(), subinfo.getPackageInfo());

//				result="Success";
				
				
				break;
			case 4:// telecas
				int cardno = Integer.parseInt(object.getBoxid());
				int res = tc.addEntitlement6_0(cardno, subinfo.getPackageInfo(), subinfo.getExpiryDate());
//                    System.out.println("telecas package_add reslut:" + res);
				if (res == 0) {
					result = "Success";
//                        System.out.println("Successfully activated Telecast Box");
				} else {
					result = "Failed in Telecas ";
				}
				break;
			case 5: // KVCAS
				for (PackageInformation p : subinfo.getPackageInfo()) {
					result = kv.delete_entitlement(Integer.parseInt(smartcard), p.getCasproductid());
				}

				result = kv.add_entitle(Integer.parseInt(smartcard), subinfo.getPackageInfo(), subinfo.getExpiryDate());
				break;

			case 6:// ICAS

				for (PackageInformation pi : subinfo.getPackageInfo()) {
					switch (pi.getProducttype()) {

					case 1:

//						result = ic.Disable(1, pi.getCasproductid(), smartcard, 6);
						result = "Success";
						if (result.equals("Success")) {

							transaction_id = ic.enablePackageSubscription(String.valueOf(cus_id),
									String.valueOf(pi.getCasproductid()), subinfo.getExpiryDate());
							if (!transaction_id.equalsIgnoreCase("Failed")) {
								result = "Success";
							} else {
								result = transaction_id;
								transaction_id = "0";
//								result = "Failed";
							}
						}
						break;

					case 2:

//						result = ic.Disable(1, pi.getCasproductid(), smartcard, 6);
						result = "Success";
						if (result.equals("Success")) {

							result = ic.enablePackageSubscription(String.valueOf(cus_id),
									String.valueOf(pi.getCasproductid()), subinfo.getExpiryDate());
							if (!result.equalsIgnoreCase("Failed")) {
								result = "Success";
							} else {
//								result = "Failed";
								result = result;
							}
						}
						break;

					case 3:
//						result = ic.Disable(1, pi.getCasproductid(), smartcard, 10);
						result = "Success";
						if (result.equals("Success")) {
							result = ic.enableProductSubscription(String.valueOf(cus_id),
									String.valueOf(pi.getCasproductid()), subinfo.getExpiryDate());
						}
						break;
					}
				}

				if (result.contains("Failed")) {

					String b_id = c.getSmartcardAllocationBySmartcard(smartcard).getBoxid();

					String enableSTBActivation = ic.enableSTBActivation(smartcard, b_id);
					System.out.println("IcasenableSTBActivation: " + enableSTBActivation);

					if (enableSTBActivation.equalsIgnoreCase("Success")) {

						for (PackageInformation pi : subinfo.getPackageInfo()) {
							switch (pi.getProducttype()) {

							case 1:

//                         result = ic.Disable(1, pi.getCas_product_id(), smartcard, 6);
								result = "Success";
								if (result.equals("Success")) {

									transaction_id = ic.enablePackageSubscription(String.valueOf(cus_id),
											String.valueOf(pi.getCasproductid()), subinfo.getExpiryDate());
									if (!transaction_id.equalsIgnoreCase("Failed")) {
										result = "Success";
									} else {
										transaction_id = "0";
										result = "Failed";
									}
								}
								break;

							case 2:
								result = "Success";
//                         result = ic.Disable(1, pi.getCas_product_id(), smartcard, 6);
								if (result.equals("Success")) {

									result = ic.enablePackageSubscription(String.valueOf(cus_id),
											String.valueOf(pi.getCasproductid()), subinfo.getExpiryDate());
									if (!result.equalsIgnoreCase("Failed")) {
										result = "Success";
									} else {
										result = "Failed";
									}
								}
								break;

							case 3:
								result = "Success";
//                         result = ic.Disable(1, pi.getCas_product_id(), smartcard, 10);
								if (result.equals("Success")) {
									result = ic.enableProductSubscription(String.valueOf(cus_id),
											String.valueOf(pi.getCasproductid()), subinfo.getExpiryDate());
								}
								break;
							}
						}

					}

				}

				break;
			case 7: // ensurity cas
				int flag = 1;

				System.out.println(
						Integer.parseInt(smartcard) + "," + operator_name + "," + subinfo.getExpiryDate() + "," + flag);
				ResponceObject responce = ec.sendAuthorization(Integer.parseInt(smartcard), operator_name,
						subinfo.getPackageInfo(), subinfo.getExpiryDate(), flag);
				result = responce.getResponce();
//                    System.out.println("RECHARGE sendAuthorization: " + result);
				break;
			default:
				result = "Not Avilable for this CAS";
				break;

			}
			if (result.contains("Success")) {
				result = "Success";
			}

			if (result.contains("Success")) {
//                System.out.println("subinfo.getLcoIncomes():" + subinfo.getLcoIncomes().size());

				if (useragent == 10) {

					packobj.recharge_logUser(smartcard, castype, subinfo.getLcoIncomes(), subinfo.getExpiryDate(),
							useragent, remarks, user_id, is.remarkproductadd, iscollected,plantype,plan,retailer_id);

					packobj.insertSubscriberRechargeLogQR(castype, smartcard, subinfo.getExpiryDate(),
							subinfo.getLcoIncomes(), remarks, result, user_id, subinfo.getCustomerPayAmount(),plantype,plan,useragent,retailer_id);
				}

				else if (useragent == 4 && !(isretailer_wallet)) {

					if (!subinfo.getLcoIncomes().isEmpty()) {
						packobj.rechargeLogRefundToLco(smartcard, castype, subinfo.getLcoIncomes(),
								subinfo.getExpiryDate(), useragent, remarks + " Emp()", retailer_id,
								is.remarkproductadd, iscollected, plantype, plan);
					}
//                System.out.println("subinfo.getMsoIncomes():" + subinfo.getMsoIncomes().size());
					if (!subinfo.getMsoIncomes().isEmpty()) {

						packobj.recharge_logDetectFromlco(smartcard, castype, subinfo.getMsoIncomes(),
								subinfo.getExpiryDate(), useragent, remarks + " Emp()", retailer_id,
								is.remarkproductadd, iscollected, comment, plantype, plan);
					}
				} else if (useragent != 4) {

					if (!subinfo.getLcoIncomes().isEmpty()) {
						packobj.rechargeLogRefundToLco(smartcard, castype, subinfo.getLcoIncomes(),
								subinfo.getExpiryDate(), useragent, remarks, retailer_id, is.remarkproductadd,
								iscollected, plantype, plan);
					}
//		                System.out.println("subinfo.getMsoIncomes():" + subinfo.getMsoIncomes().size());
					if (!subinfo.getMsoIncomes().isEmpty()) {

						packobj.recharge_logDetectFromlco(smartcard, castype, subinfo.getMsoIncomes(),
								subinfo.getExpiryDate(), useragent, remarks, retailer_id, is.remarkproductadd,
								iscollected, comment, plantype, plan);
					}

				}

				System.out.println("opid:" + subinfo.getOpId());
				boolean checkdisunderlco = operatorRepository.checkIsDistributorUnderLco(subinfo.getOpId()) > 0;
				if (checkdisunderlco) {
					int distributorid = operatorRepository.getDistributorId(subinfo.getOpId());

					if (useragent == 10) {
						packobj.recharge_logDetectFromDistributor(smartcard, castype, subinfo.getLcoIncomes(),
								subinfo.getExpiryDate(), useragent, remarks, distributorid, subinfo.getOpId(),
								is.remarkproductadd);
					} else {
						packobj.recharge_logDetectFromDistributor(smartcard, castype, subinfo.getMsoIncomes(),
								subinfo.getExpiryDate(), useragent, remarks, distributorid, subinfo.getOpId(),
								is.remarkproductadd);
					}
				}

				c.insert_bill_log(smartcard, sub_id, subinfo.getOpId(), BigDecimal.valueOf(dueamount),
						BigDecimal.valueOf(paidamount), subinfo.getNewProductList(), subinfo.getExpiryDate(), billtype,
						useragent, remarks, retailer_id, is.rechargeRemarks);
				c.smartcardRechargeInsert(subinfo, useragent, remarks, is.productremarks);

				for (PackageInformation sp : subinfo.getPackageInfo()) {

					switch (sp.getProducttype()) {
					case 1:

//                            System.out.println("PRODUCT ID: " + sp.getPackage_id());
						baselog(smartcard, sp.getPackageid(), subinfo.getExpiryDate(), object.getCastype(),
								is.productremarks, transaction_id);
						break;
					case 2:
						addonlog(smartcard, subinfo.getExpiryDate(), sp.getPackageid(), object.getCastype());
						break;
					case 3:
						alacartelog(smartcard, subinfo.getExpiryDate(), sp.getReferenceid(), object.getCastype());
						break;
					default:
						break;
					}

				}
//                System.out.println("All product log finished");

				// subscriber balance update with discount
				int check_sublcorate = c.CheckSublcoDiscount(retailer_id);
				SmartcardPackage spa = smartcardpackageRepository.getBySmartcard(smartcard);
				int newPackageId = spa != null ? spa.getPackageid() : 0;// for getting base id
				if (useragent == 5) {
					packobj.insertSubscriberRechargeLogPackage(castype, smartcard, subinfo.getExpiryDate(),
							subinfo.getLcoIncomes(), remarks, result, "", subinfo.getCustomerPayAmount(),retailer_id,plantype,plan,useragent);
				} else if (useragent == 4 && isretailer_wallet && check_sublcorate == 1) {
					packobj.recharge_logDetectFromretailerWithAll(castype, smartcard, subinfo.getExpiryDate(), subinfo,
							remarks, result, "", retailer_id, subinfo.getSublcoAmount(),plantype,plan,useragent);

				} else if (useragent == 4 && isretailer_wallet && check_sublcorate == 0) {
					packobj.recharge_logDetectFromretailer(castype, smartcard, subinfo.getExpiryDate(), subinfo,
							remarks, result, "", retailer_id, subinfo.getSublcoAmount(),plantype,plan,useragent);

				}
				if (useragent == 4 && isretailer_wallet && check_sublcorate == 1) {
					packobj.recharge_logDetectFromOperator(smartcard, castype, subinfo, subinfo.getExpiryDate(),
							useragent, remarks, retailer_id, is.productremarks, is.false_isactive, newPackageId,
							comment);

				} else if (useragent == 4 && isretailer_wallet && check_sublcorate == 0) {
					packobj.recharge_logDetectFromOperatortoProductAddCus(smartcard, castype, subinfo,
							subinfo.getExpiryDate(), useragent, remarks, String.valueOf(retailer_id), is.productremarks,
							is.false_isactive, newPackageId, comment);

				}

				if (useragent == 4 && isretailer_wallet && check_sublcorate == 1 && newPackageId == 0) {
					packobj.recharge_logDetectFromOperatortoProductAdd(smartcard, castype, subinfo,
							subinfo.getExpiryDate(), useragent, remarks, String.valueOf(retailer_id), is.productremarks,
							is.false_isactive, is.initial_integer_value, comment);
				}
				c.update_subscriber_accounts_change_base(subinfo);

				MsoMaster m = c.getMsoMaster();
				Operator op = operatorRepository.getOperatorByOperatorId(object.getOperatorid());
				if (m.isIsmsoSmsService() && op.isIssmsService()) {
					SubscriberDTO subs = subscribermstRepository.getSubDetailsBySubId(object.getSubid());
					boolean msres = c.sendSms(subinfo.getCustomerPayAmount(), String.valueOf(op.getContactnumber1()),
							ip, userid, is.smspackagerechargetype, subs.getMobileno(), username, smartcard);

				}
			}

		} catch (Exception e) {
			System.out.println("Exception in casapi NotExpiryManagePackageProcess Exception:" + e.getMessage());
		}
		return result;

	}

	public String ExpiryManagePackageUpdation(String smartcard, List<Integer> channellist, double amount, int useragent,
			String remarks, int retailerid, boolean iscollected, int type, String ip, int viewabledays,
			double dayperview, int user_id, int plantype, String plan, String comment, double dueamount,
			double paidamount, int billtype, Long userid, String username) {
		String result = "";

		try {

			System.out.println("amount:" + amount + "dayperview:" + dayperview + "viewabledays:" + viewabledays);
			int castype = c.getSubscriberAccount(smartcard).getCastype();
			SubscriberInfo subinfo = packobj.firsttimeactivation(smartcard, is.initial_integer_value, amount, useragent,
					retailerid, type, viewabledays, dayperview, ip, remarks, channellist, plantype, plan);

			System.out.println("subinfo in expiry manage process:" + subinfo);

			SmartcardAllocation object = c.getSmartcardAllocationBySmartcard(smartcard);
			SubscriberMst sub = c.getSubscriberMstDetailsbySubId(object.getSubid());
			SubscriberAccountsDTO sudetails = c.getSubscriberAccount(smartcard);
			System.out.println("subdetails*************:" + sudetails);
			System.out.println("customerid*************:" + sudetails.getCustomerid());
			int cus_id = sudetails.getCustomerid() != null && !sudetails.getCustomerid().equals("NULL")
					? Integer.parseInt(sudetails.getCustomerid())
					: 0;
			String operator_name = sub.getOperatorname();
			System.out.println("operatorname:***********" + operator_name + "cusid:" + cus_id);
			int sub_id = sub.getId();
			boolean isEmi = c.checkEmiStatus(smartcard);

			String newpackagelist = "";
			for (Integer i : channellist) {
				newpackagelist += i + ",";
			}
			newpackagelist = newpackagelist.endsWith(",") ? newpackagelist.substring(0, newpackagelist.length() - 1)
					: newpackagelist;
			boolean checkBal = false;

			checkBal = c.checkUseragentBalance(useragent, smartcard, newpackagelist, retailerid, subinfo);

			if (plantype == 1) {
				List<Double> discount_amounts = c.GET_DISCOUNT_DETAILS(subinfo.getOpId(), smartcard,
						String.valueOf(subinfo.getNewProductList()), 0, plantype, plan, retailerid, useragent, 0);
				subinfo.setBasePackCusAmount(discount_amounts.get(0));
				subinfo.setCustomerPayAmount(discount_amounts.get(1));
				subinfo.setWithoutBaseAmount(discount_amounts.get(3));
				subinfo.setSublcoAmount(discount_amounts.get(4));
				System.out.println("sublcoamount:" + subinfo.getSublcoAmount());

			}
			if (useragent == 4) {
				if (plantype == 1) {
					List<Double> discount_amounts = c.GET_DISCOUNT_DETAILS(subinfo.getOpId(), smartcard,
							String.valueOf(subinfo.getNewProductList()), 0, plantype, plan, retailerid, useragent, 0);
					subinfo.setDiscountCusAmount(discount_amounts.get(2));

				}

			}

			if (isEmi) {
				double Olddue_amount = 0;
				double New_due_amount = 0;
				double emi_amt = 0;
				String EMIAmt = df3.format(c.getPerDayEMIAmt(smartcard) * subinfo.getDays());
				emi_amt = Double.valueOf(EMIAmt);
				System.out.println(" emi amount iss" + emi_amt);
				Olddue_amount = c.getDueAmount(smartcard);

				if (emi_amt <= Olddue_amount) {

					if (checkBal) {

						result = ExpiryManagePackageProcess(castype, smartcard, subinfo, sudetails, object, cus_id,
								sub_id, remarks, operator_name, retailerid, useragent, iscollected, amount, user_id,
								comment, plantype, plan, dueamount, paidamount, billtype, ip, userid, username);

					} else {
						result = "Please Recharge";
					}
				} else {
					double perDayAmt = pt.bulkperdayemiAmount;
					double activateDays = Olddue_amount / perDayAmt;
					int days = (int) activateDays;
					result = "Activate For  " + days + " Days Only";
				}
			} else {

				if (checkBal) {

					System.out.println("castype check bal******:" + castype);
					result = ExpiryManagePackageProcess(castype, smartcard, subinfo, sudetails, object, cus_id, sub_id,
							remarks, operator_name, retailerid, useragent, iscollected, amount, user_id, comment,
							plantype, plan, dueamount, paidamount, billtype, ip, userid, username);

				} else {
					result = "Please Recharge";
				}
			}
		} catch (Exception e) {
			result = e.getMessage();
			System.out.println("Exception in casapi expiry manage package updation :" + e.getMessage());
		}
		return result;
	}

	public String ExpiryManagePackageProcess(int castype, String smartcard, SubscriberInfo subinfo,
			SubscriberAccountsDTO sudetails, SmartcardAllocation object, int cus_id, int sub_id, String remarks,
			String operator_name, int retailerid, int useragent, boolean iscollected, double amount, int user_id,
			String comment, int plantype, String plan, double dueamount, double paidamount, int billtype, String ip,
			Long userid, String username) {
		String result = "";
		String transaction_id = "0";
		try {

			System.out.println("subinfo expiry manage package process:" + subinfo);
			boolean isretailer_wallet = false;
			if (useragent == 4) {
				System.out.println("retailer id --" + retailerid);
				isretailer_wallet = c.checkWalletBalance(retailerid);

			}
			System.out.println("isretaielrwallet:" + isretailer_wallet);
			switch (castype) {
			case 1: // rcas
				if(isiptv) {
					result=rdrmapi.updatePackageToVC(subinfo.getNewProductList(),smartcard,subinfo.getExpiryDate());
					}else {
//                    if (new subscriber_accountsDB().checkTriggeredDelay(smartcard, 30)) {
				if (object.getCastype() == pt.rcastype) {
					result = rc.VCSubscription(mso_id, pswd, subinfo, subinfo.getPackageInfo(),
							subinfo.getRemovePackageInfo(), subtype.SUBSCRIPTION_CHANGE);
				} else if (object.getCastype() == pt.fcastype) {
					List<Integer> p_list = new ArrayList<>();
					if (!subinfo.getPackageInfo().isEmpty()) {
						subinfo.getPackageInfo().forEach((pi) -> {
							p_list.add(pi.getCasproductid());
						});
						result = rc.F_CAS_PACKAGE_ADD(pt.fcastype, smartcard, is.intendto, p_list,
								subinfo.getLastRechargedDate(), subinfo.getExpiryDate(), mso_id, pswd);
					}
				}
					}
				break;
			case 2: // gocas

				List<SmartcardPackage> pack_remove = new ArrayList<>();
				pack_remove = c.getallProduct_details(smartcard, castype);

				result = gc.entitlementUpdate(smartcard, pack_remove, subinfo);
				break;
			case 3: // abv cas
				String ppid = c.getmaster(castype).getGroupId();

				String startdate = c.getcurrentdatetime();
				result = abv.EntitleUpdation(ppid, smartcard, startdate, subinfo.getExpiryDate(),
						subinfo.getExpiryDate(), subinfo.getPackageInfo());
				
				
//				result="Success";

				break;
			case 4:// telecas
				int cardno = Integer.parseInt(object.getBoxid());
				int res = tc.addEntitlement6_0(cardno, subinfo.getPackageInfo(), subinfo.getExpiryDate());
//                    System.out.println("telecas package_add reslut:" + res);
				if (res == 0) {
					result = "Success";
//                        System.out.println("Successfully activated Telecast Box");
				} else {
					result = "Failed in Telecas ";
				}
				break;
			case 5: // KVCAS
				String caneled = kv.delete_all_entitle(Integer.parseInt(smartcard));
				if (caneled.equalsIgnoreCase("Success")) {
					result = kv.add_entitle(Integer.parseInt(smartcard), subinfo.getPackageInfo(),
							subinfo.getExpiryDate());
				}

				break;

			case 6:// ICAS

				// new icas expiry box need to send activation and package subscription

				String enableSTBActivation = ic.enableSTBActivation(smartcard, object.getBoxid());

				if (enableSTBActivation.equalsIgnoreCase("Success")) {

					for (PackageInformation pi : subinfo.getPackageInfo()) {
						switch (pi.getProducttype()) {
						case 1:
							transaction_id = ic.enablePackageSubscription(String.valueOf(cus_id),
									String.valueOf(pi.getCasproductid()), subinfo.getExpiryDate());
							if (!transaction_id.equalsIgnoreCase("Failed")) {
								result = "Success";
							} else {
								result = transaction_id;
								transaction_id = "0";
//								result = "Failed";
							}
							break;
						case 2:
							result = ic.enablePackageSubscription(String.valueOf(cus_id),
									String.valueOf(pi.getCasproductid()), subinfo.getExpiryDate());
							if (!result.equalsIgnoreCase("Failed")) {
								result = "Success";
							} else {
//								result = "Failed";
								result = result;
							}
							break;
						case 3:
							result = ic.enableProductSubscription(String.valueOf(cus_id),
									String.valueOf(pi.getCasproductid()), subinfo.getExpiryDate());
							break;
						}
					}
				}
				break;
			case 7: // ensurity cas
				int flag = 1;

				System.out.println(
						Integer.parseInt(smartcard) + "," + operator_name + "," + subinfo.getExpiryDate() + "," + flag);
				ResponceObject responce = ec.sendAuthorization(Integer.parseInt(smartcard), operator_name,
						subinfo.getPackageInfo(), subinfo.getExpiryDate(), flag);
				result = responce.getResponce();
//                    System.out.println("RECHARGE sendAuthorization: " + result);
				break;
			default:
				result = "Not Avilable for this CAS";
				break;

			}

			if (result.contains("Success")) {
				result = "Success";
			}

			if (result.contains("Success")) {
//               
//                System.out.println("subinfo.getLcoIncomes():" + subinfo.getLcoIncomes().size());

				if (useragent == 10) {

					packobj.recharge_logUser(smartcard, castype, subinfo.getLcoIncomes(), subinfo.getExpiryDate(),
							useragent, remarks, user_id, is.remarkproductadd, iscollected,plantype,plan,retailerid);
					packobj.insertSubscriberRechargeLogQR(castype, smartcard, subinfo.getExpiryDate(),
							subinfo.getLcoIncomes(), remarks, result, user_id, subinfo.getCustomerPayAmount(),plantype,plan,useragent,retailerid);

				} else if (useragent == 4 && !(isretailer_wallet)) {

					if (!subinfo.getLcoIncomes().isEmpty()) {
						packobj.rechargeLogRefundToLco(smartcard, castype, subinfo.getLcoIncomes(),
								subinfo.getExpiryDate(), useragent, remarks + " Emp()", retailerid, is.remarkproductadd,
								iscollected, plantype, plan);
					}
					System.out.println("subinfo.getMsoIncomes():" + subinfo.getMsoIncomes().size());
					if (!subinfo.getMsoIncomes().isEmpty()) {

						packobj.recharge_logDetectFromlco(smartcard, castype, subinfo.getMsoIncomes(),
								subinfo.getExpiryDate(), useragent, remarks + " Emp()", retailerid, is.remarkproductadd,
								iscollected, comment, plantype, plan);
					}
				} else if (useragent != 4) {

					if (!subinfo.getLcoIncomes().isEmpty()) {
						packobj.rechargeLogRefundToLco(smartcard, castype, subinfo.getLcoIncomes(),
								subinfo.getExpiryDate(), useragent, remarks, retailerid, is.remarkproductadd,
								iscollected, plantype, plan);
					}
//                System.out.println("subinfo.getMsoIncomes():" + subinfo.getMsoIncomes().size());
					if (!subinfo.getMsoIncomes().isEmpty()) {

						packobj.recharge_logDetectFromlco(smartcard, castype, subinfo.getMsoIncomes(),
								subinfo.getExpiryDate(), useragent, remarks, retailerid, is.remarkproductadd,
								iscollected, comment, plantype, plan);
					}

				}

				boolean checkdisunderlco = operatorRepository.checkIsDistributorUnderLco(subinfo.getOpId()) > 0;
				if (checkdisunderlco) {
					int distributorid = operatorRepository.getDistributorId(subinfo.getOpId());

					if (useragent == 10) {
						packobj.recharge_logDetectFromDistributor(smartcard, castype, subinfo.getLcoIncomes(),
								subinfo.getExpiryDate(), useragent, remarks, distributorid, subinfo.getOpId(),
								is.remarkproductadd);
					} else {

						packobj.recharge_logDetectFromDistributor(smartcard, castype, subinfo.getMsoIncomes(),
								subinfo.getExpiryDate(), useragent, remarks, distributorid, subinfo.getOpId(),
								is.remarkproductadd);
					}
				}

//				packobj.insert_bill_log(smartcard, sub_id, subinfo.getOpId(), is.initial_double_value, amount,
//						subinfo.getNewProductList(), subinfo.getExpiryDate(), sudetails.getStatus(), useragent, remarks,
//						String.valueOf(retailerid), is.rechargeExpiryremarks);

				c.insert_bill_log(smartcard, sub_id, subinfo.getOpId(), BigDecimal.valueOf(dueamount),
						BigDecimal.valueOf(paidamount), subinfo.getNewProductList(), subinfo.getExpiryDate(), billtype,
						useragent, remarks, retailerid, is.rechargeExpiryremarks);

				c.smartcardRechargeInsert(subinfo, useragent, remarks, is.productremarks);

				for (PackageInformation sp : subinfo.getPackageInfo()) {
					if (sp.getProducttype() == pt.basetype) {

						baselog(smartcard, sp.getPackageid(), subinfo.getExpiryDate(), object.getCastype(),
								is.BaseAddonAddRemarks, transaction_id);
					}
					if (sp.getProducttype() == pt.addontype) {
						addonlog(smartcard, subinfo.getExpiryDate(), sp.getPackageid(), object.getCastype());
					} else if (sp.getProducttype() == pt.channeltype) {
						alacartelog(smartcard, subinfo.getExpiryDate(), sp.getReferenceid(), object.getCastype());
					}
					Thread.sleep(100);
				}
				c.update_subscriber_accounts_change_base(subinfo);// subscriber balance update with discount
				int check_sublcorate = c.CheckSublcoDiscount(retailerid);
				System.out.println("checksublcorate:" + check_sublcorate);
				SmartcardPackage spa = smartcardpackageRepository.getBySmartcard(smartcard);
				int newPackageId = spa != null ? spa.getPackageid() : 0;// for getting base id
				if (useragent == 5) {
					packobj.insertSubscriberRechargeLogPackage(castype, smartcard, subinfo.getExpiryDate(),
							subinfo.getLcoIncomes(), remarks, result, "", subinfo.getCustomerPayAmount(),retailerid,plantype,plan,useragent);
				}

				else if (useragent == 4 && isretailer_wallet && check_sublcorate == 1) {
					packobj.recharge_logDetectFromretailerWithAll(castype, smartcard, subinfo.getExpiryDate(), subinfo,
							remarks, result, "", retailerid, subinfo.getSublcoAmount(),plantype,plan,useragent);

				} else if (useragent == 4 && isretailer_wallet && check_sublcorate == 0) {
					packobj.recharge_logDetectFromretailer(castype, smartcard, subinfo.getExpiryDate(), subinfo,
							remarks, result, "", retailerid, subinfo.getSublcoAmount(),plantype,plan,useragent);

				}
				if (useragent == 4 && isretailer_wallet && check_sublcorate == 1) {
					packobj.recharge_logDetectFromOperator(smartcard, castype, subinfo, subinfo.getExpiryDate(),
							useragent, remarks, retailerid, is.productremarks, is.false_isactive, newPackageId,
							comment);

				} else if (useragent == 4 && isretailer_wallet && check_sublcorate == 0) {
					packobj.recharge_logDetectFromOperatortoProductAddCus(smartcard, castype, subinfo,
							subinfo.getExpiryDate(), useragent, remarks, String.valueOf(retailerid), is.productremarks,
							is.false_isactive, newPackageId, comment);

				}

				if (useragent == 4 && isretailer_wallet && check_sublcorate == 1 && newPackageId == 0) {
					packobj.recharge_logDetectFromOperatortoProductAdd(smartcard, castype, subinfo,
							subinfo.getExpiryDate(), useragent, remarks, String.valueOf(retailerid), is.productremarks,
							is.false_isactive, is.initial_integer_value, comment);
				}

				MsoMaster m = c.getMsoMaster();
				Operator op = operatorRepository.getOperatorByOperatorId(object.getOperatorid());
				if (m.isIsmsoSmsService() && op.isIssmsService()) {
					SubscriberDTO sub = subscribermstRepository.getSubDetailsBySubId(object.getSubid());
					boolean msres = c.sendSms(subinfo.getCustomerPayAmount(), String.valueOf(op.getContactnumber1()),
							ip, userid, is.smspackagerechargetype, sub.getMobileno(), username, smartcard);

				}
			}

		} catch (Exception e) {
			System.out.println("Exception in casapi ExpiryManagePackageProcess :" + e.getMessage());
		}
		return result;
	}

	public String smartcardChange(String oldsmartcard, String newsmartcard, String boxid, String ip, int castype,
			SubscriberInfo subinfo) throws ClassNotFoundException {
		String result = "failed";

		try {
			if (castype == dc.rcas) {
				result = rc.smartcardChange(castype, oldsmartcard, boxid, newsmartcard, 1, mso_id, pswd); // 4 th
																											// parameter
																											// changesttus=1
																											// means
																											// smartcard
																											// change
//	                result = "Success";

			} else if (castype == dc.abvcas) {
				String startdate = c.getcurrentdatetime();
				;
				String ppid = masterRepository.findByCastype(castype).getGroupId();
				SubscriberMst obj1 = subscribermstRepository.getBysmartcard(oldsmartcard);
				int cardstype = 3;
				result = abv.smart_card_adding(oldsmartcard, boxid, obj1.getCustomername(), obj1.getMobileno(),
						obj1.getMobileno(), obj1.getAddress(), obj1.getInstalladdress(), obj1.getEmail(), cardstype,
						obj1.getAddressproof());
				System.out.println("SMART ADDING RESPONSE: " + result);
				// end
				result = abv.remove_all_product(oldsmartcard);
				System.out.println("REMOVE ALL RESPONSE: " + result);
				if (result.contains("paused")) {
					result = abv.smart_card_resuming(oldsmartcard);
					System.out.println("RESUMING RESPONSE: " + result);
					result = abv.remove_all_product(oldsmartcard);
					System.out.println("REMOVE ALL RESPONSE: " + result);
				}

				System.out.println("startdate: " + startdate + " ppid: " + ppid);

				if (result.contains("Success")) {
					result = abv.smart_card_unbinding(oldsmartcard, ppid);
					System.out.println("UNBINDING RESPONSE: " + result);
					if (result.contains("Success")) {
						result = abv.smart_card_binding(newsmartcard, boxid, ppid);
						System.out.println("BINDING RESPONSE: " + result);
						if (result.contains("paused")) {
							result = abv.smart_card_resuming(oldsmartcard);
							System.out.println("RESUMING RESPONSE: " + result);
							result = abv.smart_card_binding(newsmartcard, boxid, ppid);
							System.out.println("BINDING RESPONSE: " + result);
						}

						if (result.contains("deleted") || result.contains("This card is not exit")) {
							SubscriberMst obj = subscribermstRepository.getBysmartcard(oldsmartcard);
							int cardtype = 3;
							result = abv.smart_card_adding(newsmartcard, boxid, obj.getCustomername(),
									obj.getMobileno(), obj.getMobileno(), obj.getAddress(), obj.getInstalladdress(),
									obj.getEmail(), cardtype, obj.getAddressproof());
							System.out.println("SMART ADDING RESPONSE: " + result);
							result = abv.smart_card_areaChange(newsmartcard, 605001, ppid);
							System.out.println("SMART AREA CHANGE RESPONSE: " + result);
							if (c.checkSmartcardExpiryStatus(newsmartcard)) {
								result = abv.EntitleUpdation(ppid, newsmartcard, startdate, subinfo.getExpiryDate(),
										subinfo.getExpiryDate(), subinfo.getPackageInfo());
								System.out.println("ENTITLEMENT UPDATE RESPONSE: " + result);
							}
						} else {
							result = abv.smart_card_areaChange(newsmartcard, 605001, ppid);
							System.out.println("SMART AREA CHANGE RESPONSE: " + result);
							if (c.checkSmartcardExpiryStatus(newsmartcard)) {
								result = abv.EntitleUpdation(ppid, newsmartcard, startdate, subinfo.getExpiryDate(),
										subinfo.getExpiryDate(), subinfo.getPackageInfo());
								System.out.println("ENTITLEMENT UPDATE RESPONSE: " + result);
							}
						}
					}
				}

			} else {
				result = " Success";
			}
			if (result.contains("Success")) {

				Integer status = subscriberaccountsRepository.getStatusBySmartcard(oldsmartcard);
				status = status != null ? status : 0;
				c.InsertSmartcardUpdateHisotry(oldsmartcard, newsmartcard, boxid, castype);
				if (status > 0) {
					smartcardpackageRepository.replace_smartcard(oldsmartcard, newsmartcard);
					packagelogRepository.replace_smartcard(oldsmartcard, newsmartcard);
					int addon_count = addonpackagemstRepository.getactiveaddonCountSmartard(oldsmartcard);

					if (addon_count > 0) {

						List<Integer> addon_id_list = addonpackagemstRepository.getactiveaddonIdSmartard(oldsmartcard);

						for (Integer addonid : addon_id_list) {
							addonpackagelogRepository.replace_smartcard(newsmartcard, oldsmartcard, addonid);
						}
						addonpackagemstRepository.replace_smartcard(newsmartcard, oldsmartcard);
					}

					int alacarte_count = alacarteRepository.getActivealacarteCountbysmartcard(oldsmartcard);

					if (alacarte_count > 0) {
						alacarteRepository.replace_smartcard(newsmartcard, oldsmartcard);
						List<Integer> channel_idlist = alacarteRepository.getalacarte_channellist(oldsmartcard);
						for (Integer chan_id : channel_idlist) {
							alacartelogRepository.replace_smartcard(newsmartcard, oldsmartcard, chan_id);
						}
					}
					smartcardallocationRepository.replace_smartcard(newsmartcard, oldsmartcard);
					subscriberaccountsRepository.replace_smartcard(newsmartcard, oldsmartcard);
				} else {
					smartcardallocationRepository.replace_smartcard(newsmartcard, oldsmartcard);

				}

			}

		} catch (Exception e) {
			result = "Failed :" + e.getMessage();
			System.out.print("Exception in cas api unpair box is" + e.getMessage());
		}
		return result;
	}

	public String BoxChange(String oldboxid, String newboxid, String smartcard, String ip, int castype)
			throws ClassNotFoundException {
		String result = "failed";

		try {
			if (castype == dc.rcas) {
				result = rc.smartcardChange(castype, oldboxid, smartcard, newboxid, 2, mso_id, pswd); // 4 th parameter
																										// changesttus=1
																										// means
																										// smartcard
																										// change
//	                result = "Success";

			} else if (castype != 0) {
				result = " Success";
			}
			if (result.contains("Success")) {

				Integer status = subscriberaccountsRepository.getStatusBySmartcard(smartcard);
				status = status != null ? status : 0;

				c.insert_box_update_history(oldboxid, newboxid, smartcard);
				if (status > 0) {
					smartcardallocationRepository.replace_boxid(newboxid, oldboxid);
					subscriberaccountsRepository.replace_boxid(newboxid, oldboxid);
				} else {
					smartcardallocationRepository.replace_boxid(newboxid, oldboxid);
				}
			}

		} catch (Exception e) {
			result = "Failed :" + e.getMessage();
			System.out.print("Exception in cas api unpair box is" + e.getMessage());
		}
		return result;
	}

	public String updateAccountInfoIcas(String firstname, String lastanme, String stbno, String mobileno,
			String regionpin, String groupid, String operatorid) {
		String result = "";
		try {
			result = ic.accountInformation(firstname, lastanme, stbno, mobileno, regionpin, groupid, operatorid);
		} catch (Exception e) {
			result = e.getMessage();
			System.out.print("Exception in casapi updateAccountInfoIcas" + e.getMessage());
		}
		return result;
	}

}