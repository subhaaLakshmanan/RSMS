package com.ridsys.rsms.scheduletask;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.ridsys.rsms.DTO.SubscriberInfo;
import com.ridsys.rsms.RCAS.CASAPI;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.comm.RefreshHistory;
import com.ridsys.rsms.models.AmountCalculationByPlan;
import com.ridsys.rsms.models.BulkServiceHistory;
import com.ridsys.rsms.models.Login;
import com.ridsys.rsms.models.MsoMaster;
import com.ridsys.rsms.models.PackageMaster;
import com.ridsys.rsms.models.SubscriberAccounts;
import com.ridsys.rsms.models.SubscriberMst;
import com.ridsys.rsms.models.smartcardRecharge;
import com.ridsys.rsms.repository.BulkServiceHistoryRepository;
import com.ridsys.rsms.repository.LoginRepository;
import com.ridsys.rsms.repository.MasterRepository;
import com.ridsys.rsms.repository.MessageHistoryRepository;
import com.ridsys.rsms.repository.PackageMasterRepository;
import com.ridsys.rsms.repository.RetailerMasterRepository;
import com.ridsys.rsms.repository.SmartcardRechargeRepository;
import com.ridsys.rsms.repository.SubscriberOnlinePaymentLogRepository;
import com.ridsys.rsms.request.SubscriptionActivation;
import com.ridsys.rsms.service.IsactiveService;
import com.ridsys.rsms.service.ProductTypeService;
import com.ridsys.rsms.service.TextMessageService;
import com.ridsys.rsms.service.Impl.PackageManage;
import com.ridsys.rsms.service.Impl.SMSServiceImpl;

@Component
public class ScheduledTask {

	private final AtomicBoolean isActivationRunning = new AtomicBoolean(false);
	private final AtomicBoolean isPaymentLogRunning = new AtomicBoolean(false);
	private final AtomicBoolean isDeactivationRunning = new AtomicBoolean(false); // For deactivation task
	private final AtomicBoolean isMessageRunning = new AtomicBoolean(false);
	private final AtomicBoolean isPink4smsRunning = new AtomicBoolean(false);
	private final AtomicBoolean isbulkcancelRunning = new AtomicBoolean(false);
	@Autowired
	private SubscriberOnlinePaymentLogRepository subOnlinePayLogRepository;
	@Autowired
	private RefreshHistory refHistory;
	@Autowired
	private MasterRepository masterRespository;

	@Autowired
	private SmartcardRechargeRepository smartrechrgeRepository;

	@Autowired
	private BulkServiceHistoryRepository bulkserhisRepository;

	@Autowired
	private CommonClass c;
	@Autowired
	private PackageManage pakmag;

	@Autowired
	private PackageMasterRepository packagemasterRepository;

	@Autowired
	private RetailerMasterRepository retailermasRepository;

	@Autowired
	private IsactiveService is;

	@Autowired
	private ProductTypeService pt;

	@Autowired
	private LoginRepository loginRepository;

	@Autowired
	private CASAPI ca;

	@Autowired
	private MessageHistoryRepository msghisRepository;

	@Autowired
	SMSServiceImpl smsserviceImpl;

	@Scheduled(cron = "0 0 14 * * *") // message service
	public void runSmsTask() {

		if (!isMessageRunning.compareAndSet(false, true)) {
			System.out.println("Message service is already running, skipping this execution.");
			return;
		}

		try {

			List<TextMessageService> list = msghisRepository.getTextmsg();
			String smsip = masterRespository.getmaster().getSmsIp();
			Login lg = loginRepository.getIdbyRole(is.admin);
			MsoMaster mso = c.getMsoMaster();
			String username = lg != null ? lg.getUsername() : "0";
			if (!list.isEmpty()) {
				if (mso.isIsmsoSmsService() && mso.getMsgApiKey().equalsIgnoreCase(is.textsms)) {
					for (TextMessageService user : list) {

						smsserviceImpl.sendTextSms(user.getMobileno(), // mobile
								"0", 3, // default expiry command
								user.getCustomername(), "null", // remarks
								user.getCustomerid(), // customerno
								"null", // vocherno
								"null", // curbal,
								user.getExpirydate().substring(0, 10), username, smsip);

					}
				}
			}
		} catch (Exception e) {
			System.out.println("Exception in sms service log task: " + e.getMessage());
		} finally {
			isMessageRunning.set(false);
		}

	}

	@Scheduled(cron = "0 0 18 * * *") // pin4sms 0 second ,0 is minute, 18 hours, 0 -dat of month - 0 -month,0- day of
										// week
	public void runpink4SMS() {
		if (!isPink4smsRunning.compareAndSet(false, true)) {
			System.out.println("Message service is already running, skipping this execution.");
			return;
		}

		try {
			List<TextMessageService> list = msghisRepository.getOneDayExpiryPinksms();
			String smsip = masterRespository.getmaster().getSmsIp();
			Login lg = loginRepository.getIdbyRole(is.admin);
			MsoMaster mso = c.getMsoMaster();
			String username = lg != null ? lg.getUsername() : "0";
			if (!list.isEmpty()) {
				if (mso.isIsmsoSmsService() && mso.getMsgApiKey().equalsIgnoreCase(is.pink4sms)) {
					for (TextMessageService user : list) {
						System.out.println("mobileno:" + user.getMobileno());
						smsserviceImpl.sendPing4Sms("", "0", 3, user.getMobileno(), smsip, username);

					}
				}
			}

		} catch (Exception e) {
			System.out.println("Exception in runpink4sms:" + e.getMessage());
		} finally {
			isPink4smsRunning.set(false);
		}
	}

	@Scheduled(cron = "0 */5 * * * *") // Every 5 minutes
	public void runTask() {

		if (!isPaymentLogRunning.compareAndSet(false, true)) {
			System.out.println("Payment log task already running, skipping this execution.");
			return;
		}

		try {
			System.out.println("Task is running every 5 minutes - " + java.time.LocalDateTime.now());
			String smsip = masterRespository.getmaster().getSmsIp();
			MockHttpServletRequest request = new MockHttpServletRequest();
			request.setRemoteAddr(smsip);
			List<Map<String, Object>> subonlinelist = subOnlinePayLogRepository
					.getLast5MinutesSubscriberOnlinePaymentLog();
			if (!subonlinelist.isEmpty()) {
				for (Map<String, Object> map : subonlinelist) {
					String transid = map.get("transaction_id").toString();
					String useragent = map.get("user_agent").toString();
					System.out.println("task started:*************" + transid);
					Login lg = loginRepository.getIdbyRole(is.admin);
					String username = lg != null ? lg.getUsername() : "0";
					refHistory.call_request_easebuzz_User(transid, useragent, request, 0l, username);

				}

			}

		} catch (Exception e) {
			System.out.println("Exception in payment log task: " + e.getMessage());
		} finally {
			isPaymentLogRunning.set(false);
		}

	}

	@Scheduled(cron = "*/1 * * * * *") // */1 is run at the 0th second every second//
	public void runFirstTimeActivationTaskEverySecond() {

		if (!isActivationRunning.compareAndSet(false, true)) {
			System.out.println("Activation task already running, skipping.");
			return;
		}
System.out.println("testing");
		try {

			String ip = masterRespository.getmaster().getSmsIp();
			List<Map<String, Object>> activationList = bulkserhisRepository
					.getFirstTimeActivationList(is.FirstTimeActiveRemarks);

			System.out.println("listsize:" + activationList.size());

			if (activationList.isEmpty()) {
				System.out.println("No activation records found");

				return;
			}

			for (Map<String, Object> record : activationList) {
				processActivationRecord(record, ip);
			}

		} catch (Exception e) {
			System.out.println("Exception in Activation Task: " + e.getMessage());
		} finally {
			isActivationRunning.set(false);
		}

	}

	@Scheduled(cron = "0 */2 * * * *") // Every 2 minute for deactivation task
	public void runDeactivationTask() {
		if (!isDeactivationRunning.compareAndSet(false, true)) {
			System.out.println("Deactivation task already running, skipping.");
			return;
		}

		try {

			String ip = masterRespository.getmaster().getSmsIp();
			List<Map<String, Object>> deactivationList = bulkserhisRepository
					.getFirstTimeActivationList(is.bulkdeactivationremark);

			System.out.println("deactivation listsize:" + deactivationList.size());

			if (deactivationList.isEmpty()) {
				System.out.println("No deactivation records found");

				return;
			}
			String currentDatetime = Dateformat.getcurrentdatetime();

			for (Map<String, Object> record : deactivationList) {
				processDeactivationRecord(record, ip, currentDatetime);
			}

		} catch (Exception e) {
			System.out.println("Exception in Deactivation Task: " + e.getMessage());
		} finally {
			isDeactivationRunning.set(false);
		}
	}

	@Scheduled(cron = "0 */5 * * * *") // run at the every 5 minute
	public void runCancelSubscriptionTaskEverySecond() {

		if (!isbulkcancelRunning.compareAndSet(false, true)) {
			System.out.println("Cancel task already running, skipping.");
			return;
		}

		try {

			String ip = masterRespository.getmaster().getSmsIp();
			List<Map<String, Object>> cancellist = bulkserhisRepository.getFirstTimeActivationList(is.cancel);

			System.out.println("listsize:" + cancellist.size());

			if (cancellist.isEmpty()) {
				System.out.println("No cancel records found");

				return;
			}

			for (Map<String, Object> record : cancellist) {
				processCancelRecord(record, ip);
			}

		} catch (Exception e) {
			System.out.println("Exception in Cancel Task: " + e.getMessage());
		} finally {
			isbulkcancelRunning.set(false);
		}

	}

	private void processActivationRecord(Map<String, Object> record, String ip) {
		try {
			String smartcard = record.get("smartcard").toString();
			String basePackageIdStr = record.get("package_id").toString();
			String plan = record.get("adding_package_id").toString();
			int recordId = Integer.parseInt(record.get("id").toString());
			int plantype = Integer.parseInt(record.get("days").toString());
			String role = record.get("role").toString();
			String username = record.get("username").toString();
			String remarks = role + ":::" + ip + ":::" + is.FirstTimeActiveRemarks;
			int userAgent = c.getUseragentByRole(role);
			int retailerId = 0;
			if (userAgent == 4) {
				retailerId = retailermasRepository.getRetailerByUsername(username).getRetailerId();
			}

			// Check smartcard status
			if (!c.checkSmartcardStatus(smartcard)) {
				updateStatus(recordId, smartcard, "BOX IS ALREADY ACTIVATED", plan);
				return;
			}

			SubscriberAccounts sub = c.getSubAccountsDetailsBySmartcard(smartcard);
			SubscriberMst subscriber = c.getSubscriberMstDetailsbySubId(sub.getSubid());
			int castype = sub.getCastype();

			PackageMaster packageMaster = c.getpackagemasterByCastypeTypeOrderId(Integer.parseInt(basePackageIdStr),
					castype, 1);
			int packageId = packageMaster.getId();

			AmountCalculationByPlan amountCalc = c.getAmountCalculationByPlan(plantype, String.valueOf(packageId), plan,
					1, "", smartcard);

			SubscriberInfo subscriberInfo = pakmag.firsttimeactivation(smartcard, packageId, amountCalc.getAmount(),
					userAgent, retailerId, 1, amountCalc.getViewabledays(), amountCalc.getDayperview(), ip, remarks,
					new ArrayList<>(), plantype, plan);

			if (!checkBalance(subscriber, subscriberInfo, userAgent, retailerId, packageId)) {
				updateStatus(recordId, smartcard, "Insufficient Balance", plan);
				return;
			}

			// Prepare subscription activation list
			List<SubscriptionActivation> subList = prepareSubscriptionActivationList(smartcard, packageId, plantype,
					plan, role, retailerId, remarks, amountCalc.getAmount(), username);

			Map<String, String> activationResults = ca.FirsttimeActivation(subList, ip);

			String finalResult = activationResults.getOrDefault(smartcard, "UNKNOWN ERROR");
			System.out.println("finalresult:" + finalResult);
			updateStatus(recordId, smartcard, finalResult, plan);

		} catch (Exception e) {
			System.out.println("Exception in processactivation record:" + e.getMessage());

		}
	}

	private void processCancelRecord(Map<String, Object> record, String ip) {

		try {
			String smartcard = record.get("smartcard").toString();
			String packid = record.get("package_id").toString();
			String role = record.get("role").toString();
			String username = record.get("username").toString();
			String remarks = role + ":::" + ip + ":::" + is.cancelremarks;
			int recordId = Integer.parseInt(record.get("id").toString());
			boolean isEmi = c.checkEmiStatus(smartcard);
			int userAgent = c.getUseragentByRole(role);
			int retailerid = 0;
			if (userAgent == 4) {
				retailerid = retailermasRepository.getRetailerByUsername(username).getRetailerId();
			}
			SubscriberInfo subinfo = pakmag.getSubscriberInfo(smartcard, role, retailerid, 2, ip, remarks);
			String result = ca.cancelSubscription(smartcard, Integer.parseInt(packid), subinfo, userAgent, remarks,
					retailerid, isEmi, is.comment, is.initial_integer_value, is.initial_value);

			updateCancelStatus(recordId, result);

		} catch (Exception e) {
			System.out.println("Exception in processCancelRecord record:" + e.getMessage());
		}

	}

	private void updateStatus(int recordId, String smartcard, String result, String plan) {
		smartcardRecharge recharge = smartrechrgeRepository.getBySmartcardLastRecord(smartcard);
		String expiryDate = recharge != null ? recharge.getNewExpiryDate() : "0";
		int packageid = recharge != null ? recharge.getNewBase() : Integer.parseInt(plan);

		bulkserhisRepository.UpdateBulkActivationStatus(result, expiryDate, recordId, String.valueOf(packageid));
	}

	private void updateCancelStatus(int recordId, String result) {

		bulkserhisRepository.UpdateBulkCancelStatus(result, recordId);
	}

	private boolean checkBalance(SubscriberMst subscriber, SubscriberInfo subInfo, int userAgent, int retailerId,
			int packageId) {

		if (userAgent == pt.userAgent5) {
			return c.checkSubscriberBalanceforUpdation(subscriber.getId(),
					packagemasterRepository.getCustomerAmount(String.valueOf(packageId)));
		} else if (userAgent == pt.userAgent4) {
			boolean walletOk = c.checkWalletBalance(retailerId);
			if (!walletOk)
				return false;

			if (c.CheckSublcoDiscount(retailerId) == 0) {
				return c.checkBalanceRetailer(retailerId,
						packagemasterRepository.getCustomerAmount(String.valueOf(packageId)));
			} else {
				return c.checkBalanceRetailer(retailerId, subInfo.getSublcoAmount());
			}
		} else {
			return c.checkOperatorBalanceForUpdation(subscriber.getOperatorid(), subInfo.getMsoAmount());
		}
	}

	private List<SubscriptionActivation> prepareSubscriptionActivationList(String smartcard, int packageId,
			int plantype, String plan, String role, int retailerId, String remarks, double dueAmount, String username) {

		SubscriptionActivation activation = new SubscriptionActivation();
		activation.setSmartcard(smartcard);
		activation.setPackageid(packageId);
		activation.setPlantype(plantype);
		activation.setPlan(plan);
		activation.setRole(role);
		activation.setType(1);
		activation.setRetailerid(retailerId);
		activation.setUseragentremarks(remarks);
		activation.setBilltype(2);
		activation.setDueamt(dueAmount);
		activation.setPaidamt(0.0);
		activation.setIscollected(is.false_isactive);
		activation.setUsername(username);
		activation.setComments("No Comments");

		List<SubscriptionActivation> list = new ArrayList<>();
		list.add(activation);
		return list;
	}

	private void processDeactivationRecord(Map<String, Object> record, String ip, String currentDatetime) {

		try {
			String smartcard = record.get("smartcard").toString();
//			String basePackageIdStr = record.get("package_id").toString();
//			String plan = record.get("adding_package_id").toString();
			int recordId = Integer.parseInt(record.get("id").toString());
//			int plantype = Integer.parseInt(record.get("days").toString());
			String role = record.get("role").toString();
			String username = record.get("username").toString();
			String remarks = role + ":::" + ip + ":::" + username;
			int userAgent = c.getUseragentByRole(role);
			int force_status = 0;
//			int retailerId = 0;
//			if (userAgent == 4) {
//				retailerId = retailermasRepository.getRetailerByUsername(username).getRetailerId();
//			}
			int packid = c.getexistingpackage_id(smartcard);
			String expirydate = c.getexistingPackageExpiryDate(smartcard);
			int days = c.get_days(expirydate, currentDatetime);

			String result = ca.deactivation(smartcard, userAgent, remarks, force_status, 2, ip, remarks, "No Comments");
			updateDeactiveStatus(result, recordId, days, String.valueOf(packid));

		} catch (Exception e) {
			System.out.println("Exception in processdDeactivation:" + e.getMessage());

		}

	}

	private void updateDeactiveStatus(String result, int recordId, int days, String packageid) {
		bulkserhisRepository.UpdateBulkDeactivationStatus(result, recordId, days, packageid);
	}

}
