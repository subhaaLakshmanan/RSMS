package com.ridsys.rsms.service.Impl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ridsys.rsms.DTO.PackageInformation;
import com.ridsys.rsms.DTO.PaymentChannelDTO;
import com.ridsys.rsms.DTO.RemainingCardBalanceCalculation;
import com.ridsys.rsms.DTO.SubscriberAccountsDTO;
import com.ridsys.rsms.DTO.SubscriberInfo;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.RCAS.GenerateStream;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.models.AmountCalculationByPlan;
import com.ridsys.rsms.models.DistributorRechargeLog;
import com.ridsys.rsms.models.MsoMaster;
import com.ridsys.rsms.models.Operator;
import com.ridsys.rsms.models.PackageMaster;
import com.ridsys.rsms.models.Packages;
import com.ridsys.rsms.models.PaymentChannel;
import com.ridsys.rsms.models.PaymentChannelRechargeHistory;
import com.ridsys.rsms.models.RechargeLog;
import com.ridsys.rsms.models.RetailerMaster;
import com.ridsys.rsms.models.RetailerRechargeLog;
import com.ridsys.rsms.models.SmartcardAllocation;
import com.ridsys.rsms.models.SmartcardBillPayment;
import com.ridsys.rsms.models.SmartcardSuspend;
import com.ridsys.rsms.models.SubscriberAccounts;
import com.ridsys.rsms.models.SubscriberMst;
import com.ridsys.rsms.models.SubscriberPvrInfo;
import com.ridsys.rsms.models.SubscriberRechargeLog;
import com.ridsys.rsms.models.smartcardRecharge;
import com.ridsys.rsms.repository.DiscountMstRepository;
import com.ridsys.rsms.repository.DistributorCommissionRepository;
import com.ridsys.rsms.repository.DistributorRechargeLogRepository;
import com.ridsys.rsms.repository.MsoMasterRepository;
import com.ridsys.rsms.repository.OperatorRepository;
import com.ridsys.rsms.repository.PackageMasterRepository;
import com.ridsys.rsms.repository.PackagesRepository;
import com.ridsys.rsms.repository.PaymentChannelRechargeHistoryRepository;
import com.ridsys.rsms.repository.PaymentChannelRepository;
import com.ridsys.rsms.repository.RechargeLogRepository;
import com.ridsys.rsms.repository.RetailerMasterRepository;
import com.ridsys.rsms.repository.RetailerRechargeLogRepository;
import com.ridsys.rsms.repository.SmartcardAllocationRepository;
import com.ridsys.rsms.repository.SmartcardBillPaymentRepository;
import com.ridsys.rsms.repository.SmartcardRechargeRepository;
import com.ridsys.rsms.repository.SublcoRateRepository;
import com.ridsys.rsms.repository.SubscriberAccountsRepository;
import com.ridsys.rsms.repository.SubscriberMstRepository;
import com.ridsys.rsms.repository.SubscriberRechargeLogRepository;
import com.ridsys.rsms.service.IsactiveService;
import com.ridsys.rsms.service.ProductTypeService;

@Service
public class PackageManage {

//	private final ObjectProvider<PackageManage> self;
//
//    public PackageManage(ObjectProvider<PackageManage> self) {
//        this.self = self;
//    }

	@Autowired
	private ApplicationContext applicationContext;

	@Autowired
	private PackageMasterRepository packagemasterRepository;
	@Autowired
	private SmartcardAllocationRepository smartcardallocationRepository;
	@Autowired
	private CommonClass commonClass;
	@Autowired
	private SubscriberMstRepository subscribermstRepository;
	@Autowired
	private PackagesRepository packagesRepository;
	@Autowired
	private MsoMasterRepository msomasterrepo;
	@Autowired
	private OperatorRepository operatorrepo;
	@Autowired
	private RechargeLogRepository rechargeLogRepository;
	@Autowired
	private CommonClass c;
	@Autowired
	private SubscriberAccountsRepository subscriberaccountsRepository;

	@Autowired
	private SmartcardRechargeRepository smartcardrechargeRepository;
	@Autowired
	private ProductTypeService pt;

	@Autowired
	private RetailerMasterRepository retailermasterRepository;

	@Autowired
	private RetailerRechargeLogRepository retailerrechargelogRepository;
	@Autowired
	private SubscriberRechargeLogRepository subscriberrechargelogRepository;

	@Autowired
	private PaymentChannelRepository paymentchannelRepository;

	@Autowired
	private GenerateStream rc;

	@Autowired
	private IsactiveService is;

	@Autowired
	private DistributorCommissionRepository distributorcommissionRepository;

	@Autowired
	private DistributorRechargeLogRepository distributorrechargelogRepository;

	@Autowired
	private SmartcardBillPaymentRepository smartcardbillpaymentRepository;

	@Autowired
	private PaymentChannelRechargeHistoryRepository paymentchannelrechargehisRepository;

	@Autowired
	private DiscountMstRepository discountmstRepository;

	@Autowired
	private SublcoRateRepository sublcorateRepository;

	DecimalFormat df2 = new DecimalFormat(".##");
	DecimalFormat df3 = new DecimalFormat(".###");
	private final int USER_AGENT_TYPE_5 = 5;
	private final int USER_AGENT_TYPE_6 = 6;
	private final int USER_AGENT_TYPE_7 = 7;
	private final int LCO_COMMISSION_CREDIT = 5;
	private final int MSO_AMOUNT_CREDIT = 3;

	public com.ridsys.rsms.DTO.SubscriberInfo firsttimeactivation(String smartcard, int newPackageId, double amount,
			int userAgent, int retailer_id, int type, int viewableDays, double newDayPerView, String ip, String remarks,
			List<Integer> addonlist, int plantype, String plan) {

		com.ridsys.rsms.DTO.SubscriberInfo subscriberInfo = new com.ridsys.rsms.DTO.SubscriberInfo();

		try {
			System.out.println("smartcard in firmsttime subinfo:" + smartcard + "type:" + type);
			smartcardRecharge oldobject = commonClass.getSmartcardInfo(smartcard, userAgent);
			SubscriberAccountsDTO object = commonClass.getSubscriberAccount(smartcard);
			RemainingCardBalanceCalculation rrv = getRemainingDaysdayperViewCal(smartcard, type, userAgent, oldobject,
					amount, newPackageId, object, viewableDays, retailer_id, newDayPerView, ip, remarks, addonlist,
					plantype, plan);
			int remainingDays = rrv.getRemainingDays();

			System.out.println("newdaypervier:" + newDayPerView + "packageid:" + newPackageId);

			System.out.println("viewabledays:" + viewableDays + "expirydate:" + rrv.getExpirydate());

			String expiryDate = Dateformat.getExpiryDateUsingViewableDays(viewableDays - 1);

			System.out.println("expirydate:" + expiryDate);
			List<PackageInformation> mso = new ArrayList<>(rrv.getMso());
			List<PackageInformation> lco = new ArrayList<>(rrv.getLco());

			if (type == 8) {
				newDayPerView = commonClass.getPerDayAmountOfNewProductCustomerPrice(newPackageId, smartcard,
						userAgent);
			}
			subscriberInfo = buildSubscriberInfo(userAgent, subscriberInfo, object, remainingDays, newDayPerView,
					amount, expiryDate, mso, lco, smartcard, newPackageId, retailer_id, viewableDays, oldobject, rrv);

			System.out.println("beforebuildlcoid:" + subscriberInfo.getPackageInfo() + "msoamountfirst:"
					+ subscriberInfo.getMsoAmount());

			System.out.println("expirydate:" + subscriberInfo.getExpiryDate() + "subscirberinfo:" + subscriberInfo);

		} catch (Exception e) {
			System.out.println("Pack Manage Exception in firsttimeactivation:" + e.getMessage());
		}
		return subscriberInfo;
	}

	public SubscriberInfo getSubscriberInfoFirsttimeActivation(String smartcard, String role, int retailerid, int type,
			String ip, String remarks, int plantype, String plan, int packid) {
		SubscriberInfo subinfo = new SubscriberInfo();
		try {
			System.out.println("role:****" + role);
			int userAgent = c.getUseragentByRole(role);

//			int packid = c.getexistingpackage_id(smartcard);
			AmountCalculationByPlan ac = c.getAmountCalculationByPlan(plantype, String.valueOf(packid), plan, type, "",
					smartcard);
			double dayperview = ac.getDayperview();
			Double amount = ac.getAmount();
			int viewableDays = ac.getViewabledays();

			List<Integer> addonlist = new ArrayList<>();
			System.out.println("amount calculation *****dayperview:" + dayperview + "amount:" + amount + "viewabledays:"
					+ viewableDays + "USERAGENT:" + userAgent);
			subinfo = firsttimeactivation(smartcard, packid, amount, userAgent, retailerid, type, viewableDays,
					dayperview, ip, remarks, addonlist, plantype, plan);

			System.out.println("subinfo msoamount:" + subinfo.getMsoAmount());

		} catch (Exception e) {
			System.out.println("Exception in common class subinfo:" + e.getMessage());
		}
		System.out.println("subscriberinfo:" + subinfo.getPackageInfo());
		return subinfo;
	}

	public SubscriberInfo getSubscriberInfo(String smartcard, String role, int retailerid, int type, String ip,
			String remarks) {
		SubscriberInfo subinfo = new SubscriberInfo();
		try {
			int userAgent = c.getUseragentByRole(role);
			int packid = c.getexistingpackage_id(smartcard);
//			smartcardRecharge smartinfo = c.getSmartcardInfo(smartcard, userAgent);
			double dayperview = c.getPerdayCustomerAmount(String.valueOf(packid));
			Double amount = 0.00;

			Double ramount = packagemasterRepository.getCustomerAmount(String.valueOf(packid));
			List<Integer> addonlist = new ArrayList<>();
			if (ramount != null) {
				amount = ramount;
			}
			int viewableDays = (int) Math.round(amount / dayperview);
			subinfo = firsttimeactivation(smartcard, packid, amount, userAgent, retailerid, type, viewableDays,
					dayperview, ip, remarks, addonlist, is.initial_integer_value, is.initial_value);// plan and plant
																									// type is 0 for
																									// cancel and lco
																									// transfer and
																									// unpair

		} catch (Exception e) {
			System.out.println("Exception in common class subinfo:" + e.getMessage());
		}
		System.out.println("subscriberinfo:" + subinfo.getPackageInfo());
		return subinfo;
	}

	public RemainingCardBalanceCalculation getRemainingDaysdayperViewCal(String smartcard, int type, int userAgent,
			smartcardRecharge smartRecharInfo, double amount, int packageid, SubscriberAccountsDTO Object,
			int viewableDays, int retailer_id, double dayperview, String ip, String remarks, List<Integer> channellist,
			int plantype, String plan) {
		System.out.println("reamarks remaining card balance*******:" + remarks + "type:" + type + "plantype:" + plantype
				+ "amount:" + amount);
		RemainingCardBalanceCalculation rddpv = new RemainingCardBalanceCalculation();

		try {
			int remainingDays = commonClass.getRemainingCardDays(smartcard);
			double previous_balance = c.getcardbalance(smartcard, userAgent);
			// ; card cur balance
			MsoMaster ms = c.getMsoMaster();
			System.out.println("iscalenderrechargemso*****************" + ms.isCalendarrecharge());
			String currentdatetime = Dateformat.getCurrentDatetime();
			switch (type) {

			case 1: {// activation

				List<PackageInformation> mso = new ArrayList<>();
				List<PackageInformation> lco = new ArrayList<>();
				List<PackageInformation> sublco = new ArrayList<>();
				boolean checkdistributor = operatorrepo.checkIsDistributor(Object.getOpid()) > 0;
				int area_id = c.getSubscriberMstDetailsbySubId(Object.getSubid()).getAreaid();
				System.out.println("packageid***packagemanage" + packageid);
				int new_order_id = packagemasterRepository.findById(packageid).getReferenceid();
				int new_pack_id = packagesRepository.findByOrderid(new_order_id).getPackageid();
				double msoamount = 0.00;
				int dayscal = 0;
				dayscal = viewableDays;
				boolean iscalendarrecharge = false;
				if (plantype == 3 || plantype == 4) {
					if (ms.isCalendarrecharge()) {
						dayscal = 30;
						iscalendarrecharge = is.true_isactive;
					}
				}

				System.out.println("orderid***packagemanage" + new_order_id + "new_pack_id:" + new_pack_id
						+ "checkdistributor" + checkdistributor + "useragent:" + userAgent + "dayscas:" + dayscal);
				if (userAgent <= 4 || userAgent == 9) { // for userAgents 0, 1, 2, 3, 4
					System.out.println("useragent:" + userAgent + "checkdistributor:" + checkdistributor);
					if (checkdistributor) {
						boolean checkdisunderlco = operatorrepo.checkIsDistributorUnderLco(Object.getOpid()) > 0;
						double commission = 0.00;
						if (checkdisunderlco) {
							int distributorid = operatorrepo.getDistributorId(Object.getOpid());

							boolean ischecked = distributorcommissionRepository.checkIsUsed(Object.getOpid(),
									distributorid, new_pack_id) > 0;

							if (ischecked) {
								commission = distributorcommissionRepository.getDistributorCommission(Object.getOpid(),
										distributorid, new_pack_id);
								commission = commission / 30;
								commission = commission * dayscal;
							}
						}
						mso = getPerDayAmountByLcoGroupDistributor(String.valueOf(packageid), viewableDays,
								Object.getLcogroupid(), iscalendarrecharge);
						msoamount = getTotalMsoAmountByDistributorGroup(String.valueOf(packageid), dayscal,
								Object.getLcogroupid(), plantype, plan, smartcard) + commission;
						System.out.println("msoamount distributor****:" + msoamount);

					} else {
						System.out.println("else:******************");
						mso = calculateMso(String.valueOf(packageid), viewableDays, Object, smartcard,
								iscalendarrecharge);

						msoamount = Getmsoamount(userAgent, String.valueOf(packageid), dayscal, Object, plantype, plan,
								smartcard);
						System.out.println("else  distributor msoamount:****:" + msoamount);
					}

				} else if (userAgent == 5 || userAgent == 6 || userAgent == 7) {
					lco = calculateMso(String.valueOf(packageid), viewableDays, Object, smartcard, iscalendarrecharge);
					msoamount = Getmsoamount(userAgent, String.valueOf(packageid), dayscal, Object, plantype, plan,
							smartcard);
				}

//				if (plantype == 3 || plantype == 4) {
//					if (ms.isCalendarrecharge()) {
//						for (PackageInformation packageInfo : mso) {
//							packageInfo.setCalendarrecharge(is.true_isactive);
//						}
//						for (PackageInformation packageInfo : lco) {
//							packageInfo.setCalendarrecharge(is.true_isactive);
//						}
//					}
//				}

				double new_mrp = packagemasterRepository.findById(packageid).getLcocommission();
//				double new_discount = commonClass.getDiscountByOpAreaPack(Object.getOpid(), new_pack_id, area_id,
//						smartcard, new_mrp);

				List<Double> discount_amounts = commonClass.GET_DISCOUNT_DETAILS(Object.getOpid(), smartcard,
						String.valueOf(packageid), 0, plantype, plan, retailer_id, userAgent, 0);
				double new_discount = discount_amounts.get(2);// discount
				double days_discount = (new_discount / 30) * viewableDays;
				double subpayamount = amount - days_discount;

				System.out
						.println("firsttimeactivation msoamount***:" + msoamount + "customermayamount:" + subpayamount);
				double sublcoamount = 0.0;
				double lcodeductamount = 0.0;

				SmartcardAllocation sl = smartcardallocationRepository.getBySmartcard(smartcard);
				if (userAgent == 4) {

//					sublco = c.getPerDayAmountBysublco(String.valueOf(packageid), viewableDays, Object.getCastype(),
//							retailer_id);

					sublco = c.getPerDayAmountBysublco(String.valueOf(packageid), viewableDays, retailer_id,
							Object.getOpid(), packageid, new_pack_id, Object.getLcogroupid());

					sublcoamount = commonClass.getSublcoRate(Object.getOpid(), retailer_id, new_pack_id, viewableDays,
							Object.getLcogroupid(), packageid);

					lcodeductamount = commonClass.getsublcorateDedecttoLco(Object.getOpid(), retailer_id, new_pack_id,
							viewableDays, Object.getLcogroupid(), packageid);
				}
				String expiryDate = Dateformat.getExpiryDateUsingViewableDays(viewableDays - 1);
				System.out.println("expiryDate in cardcalculation:" + expiryDate + "packageid:" + packageid);
				double customerpayrate = packagemasterRepository.getCustomerPerDayRate(String.valueOf(packageid))
						* viewableDays;
				double customerpaytax = packagemasterRepository.getCustomerPerDayTax(String.valueOf(packageid))
						* viewableDays;
				List<PackageInformation> packInfo = getPerDayAmountByLcoGroup(String.valueOf(packageid), viewableDays,
						Object.getLcogroupid(), iscalendarrecharge);
				rddpv.setRemainingDays(remainingDays);
				rddpv.setLco(lco);
				rddpv.setMso(mso);
				rddpv.setCustomerpayamount(Double.valueOf(df2.format(subpayamount)));
				rddpv.setMsoamount(Double.parseDouble(df2.format(msoamount)));
				rddpv.setSublcoamount(Double.valueOf(df2.format(sublcoamount)));
				rddpv.setLcodeductamount(Double.valueOf(df2.format(lcodeductamount)));
				rddpv.setCustomerpayrate(Double.valueOf(df2.format(customerpayrate)));
				rddpv.setCustomerpaytax(Double.valueOf(df2.format(customerpaytax)));
				rddpv.setProductlist(String.valueOf(packageid));
				rddpv.setProductListLog(String.valueOf(packageid));
				rddpv.setPackinfo(packInfo);
				rddpv.setDays(viewableDays);
				rddpv.setBalance(amount);
				rddpv.setRechargeamount(Double.valueOf(df2.format(amount)));
				rddpv.setMonthlyrental(Double.valueOf(df2.format(dayperview * 30)));
				rddpv.setDayperview(Double.valueOf(df2.format(dayperview)));
				rddpv.setLastrechargeamount(Double.valueOf(df2.format(amount)));
				rddpv.setLastrechargedate(currentdatetime);
				rddpv.setRemovepackageinfo(new ArrayList<>());
				rddpv.setRemoveproductlist("0");
				rddpv.setTotalrefundtolco(0.0);
				rddpv.setCardoldbalance(0.00);
				rddpv.setIp("");
				rddpv.setTotalamountrecharge(Double.valueOf(df2.format(amount)));
				rddpv.setRemarks(null);
				rddpv.setSuspendflag(0);
				rddpv.setSuspendedby(0);
				rddpv.setResumeby(0);
				rddpv.setLastupdateddate(Dateformat.getcurrentdatetime());
				rddpv.setBasepackcustomeramount(0.00);
				rddpv.setDiscountcustomeramount(0.00);
				rddpv.setMrpcustomeramount(0.00);
				rddpv.setExpirydate(expiryDate);
				rddpv.setOldexpirydate(smartRecharInfo.getNewExpiryDate());
				rddpv.setSublcoIncomes(sublco);
				rddpv.setBillbalance(0);

				break;
			}

			case 3: {// refresh
				List<PackageInformation> mso = new ArrayList<>();
				List<PackageInformation> lco = new ArrayList<>();
				List<PackageInformation> packInfo = new ArrayList<>();
				String newChannelList = c.GetCardCurrentChannellistRefresh(smartcard, userAgent);

				if (c.is_not_expired(Object.getExpiryDate())) {
					packInfo = c.getPackInfo(newChannelList, Object.getCastype(), viewableDays);

				} else {
					String new_channelist = c.getNewBase(smartcard);

					System.out.println("channel list " + new_channelist);

					packInfo = c.getPackInfo(new_channelist, Object.getCastype(), viewableDays);

				}

				rddpv.setLco(lco);
				rddpv.setMso(mso);
				rddpv.setCustomerpayamount(0.0);
				rddpv.setMsoamount(0.0);
				rddpv.setSublcoamount(0.0);
				rddpv.setLcodeductamount(0.0);
				rddpv.setCustomerpayrate(0.0);
				rddpv.setCustomerpaytax(0.0);
				rddpv.setRemainingDays(remainingDays);
				rddpv.setDays(viewableDays);
				rddpv.setProductlist(newChannelList);
				rddpv.setProductListLog(newChannelList);
				rddpv.setBalance(amount);
				rddpv.setRechargeamount(Double.valueOf(df2.format(amount)));
				rddpv.setMonthlyrental(Double.valueOf(df2.format(dayperview * 30)));
				rddpv.setDayperview(Double.valueOf(df2.format(dayperview)));
				rddpv.setLastrechargeamount(Double.valueOf(df2.format(amount)));
				rddpv.setLastrechargedate(currentdatetime);
				rddpv.setPackinfo(packInfo);
				rddpv.setRemovepackageinfo(new ArrayList<>());
				rddpv.setRemoveproductlist("0");
				rddpv.setTotalrefundtolco(0.0);
				rddpv.setCardoldbalance(0.00);
				rddpv.setIp("");
				rddpv.setTotalamountrecharge(Double.valueOf(df2.format(amount)));
				rddpv.setRemarks(remarks);
				rddpv.setSuspendflag(0);
				rddpv.setSuspendedby(0);
				rddpv.setResumeby(0);
				rddpv.setLastupdateddate(Dateformat.getcurrentdatetime());
				rddpv.setBasepackcustomeramount(0.00);
				rddpv.setDiscountcustomeramount(0.00);
				rddpv.setMrpcustomeramount(0.00);
				rddpv.setExpirydate(Object.getExpiryDate());
				rddpv.setOldexpirydate(smartRecharInfo.getNewExpiryDate());
				rddpv.setBillbalance(0);
				break;
			}
			case 2:// deactivation,cancel

			{
				if (c.checkIsFullRefund(Object.getOpid())) {
					remainingDays++;
				}
				String old_channellist = "0";
				if (remainingDays >= 0) {
					old_channellist = c.GetCardCurrentChannellist(smartcard, userAgent);

				}
				System.out.println("old_channellist*********" + old_channellist);
				List<PackageInformation> lco = new ArrayList<>();
				List<PackageInformation> mso = new ArrayList<>();
				double totalrefundtolco = 0.00;
				double sublcoamount = 0.0;
				double lcodeductamount = 0.0;
				double withoutbaseamount = 0.0;
				// calculate sublco amount
				System.out.println("beforercount*********");
				int retailercount = 0;
				String rcount = rechargeLogRepository.getRetailerIdByRechargeDoneByRetailer(smartcard, pt.basetype);
				System.out.println("rcount" + rcount);
				if (rcount != null && !rcount.equals("NULL")) {
					retailercount = Integer.parseInt(rcount);
				}
				System.out.println(
						"retaielrcount:" + retailercount + "packageid" + packageid + "viewabledays:" + viewableDays);
				if (userAgent == 4) {
					int checksublcorate = c.CheckSublcoDiscount(retailercount);
					if (retailercount != 0) {
						sublcoamount = commonClass.getSublcoRate(Object.getOpid(), retailercount, packageid,
								viewableDays, Object.getLcogroupid(), packageid); // mso amount
					} else {
						sublcoamount = commonClass.getSublcoRate(Object.getOpid(), retailer_id, packageid, viewableDays,
								Object.getLcogroupid(), packageid); // mso amount
					}

					lcodeductamount = commonClass.getsublcorateDedecttoLco(Object.getOpid(), retailer_id, packageid,
							viewableDays, Object.getLcogroupid(), packageid); // lco

//					withoutbaseamount = c.getPerdayCustomerAmountWithoutBase(old_channellist, remainingDays);
					withoutbaseamount = c.getPerdayMsoAmountWithoutBase(old_channellist, remainingDays,
							checksublcorate);
				}

				if (userAgent <= 4 || userAgent == 9) { // for userAgents 0, 1, 2, 3, 4
//					mso = calculateRefundAmount(old_channellist, remainingDays, smartcard);
					lco = calculateRefundAmount(old_channellist, remainingDays, smartcard);
					totalrefundtolco = commonClass.getPerDayAmountMsoRefund(old_channellist, smartcard);

				} else if (userAgent == 5 || userAgent == 6 || userAgent == 7) {
//					lco = calculateRefundAmount(old_channellist, remainingDays, smartcard);
					mso = calculateRefundAmount(old_channellist, remainingDays, smartcard);
					totalrefundtolco = commonClass.getPerDayAmountLcoRefund(old_channellist, smartcard);
				}

				PackageInformation packinfo = c.getBaseAddonAlacarteDetails(old_channellist);
				String removepackinfo = packinfo.getAddon() + "," + packinfo.getAlacarte();
				System.out
						.println("removepackinfo*********:" + packinfo.getAddon() + "addon:" + packinfo.getAlacarte());
				List<PackageInformation> packInfo = c.getPackaInfoRefund(packinfo.getBase(), remainingDays, smartcard);
				List<PackageInformation> removepackInfo = c.getPackaInfoRefund(removepackinfo, remainingDays,
						smartcard);
				System.out.println("removepackinfo**&&&&&&**" + removepackInfo);
				rddpv.setLco(lco);
				rddpv.setMso(mso);
				rddpv.setTotalrefundtolco(totalrefundtolco);

				rddpv.setCustomerpayamount(0.0);
				rddpv.setMsoamount(0.0);
				rddpv.setSublcoamount(sublcoamount);
				rddpv.setLcodeductamount(lcodeductamount);
				rddpv.setCustomerpayrate(0.0);
				rddpv.setCustomerpaytax(0.0);

				rddpv.setRemainingDays(remainingDays);
				rddpv.setDays(0);// for deactivation
				rddpv.setProductlist("0");
				rddpv.setProductListLog("0");
				rddpv.setBalance(0);
				rddpv.setRechargeamount(0);
				rddpv.setMonthlyrental(Double.valueOf(df2.format(0 * 30)));
				rddpv.setDayperview(0);
				rddpv.setOlddayperview(smartRecharInfo.getNewDayPerView());
				rddpv.setLastrechargeamount(Double.valueOf(df2.format(smartRecharInfo.getLastRechargeAmount())));
				rddpv.setLastrechargedate(smartRecharInfo.getLastRechargeDate());
				rddpv.setPackinfo(packInfo);
				rddpv.setRemovepackageinfo(removepackInfo);
				rddpv.setRemoveproductlist(old_channellist);
				rddpv.setWithoutbaseamount(withoutbaseamount);
				rddpv.setCardoldbalance(0.00);
				rddpv.setIp("");
				rddpv.setTotalamountrecharge(Double.valueOf(df2.format(amount)));
				rddpv.setRemarks(remarks);
				rddpv.setSuspendflag(0);
				rddpv.setSuspendedby(0);
				rddpv.setResumeby(0);
				rddpv.setLastupdateddate(Dateformat.getcurrentdatetime());
				rddpv.setBasepackcustomeramount(0.00);
				rddpv.setDiscountcustomeramount(0.00);
				rddpv.setMrpcustomeramount(0.00);
				rddpv.setExpirydate(Dateformat.getCurrentDatetime());
				rddpv.setOldexpirydate(smartRecharInfo.getNewExpiryDate());
				rddpv.setBillbalance(0);
				break;
			}
			case 4:// suspend
			{
				List<PackageInformation> lco = new ArrayList<>();
				List<PackageInformation> mso = new ArrayList<>();
				boolean iscalendarrechage = false;
				System.out.println("&&&&&&&&&&&&&&&packageid" + packageid + "viewableDays:" + viewableDays
						+ "lcogroupid:" + Object.getLcogroupid() + "remainingdays:" + remainingDays);
				List<PackageInformation> packInfo = getPerDayAmountByLcoGroup(String.valueOf(packageid), viewableDays,
						Object.getLcogroupid(), iscalendarrechage);
				String old_channellist = c.GetCardCurrentChannellist(smartcard, userAgent);

				PackageInformation packinfo = c.getBaseAddonAlacarteDetails(old_channellist);
				String removepackinfo = packinfo.getAddon() + "," + packinfo.getAlacarte();
				removepackinfo = removepackinfo == null ? "0" : removepackinfo;
				System.out.println("removepackinfo:" + removepackinfo + "oldhcanlist:" + old_channellist);
				List<PackageInformation> removepackInfo = c.getPackInfo(removepackinfo, Object.getCastype(),
						remainingDays);

				rddpv.setRemainingDays(remainingDays);
				rddpv.setLco(lco);
				rddpv.setMso(mso);
				rddpv.setCustomerpayamount(Double.valueOf(df2.format(0.00)));
				rddpv.setMsoamount(0.00);
				rddpv.setSublcoamount(Double.valueOf(df2.format(0.00)));
				rddpv.setLcodeductamount(Double.valueOf(df2.format(0.00)));
				rddpv.setCustomerpayrate(Double.valueOf(df2.format(0.00)));
				rddpv.setCustomerpaytax(Double.valueOf(df2.format(0.00)));
//				rddpv.setProductlist(String.valueOf(packageid));
//				rddpv.setProductListLog(String.valueOf(packageid));
				
				rddpv.setProductlist("0");
				rddpv.setProductListLog("0");
				rddpv.setPackinfo(packInfo);
				rddpv.setDays(0);
				rddpv.setBalance(0);
				rddpv.setRechargeamount(0);
				rddpv.setMonthlyrental(Double.valueOf(df2.format(0 * 30)));
				rddpv.setDayperview(0);
				rddpv.setLastrechargeamount(Double.valueOf(df2.format(amount)));
				rddpv.setLastrechargedate(smartRecharInfo.getLastRechargeDate());
				rddpv.setRemovepackageinfo(removepackInfo);
				rddpv.setRemoveproductlist(old_channellist);
				rddpv.setTotalrefundtolco(0.0);
				rddpv.setCardoldbalance(c.getcardbalance(smartcard, userAgent));
				rddpv.setIp(ip);
				rddpv.setTotalamountrecharge(0.00);
				rddpv.setRemarks(remarks);
				rddpv.setSuspendflag(1);
				rddpv.setResumeby(0);
				if (userAgent == 1 || userAgent == 9) {
					rddpv.setSuspendedby(1);
				} else if (userAgent == 4 || userAgent == 2 || userAgent == 3) {
					rddpv.setSuspendedby(Object.getOpid());
				} else {
					rddpv.setSuspendedby(0);
				}
				rddpv.setLastupdateddate(Dateformat.getcurrentdatetime());
				rddpv.setBasepackcustomeramount(0.00);
				rddpv.setDiscountcustomeramount(0.00);
				rddpv.setMrpcustomeramount(0.00);
				rddpv.setExpirydate(Dateformat.getcurrentdatetime());
				rddpv.setOldexpirydate(smartRecharInfo.getNewExpiryDate());
				rddpv.setBillbalance(0);
				break;

			}
			case 5:// resume
			{
				List<PackageInformation> lco = new ArrayList<>();
				List<PackageInformation> mso = new ArrayList<>();
				SmartcardSuspend sup = c.getSmartcardSuspendBysmartcard(smartcard);
				remainingDays = 0;
				double balance = 0;
				double newDayPerView = 0;
				String productlist = "0";
				String expiryDate = "";
				boolean iscalendarrechage = false;
				System.out.println("resume subinfo-----");
				if (sup.getProductlist().equals("0") && sup.getRemainingdays() == 0 && sup.getDayperview() == 0) {
					remainingDays = 0;
					balance = 0;
					newDayPerView = 0;
					expiryDate = c.getexistingPackageExpiryDate(smartcard);

				} else {

					balance = sup.getCardbalance();
					newDayPerView = sup.getDayperview();
					productlist = sup.getProductlist();

					String current_date = Dateformat.getcurrentdate_ymd();
					String suspend_date = sup.getCreateddate().substring(0, 10);
					Integer checksmartcardsuspend = smartcardallocationRepository.getBySmartcardIssuspend(smartcard);
					System.out.println("current date --" + current_date + " suspend date --" + suspend_date);

					if (checksmartcardsuspend != null && checksmartcardsuspend == 1) {
						remainingDays = sup.getRemainingdays();
					} else {
						if (current_date.equals(suspend_date)) {
							remainingDays = sup.getRemainingdays();
						} else {
							remainingDays = sup.getRemainingdays() - 1;
						}
					}

					System.out.println("remainingDays-----" + remainingDays);
					expiryDate = Dateformat.getExpiryDateUsingViewableDays(remainingDays);
				}
				System.out.println("remainingDays-----" + remainingDays);
				productlist = productlist.endsWith(",") ? productlist.substring(0, productlist.length() - 1)
						: productlist;
				productlist = productlist == null ? "0" : productlist;
				System.out.println("suspend balance-----" + balance + "newDayperview:" + newDayPerView + "productlist:"
						+ productlist);
				System.out.println("suspend remainingDays-----" + remainingDays + "expirydate:" + expiryDate + ":");
				List<PackageInformation> packInfo = getPerDayAmountByLcoGroup(productlist, viewableDays,
						Object.getLcogroupid(), iscalendarrechage);
				System.out.println("packinfo-----" + packInfo);
				rddpv.setRemainingDays(remainingDays);
				rddpv.setLco(lco);
				rddpv.setMso(mso);
				rddpv.setCustomerpayamount(Double.valueOf(df2.format(0.00)));
				rddpv.setMsoamount(0.00);
				rddpv.setSublcoamount(Double.valueOf(df2.format(0.00)));
				rddpv.setLcodeductamount(Double.valueOf(df2.format(0.00)));
				rddpv.setCustomerpayrate(Double.valueOf(df2.format(0.00)));
				rddpv.setCustomerpaytax(Double.valueOf(df2.format(0.00)));
				rddpv.setProductlist(productlist);
				rddpv.setProductListLog(productlist);
				rddpv.setPackinfo(packInfo);
				rddpv.setDays(remainingDays);
				rddpv.setBalance(balance);
				rddpv.setRechargeamount(0);
				rddpv.setMonthlyrental(Double.valueOf(df2.format(newDayPerView * 30)));
				rddpv.setDayperview(Double.valueOf(df2.format(newDayPerView)));

				rddpv.setLastrechargeamount(Double.valueOf(df2.format(smartRecharInfo.getLastRechargeAmount())));
				rddpv.setLastrechargedate(smartRecharInfo.getLastRechargeDate());
				rddpv.setRemovepackageinfo(new ArrayList<>());
				rddpv.setRemoveproductlist("");
				rddpv.setTotalrefundtolco(0.0);
				rddpv.setCardoldbalance(c.getcardbalance(smartcard, userAgent));
				rddpv.setTotalamountrecharge(Double.valueOf(df2.format(balance)));
				rddpv.setIp(ip);
				rddpv.setRemarks("");
				rddpv.setSuspendflag(0);
				rddpv.setSuspendedby(0);
				if (userAgent == 1 || userAgent == 9) {
					rddpv.setResumeby(1);
				} else if (userAgent == 4 || userAgent == 2 || userAgent == 3) {
					rddpv.setResumeby(Object.getOpid());
				}

				rddpv.setLastupdateddate(Dateformat.getcurrentdatetime());
				rddpv.setBasepackcustomeramount(0.00);
				rddpv.setDiscountcustomeramount(0.00);
				rddpv.setMrpcustomeramount(0.00);
				rddpv.setExpirydate(expiryDate);
				rddpv.setOldexpirydate(smartRecharInfo.getNewExpiryDate());
				rddpv.setBillbalance(0);
				System.out.println("dayperview:" + rddpv.getDayperview());
				break;
			}
			case 6: { // product add

				List<PackageInformation> mso = new ArrayList<>();
				List<PackageInformation> lco = new ArrayList<>();
				List<PackageInformation> sublco = new ArrayList<>();
				String list = "";
				for (Integer s : channellist) {
					list += String.valueOf(s) + ",";
				}
				list = list.replaceAll(",$", "");
				String new_addonlist = c.new_chanlist_product(smartcard, channellist, userAgent);
				System.out.println("new_addonlist***************productadd:" + new_addonlist);
				remainingDays = viewableDays;//
				boolean iscalendarrecharge = false;
				if (userAgent <= 4) { // for userAgents 0, 1, 2, 3, 4
					System.out.println("useragent:" + userAgent);
					mso = calculateMso(list, remainingDays, Object, smartcard, iscalendarrecharge);
				} else if (userAgent == 5 || userAgent == 6 || userAgent == 7) {
					lco = calculateMso(list, remainingDays, Object, smartcard, iscalendarrecharge);
				}
				System.out.println("msoinfocome:***************" + mso + "lcoincome:" + lco);
				System.out.println("list:***************" + list + "channelist:" + channellist + "packageid:"
						+ smartRecharInfo.getNewBase());
				int packid = c.getBasedIdByChannellist(list, pt.basetype);

				int area_id = c.getSubscriberMstDetailsbySubId(Object.getSubid()).getAreaid();
//				System.out.println("packageid***packagemanage*************" + packid);
				int new_order_id = c.getPackageId(packid);

				int new_pack_id = c.getPackageIdByOrderid(new_order_id);

				double new_mrp = c.getLcocommission(packageid);
				System.out.println("new_mrp:" + new_mrp);
//				double new_discount = commonClass.getDiscountByOpAreaPack(Object.getOpid(), new_pack_id, area_id,
//						smartcard, new_mrp);

				List<Double> discount_amounts = commonClass.GET_DISCOUNT_DETAILS(Object.getOpid(), smartcard, list, 0,
						plantype, plan, retailer_id, userAgent, 0);
				double new_discount = discount_amounts.get(2);// discount

				double new_recharge_amount = Double
						.valueOf(df2.format(c.getPerdayCustomerAmount(list) * remainingDays));
				double days_discount = (new_discount / 30) * viewableDays;

//				//new addon discount
//				
//				double addon_discount=c.getAddondiscount(list, Object.getOpid(), 0, 2, false, area_id, smartcard, new_mrp, viewableDays);
//				
//				double bothdiscount=days_discount+addon_discount;
//				
//				//

				double subpayamount = new_recharge_amount - days_discount;
				System.out.println("new_rechargeamount:" + new_recharge_amount + "remainingdays:" + remainingDays);
				System.out.println("packid::***************" + packid + "newpackid:" + new_pack_id + "newmrp:" + new_mrp
						+ "new_discount:" + new_discount + "daysdscount:" + days_discount);
				double msoamount = Getmsoamount(userAgent, list, remainingDays, Object, plantype, plan, smartcard);

				System.out.println(" *** addon add subpayamount:" + subpayamount + "msoamount:" + msoamount
						+ "viwableDays:" + viewableDays + "daysdiscount:" + days_discount);

//				double sublcoamount = 0.0;
//				double lcodeductamount = 0.0;
				double sublco_withoutbase = 0;

				if (userAgent == 4) {
					sublco = c.getPerDayAmountBysublco(list, viewableDays, retailer_id, Object.getOpid(), packageid,
							smartRecharInfo.getNewBase(), Object.getLcogroupid());
					// new
//					   sublco_withoutbase = c.getPerdayCustomerAmountWithoutBase(list, remainingDays);

				}
				double previousbalance = c.getcardbalance(smartcard, userAgent);
				double Last_total_amount_recharge = previousbalance + amount;
				List<PackageInformation> packInfo = getPerDayAmountByLcoGroup(new_addonlist, viewableDays,
						Object.getLcogroupid(), iscalendarrecharge);

				System.out.println("packinfo***packmanage" + packInfo);
				rddpv.setSublcoIncomes(sublco);
				rddpv.setRemainingDays(remainingDays);
				rddpv.setLco(lco);
				rddpv.setMso(mso);
				rddpv.setMsoamount(Double.parseDouble(df2.format(msoamount)));
				rddpv.setSublcoamount(Double.valueOf(df2.format(0.00)));
				rddpv.setLcodeductamount(Double.valueOf(df2.format(0.00)));
				rddpv.setCustomerpayrate(Double.valueOf(df2.format(0.00)));
				rddpv.setCustomerpaytax(Double.valueOf(df2.format(0.00)));
				rddpv.setProductlist(list);
				rddpv.setProductListLog(new_addonlist);
				rddpv.setPackinfo(packInfo);
				rddpv.setDays(remainingDays);
				rddpv.setBalance(Double.valueOf(df2.format(Last_total_amount_recharge)));
				rddpv.setRechargeamount(Double.valueOf(df2.format(amount)));
				rddpv.setMonthlyrental(Double.valueOf(df2.format(dayperview * 30)));
				rddpv.setDayperview(Double.valueOf(df2.format(dayperview)));
				rddpv.setLastrechargeamount(Double.valueOf(df2.format(smartRecharInfo.getLastRechargeAmount())));
				rddpv.setLastrechargedate(smartRecharInfo.getLastRechargeDate());
				rddpv.setRemovepackageinfo(new ArrayList<>());
				rddpv.setRemoveproductlist("0");
				rddpv.setTotalrefundtolco(0.0);
				rddpv.setCardoldbalance(previousbalance);
				rddpv.setIp("");
				rddpv.setTotalamountrecharge(Double.valueOf(df2.format(Last_total_amount_recharge)));
				rddpv.setRemarks(remarks);
				rddpv.setSuspendflag(0);
				rddpv.setSuspendedby(0);
				rddpv.setResumeby(0);
				rddpv.setLastupdateddate(Dateformat.getcurrentdatetime());
				rddpv.setExpirydate(smartRecharInfo.getNewExpiryDate());
				rddpv.setOlddayperview(smartRecharInfo.getNewDayPerView());
				rddpv.setOldexpirydate(smartRecharInfo.getNewExpiryDate());
				rddpv.setCustomerpayamount(Double.valueOf(df2.format(subpayamount)));
				rddpv.setBillbalance(0);
//				rddpv.setWithoutbaseamount(sublco_withoutbase);

			}
				break;
			case 7:// remove product
			{

				if (c.checkIsFullRefund(Object.getOpid())) {
					remainingDays++;
				}

				String removelist = "";
				StringBuilder s1 = new StringBuilder();
				for (Integer i : channellist) {
					s1.append(i).append(",");
				}
				String s2 = s1.toString();
				removelist = s2.endsWith(",") ? s1.deleteCharAt(s1.length() - 1).toString() : s2;
				System.out.println("remove list***********:" + removelist);
				String old_channellist = c.GetCardCurrentChannellist(smartcard, userAgent);
				String str1[] = removelist.split(",");
				String str2[] = old_channellist.split(",");
				String newstr = "";
				for (String st : str2) {
					if (!check(st, str1)) {
						newstr = newstr.concat(st) + ",";
					} else {
					}
				}
				System.out.println("newstr***********:" + newstr);
				double newDayPerView = 0.00;
				double removeamount = 0.00;
				String new_Channel_list = newstr.replaceAll(",$", "");
				removeamount = Double.valueOf(df2.format(c.getPerdayCustomerAmount(removelist) * remainingDays));
				newDayPerView = c.getPerdayCustomerAmount(new_Channel_list);
				List<PackageInformation> lco = new ArrayList<>();
				List<PackageInformation> mso = new ArrayList<>();
				List<PackageInformation> sublco = new ArrayList<>();
				double totalrefundtolco = 0.00;
				double sublcoamount = 0.0;
				double lcodeductamount = 0.0;
				double withoutbaseamount = 0.0;
				boolean iscalendarrecharge = false;
				System.out.println("remainingdays cancel***********:" + remainingDays);
				if (userAgent <= 4 || userAgent == 9) { // for userAgents 0, 1, 2, 3, 4
					lco = calculateMso(removelist, remainingDays, Object, smartcard, iscalendarrecharge);
					totalrefundtolco = Getmsoamount(userAgent, removelist, remainingDays, Object, plantype, plan,
							smartcard);
				} else if (userAgent == 5 || userAgent == 6 || userAgent == 7) {
					boolean checkdistributor = operatorrepo.checkIsDistributor(Object.getOpid()) > 0;
					mso = calculateMso(removelist, remainingDays, Object, smartcard, iscalendarrecharge);
					totalrefundtolco = Getlcoamount(userAgent, removelist, remainingDays, Object, checkdistributor);
				}
//				totalrefundtolco = Getmsoamount(userAgent, removelist, remainingDays, Object);
				System.out.println("totalrefundtolco remove product********:" + totalrefundtolco);
				System.out.println("remove newchannellsit:" + new_Channel_list + "expirydate:"
						+ smartRecharInfo.getNewExpiryDate());
				if (userAgent == 4) {
					PackageMaster pm = packagemasterRepository.getByPackageId(packageid);
					int order_id = pm != null ? pm.getReferenceid() : 0;
					Packages pk = packagesRepository.getByOrderid(order_id);
					int new_packag_id = pk != null ? pk.getPackageid() : 0;
					// new
					sublcoamount = commonClass.getSublcoRate(Object.getOpid(), retailer_id, new_packag_id, viewableDays,
							Object.getLcogroupid(), packageid); // mso amount
//end new
					sublco = commonClass.getPerDayAmountBySubLcoGroup(removelist, remainingDays, retailer_id);
					withoutbaseamount = c.getPerdayCustomerAmountWithoutBase(removelist, remainingDays);
				}
				double previousbalance = c.getcardbalance(smartcard, userAgent);

				double balance = previousbalance - removeamount;
				List<PackageInformation> packInfo = getPerDayAmountByLcoGroup(new_Channel_list, remainingDays,
						Object.getLcogroupid(), iscalendarrecharge);
				System.out.println("packinfo:::packmanage:" + packInfo);
				List<PackageInformation> removepackInfo = c.getPackInfo(removelist, Object.getCastype(), remainingDays);
				System.out.println("removepackinfo:::packmanage:" + removepackInfo);
				rddpv.setLco(lco);
				rddpv.setMso(mso);
				rddpv.setTotalrefundtolco(totalrefundtolco);
				rddpv.setCustomerpayamount(0.0);
				rddpv.setRechargeamount(0);
				rddpv.setRemainingDays(remainingDays);
				rddpv.setDays(0);// for product remove
				rddpv.setBalance(Double.valueOf(df2.format(balance)));
				rddpv.setCardoldbalance(previousbalance);
				rddpv.setMonthlyrental(Double.valueOf(df2.format(dayperview * 30)));
				rddpv.setDayperview(Double.valueOf(df2.format(dayperview)));
				rddpv.setLastrechargeamount(Double.valueOf(df2.format(smartRecharInfo.getLastRechargeAmount())));
				rddpv.setLastrechargedate(smartRecharInfo.getLastRechargeDate());
				rddpv.setSuspendflag(0);
				rddpv.setProductlist(new_Channel_list);
				rddpv.setProductListLog(new_Channel_list);
				rddpv.setRemoveproductlist(removelist);
				rddpv.setCustomerpayrate(removeamount);
				rddpv.setPackinfo(packInfo);
				rddpv.setTotalamountrecharge(Double.valueOf(df2.format(balance)));
				rddpv.setRemovepackageinfo(removepackInfo);
				rddpv.setResumeby(0);
				rddpv.setMsoamount(Double.valueOf(df2.format(totalrefundtolco)));
				rddpv.setSublcoamount(sublcoamount);
				rddpv.setLcodeductamount(0.00);
				rddpv.setCustomerpaytax(0.0);
				rddpv.setWithoutbaseamount(withoutbaseamount);
				rddpv.setIp(ip);
				rddpv.setRemarks(remarks);
				rddpv.setSuspendedby(0);
				rddpv.setLastupdateddate(Dateformat.getcurrentdatetime());
				rddpv.setExpirydate(smartRecharInfo.getNewExpiryDate());
				rddpv.setOldexpirydate(smartRecharInfo.getNewExpiryDate());
				rddpv.setSublcoIncomes(sublco);
				rddpv.setBillbalance(0);
				
				break;
			}

			case 8:// base change active
			{
				remainingDays = c.getRemainingCardDays(smartcard);
				int playdays = remainingDays + 1;
				System.out.println("remainingday:" + remainingDays + "playdays:" + playdays);
				if (c.checkIsFullRefund(Object.getOpid())) {
					remainingDays = playdays;
				}
				String new_channelist = c.getnew_channellist(smartcard, packageid, userAgent);
				dayperview = c.getPerDayAmountOfNewProductCustomerPrice(packageid, smartcard, userAgent);
				int old_package_id = smartRecharInfo.getNewBase();
				double refundamount = packagemasterRepository.findSumCustomerAmount(String.valueOf(old_package_id))
						* remainingDays;
				double msopayamount = packagemasterRepository.findSumCustomerAmount(String.valueOf(packageid))
						* playdays;
				double newbalance = c.getcardbalance(smartcard, userAgent);
				double calc_balance = (newbalance - refundamount + msopayamount);
				System.out.println("cacl_balance:" + calc_balance + "msopayamount:" + msopayamount + "remainingdays:"
						+ remainingDays);
				System.out.println("oldpackageid:" + old_package_id);
				List<PackageInformation> lco = new ArrayList<>();
				List<PackageInformation> mso = new ArrayList<>();

				double totalrefundtolco = 0.00;
				double msoamount = 0.00;
				double sublcoamount = 0.0;
				double lcodeductamount = 0.0;
				double withoutbaseamount = 0.0;
				boolean iscalendarrecharge = false;
				System.out.println("opid:" + Object.getOpid());
				boolean checkdistributor = operatorrepo.checkIsDistributor(Object.getOpid()) > 0;
				int area_id = c.getSubscriberMstDetailsbySubId(Object.getSubid()).getAreaid();
				int new_order_id = packagemasterRepository.findById(packageid).getReferenceid();
				int new_pack_id = packagesRepository.findByOrderid(new_order_id).getPackageid();
				System.out.println("checkdistributor:" + checkdistributor);
				if (userAgent <= 4 || userAgent == 9) { // for userAgents 0, 1, 2, 3, 4

					if (checkdistributor) {
						boolean checkdisunderlco = operatorrepo.checkIsDistributorUnderLco(Object.getOpid()) > 0;
						double commission = 0.00;
						if (checkdisunderlco) {
							int distributorid = operatorrepo.getDistributorId(Object.getOpid());

							boolean ischecked = distributorcommissionRepository.checkIsUsed(Object.getOpid(),
									distributorid, new_pack_id) > 0;

							if (ischecked) {
								commission = distributorcommissionRepository.getDistributorCommission(Object.getOpid(),
										distributorid, new_pack_id);
								commission = commission / 30;
								commission = commission * playdays;
							}
						}

						mso = getPerDayAmountByLcoGroupDistributor(String.valueOf(packageid), playdays,
								Object.getLcogroupid(), iscalendarrecharge);
						msoamount = getTotalMsoAmountByDistributorGroup(String.valueOf(packageid), playdays,
								Object.getLcogroupid(), plantype, plan, smartcard) + commission;

					} else {
						mso = calculateMso(String.valueOf(packageid), playdays, Object, smartcard, iscalendarrecharge);
						msoamount = Getmsoamount(userAgent, String.valueOf(packageid), playdays, Object, plantype, plan,
								smartcard);

					}
					System.out.println("msoamount:" + msoamount + "playdays:" + playdays);
//					mso = calculateMso(String.valueOf(packageid), playdays, Object, smartcard);
//					msoamount = Getmsoamount(userAgent, String.valueOf(packageid), playdays, Object);

					lco = calculateRefundAmount(String.valueOf(old_package_id), remainingDays, smartcard);
					totalrefundtolco = (c.getPerDayAmountMsoRefund(String.valueOf(old_package_id), smartcard))
							* remainingDays;

				} else if (userAgent == 5 || userAgent == 6 || userAgent == 7) {

					lco = calculateMso(String.valueOf(packageid), playdays, Object, smartcard, iscalendarrecharge);
//					msoamount = commonClass.getPerDayAmountLcoRefund(String.valueOf(packageid), smartcard);
					msoamount = commonClass.getPerDayAmountMsoRefund(String.valueOf(packageid), smartcard);
					mso = calculateRefundAmount(String.valueOf(old_package_id), remainingDays, smartcard);
					totalrefundtolco = (c.getPerDayLcoCommissionRefund(String.valueOf(old_package_id), smartcard))
							* remainingDays;
				}

				double new_mrp = packagemasterRepository.findById(packageid).getLcocommission();
//				double new_discount = commonClass.getDiscountByOpAreaPack(Object.getOpid(), new_pack_id, area_id,
//						smartcard, new_mrp);
//				
				List<Double> discount_amounts = commonClass.GET_DISCOUNT_DETAILS(Object.getOpid(), smartcard,
						String.valueOf(packageid), 0, plantype, plan, retailer_id, userAgent, playdays);// for
																										// remainingdays
																										// for base
																										// change active
																										// plan type is
																										// not available
																										// so pass
																										// remaining
																										// days
				double new_discount = discount_amounts.get(2);// discount

				double days_discount = (new_discount / 30) * playdays;
				double subpayamount = msopayamount - days_discount;
				System.out.println("subpayamount:" + subpayamount);

				System.out.println("without round subpayamount:" + subpayamount);
				System.out.println("msoamount*******:" + msoamount);
				System.out.println("msopayamount*******:" + msopayamount + "days_discount:" + days_discount);
				System.out.println("base not expiry subpayamount************:" + subpayamount + "viewabledays:"
						+ viewableDays + "dayperview:" + dayperview);
				List<PackageInformation> sublco = new ArrayList<>();
				if (userAgent == 4) {
					sublcoamount = commonClass.getSublcoRate(Object.getOpid(), retailer_id, new_pack_id, viewableDays,
							Object.getLcogroupid(), packageid);// this is doubt
					lcodeductamount = commonClass.getsublcorateDedecttoLco(Object.getOpid(), retailer_id, new_pack_id,
							viewableDays, Object.getLcogroupid(), packageid); // lco
					withoutbaseamount = c.getPerdayCustomerAmountWithoutBase(String.valueOf(packageid), remainingDays);
					sublco = c.getPerDayAmountBysublco(String.valueOf(packageid), viewableDays, retailer_id,
							Object.getOpid(), packageid, new_pack_id, Object.getLcogroupid());

				}

				List<PackageInformation> packInfo = getPerDayAmountByLcoGroup(new_channelist, remainingDays,
						Object.getLcogroupid(), iscalendarrecharge);
				List<PackageInformation> removepackInfo = new ArrayList<>();
				rddpv.setLco(lco);
				rddpv.setMso(mso);
				rddpv.setTotalrefundtolco(Double.valueOf(df2.format(totalrefundtolco)));
				rddpv.setCustomerpayamount(Double.valueOf(df2.format(subpayamount)));
				rddpv.setRechargeamount(0);
				rddpv.setRemainingDays(remainingDays);
				rddpv.setDays(remainingDays);
				rddpv.setBalance(calc_balance);
				rddpv.setCardoldbalance(0.00);
				rddpv.setMonthlyrental(Double.valueOf(df2.format(dayperview * 30)));
				rddpv.setDayperview(Double.valueOf(df2.format(dayperview)));
				rddpv.setLastrechargeamount(Double.valueOf(df2.format(smartRecharInfo.getLastRechargeAmount())));
				rddpv.setLastrechargedate(smartRecharInfo.getLastRechargeDate());
				rddpv.setSuspendflag(0);
				rddpv.setProductlist(String.valueOf(packageid));
				rddpv.setProductListLog(new_channelist);
				rddpv.setRemoveproductlist("0");
				rddpv.setCustomerpayrate(
						packagemasterRepository.getCustomerPerDayRate(String.valueOf(packageid)) * remainingDays);
				rddpv.setPackinfo(packInfo);
				rddpv.setTotalamountrecharge(Double.valueOf(df2.format(calc_balance)));
				rddpv.setRemovepackageinfo(removepackInfo);
				rddpv.setResumeby(0);
				rddpv.setMsoamount(Double.valueOf(df2.format(msoamount)));
				rddpv.setSublcoamount(sublcoamount);
				rddpv.setLcodeductamount(lcodeductamount);
				rddpv.setCustomerpaytax(
						packagemasterRepository.getCustomerPerDayTax(String.valueOf(packageid)) * remainingDays);
				rddpv.setWithoutbaseamount(withoutbaseamount);
				rddpv.setIp(ip);
				System.out.println("reamarks*******:" + remarks);
				rddpv.setRemarks(remarks); // change base
				rddpv.setSuspendedby(0);

				rddpv.setLastupdateddate(Dateformat.getcurrentdatetime());
				List<PackageInformation> logremovepackInfo = c.getPackInfo(String.valueOf(old_package_id),
						Object.getCastype(), remainingDays);
				System.out.println("logremovepackInfo*******:" + logremovepackInfo);
				rddpv.setLogpackinfo(logremovepackInfo);
				rddpv.setSublcoIncomes(sublco);
				rddpv.setExpirydate(smartRecharInfo.getNewExpiryDate());
				rddpv.setOldexpirydate(smartRecharInfo.getNewExpiryDate());
				rddpv.setBillbalance(0);

				break;
			}
			case 9:// base change expiry
			{
				List<PackageInformation> lco = new ArrayList<>();
				List<PackageInformation> mso = new ArrayList<>();
				String new_channelist = String.valueOf(packageid);
				dayperview = c.getPerdayCustomerAmount(new_channelist);
				System.out.println("amount calculation dayperview:******" + dayperview + "packageied:" + packageid);

				double totalrefundtolco = 0.00;
				double msoamount = 0.00;
				double sublcoamount = 0.0;
				double lcodeductamount = 0.0;
				double withoutbaseamount = 0.0;
				viewableDays = (int) Math.round(amount / dayperview);
				System.out.println("base change calculation in package mange amount************:" + amount
						+ "viewableDays***:" + viewableDays + "dayperview:" + dayperview);
				String expiryDate = Dateformat.getExpiryDateUsingViewableDays(viewableDays - 1);
				System.out.println("expiryDate******:" + expiryDate);

				boolean checkdistributor = operatorrepo.checkIsDistributor(Object.getOpid()) > 0;
				int area_id = c.getSubscriberMstDetailsbySubId(Object.getSubid()).getAreaid();
				int new_order_id = packagemasterRepository.findById(packageid).getReferenceid();
				int new_pack_id = packagesRepository.findByOrderid(new_order_id).getPackageid();

				int dayscal = 0;

				dayscal = viewableDays;
				boolean iscalendarrecharge = false;
				if (plantype == 3 || plantype == 4) {
					if (ms.isCalendarrecharge()) {
						dayscal = 30;
						iscalendarrecharge = is.true_isactive;
					}
				}
				System.out.println("checkdistributor******:" + checkdistributor);
				if (userAgent <= 4 || userAgent == 9) { // for userAgents 0, 1, 2, 3, 4
					if (checkdistributor) {
						boolean checkdisunderlco = operatorrepo.checkIsDistributorUnderLco(Object.getOpid()) > 0;
						double commission = 0.00;
						if (checkdisunderlco) {
							int distributorid = operatorrepo.getDistributorId(Object.getOpid());

							boolean ischecked = distributorcommissionRepository.checkIsUsed(Object.getOpid(),
									distributorid, new_pack_id) > 0;

							if (ischecked) {
								commission = distributorcommissionRepository.getDistributorCommission(Object.getOpid(),
										distributorid, new_pack_id);
								commission = commission / 30;
								commission = commission * dayscal;
							}
						}

						mso = getPerDayAmountByLcoGroupDistributor(new_channelist, viewableDays, Object.getLcogroupid(),
								iscalendarrecharge);
						msoamount = getTotalMsoAmountByDistributorGroup(new_channelist, dayscal, Object.getLcogroupid(),
								plantype, plan, smartcard) + commission;

					} else {

						mso = calculateMso(new_channelist, viewableDays, Object, smartcard, iscalendarrecharge);
						msoamount = Getmsoamount(userAgent, new_channelist, dayscal, Object, plantype, plan, smartcard);

					}

//					mso = calculateMso(String.valueOf(packageid), remainingDays, Object, smartcard);
				} else if (userAgent == 5 || userAgent == 6 || userAgent == 7) {
					lco = calculateMso(new_channelist, viewableDays, Object, smartcard, iscalendarrecharge);
					msoamount = Getmsoamount(userAgent, new_channelist, dayscal, Object, plantype, plan, smartcard);

				}

				System.out.println(
						"base expiry dayperview:" + dayperview + "msoamountamount" + msoamount + "amount:" + amount);

				double new_mrp = packagemasterRepository.findById(packageid).getLcocommission();
//				double new_discount = commonClass.getDiscountByOpAreaPack(Object.getOpid(), new_pack_id, area_id,
//						smartcard, new_mrp);

				List<Double> discount_amounts = commonClass.GET_DISCOUNT_DETAILS(Object.getOpid(), smartcard,
						String.valueOf(packageid), 0, plantype, plan, retailer_id, userAgent, 0);
				double new_discount = discount_amounts.get(2);// discount

				double days_discount = (new_discount / 30) * viewableDays;
				double subpayamount = amount - days_discount;
				System.out.println("subpayamount:" + subpayamount + "daysdiscount:" + days_discount);
				List<PackageInformation> sublco = new ArrayList<>();
				if (userAgent == 4) {
					sublcoamount = commonClass.getSublcoRate(Object.getOpid(), retailer_id, new_pack_id, viewableDays,
							Object.getLcogroupid(), packageid);// this is doubt
					lcodeductamount = commonClass.getsublcorateDedecttoLco(Object.getOpid(), retailer_id, new_pack_id,
							viewableDays, Object.getLcogroupid(), packageid); // lco
					withoutbaseamount = c.getPerdayCustomerAmountWithoutBase(String.valueOf(packageid), remainingDays);
					sublco = c.getPerDayAmountBysublco(String.valueOf(packageid), viewableDays, retailer_id,
							Object.getOpid(), packageid, new_pack_id, Object.getLcogroupid());

				}

//				if (plantype == 3 || plantype == 4) {
//					if (ms.isCalendarrecharge()) {
//						for (PackageInformation packageInfo : mso) {
//							packageInfo.setCalendarrecharge(is.true_isactive);
//						}
//						for (PackageInformation packageInfo : lco) {
//							packageInfo.setCalendarrecharge(is.true_isactive);
//						}
//
//						for (PackageInformation packageInfo : sublco) {
//							packageInfo.setCalendarrecharge(is.true_isactive);
//						}
//					}
//				}
				System.out.println("lco deduct amount:" + lcodeductamount);
				List<PackageInformation> packInfo = getPerDayAmountByLcoGroup(new_channelist, remainingDays,
						Object.getLcogroupid(), iscalendarrecharge);
				List<PackageInformation> removepackInfo = new ArrayList<>();
				rddpv.setLco(lco);
				rddpv.setMso(mso);
				rddpv.setTotalrefundtolco(totalrefundtolco);
				rddpv.setCustomerpayamount(Double.valueOf(df2.format(subpayamount)));
				rddpv.setRechargeamount(Double.valueOf(df2.format(amount)));
				rddpv.setRemainingDays(remainingDays);
				rddpv.setDays(viewableDays);
				rddpv.setBalance(amount);
				rddpv.setCardoldbalance(0.00);
				rddpv.setMonthlyrental(Double.valueOf(df2.format(dayperview * 30)));
				rddpv.setDayperview(Double.valueOf(df2.format(dayperview)));
				rddpv.setLastrechargeamount(Double.valueOf(df2.format(amount)));
				rddpv.setLastrechargedate(Dateformat.getcurrentdate_ymd());
				rddpv.setSuspendflag(0);
				rddpv.setProductlist(new_channelist);
				rddpv.setProductListLog(new_channelist);
				rddpv.setRemoveproductlist("0");
				rddpv.setCustomerpayrate(0.00);
				rddpv.setPackinfo(packInfo);
				rddpv.setTotalamountrecharge(Double.valueOf(df2.format(amount)));
				rddpv.setRemovepackageinfo(removepackInfo);
				rddpv.setResumeby(0);
				rddpv.setMsoamount(Double.valueOf(df2.format(msoamount)));
				rddpv.setSublcoamount(sublcoamount);
				rddpv.setLcodeductamount(lcodeductamount);
				rddpv.setCustomerpaytax(0.00);
				rddpv.setWithoutbaseamount(withoutbaseamount);
				rddpv.setIp(ip);
				rddpv.setRemarks(remarks); // change base
				rddpv.setSuspendedby(0);
				rddpv.setLastupdateddate(Dateformat.getcurrentdatetime());
				List<PackageInformation> logremovepackInfo = new ArrayList<>();
				rddpv.setLogpackinfo(logremovepackInfo);
				rddpv.setSublcoIncomes(sublco);
				rddpv.setExpirydate(expiryDate);
				rddpv.setOldexpirydate(smartRecharInfo.getOldExpiryDate());
				rddpv.setBillbalance(0);
				break;
			}
			case 10:// manage package calculation
			{

				String new_addonlist = c.new_chanlist_productNew(smartcard, channellist);
				new_addonlist = new_addonlist.endsWith(",") ? new_addonlist.substring(0, new_addonlist.length() - 1)
						: new_addonlist;
				double newDayPerView = c.getPerdayCustomerAmount(new_addonlist);
				System.out.println(
						"previoud_balance" + previous_balance + "amount:" + amount + "newDayPerView" + newDayPerView);
				viewableDays = (int) Math.round((previous_balance + amount) / newDayPerView);

				int newviewableDays = (int) Math.round((amount) / newDayPerView);
				double new_recharge_amount = Double
						.valueOf(df2.format(c.getPerdayCustomerAmount(new_addonlist) * viewableDays));
				String expiryDate = Dateformat.oldexpirydate_getExpiryDateUsingViewableDays(
						smartRecharInfo.getNewExpiryDate(), newviewableDays);

				int packid = c.getBasedIdByChannellist(new_addonlist, pt.basetype);
				System.out.println("packid***" + packid);
				int new_order_id = c.getPackageMasterByBase(packid).getReferenceid();

				int new_pack_id = c.getPackageIdByOrderid(new_order_id);
				// packages table package_id
				boolean checkdistributor = operatorrepo.checkIsDistributor(Object.getOpid()) > 0;
				System.out.println("newdaypervier*****:" + newDayPerView + "newviewableDays" + newviewableDays
						+ "newrechargeamount" + new_recharge_amount + "checkdistributor:" + checkdistributor);

				List<PackageInformation> lco = new ArrayList<>();
				List<PackageInformation> mso = new ArrayList<>();
				SmartcardAllocation obj = c.getSmartcardAllocationBySmartcard(smartcard);

				int dayscal = 0;
				boolean iscalendarrecharge = false;
				dayscal = newviewableDays;
				if (plantype == 3 || plantype == 4) {
					if (ms.isCalendarrecharge()) {
						dayscal = 30;
						iscalendarrecharge = is.true_isactive;
					}
				}
				double msoamount = 0.00;
				double lcocommission = 0.00;
				if (userAgent <= 4 || userAgent == 9) { // for userAgents 0, 1, 2, 3, 4
					System.out.println("useragent:" + userAgent);
					if (checkdistributor) {
						boolean checkdisunderlco = operatorrepo.checkIsDistributorUnderLco(Object.getOpid()) > 0;
						double commission = 0.00;
						if (checkdisunderlco) {
							int distributorid = operatorrepo.getDistributorId(Object.getOpid());

							boolean ischecked = distributorcommissionRepository.checkIsUsed(Object.getOpid(),
									distributorid, new_pack_id) > 0;

							if (ischecked) {
								commission = distributorcommissionRepository.getDistributorCommission(Object.getOpid(),
										distributorid, new_pack_id);
								commission = commission / 30;
								commission = commission * dayscal;
							}
						}
						mso = getPerDayAmountByLcoGroupDistributor(new_addonlist, newviewableDays,
								Object.getLcogroupid(), iscalendarrecharge);
						msoamount = getTotalMsoAmountByDistributorGroup(new_addonlist, dayscal, Object.getLcogroupid(),
								plantype, plan, smartcard) + commission;

					} else {
						mso = calculateMso(new_addonlist, newviewableDays, Object, smartcard, iscalendarrecharge);
						msoamount = Getmsoamount(userAgent, new_addonlist, dayscal, Object, plantype, plan, smartcard);

					}

//					mso = calculateMso(String.valueOf(packageid), viewableDays, Object, smartcard);

				} else if (userAgent == 5 || userAgent == 6 || userAgent == 7 || userAgent == 10) {

					if (checkdistributor) {
						boolean checkdisunderlco = operatorrepo.checkIsDistributorUnderLco(Object.getOpid()) > 0;
						double commission = 0.00;

						if (checkdisunderlco) {
							int distributorid = operatorrepo.getDistributorId(Object.getOpid());

							boolean ischecked = distributorcommissionRepository.checkIsUsed(Object.getOpid(),
									distributorid, new_pack_id) > 0;

							if (ischecked) {
								commission = distributorcommissionRepository.getDistributorCommission(Object.getOpid(),
										distributorid, new_pack_id);
								commission = commission / 30;
								commission = commission * dayscal;
							}
						}
						lco = getPerDayAmountByLcoGroupDistributor(new_addonlist, newviewableDays,
								Object.getLcogroupid(), iscalendarrecharge);
						msoamount = Getmsoamount(userAgent, new_addonlist, dayscal, Object, plantype, plan, smartcard);
						lcocommission = Getlcoamount(userAgent, new_addonlist, newviewableDays, Object,
								checkdistributor);

					} else {

						lco = calculateMso(new_addonlist, newviewableDays, Object, smartcard, iscalendarrecharge);

						msoamount = Getmsoamount(userAgent, new_addonlist, dayscal, Object, plantype, plan, smartcard);
						lcocommission = Getlcoamount(userAgent, new_addonlist, newviewableDays, Object,
								checkdistributor);
					}

				}

				System.out.println("msoamount***:" + msoamount + "lcocommission****" + lcocommission);
//				if (plantype == 3 || plantype == 4) {
//					if (ms.isCalendarrecharge()) {
//						System.out.println("calendar recharge  ------------");
//						for (PackageInformation packageInfo : mso) {
//							packageInfo.setCalendarrecharge(is.true_isactive);
//						}
//						for (PackageInformation packageInfo : lco) {
//							packageInfo.setCalendarrecharge(is.true_isactive);
//						}
//					}
//				}
				double new_mrp = c.getPackageMasterByBase(packid).getLcocommission();

				int area_id = c.getSubscriberMstDetailsbySubId(Object.getSubid()).getAreaid();

//				double new_discount = c.getDiscountByOpAreaPack(Object.getOpid(), new_pack_id, area_id, smartcard,
//						new_mrp);

				List<Double> discountamounts = commonClass.GET_DISCOUNT_DETAILS(Object.getOpid(), smartcard,
						new_addonlist, 0, plantype, plan, retailer_id, userAgent, 0);
				double new_discount = discountamounts.get(2);// discount

				double days_discount = (new_discount / 30) * newviewableDays;
				System.out.println("new_discount: " + new_discount + " ::: newviewableDays: " + newviewableDays
						+ " ::: days_discount: " + days_discount);
				double cus_amount = ((c.getPerdayCustomerAmount(new_addonlist)) * newviewableDays);
				System.out.println("cus_amount:" + cus_amount);
				double sub_payamount = cus_amount - days_discount;
				System.out.println("sub_payamount: " + sub_payamount);
				List<PackageInformation> packInfo = getPerDayAmountByLcoGroup(new_addonlist, newviewableDays,
						Object.getLcogroupid(), iscalendarrecharge);
				System.out.println("expirydate****:" + expiryDate);
				if (userAgent == 5) {

					int remaindays = newviewableDays % 30;
					if (remaindays == 0) {
						int planId = c.getPlanIdByDays(newviewableDays);

						List<Double> discount_amounts = c.GET_DISCOUNT_DETAILS(Object.getOpid(), smartcard,
								new_addonlist, 0, 1, String.valueOf(planId), retailer_id, userAgent, 0);
						rddpv.setBasepackcustomeramount(discount_amounts.get(0));
						rddpv.setCustomerpayamount(discount_amounts.get(1));

						rddpv.setDiscountcustomeramount(discount_amounts.get(2));
						rddpv.setMrpcustomeramount(Double.valueOf(df2.format(cus_amount)));

					}
				} else {
					rddpv.setBasepackcustomeramount(Double.valueOf(df2.format(
							((c.getPerdayCustomerAmount(String.valueOf(packid))) * newviewableDays) - days_discount)));
					rddpv.setCustomerpayamount(Double.valueOf(df2.format(sub_payamount)));
					rddpv.setDiscountcustomeramount(days_discount);

				}
				List<PackageInformation> sublco = new ArrayList<>();
				double withoutbaseamount = 0;
				double lcodeductamount = 0;
				double sublcoamount = 0;
				if (userAgent == 4) {
					sublcoamount = commonClass.getSublcoRate(Object.getOpid(), retailer_id, new_pack_id, dayscal,
							Object.getLcogroupid(), packageid);// this is doubt
					lcodeductamount = commonClass.getsublcorateDedecttoLco(Object.getOpid(), retailer_id, new_pack_id,
							dayscal, Object.getLcogroupid(), packageid); // lco
					withoutbaseamount = c.getPerdayCustomerAmountWithoutBase(new_addonlist, dayscal);
					sublco = c.getPerDayAmountBysublco(new_addonlist, newviewableDays, retailer_id, Object.getOpid(),
							packageid, new_pack_id, Object.getLcogroupid());
				}
				double Last_total_amount_recharge = previous_balance + new_recharge_amount;
				rddpv.setRemainingDays(remainingDays);
				rddpv.setLco(lco);
				rddpv.setMso(mso);
				rddpv.setMsoamount(Double.valueOf(df2.format(msoamount)));
				rddpv.setLcocommissionamount(lcocommission);
				rddpv.setSublcoamount(Double.valueOf(df2.format(0.00)));
				rddpv.setLcodeductamount(Double.valueOf(df2.format(0.00)));
				rddpv.setCustomerpayrate(Double.valueOf(df2.format(0.00)));
				rddpv.setCustomerpaytax(Double.valueOf(df2.format(0.00)));
				rddpv.setProductlist(new_addonlist);
				rddpv.setProductListLog(new_addonlist);
				rddpv.setPackinfo(packInfo);
				rddpv.setDays(newviewableDays);
				rddpv.setBalance(Double.valueOf(df2.format(amount)));
				rddpv.setRechargeamount(Double.valueOf(df2.format(amount)));
				rddpv.setMonthlyrental(Double.valueOf(df2.format(newDayPerView * 30)));
				rddpv.setDayperview(Double.valueOf(df2.format(newDayPerView)));
				rddpv.setLastrechargeamount(Double.valueOf(df2.format(smartRecharInfo.getLastRechargeAmount())));
				rddpv.setLastrechargedate(smartRecharInfo.getLastRechargeDate());
				rddpv.setLastupdateddate(Dateformat.getcurrentdatetime());
				rddpv.setExpirydate(expiryDate);
				rddpv.setRemovepackageinfo(new ArrayList<>());
				rddpv.setRemoveproductlist("");
				rddpv.setTotalrefundtolco(0.0);
				rddpv.setCardoldbalance(previous_balance);
				rddpv.setTotalamountrecharge(Double.valueOf(df2.format(Last_total_amount_recharge)));
				rddpv.setIp(ip);
				rddpv.setRemarks(remarks);
				rddpv.setSuspendflag(0);
				rddpv.setSuspendedby(0);
				rddpv.setResumeby(0);
				rddpv.setOlddayperview(smartRecharInfo.getNewDayPerView());
				rddpv.setOldexpirydate(smartRecharInfo.getNewExpiryDate());
				rddpv.setSublcoIncomes(sublco);
				rddpv.setWithoutbaseamount(withoutbaseamount);
				rddpv.setLcodeductamount(lcodeductamount);
				rddpv.setSublcoamount(sublcoamount);
				rddpv.setBillbalance(0);

				break;
			}

			case 11:// manage package calculation expiry
			{

				smartcardRecharge oldobject = c.getSmartcardInfo(smartcard, userAgent);
				String list = "";
				for (Integer s : channellist) {
					list += String.valueOf(s) + ",";
				}
				list = list.endsWith(",") ? list.substring(0, list.length() - 1) : list;

				String new_addonlist = c.new_chanlist_product(smartcard, channellist, userAgent);
				double newDayPerView = c.getPerdayCustomerAmount(new_addonlist);
				System.out.println(
						"newdayperview:" + newDayPerView + "previousbalance:" + previous_balance + "amount:" + amount);
				viewableDays = (int) Math.round((previous_balance + amount) / newDayPerView);
				String expiryDate = "";
				if (c.is_not_expired(oldobject.getNewExpiryDate())) {
					expiryDate = Dateformat.oldexpirydate_getExpiryDateUsingViewableDays(oldobject.getNewExpiryDate(),
							viewableDays);
				} else {
					String yesterdayDate = Dateformat.getyesterdaydate();
					System.out.println("yesterdaydate:" + yesterdayDate);
					expiryDate = Dateformat.oldexpirydate_getExpiryDateUsingViewableDays(yesterdayDate, viewableDays);

				}
				System.out.println("expirydate:" + expiryDate + "viewableDays" + viewableDays);
				double new_recharge_amount = Double.valueOf(df2.format(c.getPerdayCustomerAmount(list) * viewableDays));
				List<PackageInformation> lco = new ArrayList<>();
				List<PackageInformation> mso = new ArrayList<>();

				int dayscal = 0;
				boolean iscalendarrecharge = false;
				dayscal = viewableDays;
				if (plantype == 3 || plantype == 4) {
					if (ms.isCalendarrecharge()) {
						iscalendarrecharge = true;
						dayscal = 30;
					}
				}
				boolean checkdistributor = operatorrepo.checkIsDistributor(Object.getOpid()) > 0;
				int packid = c.getBasedIdByChannellist(new_addonlist, pt.basetype);// getting package id from
																					// channellist
				System.out.println("packid type 10***" + packid);
				int new_order_id = c.getPackageMasterByBase(packid).getReferenceid();

				int new_pack_id = c.getPackageIdByOrderid(new_order_id);
				// packages table package_id

				double msoamount = 0.00;
				double lcocommission = 0.00;
				if (userAgent <= 4 || userAgent == 9) { // for userAgents 0, 1, 2, 3, 4
					System.out.println("useragent:" + userAgent + "iscalendarecharge:" + iscalendarrecharge);
					if (checkdistributor) {
						boolean checkdisunderlco = operatorrepo.checkIsDistributorUnderLco(Object.getOpid()) > 0;
						double commission = 0.00;
						if (checkdisunderlco) {
							int distributorid = operatorrepo.getDistributorId(Object.getOpid());

							boolean ischecked = distributorcommissionRepository.checkIsUsed(Object.getOpid(),
									distributorid, new_pack_id) > 0;

							if (ischecked) {
								commission = distributorcommissionRepository.getDistributorCommission(Object.getOpid(),
										distributorid, new_pack_id);
								commission = commission / 30;
								commission = commission * dayscal;
							}
						}

						mso = getPerDayAmountByLcoGroupDistributor(list, viewableDays, Object.getLcogroupid(),
								iscalendarrecharge);
						msoamount = getTotalMsoAmountByDistributorGroup(list, dayscal, Object.getLcogroupid(), plantype,
								plan, smartcard) + commission;
					} else {
						mso = calculateMso(list, viewableDays, Object, smartcard, iscalendarrecharge);
						msoamount = Getmsoamount(userAgent, list, dayscal, Object, plantype, plan, smartcard);

					}

				} else if (userAgent == 5 || userAgent == 6 || userAgent == 7 || userAgent == 10) {

					if (checkdistributor) {
						boolean checkdisunderlco = operatorrepo.checkIsDistributorUnderLco(Object.getOpid()) > 0;
						double commission = 0.00;
						if (checkdisunderlco) {
							int distributorid = operatorrepo.getDistributorId(Object.getOpid());

							boolean ischecked = distributorcommissionRepository.checkIsUsed(Object.getOpid(),
									distributorid, new_pack_id) > 0;

							if (ischecked) {
								commission = distributorcommissionRepository.getDistributorCommission(Object.getOpid(),
										distributorid, new_pack_id);
								commission = commission / 30;
								commission = commission * dayscal;
							}
						}

						lco = getPerDayAmountByLcoGroupDistributor(list, viewableDays, Object.getLcogroupid(),
								iscalendarrecharge);
						msoamount = getTotalMsoAmountByDistributorGroup(list, dayscal, Object.getLcogroupid(), plantype,
								plan, smartcard) + commission;

						lcocommission = Getlcoamount(userAgent, list, dayscal, Object, checkdistributor);

					} else {

						lco = calculateMso(list, viewableDays, Object, smartcard, iscalendarrecharge);
						msoamount = Getmsoamount(userAgent, list, dayscal, Object, plantype, plan, smartcard);
						lcocommission = Getlcoamount(userAgent, list, dayscal, Object, checkdistributor);
					}
				}

//				if (plantype == 3 || plantype == 4) {
//					System.out.println("plantype3:");
//					if (ms.isCalendarrecharge()) {
//						System.out.println("calenrecharge:"+ms.isCalendarrecharge());
//						for (PackageInformation packageInfo : mso) {
//							System.out.println("packageinfo:");
//							 System.out.println("Before setting calendarrecharge: " + packageInfo.isCalendarrecharge());
//							packageInfo.setCalendarrecharge(is.true_isactive);
//							
//							System.out.println("after iscalenderrecharge"+packageInfo.isCalendarrecharge());
//						}
//						for (PackageInformation packageInfo : lco) {
//							 System.out.println("Before setting calendarrecharge: " + packageInfo.isCalendarrecharge());
//							packageInfo.setCalendarrecharge(is.true_isactive);
//							System.out.println("after iscalenderrecharge"+packageInfo.isCalendarrecharge());
//						}
//					}
//				}

				System.out.println("newaddonchannellist" + new_addonlist);

				double new_mrp = c.getPackageMasterByBase(packid).getLcocommission();

				int area_id = c.getSubscriberMstDetailsbySubId(Object.getSubid()).getAreaid();

//				double new_discount = c.getDiscountByOpAreaPack(Object.getOpid(), new_pack_id, area_id, smartcard,
//						new_mrp);

				List<Double> discountamounts = commonClass.GET_DISCOUNT_DETAILS(Object.getOpid(), smartcard, list, 0,
						plantype, plan, retailer_id, userAgent, 0);
				double new_discount = discountamounts.get(2);// discount

				double days_discount = (new_discount / 30) * viewableDays;
				System.out.println("new_discount: " + new_discount + " ::: newviewableDays: " + viewableDays
						+ " ::: days_discount: " + days_discount);

				double sub_payamount = new_recharge_amount - days_discount;
				System.out.println("sub_payamount: " + sub_payamount);
				List<PackageInformation> packInfo = getPerDayAmountByLcoGroup(new_addonlist, viewableDays,
						Object.getLcogroupid(), iscalendarrecharge);
				if (userAgent == 5) {

					int remaindays = viewableDays % 30;
					if (remaindays == 0) {
						int planId = c.getPlanIdByDays(viewableDays);

						List<Double> discount_amounts = c.GET_DISCOUNT_DETAILS(Object.getOpid(), smartcard,
								new_addonlist, 0, 1, String.valueOf(planId), retailer_id, userAgent, 0);
						rddpv.setBasepackcustomeramount(discount_amounts.get(0));
						rddpv.setCustomerpayamount(discount_amounts.get(1));

						rddpv.setDiscountcustomeramount(discount_amounts.get(2));
						rddpv.setMrpcustomeramount(Double.valueOf(df2.format(new_recharge_amount)));

					}
				} else {
					rddpv.setBasepackcustomeramount(Double.valueOf(df2.format(
							((c.getPerdayCustomerAmount(String.valueOf(packid))) * viewableDays) - days_discount)));
					rddpv.setCustomerpayamount(Double.valueOf(df2.format(sub_payamount)));
					rddpv.setDiscountcustomeramount(days_discount);

				}
				List<PackageInformation> sublco = new ArrayList<>();
				double withoutbaseamount = 0;
				double lcodeductamount = 0;
				double sublcoamount = 0;
				if (userAgent == 4) {
					sublcoamount = commonClass.getSublcoRate(Object.getOpid(), retailer_id, new_pack_id, dayscal,
							Object.getLcogroupid(), packid);// this is doubt
					System.out.println("sublcoamount:" + sublcoamount);
					lcodeductamount = commonClass.getsublcorateDedecttoLco(Object.getOpid(), retailer_id, new_pack_id,
							dayscal, Object.getLcogroupid(), packid); // lco
					System.out.println("lcodeductamount:" + lcodeductamount);
					withoutbaseamount = c.getPerdayCustomerAmountWithoutBase(new_addonlist, dayscal) - days_discount;
					System.out.println("withoutbaseamount:" + withoutbaseamount);
					sublco = c.getPerDayAmountBysublco(new_addonlist, dayscal, retailer_id, Object.getOpid(), packid,
							new_pack_id, Object.getLcogroupid());
					System.out.println("sublco:" + sublco);
				}
				double Last_total_amount_recharge = previous_balance + new_recharge_amount;
				rddpv.setRemainingDays(remainingDays);
				rddpv.setLco(lco);
				rddpv.setMso(mso);
				rddpv.setMsoamount(Double.valueOf(df2.format(msoamount)));
				rddpv.setLcocommissionamount(lcocommission);
				rddpv.setSublcoamount(Double.valueOf(df2.format(sublcoamount)));
				rddpv.setLcodeductamount(Double.valueOf(df2.format(0.00)));
				rddpv.setCustomerpayrate(Double.valueOf(df2.format(0.00)));
				rddpv.setCustomerpaytax(Double.valueOf(df2.format(0.00)));
				rddpv.setProductlist(list);
				rddpv.setProductListLog(new_addonlist);
				rddpv.setPackinfo(packInfo);
				rddpv.setDays(viewableDays);
				rddpv.setBalance(Double.valueOf(df2.format(new_recharge_amount)));
				rddpv.setRechargeamount(Double.valueOf(df2.format(amount)));
				rddpv.setMonthlyrental(Double.valueOf(df2.format(newDayPerView * 30)));
				rddpv.setDayperview(Double.valueOf(df2.format(newDayPerView)));
				rddpv.setLastrechargeamount(Double.valueOf(df2.format(smartRecharInfo.getLastRechargeAmount())));
				rddpv.setLastrechargedate(smartRecharInfo.getLastRechargeDate());
				rddpv.setLastupdateddate(Dateformat.getcurrentdatetime());
				rddpv.setExpirydate(expiryDate);
				rddpv.setRemovepackageinfo(new ArrayList<>());
				rddpv.setRemoveproductlist("");
				rddpv.setTotalrefundtolco(0.0);
				rddpv.setCardoldbalance(previous_balance);
				rddpv.setTotalamountrecharge(Double.valueOf(df2.format(Last_total_amount_recharge)));
				rddpv.setIp(ip);
				rddpv.setRemarks(remarks);
				rddpv.setSuspendflag(0);
				rddpv.setSuspendedby(0);
				rddpv.setResumeby(0);
				rddpv.setOldexpirydate(smartRecharInfo.getNewExpiryDate());
				rddpv.setSublcoIncomes(sublco);
				rddpv.setWithoutbaseamount(withoutbaseamount);
				rddpv.setLcodeductamount(lcodeductamount);
//				rddpv.setSublcoamount(sublcoamount);
				rddpv.setBillbalance(0);
				break;

			}
			case 12:// lco transfer

			{
				if (c.checkIsFullRefund(Object.getOpid())) {
					remainingDays++;
				}
				String old_channellist = "0";
				if (remainingDays >= 0) {
					old_channellist = c.GetCardCurrentChannellist(smartcard, userAgent);

				}
				System.out.println("old_channellist*********" + old_channellist);
				List<PackageInformation> lco = new ArrayList<>();
				List<PackageInformation> mso = new ArrayList<>();
				double totalrefundtolco = 0.00;
				double sublcoamount = 0.0;
				double lcodeductamount = 0.0;
				double withoutbaseamount = 0.0;
				// calculate sublco amount
				System.out.println("beforercount*********");
				int retailercount = 0;
				String rcount = rechargeLogRepository.getRetailerIdByRechargeDoneByRetailer(smartcard, pt.basetype);
				System.out.println("rcount" + rcount);
				if (rcount != null && !rcount.equals("NULL")) {
					retailercount = Integer.parseInt(rcount);
				}
				System.out.println(
						"retaielrcount:" + retailercount + "packageid" + packageid + "viewabledays:" + viewableDays);
				if (userAgent == 4) {
					int checksublcorate = c.CheckSublcoDiscount(retailercount);
					if (retailercount != 0) {
						sublcoamount = commonClass.getSublcoRate(Object.getOpid(), retailercount, packageid,
								viewableDays, Object.getLcogroupid(), packageid); // mso amount
					} else {
						sublcoamount = commonClass.getSublcoRate(Object.getOpid(), retailer_id, packageid, viewableDays,
								Object.getLcogroupid(), packageid); // mso amount
					}

					lcodeductamount = commonClass.getsublcorateDedecttoLco(Object.getOpid(), retailer_id, packageid,
							viewableDays, Object.getLcogroupid(), packageid); // lco

//					withoutbaseamount = c.getPerdayCustomerAmountWithoutBase(old_channellist, remainingDays);
					withoutbaseamount = c.getPerdayMsoAmountWithoutBase(old_channellist, remainingDays,
							checksublcorate);
				}

				if (userAgent <= 4 || userAgent == 9) { // for userAgents 0, 1, 2, 3, 4
//					mso = calculateRefundAmount(old_channellist, remainingDays, smartcard);
					lco = calculateRefundAmount(old_channellist, remainingDays, smartcard);
					totalrefundtolco = commonClass.getPerDayAmountMsoRefund(old_channellist, smartcard);

				} else if (userAgent == 5 || userAgent == 6 || userAgent == 7) {
//					lco = calculateRefundAmount(old_channellist, remainingDays, smartcard);
					mso = calculateRefundAmount(old_channellist, remainingDays, smartcard);
					totalrefundtolco = commonClass.getPerDayAmountLcoRefund(old_channellist, smartcard);
				}

				PackageInformation packinfo = c.getBaseAddonAlacarteDetails(old_channellist);
				String removepackinfo = packinfo.getAddon() + "," + packinfo.getAlacarte();
				System.out
						.println("removepackinfo*********:" + packinfo.getAddon() + "addon:" + packinfo.getAlacarte());
				List<PackageInformation> packInfo = c.getPackaInfoRefund(packinfo.getBase(), remainingDays, smartcard);
				List<PackageInformation> removepackInfo = c.getPackaInfoRefund(removepackinfo, remainingDays,
						smartcard);
				System.out.println("removepackinfo**&&&&&&**" + removepackInfo);
				rddpv.setLco(lco);
				rddpv.setMso(mso);
				rddpv.setTotalrefundtolco(totalrefundtolco);

				rddpv.setCustomerpayamount(0.0);
				rddpv.setMsoamount(0.0);
				rddpv.setSublcoamount(sublcoamount);
				rddpv.setLcodeductamount(lcodeductamount);
				rddpv.setCustomerpayrate(0.0);
				rddpv.setCustomerpaytax(0.0);

				rddpv.setRemainingDays(remainingDays);
				rddpv.setDays(0);// for deactivation
				rddpv.setProductlist("0");
				rddpv.setProductListLog("0");
				rddpv.setBalance(0);
				rddpv.setRechargeamount(0);
				rddpv.setMonthlyrental(Double.valueOf(df2.format(0 * 30)));
				rddpv.setDayperview(0);
				rddpv.setLastrechargeamount(Double.valueOf(df2.format(smartRecharInfo.getLastRechargeAmount())));
				rddpv.setLastrechargedate(smartRecharInfo.getLastRechargeDate());
				rddpv.setPackinfo(packInfo);
				rddpv.setRemovepackageinfo(removepackInfo);
				rddpv.setRemoveproductlist(old_channellist);
				rddpv.setWithoutbaseamount(withoutbaseamount);
				rddpv.setCardoldbalance(0.00);
				rddpv.setIp("");
				rddpv.setTotalamountrecharge(Double.valueOf(df2.format(amount)));
				rddpv.setRemarks(remarks);
				rddpv.setSuspendflag(0);
				rddpv.setSuspendedby(0);
				rddpv.setResumeby(0);
				rddpv.setLastupdateddate(Dateformat.getcurrentdatetime());
				rddpv.setBasepackcustomeramount(0.00);
				rddpv.setDiscountcustomeramount(0.00);
				rddpv.setMrpcustomeramount(0.00);
//				rddpv.setExpirydate(Dateformat.getCurrentDatetime());
				rddpv.setExpirydate(smartRecharInfo.getNewExpiryDate());
				rddpv.setOldexpirydate(smartRecharInfo.getNewExpiryDate());
				rddpv.setBillbalance(0);
				break;
			}

			default:
				break;

			}

		} catch (Exception e) {
			System.out.println("Pack Manage Exception in get remaining card balance calculation:" + e.getMessage());
		}
		return rddpv;
	}

	private List<PackageInformation> calculateRefundAmount(String channellist, int remainingdays, String smartcard) {
		List<PackageInformation> mso = new ArrayList<>();
		try {
			mso = commonClass.getPerDayAmountRefund(channellist, remainingdays, smartcard);
		} catch (Exception e) {
			System.out.println("An error occurred while calculating MSO: " + e.getMessage());
			e.printStackTrace();
		}
		return mso;
	}

	private List<PackageInformation> calculateMso(String newPackageId, int viewableDays, SubscriberAccountsDTO object,
			String smartcard, boolean iscalendarrecharge) {
		List<PackageInformation> mso = new ArrayList<>();

		String newChannelList = newPackageId;
		try {
			mso = getPerDayAmountByLcoGroup(newChannelList, viewableDays, object.getLcogroupid(), iscalendarrecharge);

		} catch (Exception e) {
			System.out.println("An error occurred while calculating MSO: " + e.getMessage());
			e.printStackTrace();
		}
		return mso;
	}

	// list of pack values
//	public List<PackageInformation> getPerDayAmountByLcoGroup(String channellist, int days, int lcoGroupId) {
//		List<PackageInformation> content = new ArrayList<>();
//		try {
//			channellist = channellist.endsWith(",") ? channellist.substring(0, channellist.length() - 1) : channellist;
//			String[] items = channellist.split(",");
//			Integer[] trimmedArray = new Integer[items.length];
//			for (int i = 0; i < items.length; i++) {
//				trimmedArray[i] = Integer.parseInt(items[i].trim());
//			}
//			Set<Integer> set = new HashSet<>();
//			Collections.addAll(set, trimmedArray);
//
//			for (int id : set) {
//				if (id != 0) {
//					int isChecked = packagemasterRepository.checkPackUnderLcoGroup(lcoGroupId, id);
//					if (isChecked == 1) {
//						content.add(commonClass.getPerDayAmountUnderLcoGroup(id, days, lcoGroupId));
//					} else {
//						content.add(commonClass.getPerDayAmount(id, days));
//					}
//				}
//			}
//		} catch (Exception e) {
//			System.out.println("getPerDayAmountByLcoGroup E:" + e.getMessage());
//		}
//		System.out.println("packinfo%%%%%%%%%%%" + content);
//		return content;
//	}

	// total amount of mso
//	public double getTotalMsoAmountByLcoGroup(String channelList, int days, int lcoGroupId) {
//		double amount = 0.0;
//		try {
//			channelList = channelList.endsWith(",") ? channelList.substring(0, channelList.length() - 1) : channelList;
//			String[] items = channelList.split(",");
//			for (String s : items) {
//				int id = Integer.parseInt(s);
//				if (id != 0) {
//					int isChecked = packagemasterRepository.checkPackUnderLcoGroup(lcoGroupId, id);
//					if (isChecked == 1) {
//						amount += packagemasterRepository.getTotalMsoAmountUnderLcoGroup(id, lcoGroupId);
//					} else {
//						amount += packagemasterRepository.getTotalMsoAmountComm(id);
//					}
//				}
//			}
//			System.out.println("*****days:" + days + "amount:" + amount);
//			amount = amount * days;
//			System.out.println("*****days:" + days + "amount:" + amount);
//		} catch (Exception e) {
//			System.out.println("getTotalMsoAmountByLcoGroup: " + e.getMessage());
//		}
//		return amount;
//	}

//	private double GetMsoamount(int userAgent, String newChannelList, int viewableDays, SubscriberAccountsDTO object) {
//		double msoamount = 0.00;
////		String newChannelList = String.valueOf(newPackageId);
//		System.out
//				.println("userAgent:***" + userAgent + "viewableDays:" + viewableDays + "packageid:" + newChannelList);
//
//		try {
//
//			msoamount = (Double.valueOf(
//					df2.format(getTotalMsoAmountByLcoGroup(newChannelList, viewableDays, object.getLcogroupid()))));
//
//		} catch (Exception e) {
//			System.out.println("EXCEPTION IN MSOAMOUNT" + e.getMessage());
//		}
//		System.out.println("msoamount:" + msoamount);
//		return msoamount;
//	}

	private double Getmsoamount(int userAgent, String newPackageId, int viewableDays, SubscriberAccountsDTO object,
			int plantype, String plan, String smartcard) {
		double msoamount = 0.00;
//		String newChannelList = String.valueOf(newPackageId);

		System.out.println("userAgent:***" + userAgent + "viewableDays:" + viewableDays + "packageid:" + newPackageId);

		try {

			msoamount = (Double.valueOf(
					df2.format(getTotalMsoAmountByLcoGroup(newPackageId, viewableDays, object.getLcogroupid()))));
			System.out.println("msoamount****:" + msoamount);

			// new
			if (plantype == 1) {

				int opid = c.getoperatorid(smartcard);
				int daysforplan = c.getPlanDays(Integer.parseInt(plan));

				int month = daysforplan / 30;
				double discount = c.getMsoDiscountByOperatorPackageidAndMonth(opid, newPackageId, month, 1);
				System.out.println("discount:" + discount);
				msoamount = msoamount - discount;

			}

			// end new

		} catch (Exception e) {
			System.out.println("EXCEPTION IN MSOAMOUNT" + e.getMessage());
		}
//		System.out.println("msoamount:" + msoamount);
		return msoamount;
	}

	private double Getlcoamount(int userAgent, String newPackageId, int viewableDays, SubscriberAccountsDTO object,
			boolean isdistributor) {
		double lcoamount = 0.00;
//		String newChannelList = String.valueOf(newPackageId);
		System.out.println("userAgent:***" + userAgent + "viewableDays:" + viewableDays + "packageid:" + newPackageId);

		try {

			lcoamount = (Double.valueOf(df2.format(
					getTotalLcoAmountByLcoGroup(newPackageId, viewableDays, object.getLcogroupid(), isdistributor))));

		} catch (Exception e) {
			System.out.println("EXCEPTION IN LCOAMOUNT" + e.getMessage());
		}

		System.out.println("lcoamount:" + lcoamount);
		return lcoamount;
	}

	// lco amount calculation
	public double getTotalLcoAmountByLcoGroup(String channelList, int days, int lcoGroupId, boolean isdistributor) {
		double amount = 0.0;
		try {
			channelList = channelList.endsWith(",") ? channelList.substring(0, channelList.length() - 1) : channelList;
			String[] items = channelList.split(",");
			for (String s : items) {
				int id = Integer.parseInt(s);
				if (id != 0) {
					int isChecked = packagemasterRepository.checkPackUnderLcoGroup(lcoGroupId, id);// added
																									// isdistributor
					if (isChecked == 1) {
						amount += packagemasterRepository.getLcoCommissionUnderLcoGroup(id, lcoGroupId);// added
																										// isdistributor
					} else {
						amount += packagemasterRepository.getTotalLcoCommissionByPackageid(id);
					}
				}
			}
			System.out.println("*****days:" + days + "amount:" + amount);
			amount = amount * days;
			System.out.println("*****days:" + days + "amount:" + amount);
		} catch (Exception e) {
			System.out.println("getTotalLcoAmountByLcoGroup: " + e.getMessage());
		}
		return amount;
	}

	public List<PackageInformation> getPerDayAmountByLcoGroupDistributor(String Channellist, int days, int lco_group_id,
			boolean iscalendarrecharge) {
		List<PackageInformation> content = new ArrayList<>();
		try {

			System.out.println("iscalendarrechare:" + iscalendarrecharge);
			// Remove any trailing commas and split the Channellist into individual items
			Channellist = Channellist.replaceAll(",$", "");
			String[] items = Channellist.split(",");
			Set<Integer> uniqueChannelIds = new HashSet<>();
			// Use a HashSet to eliminate duplicates and simplify parsing

			for (String item : items) {
				try {
					int id = Integer.parseInt(item.trim());
					if (id != 0) {
						uniqueChannelIds.add(id);
					}
				} catch (NumberFormatException e) {
					System.out
							.println("Exception in common class getperdayamountbylcogroupdistributor" + e.getMessage());

				}
			}

			// Iterate over the unique set of IDs
			for (int id : uniqueChannelIds) {

				boolean isChecked = packagemasterRepository.checkThisPackIsUnderDistributorGroup(lco_group_id, id) > 0;

				PackageInformation pm;
				if (isChecked) {
					pm = packagemasterRepository.getPerDayAmountUnderDistributorGroup(id, lco_group_id);

				} else {
					pm = packagemasterRepository.getPerDayAmountComm(id);

				}
				if (pm != null) {
					pm.setDays(days);
					pm.setCalendarrecharge(iscalendarrecharge);
					System.out.println("calendarrecahrge***************" + pm.isCalendarrecharge());
					content.add(pm);
				}

			}

		} catch (Exception e) {
			System.out.println("Exception in common class getPerDayAmountByLcoGroup Distributor:" + e.getMessage());
		}
		return content;
	}

	public double getTotalMsoAmountByDistributorGroup(String Channellist, int days, int lco_group_id, int plantype,
			String plan, String smartcard) {
		double amount = 0.0;
		try {
			Channellist = Channellist.endsWith(",") ? Channellist.substring(0, Channellist.length() - 1) : Channellist;
			String[] items = Channellist.split(",");
			Set<Integer> uniqueChannelIds = new HashSet<>();

			// Populate the set with parsed integers (ensure no invalid or duplicate
			// entries)
			for (String item : items) {
				try {
					int id = Integer.parseInt(item.trim());
					if (id != 0) {
						uniqueChannelIds.add(id);
					}
				} catch (NumberFormatException e) {
					System.out
							.println("Exception in common class getTotalMsoAmountByDistributorGroup" + e.getMessage());

				}
			}

			for (int s : uniqueChannelIds) {
				System.out.println("per day amount calculate -------------");

				boolean isChecked = packagemasterRepository.checkThisPackIsUnderDistributorGroup(lco_group_id, s) > 0;

				if (isChecked) {
					System.out.println("ischecked:-------------" + isChecked);
					amount += packagemasterRepository.getTotalMsoAmountUnderDistributorGroup(lco_group_id, s);
					System.out.println("amount distributor:-------------" + amount);
				} else {
					System.out.println("else:-------------");
					amount += packagemasterRepository.getTotalMsoAmountComm(s);
					System.out.println("else amount distributor:-------------" + amount);

				}

			}

			amount = amount * days;
			// new
			if (plantype == 1) {
				int opid = c.getoperatorid(smartcard);
				int daysforplan = c.getPlanDays(Integer.parseInt(plan));

				int month = daysforplan / 30;
				double discount = c.getMsoDiscountByOperatorPackageidAndMonth(opid, Channellist, month, 1);
				System.out.println("discount:" + discount);
				amount = amount - discount;

			}

			// end new

		} catch (Exception e) {
			System.out.println("Exception in common class getTotalMsoAmountByDistributorGroup: " + e.getMessage());
		}
		return amount;
	}

	public List<PackageInformation> getPerDayAmountByLcoGroup(String channellist, int days, int lco_group_id,
			boolean iscalendarrecharge) {
		List<PackageInformation> content = new ArrayList<>();
		try {
			System.out.println("iscalendarrecahrge:****************" + iscalendarrecharge);
			// Remove trailing comma (if any) and split the channel list
			channellist = channellist.replaceAll(",$", "");
			String[] items = channellist.split(",");
			Set<Integer> uniqueChannelIds = new HashSet<>();

			// Populate the set with parsed integers
			for (String item : items) {
				try {
					int channelId = Integer.parseInt(item.trim());
					if (channelId != 0) {
						uniqueChannelIds.add(channelId);
					}
				} catch (NumberFormatException e) {
					System.out.println("Number format Exception:" + e.getMessage());
				}
			}

			// Process each unique channel ID
			for (int id : uniqueChannelIds) {
				// Check if the package is under the LCO group
				System.out.println("lcogroupid:" + lco_group_id + "id:" + id);
				boolean isChecked = packagemasterRepository.checkPackUnderLcoGroup(lco_group_id, id) > 0;
				System.out.println("ischecked:" + isChecked);
				PackageInformation pm;
				if (isChecked) {
//					pm = commonClass.getPerDayAmountUnderLcoGroup(id, days, lco_group_id);

					pm = packagemasterRepository.getPerDayAmountUnderLcoGroup(id, lco_group_id, days);
					System.out.println("packageinformation:" + pm);
					System.out.println("ishcecked:" + pm.getMsoamount());
					System.out.println("rate ischecked:" + pm.getRate());
				} else {
					pm = packagemasterRepository.getPerDayAmountComm(id);
					System.out.println("else:" + pm.getMsoamount());
					System.out.println("rate else:" + pm.getRate());
				}

				if (pm != null) {
					pm.setDays(days); // Set the number of days for the package
					pm.setCalendarrecharge(iscalendarrecharge);
					System.out.println(
							"iscalendarrecahrge***********&&&&&&&&&&&&&&&&&&**************:" + pm.isCalendarrecharge());
					content.add(pm); // Add the result to the content list
				}
				System.out.println("content:" + content);
			}

		} catch (Exception e) {
			System.out.println("Exception in package manage getPerDayAmountByLcoGroup" + e.getMessage());
		}
		return content;
	}

	public double getTotalMsoAmountByLcoGroup(String channellist, int days, int lco_group_id) {
		double amount = 0.0;
		try {
			// Remove trailing comma (if any) and split the channel list
			channellist = channellist.replaceAll(",$", "");
			String[] items = channellist.split(",");
			Set<Integer> uniqueChannelIds = new HashSet<>();

			// Populate the set with parsed integers (ensure no invalid or duplicate
			// entries)
			for (String item : items) {
				try {
					int id = Integer.parseInt(item.trim());
					if (id != 0) {
						uniqueChannelIds.add(id);
					}
				} catch (NumberFormatException e) {
					System.out.println("Exception in common class gettotalmsoamountbylcogrou" + e.getMessage());

				}
			}

			// Process each unique channel ID
			for (int id : uniqueChannelIds) {
				boolean isChecked = packagemasterRepository.checkPackUnderLcoGroup(lco_group_id, id) > 0;

//				boolean isChecked = packagemasterRepository.checkThisPackUnderLcoGroup(lco_group_id, id) > 0;
				if (isChecked) {
					amount += packagemasterRepository.getTotalMsoAmountUnderLcoGroup(id, lco_group_id);
					System.out.println("amountischecked:" + amount);
				} else {
					amount += packagemasterRepository.getTotalMsoAmountComm(id);
					System.out.println("eslemsoamount:" + amount);
				}
			}

			// Multiply the total amount by the number of days
			System.out.println("amount****:" + amount);
			amount = amount * days;
			System.out.println("msoamount%%%%%%%:" + amount + "days:" + days);

		} catch (Exception e) {
			System.out.println("Exception in common class gettotalmsoamountbylcogroup:" + e.getMessage());
		}
		return amount;
	}

	private com.ridsys.rsms.DTO.SubscriberInfo buildSubscriberInfo(int userAgent,
			com.ridsys.rsms.DTO.SubscriberInfo subscriberInfo, SubscriberAccountsDTO object, int remainingDays,
			double newDayPerView, double amount, String expiryDate, List<PackageInformation> mso,
			List<PackageInformation> lco, String smartcard, int newPackageId, int retailer_id, int viewableDays,
			smartcardRecharge oldobject, RemainingCardBalanceCalculation cardbal) {

		String currentdatetime = Dateformat.getCurrentDatetime();
//		List<PackageInformation> sublco = new ArrayList<>();
		subscriberInfo.setCustomerPayAmount(cardbal.getCustomerpayamount());
		subscriberInfo.setMsoAmount(cardbal.getMsoamount());
		subscriberInfo.setSublcoAmount(cardbal.getSublcoamount());
		subscriberInfo.setLcoDetectAmt(cardbal.getLcodeductamount());
		subscriberInfo.setTotalAmountRecharge(cardbal.getTotalamountrecharge());
		subscriberInfo.setCustomerPayRate(cardbal.getCustomerpayrate());
		subscriberInfo.setCustomerPayTax(cardbal.getCustomerpaytax());
		subscriberInfo.setRechargeAmount(cardbal.getRechargeamount());
		subscriberInfo.setOpId(object.getOpid());
		subscriberInfo.setIntendTo(is.intendto);
		subscriberInfo.setIntendId(smartcard);
		subscriberInfo.setOldRemainingDays(remainingDays);
		SubscriberPvrInfo p = c.getpvrinfo(smartcard);
		if (p != null) {
			subscriberInfo.setPvr(p.isPvrsupport() ? 1 : 0);
			subscriberInfo.setHdPvr(p.isHdpvrsupport() ? 1 : 0);
			subscriberInfo.setHdStatus(p.isHdsupport() ? 1 : 0);
		} else {
			subscriberInfo.setPvr(0);
			subscriberInfo.setHdPvr(0);
			subscriberInfo.setHdStatus(0);
		}

		MsoMaster ms = msomasterrepo.getMsoMasterDetails();
		subscriberInfo.setSublcoIncomes(cardbal.getSublcoIncomes());
		subscriberInfo.setOldDayPerView(oldobject.getNewDayPerView());
//		subscriberInfo.setOldExpiryDate(oldobject.getNewExpiryDate());
		subscriberInfo.setDays(cardbal.getDays());
		subscriberInfo.setRmn(object.getMobile());
		subscriberInfo.setTollFreeNumber(ms.getTollFree());
		subscriberInfo.setOpContactNumber(object.getLcocontact());
		subscriberInfo.setSubscriberId(object.getSubid());
		subscriberInfo.setSmsCode(ms.getSmsCode());
		subscriberInfo.setBalance(Double.valueOf(df2.format(cardbal.getBalance())));
		subscriberInfo.setMonthlyRental(cardbal.getMonthlyrental());
		subscriberInfo.setDayPerView(cardbal.getDayperview());
		subscriberInfo.setLastRechargedAmount(cardbal.getLastrechargeamount());
		subscriberInfo.setLastRechargedDate(currentdatetime);
		subscriberInfo.setExpiryDate(cardbal.getExpirydate());
		subscriberInfo.setSuspendFlag(cardbal.getSuspendflag());
		subscriberInfo.setCasType(object.getCastype());
		subscriberInfo.setNewProductList(cardbal.getProductlist());
		subscriberInfo.setNewProductListLog(cardbal.getProductListLog());
		subscriberInfo.setPackageInfo(cardbal.getPackinfo());
		subscriberInfo.setRemovePackageInfo(cardbal.getRemovepackageinfo());
		subscriberInfo.setLcoIncomes(cardbal.getLco());
		subscriberInfo.setMsoIncomes(cardbal.getMso());
		subscriberInfo.setRemoveProductList(cardbal.getRemoveproductlist());
		subscriberInfo.setCardOldBalance(cardbal.getCardoldbalance());
		subscriberInfo.setIp(cardbal.getIp());
		subscriberInfo.setRemarks(cardbal.getRemarks());
		subscriberInfo.setSuspendBy(cardbal.getSuspendedby());
		subscriberInfo.setResumeBy(cardbal.getResumeby());
		subscriberInfo.setLastUpdatedDate(cardbal.getLastupdateddate());
		subscriberInfo.setDiscountCusAmount(cardbal.getDiscountcustomeramount());
		subscriberInfo.setLcoCommissionAmt(cardbal.getLcocommissionamount());
		subscriberInfo.setMrpCusAmount(cardbal.getMrpcustomeramount());
		subscriberInfo.setBasePackCusAmount(cardbal.getBasepackcustomeramount());
		subscriberInfo.setTotalRefundToLco(cardbal.getTotalrefundtolco());
		subscriberInfo.setOldDayPerView(cardbal.getOlddayperview());
		subscriberInfo.setOldExpiryDate(cardbal.getOldexpirydate());
		subscriberInfo.setLogPackInfo(cardbal.getLogpackinfo());
		subscriberInfo.setExpiryDate(cardbal.getExpirydate());
		subscriberInfo.setBillbalance(cardbal.getBillbalance());

		System.out.println("***subinfolcoid:" + subscriberInfo.getPackageInfo() + "intendto:"
				+ subscriberInfo.getIntendTo() + "expirydate:" + subscriberInfo.getExpiryDate());
		return subscriberInfo;
	}

//	public void recharge_logDetectFromlco(String smartcard, int castype, List<PackageInformation> lco,
//			String expiryDate, int useragent, String useragentRemarks, int retailerId, String remarks2,
//			boolean iscollected, String comment) {
//		try {
//			System.out.println("rechargelogdetectfromlco is start ******************");
//			RechargeLog rl = new RechargeLog();
//			SmartcardAllocation sa = smartcardallocationRepository.findSmartcardAllocationBySmartcard(smartcard);
//			int lcoId = sa.getOperatorid();
//
//			Operator op = operatorrepo.findByOperatorids(lcoId);
//			rl.setReferenceId(smartcard);
//			rl.setOperatorId(lcoId);
//			int lcoGroupId = op.getLcogroupid();
//			rl.setLcoGroupId(lcoGroupId);
//			rl.setCastype(castype);
//			rl.setExtra3(String.valueOf(useragent));
//			rl.setExpiryDate(expiryDate);
//			rl.setTransactionRemarks1(useragentRemarks);
//			rl.setCollected(iscollected);
//			rl.setRefund(true);
//			int subId = sa.getSubid();
//			rl.setExtra1(String.valueOf(retailerId));
//			boolean isEmi = sa.isIsemi();
//			for (PackageInformation pf : lco) {
//				System.out.println("packageinformation ******************" + pf.getPackageid());
//				double old_balance = op.getBalance().doubleValue();
//				double lco_amount = 0;
//				double new_balance = 0;
//				double discount_amount = 0;
//				double Olddue_amount = 0;
//				double New_due_amount = 0;
//				double emi_amt = 0;
//				int days = 0;
//				days = pf.getDays();
//				if (pf.isCalendarrecharge()) {
//					pf.setDays(30);
//				}
//				System.out.println("calendarrecharge --" + pf.isCalendarrecharge() + " days ------" + pf.getDays());
//
//				double lco_commission = pf.getLcocommission() * pf.getDays();
//				String EMIAmt = df3.format(smartcardallocationRepository.getPerDayEMIAmt(smartcard) * pf.getDays());
//				emi_amt = Double.valueOf(EMIAmt);
//				System.out.println(" emi amount iss" + emi_amt);
//				Olddue_amount = sa.getDueamount();
//				// 55 <=605
//				if (emi_amt <= Olddue_amount) {
//					New_due_amount = Olddue_amount - emi_amt;
//				} else {
//					System.out.println("else work");
//					New_due_amount = Olddue_amount - Olddue_amount;
//					emi_amt = Olddue_amount;
//				}
//				System.out.println(
//						"old dueamt " + Olddue_amount + " new due amount  " + New_due_amount + "emi amt " + emi_amt);
//				int reference_id = 0;
//
////				boolean is_lco_online = c.checkIsOnlineOperator(lcoId);
//				if (pf.getProducttype() == pt.basetype) {
//					int area_id = c.getSubscriberMstDetailsbySubId(subId).getAreaid();
//
//					int new_order_id = c.getPackageMasterByBase(pf.getPackageid()).getReferenceid();
//					int new_pack_id = c.getPackageIdByOrderid(new_order_id);
//					double new_mrp = c.getPackageMasterByBase(pf.getPackageid()).getLcocommission();
//
//					double new_discount = commonClass.getDiscountByOpAreaPack(lcoId, new_pack_id, area_id, smartcard,
//							new_mrp);
//					double days_discount = (new_discount / 30) * pf.getDays();
//				}
//				if (useragent == USER_AGENT_TYPE_5 || useragent == USER_AGENT_TYPE_6
//						|| useragent == USER_AGENT_TYPE_7) {
//					lco_amount = (pf.getLcocommission() * pf.getDays());
//
//					lco_amount = lco_amount - discount_amount;
//					new_balance = old_balance - lco_amount;
//					rl.setTransactionType(4);// LCO COmmission credit
//
////					if (is_lco_online) {
//////                        System.out.println("Online Payment for LCO so AMount Credite to LCO WALLET");
////						lco_amount = (pf.getMsoamount().doubleValue() * pf.getDays());
////						rl.setTransactionType(3); // mSO amount credit
////						new_balance = old_balance + lco_amount;
////					} else {
//////                        System.out.println("Payment refund to lco:" + lco_amount + " DISCOUNT:" + discount_amount);
////						lco_amount = lco_amount - discount_amount;
////						new_balance = old_balance - lco_amount;
////						rl.setTransactionType(4);// LCO COmmission credit
////					}
//
//				} else {
//					rl.setTransactionType(2); // mSO AMOUNT debit
//					boolean checkdisunderlco = operatorrepo.checkIsDistributorUnderLco(lcoId) > 0;
//					if (checkdisunderlco) {
//						int distributorid = operatorrepo.getDistributorId(lcoId);
//
//						reference_id = c.getPackageMasterByBase(pf.getPackageid()).getReferenceid();
//
//						int new_pack_id = c.getPackageIdByOrderid(reference_id);
//
//						boolean ischecked = distributorcommissionRepository.checkIsUsed(lcoId, distributorid,
//								new_pack_id) > 0;
//
//						double commission = 0.00;
//
//						if (ischecked) {
//							commission = distributorcommissionRepository.getDistributorCommission(lcoId, distributorid,
//									new_pack_id);
//
//							commission = commission / 30;
//							commission = commission * pf.getDays();
//						}
//						if (isEmi) {
//							lco_amount = ((pf.getMsoamount().doubleValue() * pf.getDays()) + commission) + emi_amt;
//
//						} else {
//							lco_amount = (pf.getMsoamount().doubleValue() * pf.getDays() + commission);
//						}
//
//						rl.setIsdistributor(is.true_isactive);
//						rl.setSubmsocommission(commission);
//						String distributorname = operatorrepo.getByOperatorid(distributorid).getOperatorname();
//						String remarks = distributorname + "(" + String.valueOf(distributorid) + ")";
//						rl.setTransactionRemarks1(remarks + "-" + useragentRemarks);
//						rl.setBillNo(distributorid);
//
//					} else {
//						if (isEmi) {
//							lco_amount = (pf.getMsoamount().doubleValue() * pf.getDays()) + emi_amt;
//						} else {
//							lco_amount = (pf.getMsoamount().doubleValue() * pf.getDays());
//						}
//					}
//					new_balance = old_balance - lco_amount;
//					System.out.println("lco amount  deduct  " + lco_amount + "old_balance   -----" + old_balance
//							+ "new balance -----" + new_balance + "mso amount get ----" + pf.getMsoamount());
//				}
//				double mrp = pf.getRate().doubleValue() * pf.getDays();
//				double tax = pf.getTax() * pf.getDays();
//				double customer_amount = (pf.getCustomeramount().doubleValue() * pf.getDays());
//				String remarks = pf.getProducttype() == pt.basetype ? "BASE"
//						: (pf.getProducttype() == pt.addontype ? "ADDON" : "ALACARTE");
//				rl.setTransactionRemarks2(remarks + " " + remarks2);
//				// double new_balance = old_balance - lco_amount;
//				rl.setPackageId(pf.getPackageid());
//				rl.setDays(days);
//				rl.setSubscriberDiscount(discount_amount);// for subscriber discount
//				rl.setCustomerAmount(customer_amount);
//				rl.setLcoCommission(lco_commission);
//				rl.setOldBalance(old_balance);
//				rl.setTransactionGroupType((pf.getProducttype() + 1));
//				rl.setLcoAmount(lco_amount);
//				rl.setCurrentBalance(new_balance);
//				rl.setMrp(mrp);
//				rl.setTax(tax);
//				rl.setComment(comment);
//				rl.setExtra2(String.valueOf(Olddue_amount));// old due amount
//				rl.setIp(String.valueOf(New_due_amount)); // new due amount
//				rl.setIsRefundRemarks(String.valueOf(emi_amt)); // emi amt
//				rl.setRefund(false);
//				rl.setCollected(iscollected);
//				rl.setTransactionDate(Dateformat.getcurrentdatetime());
//				System.out.println("rechargeloginserterd before:******************");
//				rechargeLogRepository.save(rl);
//				if (rl!= null) {
//					System.out.println("rechargeloginserterd after:******************");
//					
//					if (useragent == USER_AGENT_TYPE_5) {
//						operatorrepo.creditBalance(lcoId, lco_amount);
//					} else {
//						operatorrepo.debitBalance(lcoId, lco_amount);
//						if (isEmi) {
//							smartcardallocationRepository.UpdateEmi(smartcard, New_due_amount);
//						}
//					}
//				}
//
//			}
//
//		} catch (Exception e) {
//			System.out.println("Exception in recharge_logDetectFromlco:" + e.getMessage());
//		}
//	}
	@Transactional
	public void recharge_logDetectFromlco(String smartcard, int castype, List<PackageInformation> lco,
			String expiryDate, int useragent, String useragentRemarks, int retailerId, String remarks2,
			boolean iscollected, String comment, int plantype, String plan) {
		try {
			System.out.println("rechargelogdetectfromlco is start ******************" + plantype);
			SmartcardAllocation sa = smartcardallocationRepository.findSmartcardAllocationBySmartcard(smartcard);
			int lcoId = sa.getOperatorid();

//			int subId = sa.getSubid();
			boolean isEmi = sa.isIsemi();

			// Loop through each PackageInformation object in lco list
			for (PackageInformation pf : lco) {
				RechargeLog rl = new RechargeLog(); // Create a new RechargeLog for each PackageInformation
				Operator op = operatorrepo.findByOperatorids(lcoId);
				// Set common fields for RechargeLog
				rl.setReferenceId(smartcard);
				rl.setOperatorId(lcoId);
				int lcoGroupId = op.getLcogroupid();
				rl.setLcoGroupId(lcoGroupId);
				rl.setCastype(castype);
				rl.setExtra3(String.valueOf(useragent));
				rl.setExpiryDate(expiryDate);
				rl.setTransactionRemarks1(useragentRemarks);
				rl.setCollected(iscollected);
				rl.setRefund(true);
				rl.setExtra1(String.valueOf(retailerId));
				rl.setTransactionDate(Dateformat.getcurrentdatetime());

				double old_balance = op.getBalance().doubleValue();
				double lco_amount = 0;
				double new_balance = 0;
				double discount_amount = 0;
				double Olddue_amount = sa.getDueamount();
				double New_due_amount = 0;
				double emi_amt = 0;
//				double addon_discount_amount = 0;
				int days = pf.getDays();
				System.out.println("iscalenderrecharge:" + pf.isCalendarrecharge());
				if (pf.isCalendarrecharge()) {
					pf.setDays(30);
				}

				// Calculate EMI Amount
				String EMIAmt = df3.format(smartcardallocationRepository.getPerDayEMIAmt(smartcard) * pf.getDays());
				emi_amt = Double.valueOf(EMIAmt);
				if (emi_amt <= Olddue_amount) {
					New_due_amount = Olddue_amount - emi_amt;
				} else {
					New_due_amount = Olddue_amount - Olddue_amount;
					emi_amt = Olddue_amount;
				}
				boolean is_lco_online = c.checkIsOnlineOperator(lcoId);

				int new_order_id = c.getPackageMasterByBase1(pf.getPackageid(), packagemasterRepository)
						.getReferenceid();

				System.out.println("new_order_id--------------------------" + new_order_id);
				int new_pack_id = c.getPackageIdByOrderid(new_order_id);

				int subid = c.getSubId_By_Smartcard(smartcard);
				int area_id = subscribermstRepository.getAreaid(subid);
				int reference_id = packagemasterRepository.findById(pf.getPackageid()).getReferenceid();

//				if (pf.getProducttype() == pt.basetype) {
//
//					double new_mrp = c.getPackageMasterByBase(pf.getPackageid()).getLcocommission();
//
//					discount_amount = commonClass.getDiscountByOpAreaPack(lcoId, new_pack_id, area_id, smartcard,
//							new_mrp, 1);
//					discount_amount = (discount_amount / 30) * pf.getDays();
//				}
//				// new for addon discount
//				if (pf.getProducttype() == pt.addontype) {
//
//					int addonid = c.getPackageIdByOrderidPackagetype(reference_id, 2);
//					double new_mrp = c.getPackageMasterByBase(pf.getPackageid()).getLcocommission();
//
//					addon_discount_amount = commonClass.getDiscountByOpAreaPack(lcoId, addonid, area_id, smartcard,
//							new_mrp, 2);
//					addon_discount_amount = (addon_discount_amount / 30) * pf.getDays();
//				}

				List<Double> discountamounts = commonClass.GET_DISCOUNT_DETAILS(lcoId, smartcard,
						String.valueOf(pf.getPackageid()), 0, plantype, plan, retailerId, useragent, 0);

				discount_amount = discountamounts.get(2);// discount

				discount_amount = (discount_amount / 30) * pf.getDays();

				System.out.println("new_discount:" + discount_amount);
//				double bothdiscount = discount_amount + addon_discount_amount;
//				System.out.println("addon_discount_amount:" + addon_discount_amount);
				//

				System.out.println("msoamount  value***********:" + pf.getMsoamount() + "customeramount:"
						+ pf.getCustomeramount());
				System.out.println("msoamount double value*******:" + pf.getMsoamount().doubleValue()
						+ "customeramount:" + pf.getCustomeramount().doubleValue());
				// Calculate LCO commission and income size logic
				double lco_commission = pf.getLcocommission() * pf.getDays();
				System.out.println("lco_commission:" + lco_commission);

				// new
				double msoamount = pf.getMsoamount().doubleValue();
				System.out.println("before msoamount:" + msoamount);
				if (plantype == 1) {

					int opid = c.getoperatorid(smartcard);
					int daysforplan = c.getPlanDays(Integer.parseInt(plan));

					int month = daysforplan / 30;
					double discount = c.getMsoDiscountByOperatorPackageidAndMonth(opid, String.valueOf(new_pack_id),
							month, 1);
					System.out.println("discount:" + discount);
					discount = discount / daysforplan;// perday discount
					System.out.println("discount per day vlaue:" + discount);
					msoamount = msoamount - discount;

				}
				System.out.println("msoamount:" + msoamount);
				// end new

				if (useragent == USER_AGENT_TYPE_5 || useragent == USER_AGENT_TYPE_6
						|| useragent == USER_AGENT_TYPE_7) {
					lco_amount = (pf.getLcocommission() * pf.getDays());
					if (is_lco_online) {
//                        System.out.println("Online Payment for LCO so AMount Credite to LCO WALLET");
						lco_amount = (pf.getMsoamount().doubleValue() * pf.getDays());
						System.out.println("lcoamount:" + lco_amount);
						rl.setTransactionType(3); // mSO amount credit
						new_balance = old_balance + lco_amount;
						System.out.println("newbalance:" + new_balance);
					} else {
						lco_amount = lco_amount - discount_amount;
						new_balance = old_balance - lco_amount;
						rl.setTransactionType(4); // LCO Commission credit
						System.out.println("else newbalance:" + new_balance + lco_amount);
					}
				} else {
					rl.setTransactionType(2); // MSO Amount debit
					boolean checkdisunderlco = operatorrepo.checkIsDistributorUnderLco(lcoId) > 0;
					if (checkdisunderlco) {
						// Distributor-related logic
						int distributorid = operatorrepo.getDistributorId(lcoId);
//						int reference_id = c.getPackageMasterByBase(pf.getPackageid()).getReferenceid();
						int newpackid = c.getPackageIdByOrderid(reference_id);
						System.out.println("new_pack_id" + newpackid);
						boolean ischecked = distributorcommissionRepository.checkIsUsed(lcoId, distributorid,
								newpackid) > 0;
						System.out.println("icheckeddeductfromlco:" + ischecked);
						double commission = 0.00;
						if (ischecked) {
							commission = distributorcommissionRepository.getDistributorCommission(lcoId, distributorid,
									newpackid);
							System.out.println("commission:" + commission);
							commission = commission / 30;
							commission = commission * pf.getDays();
							System.out.println("commission final:" + commission);
						}

						if (isEmi) {

//							lco_amount = ((pf.getMsoamount().doubleValue() * pf.getDays()) + commission) + emi_amt;
							lco_amount = ((msoamount * pf.getDays()) + commission) + emi_amt;

						} else {
//							lco_amount = (pf.getMsoamount().doubleValue() * pf.getDays() + commission);
							lco_amount = (msoamount * pf.getDays() + commission);
						}

						System.out.println("msoamountdoublevalue:" + pf.getMsoamount().doubleValue() + "days:"
								+ pf.getDays() + "commission:" + commission);
						System.out.println(
								"msoamount:" + pf.getMsoamount() + "days:" + pf.getDays() + "commission:" + commission);
						rl.setIsdistributor(is.true_isactive);
						rl.setSubmsocommission(commission);
						String distributorname = operatorrepo.getByOperatorid(distributorid).getOperatorname();
						String remarks = distributorname + "(" + String.valueOf(distributorid) + ")";
						rl.setTransactionRemarks1(remarks + "-" + useragentRemarks);
						rl.setBillNo(distributorid);
					} else {
						if (isEmi) {

//							lco_amount = (pf.getMsoamount().doubleValue() * pf.getDays()) + emi_amt;
							lco_amount = (msoamount * pf.getDays()) + emi_amt;
						} else {

//							lco_amount = (pf.getMsoamount().doubleValue() * pf.getDays());
							lco_amount = (msoamount * pf.getDays());
						}
					}
					new_balance = old_balance - lco_amount;
				}

				// Set remaining fields for RechargeLog
				double mrp = pf.getRate().doubleValue() * pf.getDays();
				double tax = pf.getTax() * pf.getDays();
				double customer_amount = (pf.getCustomeramount().doubleValue() * pf.getDays());
				System.out.println("discountamount:" + discount_amount);
				customer_amount = customer_amount - discount_amount;
				System.out.println("customeramount:" + customer_amount);
				System.out.println("msoamount:" + lco_commission + "customeramount:" + customer_amount + "newbalance"
						+ new_balance + "pfcustomeramount" + pf.getCustomeramount());
				System.out.println("pf.getcustomeamount:" + pf.getCustomeramount());
				String remarks = pf.getProducttype() == pt.basetype ? "BASE"
						: (pf.getProducttype() == pt.addontype ? "ADDON" : "ALACARTE");
				rl.setTransactionRemarks2(remarks + " " + remarks2);
				rl.setPackageId(pf.getPackageid());
				rl.setDays(days);
				rl.setSubscriberDiscount(discount_amount);
				rl.setCustomerAmount(customer_amount);
				rl.setLcoCommission(lco_commission);
				rl.setOldBalance(old_balance);
				rl.setTransactionGroupType((pf.getProducttype() + 1));
				rl.setLcoAmount(lco_amount);
				rl.setCurrentBalance(new_balance);
				rl.setMrp(mrp);
				rl.setTax(tax);
				rl.setComment(comment);
				rl.setExtra2(String.valueOf(Olddue_amount)); // old due amount
				rl.setIp(String.valueOf(New_due_amount)); // new due amount
				rl.setIsRefundRemarks(String.valueOf(emi_amt)); // emi amt
				rl.setRefund(false);

				System.out.println("Inserting recharge log for package: " + pf.getPackageid());
				rechargeLogRepository.save(rl); // Insert the log for each package

				if (rl != null) {
					System.out.println("Recharge log inserted for package: " + pf.getPackageid());

					// Update balances after the insert
					if (is_lco_online && (useragent == USER_AGENT_TYPE_5 || useragent == USER_AGENT_TYPE_6
							|| useragent == USER_AGENT_TYPE_7)) {
//						operatorrepo.creditBalance(lcoId, lco_amount);
						Operator log = operatorrepo.getByOperatorid(lcoId);
						log.setBalance(BigDecimal.valueOf(log.getBalance().doubleValue() + lco_amount));
						operatorrepo.save(log);
					} else {
						Operator log = operatorrepo.getByOperatorid(lcoId);
						log.setBalance(BigDecimal.valueOf(log.getBalance().doubleValue() - lco_amount));
						operatorrepo.save(log);
//						operatorrepo.debitBalance(lcoId, lco_amount);
						if (isEmi) {
							sa.setSmartcard(smartcard);
							sa.setDueamount(New_due_amount);
							sa.setUpdateddate(Dateformat.getcurrentdatetime());
							smartcardallocationRepository.save(sa);
//							smartcardallocationRepository.UpdateEmi(smartcard, New_due_amount);
						}
					}

				}
			}
		} catch (Exception e) {
			System.out.println("Exception in recharge_logDetectFromlco:" + e.getMessage());
		}
	}

	@Transactional
	public void deactivateproductremove_by_lco_toSublco(String smartcard, int castype, List<PackageInformation> lco,
			String expiry_date, int user_agent, String useragent_remarks, int retailerid, String remarks2,
			boolean iscollected, SubscriberInfo subinfo, double sublco_rate, String comment) {
		try {
			String count = rechargeLogRepository.getRetailerIdByRechargeDoneByRetailer(smartcard, pt.basetype);
			System.out.println("cancel log count ************:" + count);
			boolean isretailerwallet = c.checkWalletBalance(retailerid);
			System.out.println("cancel log isretailerwallet ************:" + isretailerwallet);
			PackageManage self = applicationContext.getBean(PackageManage.class);
			if (count != null && !(isretailerwallet)) {
				System.out.println("cancel deactivationproductremove****************");
				self.deactivateproductremove_by_lco(smartcard, castype, lco, expiry_date, user_agent, useragent_remarks,
						retailerid, remarks2, false, comment);

			} else {

				System.out.println("count in retailer id   === " + count);
				self.recharge_logCreditToretailer(castype, smartcard, subinfo.getExpiryDate(), subinfo.getLcoIncomes(),
						subinfo, useragent_remarks + "_CANCEL SUBSCRIPTION", "Success", "", Integer.parseInt(count),
						sublco_rate);
			}

		} catch (Exception e) {
			System.out.println("Exception in deactivateproductremove_by_lco_toSublco:" + e.getMessage());
		}
	}

	public void recharge_logCreditToretailerTOsublco(int castype, String smartcard, String expiry_date,
			List<PackageInformation> lco, SubscriberInfo subinfo, String remarks, String cas_response,
			String transaction_remarks, int retailer_id, double sublco_rate, int userAgent, String comment) {

		try {
			boolean s = false;
//			double new_balance = 0.0;
			System.out.println("rechargelogcreditotretailertosublco*************");
			String count = rechargeLogRepository.getRetailerIdByRechargeDoneByRetailer(smartcard, pt.basetype);
			PackageManage self = applicationContext.getBean(PackageManage.class);
			if (count != null && count.equals("0")) {
				self.deactivateproductremove_by_lco(smartcard, castype, subinfo.getLcoIncomes(),
						subinfo.getExpiryDate(), userAgent, remarks, retailer_id, transaction_remarks, false, comment);
			} else {
				self.recharge_logCreditToretailer(castype, smartcard, subinfo.getExpiryDate(), subinfo.getLcoIncomes(),
						subinfo, remarks, cas_response, transaction_remarks, Integer.parseInt(count), sublco_rate);
			}

		} catch (Exception e) {
			System.out.println("Exception in recharge_logCreditToretailerTOsublco:" + e.getMessage());
		}
	}

	@Transactional
	public void recharge_logCreditToretailer(int castype, String smartcard, String expiry_date,
			List<PackageInformation> lco, SubscriberInfo subinfo, String remarks, String cas_response,
			String transaction_remarks, int retailerid, double sublco_rate) {

		try {
			boolean s = false;
			double new_balance = 0.0;
System.out.println("lco:"+lco);
			for (PackageInformation p : lco) {
				boolean isretailerwallet = c.checkWalletBalance(retailerid);
				if (retailerid > 0 && isretailerwallet) {
					int days = p.getDays();
					PackageMaster pm = packagemasterRepository.findById(p.getPackageid());
					RetailerRechargeLog rl1 = retailerrechargelogRepository.getbysmartcard_package(smartcard,
							retailerid, p.getPackageid());
					double customeramount = rl1 != null ? rl1.getCustomeramt() : 0;
					int days1 = rl1 != null ? rl1.getDays() : 0;
					double customer_amount_sublco = 0;
					double olddays = 0;
					double oldamount = 0;
					double daysperamount = 0;
					oldamount = customeramount;
					olddays = days1;
					daysperamount = oldamount / olddays;
					System.out.println("customeramount:"+customeramount+"oldamount:"+oldamount+"oldays:"+olddays+"daysperamount:"+daysperamount);
					if (oldamount > 0) {
						customer_amount_sublco = (daysperamount * p.getDays());
					}
					double product_rate = pm.getRate().doubleValue();
					double tax = pm.getTax();
					double lco_commision = pm.getLcocommission();
					double sum_of_lco_commision = (lco_commision / 30) * days;
					double sum_of_tax = (pm.getTax() / 30) * days;
					double sum_of_mrp = (product_rate / 30) * days;
					double selling_price = product_rate + tax;
					double day_amount_customer = selling_price / 30;
					double lco_amount = selling_price - lco_commision; // going to mso accounts
					double day_amount = lco_amount / 30;
					double sum_of_lco_amount = days * day_amount; //
					int subid = smartcardallocationRepository.findSmartcardAllocationBySmartcard(smartcard).getSubid();
					double discount_amount = 0.0;
					double addon_discount_amount = 0.0;
					int opid = retailermasterRepository.getByRetailerId(retailerid).getOperatorId();
					double ret_oldbalance = retailermasterRepository.findByRetailerIdForUpdate(retailerid).getBalance()
							.doubleValue();
					int baseid = 0;
//					if (pm.getType() == 1) {
//						int reference_id = packagemasterRepository.findById(p.getPackageid()).getReferenceid();
//						baseid = c.getPackageIdByOrderid(reference_id);
//						double pack_rate = packagemasterRepository.findById(p.getPackageid()).getLcocommission();
//						int area_id = c.getSubscriberMstDetailsbySubId(subid).getAreaid();
//
//						discount_amount = commonClass.getDiscountByOpAreaPack(opid, baseid, area_id, smartcard,
//								pack_rate, 1);
//						discount_amount = (discount_amount / 30) * days;
//					}
//					// new addon discount
//					if (pm.getType() == 2) {
//						int reference_id = packagemasterRepository.findById(p.getPackageid()).getReferenceid();
//						int addonid = c.getPackageIdByOrderidPackagetype(reference_id, 2);
//						double pack_rate = packagemasterRepository.findById(p.getPackageid()).getLcocommission();
//						int area_id = subscribermstRepository.getAreaidBySubid(subid);
//
//						addon_discount_amount = commonClass.getDiscountByOpAreaPack(opid, addonid, area_id, smartcard,
//								pack_rate, 2);
//						addon_discount_amount = (addon_discount_amount / 30) * days;
//					}
//					double bothdiscount = discount_amount + addon_discount_amount;
					//

					int check_sublcorate = retailermasterRepository.getByRetailerId(retailerid).getSublcoDiscount();
//					double cus_amt_sublco = sublco_rate + subinfo.getWithoutBaseAmount();
					double customer_amount = 0.0;
//					customer_amount = (days * day_amount_customer) - bothdiscount;
					customer_amount = (days * day_amount_customer);
					System.out.println("customeramount:"+customer_amount);
					if (check_sublcorate == 0) {
						new_balance = (ret_oldbalance + customer_amount_sublco);
					} else {
						new_balance = (ret_oldbalance + customer_amount_sublco);
					}
					RetailerRechargeLog srl = new RetailerRechargeLog();
					srl.setRetailerid(retailerid);
					srl.setMrp(sum_of_mrp);
					srl.setTax(sum_of_tax);
					srl.setCasresponse(cas_response);
					srl.setLcocommission(sum_of_lco_commision);
					if (cas_response.contains("Success")) {
						srl.setStatus(1);
						srl.setNewbalance(new_balance);
					} else {
						srl.setStatus(2);
						srl.setNewbalance(ret_oldbalance);
					}
					srl.setOldBalance(ret_oldbalance);
					srl.setLcoamount(sum_of_lco_amount);

					String t_remarks = "";
					t_remarks = pm.getType() == 1 ? " Package Remove"
							: (pm.getType() == 2 ? "Addon Remove" : "Alacarte Remove");
					if (transaction_remarks.length() > 0) {
						srl.setExtra1(transaction_remarks);

					} else {
						srl.setExtra1(t_remarks);
					}

					srl.setProductid(p.getPackageid());
					srl.setTransactiontype(1); // credit
					srl.setProductname(pm.getProductname());
					srl.setProducttype(pm.getType());
					srl.setDays(days);
					srl.setExpirydate(expiry_date);
					srl.setTransactiongrouptype(pm.getType() + 1);
					srl.setRemarks(remarks);
					srl.setBoxid(smartcardallocationRepository.getBySmartcard(smartcard).getBoxid());
					srl.setSmartcard(smartcard);
					srl.setLcoid(opid);
					srl.setCastype(castype);
					srl.setTransactionremark(String.valueOf(0));
					srl.setExtra2(String.valueOf(0));
					srl.setLogdate(Dateformat.getCurrentDatetime());
					if (check_sublcorate == 0) {
						srl.setCustomeramt(customer_amount_sublco);
					} else {
						srl.setCustomeramt(customer_amount_sublco);
					}
					srl.setIsrefund(true);

					s = retailerrechargelogRepository.save(srl) != null;
					if (s && cas_response.contains("Success")) {
						RetailerMaster rm=retailermasterRepository.findByRetailerIdForUpdate(retailerid);
						rm.setBalance(BigDecimal.valueOf(new_balance));
						rm.setRetailerId(retailerid);
						
						retailermasterRepository.save(rm);
//						retailermasterRepository.CreditBalance(retailerid, new_balance);
						isretailerwallet = c.checkWalletBalance(retailerid);
					}
				}
			}

		} catch (Exception e) {
			System.out.println("Exception in recharge log credit to retailer:" + e.getMessage());
		}
	}

	@Transactional
	public void deactivateproductremove_by_lco(String smartcard, int castype, List<PackageInformation> lco,
			String expiry_date, int user_agent, String useragent_remarks, int retailer_id, String remarks2,
			boolean iscollected, String comment) {
		try {

			int newlcoid = 0;
			int oldLcoId = 0;
			int lcoid = 0;
//			for (PackageInformation pf : lco) {
//				newlcoid = smartcardallocationRepository.getBySmartcard(smartcard).getOperatorid();
//				oldLcoId = rechargeLogRepository.getByOperatoridInRechargelog(smartcard, pf.getPackageid());
//			}

			SmartcardAllocation sa = smartcardallocationRepository.findSmartcardAllocationBySmartcard(smartcard);

//			int subId = sa.getSubid();

//			boolean isEmi = sa.isIsemi();

			for (PackageInformation pf : lco) {

				newlcoid = smartcardallocationRepository.getBySmartcard(smartcard).getOperatorid();
				oldLcoId = rechargeLogRepository.getByOperatoridInRechargelog(smartcard, pf.getPackageid());

				if (newlcoid == oldLcoId) {
					lcoid = newlcoid;
				} else {
					lcoid = oldLcoId;
				}
				Operator op = operatorrepo.findByOperatorids(lcoid);

				System.out.println("operator object: " + op);
				int lcoGroupId = op.getLcogroupid();
				double old_balance = op.getBalance().doubleValue();
				double lco_amount = 0;
				double new_balance = 0;
				RechargeLog rl = new RechargeLog();
				rl.setReferenceId(smartcard);
				rl.setOperatorId(lcoid);
				rl.setLcoGroupId(lcoGroupId);
				rl.setCastype(castype);
				rl.setExtra3(String.valueOf(user_agent));
				rl.setExpiryDate(expiry_date);
				rl.setTransactionRemarks1(useragent_remarks);
				rl.setCollected(iscollected);
				rl.setRefund(true);
				rl.setExtra1(String.valueOf(retailer_id));
				RechargeLog rl1 = rechargeLogRepository.getbysmartcard_package(smartcard, lcoid, pf.getPackageid());
				double lcamount = 0.00;
				int days = 0;
				lcamount = rl1 != null ? rl1.getLcoAmount() : lcamount;
				days = rl1 != null ? rl1.getDays() : days;
				rl.setTransactionGroupType(pf.getProducttype() + 1);
				rl.setTransactionType(3);// MSO amount credit
				double olddays = 0;
				double oldamount = 0;
				double daysperamount = 0;

				if ("10".equals(rl1.getExtra3())) {
					oldamount = rl1.getSubmsocommission();
				} else {
					oldamount = lcamount;

				}

				olddays = days;
				daysperamount = oldamount / olddays;

				if (oldamount > 0) {
					lco_amount = (daysperamount * pf.getDays());
				}

				System.out.println("lco get refund amount ----" + lco_amount);

				System.out.println("old_balance----" + old_balance);

				System.out.println(
						"oldLCO amount :" + lcamount + "old olda days: " + days + " NEW mso amount: " + lco.toString());
				new_balance = old_balance + lco_amount;

				System.out.println("old_balance:" + old_balance + "new_balance:" + new_balance);
				PackageMaster pm = packagemasterRepository.findById(pf.getPackageid());
				String remarks = pm.getType() == 1 ? "BASE" : (pm.getType() == 2 ? "ADDON" : "ALACARTE");
				rl.setTransactionRemarks2(remarks + " " + remarks2);
				double customer_amount = (pf.getCustomeramount().doubleValue() * pf.getDays());
				rl.setPackageId(pf.getPackageid());
				rl.setDays(pf.getDays());
				rl.setOldBalance(old_balance);
				rl.setCustomerAmount(customer_amount);
				rl.setLcoAmount(lco_amount);
				rl.setCurrentBalance(new_balance);
				rl.setMrp(pf.getCustomeramount().doubleValue());
				rl.setExtra2(String.valueOf(0));// old due amount
				rl.setIp(String.valueOf(0)); // new due amount
				rl.setIsRefundRemarks(String.valueOf(0)); // emi amt
				rl.setComment(comment);
				rl.setTransactionDate(Dateformat.getCurrentDatetime());
				if (rechargeLogRepository.save(rl) != null) {
					Operator op1 = operatorrepo.findByOperatorids(lcoid);
					op1.setBalance(BigDecimal.valueOf(new_balance));
					operatorrepo.save(op1);

				}
			}

		} catch (Exception e) {
			System.out.println("Exception in package manage deavtive product remove from lco:" + e.getMessage());
		}
	}

	public void recharge_logRefundFromOperator(String smartcard, int castype, SubscriberInfo subscriberinfo,
			String expirydate, int useragent, String useragentremarks, int retailer_id, String remarks2,
			boolean iscollected) {

		try {
			// Get initial information about smartcard allocation and operator
			SmartcardAllocation sa = c.getSmartcardAllocationBySmartcard(smartcard);
			int lcoId = sa.getOperatorid();

			// Loop through the packages associated with the subscriber
			List<PackageInformation> sublco = subscriberinfo.getSublcoIncomes();
			System.out.println("LCO list size: " + sublco.size());

			for (PackageInformation pf : sublco) {
				Operator op = operatorrepo.findByOperatorids(lcoId);
				// Create a new RechargeLog for each package
				RechargeLog rl = new RechargeLog();
				rl.setReferenceId(smartcard);
				rl.setOperatorId(lcoId);
				int lcoGroupId = op.getLcogroupid();
				rl.setLcoGroupId(lcoGroupId);
				rl.setCastype(castype);
				rl.setExtra3(String.valueOf(useragent));
				rl.setExpiryDate(expirydate);
				rl.setTransactionRemarks1(useragentremarks);
				rl.setCollected(iscollected);
				rl.setRefund(true);
				rl.setExtra1(String.valueOf(retailer_id));

				RechargeLog rl1 = rechargeLogRepository.getbysmartcard_package(smartcard, lcoId, pf.getPackageid());

				// Check EMI and calculate due amount
				boolean isEmi = sa.isIsemi();
				double Olddue_amount = sa.getDueamount();
				double emi_amt = 0;
				double New_due_amount = 0;

				// Calculate EMI based on the number of days
				String EMIAmt = df3.format(c.getPerDayEMIAmt(smartcard) * pf.getDays());
				emi_amt = Double.valueOf(EMIAmt);

				if (emi_amt <= Olddue_amount) {
					New_due_amount = Olddue_amount - emi_amt;
				} else {
					New_due_amount = Olddue_amount - Olddue_amount; // EMI exceeds due amount
					emi_amt = Olddue_amount;
				}

				// Get operator balance and calculate new balance
				double old_balance = op.getBalance().doubleValue();
				double lco_amount = pf.getSublcocommission();
				double new_balance = old_balance + lco_amount;
				System.out.println("oldbalance:" + old_balance + "new_balance:" + new_balance);

				double oldamount = rl1.getLcoAmount();
				double olddays = rl1.getDays();
				double daysperamount = oldamount / olddays;

				if (oldamount > 0) {
					lco_amount = (daysperamount * pf.getDays());
				}
				boolean isretailer_wallet = false;
				isretailer_wallet = c.checkWalletBalance(retailer_id);

				if (isretailer_wallet) {
					rl.setTransactionType(4);// lco commission amount debit

					new_balance = old_balance - lco_amount;
				} else {
					rl.setTransactionType(3);// lco commission amount credit

					new_balance = old_balance + lco_amount;
				}

				// Prepare package-related information
				PackageMaster pm = packagemasterRepository.findById(pf.getPackageid());
				String remarks = pm.getType() == 1 ? "BASE" : (pm.getType() == 2 ? "ADDON" : "ALACARTE");

				// Set transaction details in the log
				rl.setTransactionRemarks2(remarks + " " + remarks2);
				rl.setTransactionGroupType(pf.getProducttype() + 1);
				rl.setPackageId(pf.getPackageid());
				rl.setDays(pf.getDays());
				double customer_amount = (pf.getCustomeramount().doubleValue() * pf.getDays());
				rl.setOldBalance(old_balance);
				rl.setCustomerAmount(customer_amount);
				rl.setLcoAmount(lco_amount);
				rl.setCurrentBalance(new_balance);
				rl.setMrp(lco_amount);
				rl.setExtra2(String.valueOf(Olddue_amount)); // Old due amount
				rl.setIp(String.valueOf(New_due_amount)); // New due amount
				rl.setIsRefundRemarks(String.valueOf(emi_amt)); // EMI amount
				rl.setTransactionDate(Dateformat.getCurrentDatetime());

				// Save the recharge log and update operator's balance
				if (rechargeLogRepository.save(rl) != null) {

					if (isretailer_wallet) {
						Operator op1 = operatorrepo.findByOperatorids(lcoId);
						op1.setBalance(BigDecimal.valueOf(op1.getBalance().doubleValue() - lco_amount));
//						operatorrepo.debitBalance(lcoId, lco_amount);
						operatorrepo.save(op1);
					} else {
						Operator op1 = operatorrepo.findByOperatorids(lcoId);
//						operatorrepo.creditBalance(lcoId, lco_amount);
						op1.setBalance(BigDecimal.valueOf(new_balance));
						operatorrepo.save(op1);
					}

				}
			}

		} catch (Exception e) {
			System.out.println("Exception in package manage recharge_logRefundFromOperator:" + e.getMessage());
		}
	}

	@Transactional
	public void recharge_logCancelRefundFromOperator(String smartcard, int castype, SubscriberInfo subscriberinfo,
			String expiry_date, int user_agent, String useragent_remarks, int retailer_id, String remarks2,
			boolean iscollected, int newPackageId) {

		try {

			int lcoid = c.getoperatorid(smartcard);

			List<PackageInformation> lco = subscriberinfo.getLcoIncomes();
			for (PackageInformation pf : lco) {

				RechargeLog rl = new RechargeLog();
				rl.setReferenceId(smartcard);
				rl.setOperatorId(lcoid);
				int lco_group_id = operatorrepo.getlcogroupid(lcoid);

				rl.setLcoGroupId(lco_group_id);
				rl.setCastype(castype);
				rl.setExtra3(String.valueOf(user_agent));
				rl.setExpiryDate(expiry_date);
				rl.setTransactionRemarks1(useragent_remarks);
				rl.setCollected(iscollected);
				rl.setRefund(true);
				rl.setRefundDate(Dateformat.getCurrentDatetime());
				rl.setTransactionDate(Dateformat.getCurrentDatetime());
//				int subid = c.getSubId_By_Smartcard(smartcard);
				rl.setExtra1(String.valueOf(retailer_id));

				double old_balance = c.getOperatorBalance(lcoid);
				double lco_amount = 0;
				double new_balance = 0;
//				double discount_amount = 0.0;

				RechargeLog rl1 = rechargeLogRepository.getbysmartcard_package(smartcard, lcoid, pf.getPackageid());

				double olddays = 0;
				double oldamount = 0;
				double daysperamount = 0;
				System.out.println("useragent 12345 refund operator ===========");

				oldamount = rl1.getLcoAmount();
				olddays = rl1.getDays();
				daysperamount = oldamount / olddays;

				if (oldamount > 0) {
					lco_amount = (daysperamount * pf.getDays());
				}

				boolean isretailer_wallet = false;
				isretailer_wallet = c.checkWalletBalance(retailer_id);

				if (isretailer_wallet) {
					rl.setTransactionType(4);// lco commission amount debit

					new_balance = old_balance - lco_amount;
				} else {
					rl.setTransactionType(3);// lco commission amount credit

					new_balance = old_balance + lco_amount;
				}
				System.out.println("lco amount  deduct  " + lco_amount + "old_balance   -----" + old_balance
						+ "new balance -----" + new_balance + "mso amount get ----" + subscriberinfo.getLcoDetectAmt());

				PackageMaster pm = packagemasterRepository.getByPackageId(pf.getPackageid());

				String remarks = pm.getType() == 1 ? "BASE" : (pm.getType() == 2 ? "ADDON" : "ALACARTE");
				rl.setTransactionRemarks2(remarks + " " + remarks2);
//	                System.out.println("recharge_logrefund_tolco  : Old bal:" + old_balance + " LCO AMOUNT :L" + lco_amount + " New balance :" + new_balance + "discount :" + discount_amount);
				rl.setTransactionGroupType(pm.getType() + 1);
				rl.setPackageId(pf.getPackageid());
				rl.setDays(pf.getDays());
				rl.setOldBalance(old_balance);
				double customer_amount = (pf.getCustomeramount().doubleValue() * pf.getDays());
				rl.setCustomerAmount(customer_amount);
				rl.setLcoAmount(lco_amount);
				rl.setCurrentBalance(new_balance);
				rl.setMrp(lco_amount);
				System.out.println("lco amount in recharge log ------" + lco_amount);
				if (rechargeLogRepository.save(rl) != null) {

					if (isretailer_wallet) {

						Operator op = operatorrepo.getByOperatorid(lcoid);
						op.setBalance(BigDecimal.valueOf(op.getBalance().doubleValue() - lco_amount));
						operatorrepo.save(op);

					} else {
						Operator op = operatorrepo.getByOperatorid(lcoid);
						op.setBalance(BigDecimal.valueOf(op.getBalance().doubleValue() + lco_amount));
						operatorrepo.save(op);

					}

				}
			}

		} catch (Exception e) {
			System.out.println("Exception in manage package recharge_logCancelRefundFromOperator:" + e.getMessage());
		}
	}

//	public void recharge_logRefundFromOperator(String smartcard, int castype, SubscriberInfo subscriberinfo,
//			String expirydate, int useragent, String useragentremarks, int retailer_id, String remarks2,
//			boolean iscollected) {
//
//		try {
//			RechargeLog rl = new RechargeLog();
//			SmartcardAllocation sa = c.getSmartcardAllocationBySmartcard(smartcard);
//			int lcoId = sa.getOperatorid();
//			Operator op = operatorrepo.findByOperatorids(lcoId);
//			rl.setReferenceId(smartcard);
//			rl.setOperatorId(lcoId);
//			int lcoGroupId = op.getLcogroupid();
//			rl.setLcoGroupId(lcoGroupId);
//			rl.setCastype(castype);
//			rl.setExtra3(String.valueOf(useragent));
//			rl.setExpiryDate(expirydate);
//			rl.setTransactionRemarks1(useragentremarks);
//			rl.setCollected(iscollected);
//			rl.setRefund(true);
//			int subId = sa.getSubid();
//			rl.setExtra1(String.valueOf(retailer_id));
//			List<PackageInformation> sublco = subscriberinfo.getSublcoIncomes();
//			System.out.println("lco list size " + sublco.size());
//			for (PackageInformation pf : sublco) {
//				boolean isEmi = sa.isIsemi();
//				double Olddue_amount = 0;
//				double New_due_amount = 0;
//				double emi_amt = 0;
//
//				String EMIAmt = df3.format(c.getPerDayEMIAmt(smartcard) * pf.getDays());
//				emi_amt = Double.valueOf(EMIAmt);
//				Olddue_amount = sa.getDueamount();
//				if (emi_amt <= Olddue_amount) {
//					New_due_amount = Olddue_amount - emi_amt;
//				} else {
//					New_due_amount = Olddue_amount - Olddue_amount; // 605-605
//					emi_amt = Olddue_amount;
//				}
//
//				double old_balance = op.getBalance().doubleValue();
//				double lco_amount = 0.0;
//				double new_balance = 0.0;
//				double discount_amount = 0.0;
//
//				rl.setTransactionType(5);// lco commission amount credit
//				lco_amount = pf.getSublcocommission();
//				new_balance = old_balance + lco_amount;
//				PackageMaster pm = packagemasterRepository.findById(pf.getPackageid());
//				String remarks = pm.getType() == 1 ? "BASE" : (pm.getType() == 2 ? "ADDON" : "ALACARTE");
//				rl.setTransactionRemarks2(remarks + " " + remarks2);
//				rl.setTransactionGroupType(pf.getProducttype() + 1);
//				rl.setPackageId(pf.getPackageid());
//				rl.setDays(pf.getDays());
//				double customer_amount = (pf.getCustomeramount().doubleValue() * pf.getDays());
//				rl.setOldBalance(old_balance);
//				rl.setCustomerAmount(customer_amount);
//				rl.setLcoAmount(lco_amount);
//				rl.setCurrentBalance(new_balance);
//				rl.setMrp(lco_amount);
//				rl.setExtra2(String.valueOf(Olddue_amount));// old due amount
//				rl.setIp(String.valueOf(New_due_amount)); // new due amount
//				rl.setIsRefundRemarks(String.valueOf(emi_amt)); // emi amt
//				rl.setTransactionDate(Dateformat.getCurrentDatetime());
//				if (rechargeLogRepository.save(rl) != null) {
//					operatorrepo.creditBalance(lcoId, lco_amount);
//				}
//
//			}
//		} catch (Exception e) {
//			System.out.println("Exception in package manage recharge_logRefundFromOperator:" + e.getMessage());
//		}
//	}
//	

//	public void recharge_logrefund_tolcoTOsublco(String smartcard, int castype, List<PackageInformation> lco,
//			String expiry_date, int user_agent, String useragent_remarks, int retailer_id, String remarks2,
//			boolean iscollected) {
//		try {
//			RechargeLog rl = new RechargeLog();
//			SmartcardAllocation sa = c.getSmartcardAllocationBySmartcard(smartcard);
//			int lcoId = sa.getOperatorid();
//			Operator op = operatorrepo.findByOperatorids(lcoId);
//			rl.setReferenceId(smartcard);
//			rl.setOperatorId(lcoId);
//			int lcoGroupId = op.getLcogroupid();
//			rl.setLcoGroupId(lcoGroupId);
//			rl.setCastype(castype);
//			rl.setExtra3(String.valueOf(user_agent));
//			rl.setExpiryDate(expiry_date);
//			rl.setTransactionRemarks1(useragent_remarks);
//			rl.setCollected(iscollected);
//			rl.setRefund(false);
//			int subId = sa.getSubid();
//			rl.setExtra1("0");
//			for (PackageInformation pf : lco) {
//				double old_balance = op.getBalance();
//				double lco_amount = 0;
//				double new_balance = 0;
//				double discount_amount = 0.0;
//				if (user_agent == 5 || user_agent == 6 || user_agent == 7) {
//					if (pf.getProducttype() == pt.basetype) {
//						int area_id = subscribermstRepository.findAreaIdById(subId);
//						int new_order_id = packagemasterRepository.findById(pf.getPackageid()).getReferenceid();
//						int new_pack_id = packagesRepository.findByOrderid(new_order_id).getPackageid();
//						double new_mrp = packagemasterRepository.findById(pf.getPackageid()).getLcocommission();
//						double new_discount = commonClass.getDiscountByOpAreaPack(lcoId, new_pack_id, area_id,
//								smartcard, new_mrp);
//						double days_discount = (new_discount / 30) * pf.getDays();
//					}
//					// if subscriber ?
//					lco_amount = pf.getLcocommission() * pf.getDays();
//
//					rl.setTransactionGroupType(pf.getProducttype() + 1);
//					rl.setTransactionType(5);// LCO commission credit
//					lco_amount = lco_amount - discount_amount;
//					new_balance = old_balance + lco_amount;
//				} else {
//					rl.setTransactionGroupType(pf.getProducttype() + 1);
//					rl.setTransactionType(3);// MSO amount credit
//					lco_amount = (pf.getMsoamount() * pf.getDays());
//					new_balance = old_balance + lco_amount;
//				}
//				PackageMaster pm = packagemasterRepository.findById(pf.getPackageid());
//				String remarks = pm.getType() == 1 ? "BASE" : (pm.getType() == 2 ? "ADDON" : "ALACARTE");
//				rl.setTransactionRemarks2(remarks + " " + remarks2);
//				double customer_amount = (pf.getCustomeramount() * pf.getDays());
//				rl.setPackageId(pf.getPackageid());
//				rl.setDays(pf.getDays());
//				rl.setOldBalance(old_balance);
//				rl.setCustomerAmount(customer_amount);
//				rl.setLcoAmount(lco_amount);
//				rl.setCurrentBalance(new_balance);
//				rl.setMrp(lco_amount);
//				rl.setExtra2(String.valueOf(0));// old due amount
//				rl.setIp(String.valueOf(0)); // new due amount
//				System.out.println("lco amount in recharge log ------" + lco_amount);
//				if (rechargeLogRepository.save(rl) != null) {
//					operatorrepo.DebitBalance(lcoId, lco_amount);
//				}
//
//			}
//
//		} catch (Exception e) {
//			System.out.println("Exception in package manage recharge_logrefund_tolcoTOsublco:" + e.getMessage());
//		}
//	}
	@Transactional
	public void rechargeLogRefundToLcoToSubLco(String smartcard, int castype, List<PackageInformation> lco,
			String expiryDate, int userAgent, String userAgentRemarks, int retailerId, String remarks2,
			boolean isCollected) {
		try {
			SmartcardAllocation sa = c.getSmartcardAllocationBySmartcard(smartcard);
			int lcoId = sa.getOperatorid();

			int subId = sa.getSubid();

			for (PackageInformation pf : lco) {
				Operator op = operatorrepo.findByOperatorids(lcoId);
				int lcoGroupId = op.getLcogroupid();
				RechargeLog rl = new RechargeLog();
				rl.setReferenceId(smartcard);
				rl.setOperatorId(lcoId);
				rl.setLcoGroupId(lcoGroupId);
				rl.setCastype(castype);
				rl.setExtra3(String.valueOf(userAgent));
				rl.setExpiryDate(expiryDate);
				rl.setTransactionRemarks1(userAgentRemarks);
				rl.setCollected(isCollected);
				rl.setRefund(true);
				rl.setExtra1("0");

				double oldBalance = op.getBalance().doubleValue();
				double lcoAmount = 0;
				double newBalance;
				double addon_discount_amount = 0;
//				int areaId = subscribermstRepository.findAreaIdById(subId);
				int areaId = subscribermstRepository.getAreaidBySubid(subId);
				int newOrderId = packagemasterRepository.findById(pf.getPackageid()).getReferenceid();
				if (userAgent == USER_AGENT_TYPE_5 || userAgent == USER_AGENT_TYPE_6
						|| userAgent == USER_AGENT_TYPE_7) {
					if (pf.getProducttype() == pt.basetype) {

						int newPackId = packagesRepository.findByOrderid(newOrderId).getPackageid();
						double newMrp = packagemasterRepository.findById(pf.getPackageid()).getLcocommission();
						double newDiscount = commonClass.getDiscountByOpAreaPack(lcoId, newPackId, areaId, smartcard,
								newMrp, 1);
						double daysDiscount = (newDiscount / 30) * pf.getDays();
						// Assuming you want to consider the discount here
						lcoAmount = pf.getLcocommission() * pf.getDays() - daysDiscount;
					}
					// new addon discount
					if (pf.getProducttype() == 2) {

						int addonid = c.getPackageIdByOrderidPackagetype(newOrderId, 2);
						double newMrp = packagemasterRepository.findById(pf.getPackageid()).getLcocommission();
						double addondiscount = commonClass.getDiscountByOpAreaPack(lcoId, addonid, areaId, smartcard,
								newMrp, 2);
						double addondaysDiscount = (addondiscount / 30) * pf.getDays();
						// Assuming you want to consider the discount here
						lcoAmount = pf.getLcocommission() * pf.getDays() - addondaysDiscount;
					}

					//

					rl.setTransactionGroupType(pf.getProducttype() + 1);
					rl.setTransactionType(LCO_COMMISSION_CREDIT);
					newBalance = oldBalance + lcoAmount;
				} else {
					rl.setTransactionGroupType(pf.getProducttype() + 1);
					rl.setTransactionType(MSO_AMOUNT_CREDIT);
					lcoAmount = pf.getMsoamount().doubleValue() * pf.getDays();
					newBalance = oldBalance - lcoAmount;
				}

				System.out.println("newBalance:" + newBalance + "oldbalance:" + oldBalance);
				PackageMaster pm = packagemasterRepository.findById(pf.getPackageid());
				String remarks = pm.getType() == 1 ? "BASE" : (pm.getType() == 2 ? "ADDON" : "ALACARTE");
				rl.setTransactionRemarks2(remarks + " " + remarks2);
				double customerAmount = pf.getCustomeramount().doubleValue() * pf.getDays();
				rl.setPackageId(pf.getPackageid());
				rl.setDays(pf.getDays());
				rl.setOldBalance(oldBalance);
				rl.setCustomerAmount(customerAmount);
				rl.setLcoAmount(lcoAmount);
				rl.setCurrentBalance(newBalance);
				rl.setMrp(lcoAmount);
				rl.setTransactionDate(Dateformat.getCurrentDatetime());
				rl.setExtra2(String.valueOf(0)); // Old due amount
				rl.setIp(String.valueOf(0)); // New due amount

				if (rechargeLogRepository.save(rl) != null) {
					Operator op1 = operatorrepo.findByOperatorids(lcoId);
					op1.setBalance(BigDecimal.valueOf(op1.getBalance().doubleValue() - lcoAmount));
					operatorrepo.save(op1);
//					operatorrepo.debitBalance(lcoId, lcoAmount);

				}
			}
		} catch (Exception e) {
			System.out.println("Exception in rechargeLogRefundToLcoToSubLco:" + e.getMessage());
		}
	}

	public SubscriberInfo Product_Add_Active_status(String smartcard, List<Integer> addonList, double recharge_amount,
			int userAgent, int retailer_id, int type, String ip) {
		SubscriberInfo subinfo = new SubscriberInfo();
		try {
			smartcardRecharge oldobject = commonClass.getSmartcardInfo(smartcard, userAgent);
			SubscriberAccountsDTO object = commonClass.getSubscriberAccount(smartcard);
			String list = "";
			for (Integer s : addonList) {
				list += String.valueOf(s) + ",";
			}
			list = list.replaceAll(",$", "");
			System.out.println("list:" + list);
			list = list == null ? "0" : list;
			String new_addonlist = c.new_chanlist_product(smartcard, addonList, userAgent);
			System.out.println("addon add new_addonlist:" + new_addonlist);
			System.out.println("addon add list:" + list);
			double newDayPerView = c.getPerdayCustomerAmount(new_addonlist);
			int viewableDays = c.getRemainingCardDays(smartcard) + 1;
			double new_recharge_amount = Double.valueOf(df2.format(c.getPerdayCustomerAmount(list) * viewableDays));
			String expiryDate = oldobject.getNewExpiryDate();
			System.out.println("expirydateproductadd:" + expiryDate);
			int packageid = 0;
			RemainingCardBalanceCalculation rrv = getRemainingDaysdayperViewCal(smartcard, type, userAgent, oldobject,
					recharge_amount, packageid, object, viewableDays, retailer_id, newDayPerView, ip, "", addonList,
					is.initial_integer_value, is.initial_value);
			int remainingDays = rrv.getRemainingDays();

			System.out.println("expirydate:" + expiryDate);
			List<PackageInformation> mso = rrv.getMso();
			List<PackageInformation> lco = rrv.getLco();

			subinfo = buildSubscriberInfo(userAgent, subinfo, object, remainingDays, newDayPerView, new_recharge_amount,
					expiryDate, mso, lco, smartcard, packageid, retailer_id, viewableDays, oldobject, rrv);
			System.out.println("subinfo productlistlog******************:" + subinfo.getNewProductListLog());
			System.out.println("beforebuildlcoid:" + subinfo.getPackageInfo());
			System.out.println("subinfo:" + subinfo);

		} catch (Exception e) {
			System.out.println("Exception in common class subinfo:" + e.getMessage());
		}
		System.out.println("subscriberinfo:" + subinfo.getPackageInfo());
		return subinfo;
	}

	public SubscriberInfo Product_Remove(String smartcard, List<Integer> productidlist, int userAgent, int type,
			String ip, int retailer_id, String remarks) {
		SubscriberInfo subinfo = new SubscriberInfo();
		try {
			smartcardRecharge oldobject = commonClass.getSmartcardInfo(smartcard, userAgent);
			System.out.println("oldobject***:" + oldobject);
			SubscriberAccountsDTO object = commonClass.getSubscriberAccount(smartcard);
			int remainingDays = c.getRemainingCardDays(smartcard);
			int packageid = 0;
			double newDayPerView = 0.00;
			double amount = 0.00;

			RemainingCardBalanceCalculation rrv = getRemainingDaysdayperViewCal(smartcard, type, userAgent, oldobject,
					amount, packageid, object, remainingDays, retailer_id, newDayPerView, ip, remarks, productidlist,
					is.initial_integer_value, is.initial_value);
			List<PackageInformation> mso = rrv.getMso();
			List<PackageInformation> lco = rrv.getLco();
			String expiryDate = oldobject.getNewExpiryDate();
			System.out.println("productremoveexpirydate:" + expiryDate + "oldboject" + oldobject);
			subinfo = buildSubscriberInfo(userAgent, subinfo, object, remainingDays, rrv.getDayperview(), amount,
					expiryDate, mso, lco, smartcard, packageid, retailer_id, remainingDays, oldobject, rrv);

			System.out.println("beforebuildlcoid:" + subinfo.getPackageInfo());

		} catch (Exception e) {
			System.out.println("Exception in common class subinfo:" + e.getMessage());
		}
		System.out.println("subscriberinfo:" + subinfo.getPackageInfo());
		return subinfo;
	}

	public SubscriberInfo changeBasePackagenew(String smartcard, int packageid, int userAgent, int retailer_id,
			int type, String ip) {
		SubscriberInfo subinfo = new SubscriberInfo();
		try {
			smartcardRecharge oldobject = commonClass.getSmartcardInfo(smartcard, userAgent);
			System.out.println("oldobject:" + oldobject);
			SubscriberAccountsDTO object = commonClass.getSubscriberAccount(smartcard);

			int remainingdays = c.getRemainingCardDays(smartcard);
			double newDayPerView = 0.00;
			double new_balance = c.getcardbalance(smartcard, userAgent);

			List<Integer> productidlist = new ArrayList<>();
			RemainingCardBalanceCalculation rrv = getRemainingDaysdayperViewCal(smartcard, type, userAgent, oldobject,
					new_balance, packageid, object, remainingdays, retailer_id, newDayPerView, ip,
					pt.bulkBaseChangeFilterRemarks, productidlist, is.initial_integer_value, is.initial_value);

			List<PackageInformation> mso = rrv.getMso();
			List<PackageInformation> lco = rrv.getLco();
			String expiryDate = oldobject.getNewExpiryDate();

			subinfo = buildSubscriberInfo(userAgent, subinfo, object, remainingdays, newDayPerView, new_balance,
					expiryDate, mso, lco, smartcard, packageid, retailer_id, remainingdays, oldobject, rrv);

			System.out.println(
					"beforebuildlcoid:" + subinfo.getPackageInfo() + "remarsk:" + subinfo.getRemarks() + "expirydate:");

		} catch (Exception e) {
			System.out.println("Exception in common class subinfo:" + e.getMessage());
		}
		System.out.println("subscriberinfo:" + subinfo.getPackageInfo());
		return subinfo;
	}

	public SubscriberInfo activationbasechange(String smartcard, int packageid, int userAgent, int retailer_id,
			int type, String ip, double amount) {
		SubscriberInfo subinfo = new SubscriberInfo();
		try {
			smartcardRecharge oldobject = commonClass.getSmartcardInfo(smartcard, userAgent);
			SubscriberAccountsDTO object = commonClass.getSubscriberAccount(smartcard);

			int remainingdays = c.getRemainingCardDays(smartcard);
			double newDayPerView = 0.00;
			double new_balance = c.getcardbalance(smartcard, userAgent);

			List<Integer> productidlist = new ArrayList<>();
			RemainingCardBalanceCalculation rrv = getRemainingDaysdayperViewCal(smartcard, type, userAgent, oldobject,
					amount, packageid, object, remainingdays, retailer_id, newDayPerView, ip, "", productidlist,
					is.initial_integer_value, is.initial_value);

			List<PackageInformation> mso = rrv.getMso();
			List<PackageInformation> lco = rrv.getLco();
			String expiryDate = rrv.getExpirydate();
			System.out.println("activation base change expirydate:" + expiryDate);

			subinfo = buildSubscriberInfo(userAgent, subinfo, object, remainingdays, rrv.getDayperview(), new_balance,
					expiryDate, mso, lco, smartcard, packageid, retailer_id, remainingdays, oldobject, rrv);

			System.out.println("beforebuildlcoid:" + subinfo.getPackageInfo());

		} catch (Exception e) {
			System.out.println("Exception in common class subinfo:" + e.getMessage());
		}
		System.out.println("subscriberinfo:" + subinfo.getPackageInfo());
		return subinfo;
	}

	public boolean check(String str, String[] str2) {
		boolean result = false;
		for (String s : str2) {
			if (s.equals(str)) {
				result = true;
			}
		}
		return result;
	}

	public void insertSubscriberRechargeLogPackage(int castype, String smartcard, String expiryDate,
			List<PackageInformation> lco, String remarks, String casResponse, String transactionRemarks,
			double customerAmount, int retailerid, int plantype, String plan, int useragent) {
		try {
			System.out.println("subscriber rechargelog start************" + smartcard);
			boolean isSuccess = false;
			int subId = c.getSubId_By_Smartcard(smartcard);

			for (PackageInformation p : lco) {
				SubscriberRechargeLog srl = new SubscriberRechargeLog();
				PackageMaster pm = c.getPackageMasterByBase(p.getPackageid());
				SubscriberAccounts sub = c.getSubAccountsDetailsBySmartcard(smartcard);
				double productRate = pm.getRate().doubleValue();
				double tax = pm.getTax();
				double lcoCommission = pm.getLcocommission();
				int days = p.getDays();
				System.out.println("lcocommission************" + lcoCommission + "days:" + days + "subid:" + subId);
				double sumOfLcoCommission = (lcoCommission / 30) * days;
				double sumOfTax = (tax / 30) * days;
				double sumOfMrp = (productRate / 30) * days;
				double sellingPrice = productRate + tax;
				double dayAmountCustomer = sellingPrice / 30;
				double lcoAmount = sellingPrice - lcoCommission;
				double dayAmount = lcoAmount / 30;
				double sumOfLcoAmount = days * dayAmount;
				double discountAmount = 0.0;
				SubscriberMst content = c.getSubscriberMstDetailsbySubId(subId);
				System.out.println(
						"sumoflcoamount************" + sumOfLcoAmount + "days:" + days + "dayamount:" + dayAmount);
				// Calculate discount if applicable
				double commissionvalue = 0.00;
//				double addon_discount = 0;
				int referenceId = pm.getReferenceid();
				int areaId = content.getAreaid();
//				if (pm.getType() == 1) {
//
//					int baseId = c.getPackageIdByOrderid(referenceId);
//					double packRate = pm.getLcocommission();
//
//					discountAmount = (c.getDiscountByOpAreaPack(content.getOperatorid(), baseId, areaId, smartcard,
//							packRate, 1) / 30) * days;
//					if (discountAmount > 0 || discountAmount > 0.00) {
//						commissionvalue = (c.getCommissionByOpAreaPack(content.getOperatorid(), baseId, areaId,
//								smartcard, 1) / 30) * days;
//					}
//
//					System.out.println("commissionvalue:" + commissionvalue);
//
//				}
//				// new addon discount
//				if (pm.getType() == 2) {
//
//					int addonId = c.getPackageIdByOrderidPackagetype(referenceId, 2);
//					double packRate = pm.getLcocommission();
//
//					addon_discount = (c.getDiscountByOpAreaPack(content.getOperatorid(), addonId, areaId, smartcard,
//							packRate, 2) / 30) * days;
//					if (addon_discount > 0 || addon_discount > 0.00) {
//						commissionvalue = (c.getCommissionByOpAreaPack(content.getOperatorid(), addonId, areaId,
//								smartcard, 2) / 30) * days;
//					}
//
//					System.out.println("commissionvalue:" + commissionvalue);
//
//				}
//				double bothdiscount = discountAmount + addon_discount;
				//

				List<Double> discountamounts = commonClass.GET_DISCOUNT_DETAILS(content.getOperatorid(), smartcard,
						String.valueOf(p.getPackageid()), 0, plantype, plan, retailerid, useragent, 0);
				double new_discount = discountamounts.get(2);// discount

				discountAmount = (new_discount / 30) * days;

				System.out.println("commissionvalue:" + commissionvalue + "suboflcoamount:" + sumOfLcoAmount);
				if (commissionvalue > 0 || commissionvalue > 0.00) {
					sumOfLcoAmount = commissionvalue;
				}

				double customerAmountTotal = (days * dayAmountCustomer) - discountAmount;
				System.out.println("customeramounttoal:" + customerAmountTotal + "dayamountcustomer:"
						+ dayAmountCustomer + "discountamount:" + discountAmount + "bothdiscount:" + discountAmount);
				double newBalance = content.getBalance() - customerAmountTotal;

				System.out.println("sublcoamount:" + sumOfLcoAmount);
				// Set values to SubscriberRechargeLog
				srl.setSubId(subId);
				srl.setMrp(sumOfMrp);
				srl.setTax(sumOfTax);
				srl.setCasResponse(casResponse);
				srl.setLcoCommission(sumOfLcoCommission);
				srl.setStatus(casResponse.contains("Success") ? 1 : 2);
				srl.setOldBalance(content.getBalance());
				srl.setNewBalance(casResponse.contains("Success") ? newBalance : content.getBalance());
				srl.setLcoAmount(sumOfLcoAmount);
				srl.setExtra1(
						transactionRemarks.isEmpty()
								? (p.getProducttype() == 1 ? "Package Update"
										: (pm.getType() == 2 ? "Addon Update" : "Alacarte Update"))
								: transactionRemarks);
				srl.setProductId(p.getPackageid());
				srl.setProductName(pm.getProductname());
				srl.setProductType(pm.getType());
				srl.setDays(days);
				srl.setExpiryDate(expiryDate); // Assuming you have a method to parse the string to Date
				srl.setTransactionGroupType(pm.getType() == 1 ? 2 : (pm.getType() == 2 ? 3 : 4));
				srl.setRemarks(remarks);
				srl.setBoxId(sub.getBoxid());
				srl.setSmartcard(smartcard);
				srl.setLcoId(content.getOperatorid());
				srl.setCastype(castype);
				srl.setCustomerAmt(customerAmountTotal);
				srl.setLogDate(Dateformat.getcurrentdatetime());
				// Save to repository
				subscriberrechargelogRepository.save(srl);
				isSuccess = true;
				System.out.println("subscriber old balance************" + content.getBalance() + "customeramount:"
						+ customerAmount);
				// Update subscriber balance if successful
				if (isSuccess && casResponse.contains("Success")) {

					content.setBalance(content.getBalance() - customerAmount);
					subscribermstRepository.save(content);
//					subscribermstRepository.debitBalanceSubscriber(customerAmount, subId);

				}
			}

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
	}

	public void recharge_logRefundFromOperatortoProductAdd(String smartcard, int castype, SubscriberInfo subscriberinfo,
			String expiry_date, int user_agent, String useragent_remarks, int retailer_id, String remarks2,
			boolean iscollected, int newPackageId) {

		try {
			List<PackageInformation> lco = subscriberinfo.getLcoIncomes();
			for (PackageInformation p : lco) {
				RechargeLog rl = new RechargeLog();
				PackageMaster pm = packagemasterRepository.findById(p.getPackageid());
				SmartcardAllocation sa = c.getSmartcardAllocationBySmartcard(smartcard);
				int lcoId = sa.getOperatorid();
				Operator op = operatorrepo.findByOperatorids(lcoId);
				rl.setReferenceId(smartcard);
				rl.setOperatorId(lcoId);
				int lcoGroupId = op.getLcogroupid();
				rl.setLcoGroupId(lcoGroupId);
				rl.setCastype(castype);
				rl.setExtra3(String.valueOf(user_agent));
				rl.setExpiryDate(expiry_date);
				rl.setTransactionRemarks1(useragent_remarks);
				rl.setCollected(iscollected);
				rl.setRefund(true);
				int subid = c.getSubId_By_Smartcard(smartcard);
				rl.setExtra1(String.valueOf(retailer_id));
				double old_balance = op.getBalance().doubleValue();
				double lco_amount = 0;
				double new_balance = 0;
				double discount_amount = 0.0;

				System.out.println("useragent 12345 refund operator ===========");
				rl.setTransactionGroupType(3);
				rl.setTransactionType(0);// no amount credit

				new_balance = old_balance + lco_amount;
				System.out.println("new_balance===========" + new_balance + "old_balance" + old_balance);

				String remarks = "";
				remarks = p.getProducttype() == 1 ? " Package Update"
						: (pm.getType() == 2 ? "Addon Update" : "Alacarte Update");
				rl.setTransactionRemarks2(remarks + " " + remarks2);
				rl.setPackageId(p.getPackageid());
				rl.setDays(subscriberinfo.getDays());
				rl.setOldBalance(old_balance);
				double customer_amount = (p.getCustomeramount().doubleValue() * p.getDays());
				rl.setCustomerAmount(customer_amount);
				rl.setLcoAmount(lco_amount);
				rl.setCurrentBalance(new_balance);
				rl.setMrp(lco_amount);
				rl.setTransactionDate(Dateformat.getCurrentDatetime());
				System.out.println("lco amount in recharge log ------" + lco_amount);
				if (rechargeLogRepository.save(rl) != null) {

				}

			}
		} catch (Exception e) {
			System.out.println("Exception in recharge_logRefundFromOperatortoProductAdd:" + e.getMessage());
		}
	}

	@Transactional
	public void recharge_logDetectFromOperator(String smartcard, int castype, SubscriberInfo subscriberinfo,
			String expiry_date, int user_agent, String useragent_remarks, int retailer_id, String remarks2,
			boolean iscollected, int newPackageId, String comment) {

		try {
			// nePackageId field not used
//	        RechargeLog rl = new RechargeLog();
			SmartcardAllocation sa = smartcardallocationRepository.findSmartcardAllocationBySmartcard(smartcard);
			int lcoId = sa.getOperatorid();

//	        rl.setReferenceId(smartcard);
//	        rl.setOperatorId(lcoId);

//	        rl.setLcoGroupId(lcoGroupId);
//	        rl.setCastype(castype);
//	        rl.setExtra3(String.valueOf(user_agent));
//	        rl.setExpiryDate(expiry_date);
//	        rl.setTransactionRemarks1(useragent_remarks);
//	        rl.setCollected(iscollected);
//	        rl.setRefund(true);
//	        int subId = sa.getSubid();
//	        rl.setExtra1(String.valueOf(retailer_id));
//	        boolean isEmi = sa.isIsemi();
			List<PackageInformation> sublco = subscriberinfo.getSublcoIncomes();
			System.out.println("lco list size " + sublco.size());

			// Loop through each PackageInformation in the sublco list
			for (PackageInformation pf : sublco) {
				Operator op = operatorrepo.findByOperatorids(lcoId);
				int lcoGroupId = op.getLcogroupid();
				// Create a new RechargeLog for each package in sublco
				RechargeLog currentLog = new RechargeLog();
				currentLog.setReferenceId(smartcard);
				currentLog.setOperatorId(lcoId);
				currentLog.setLcoGroupId(lcoGroupId);
				currentLog.setCastype(castype);
				currentLog.setExtra3(String.valueOf(user_agent));
				currentLog.setExpiryDate(expiry_date);
				currentLog.setTransactionRemarks1(useragent_remarks);
				currentLog.setCollected(iscollected);
				currentLog.setRefund(false);
				currentLog.setExtra1(String.valueOf(retailer_id));

				// EMI Calculation
				double Olddue_amount = 0;
				double New_due_amount = 0;
				double emi_amt = 0;
				String EMIAmt = df3.format(smartcardallocationRepository.getPerDayEMIAmt(smartcard) * pf.getDays());
				emi_amt = Double.valueOf(EMIAmt);
				Olddue_amount = sa.getDueamount();

				// Adjust the due amount based on EMI
				if (emi_amt <= Olddue_amount) {
					New_due_amount = Olddue_amount - emi_amt;
				} else {
					New_due_amount = Olddue_amount - Olddue_amount;
					emi_amt = Olddue_amount;
				}

				double old_balance = op.getBalance().doubleValue();
				double lco_amount = pf.getSublcocommission();
				double new_balance = old_balance + lco_amount;
				System.out.println("sublcorate:" + pf.getSublcorate() + "commission:" + pf.getSublcocommission());
				System.out.println("old_balance:" + old_balance + "lco_amount:" + lco_amount + "new_balance:"
						+ new_balance + "transactiongrouptype:" + pf.getProducttype());
				// Set transaction type and remarks
				PackageMaster pm = packagemasterRepository.findById(pf.getPackageid());
				String remarks = pm.getType() == 1 ? "BASE" : (pm.getType() == 2 ? "ADDON" : "ALACARTE");
				currentLog.setTransactionRemarks2(remarks + " " + remarks2);
				currentLog.setTransactionGroupType(pf.getProducttype() + 1);
				currentLog.setPackageId(pf.getPackageid());
				currentLog.setDays(pf.getDays());
				double customer_amount = (pf.getCustomeramount().doubleValue() * pf.getDays());
				currentLog.setOldBalance(old_balance);
				currentLog.setCustomerAmount(customer_amount);
				currentLog.setLcoAmount(lco_amount);
				currentLog.setCurrentBalance(new_balance);
				currentLog.setMrp(lco_amount);
				currentLog.setExtra2(String.valueOf(Olddue_amount)); // old due amount
				currentLog.setIp(String.valueOf(New_due_amount)); // new due amount
				currentLog.setIsRefundRemarks(String.valueOf(emi_amt)); // EMI amount
				currentLog.setTransactionDate(Dateformat.getcurrentdatetime());
				currentLog.setComment(comment);
				currentLog.setCollectionDate(Dateformat.getcurrentdatetime());
				currentLog.setTransactionType(5);// credit to lco commission

				// Log details for debugging
				System.out.println("LCO amount in recharge log ------" + lco_amount);

				// Save the recharge log and update the operator's balance
				if (rechargeLogRepository.save(currentLog) != null) {
					Operator log = operatorrepo.findByOperatorids(lcoId);
					log.setBalance(BigDecimal.valueOf(new_balance));
					operatorrepo.save(log);
//					operatorrepo.creditBalance(lcoId, lco_amount);

				}
			}

		} catch (Exception e) {
			System.out.println("Exception in recharge_logDetectFromOperator:" + e.getMessage());
		}
	}

//	public void recharge_logDetectFromOperator(String smartcard, int castype, SubscriberInfo subscriberinfo,
//			String expiry_date, int user_agent, String useragent_remarks, int retailer_id, String remarks2,
//			boolean iscollected, int newPackageId) {
//
//		try {
//
//			RechargeLog rl = new RechargeLog();
//			SmartcardAllocation sa = smartcardallocationRepository.findSmartcardAllocationBySmartcard(smartcard);
//			int lcoId = sa.getOperatorid();
//			Operator op = operatorrepo.findByOperatorids(lcoId);
//			rl.setReferenceId(smartcard);
//			rl.setOperatorId(lcoId);
//			int lcoGroupId = op.getLcogroupid();
//			rl.setLcoGroupId(lcoGroupId);
//			rl.setCastype(castype);
//			rl.setExtra3(String.valueOf(user_agent));
//			rl.setExpiryDate(expiry_date);
//			rl.setTransactionRemarks1(useragent_remarks);
//			rl.setCollected(iscollected);
//			rl.setRefund(true);
//			int subId = sa.getSubid();
//			rl.setExtra1(String.valueOf(retailer_id));
//			boolean isEmi = sa.isIsemi();
//			List<PackageInformation> sublco = subscriberinfo.getSublcoIncomes();
//			System.out.println("lco list size " + sublco.size());
//			for (PackageInformation pf : sublco) {
//				double Olddue_amount = 0;
//				double New_due_amount = 0;
//				double emi_amt = 0;
//				String EMIAmt = df3.format(smartcardallocationRepository.getPerDayEMIAmt(smartcard) * pf.getDays());
//				emi_amt = Double.valueOf(EMIAmt);
//				Olddue_amount = sa.getDueamount();
//				// 55 <=605
//				if (emi_amt <= Olddue_amount) {
//					New_due_amount = Olddue_amount - emi_amt;
//				} else {
//					New_due_amount = Olddue_amount - Olddue_amount;
//					emi_amt = Olddue_amount;
//				}
//				double old_balance = op.getBalance().doubleValue();
//				double lco_amount = 0.0;
//				double new_balance = 0.0;
//				double discount_amount = 0.0;
//				rl.setTransactionType(5);// lco commission amount credit
//				lco_amount = pf.getSublcocommission();
//				new_balance = old_balance + lco_amount;
//				PackageMaster pm = packagemasterRepository.findById(pf.getPackageid());
//				String remarks = pm.getType() == 1 ? "BASE" : (pm.getType() == 2 ? "ADDON" : "ALACARTE");
//				rl.setTransactionRemarks2(remarks + " " + remarks2);
//				rl.setTransactionGroupType(pf.getProducttype() + 1);
//				rl.setPackageId(pf.getPackageid());
//				rl.setDays(pf.getDays());
//				double customer_amount = (pf.getCustomeramount().doubleValue() * pf.getDays());
//				rl.setOldBalance(old_balance);
//				rl.setCustomerAmount(customer_amount);
//				rl.setLcoAmount(lco_amount);
//				rl.setCurrentBalance(new_balance);
//				rl.setMrp(lco_amount);
//				rl.setExtra2(String.valueOf(Olddue_amount));// old due amount
//				rl.setIp(String.valueOf(New_due_amount)); // new due amount
//				rl.setIsRefundRemarks(String.valueOf(emi_amt)); // emi amt
//				rl.setTransactionDate(Dateformat.getcurrentdatetime());
//				System.out.println("lco amount in recharge log ------" + lco_amount);
//				if (rechargeLogRepository.save(rl) != null) {
//					operatorrepo.creditBalance(lcoId, lco_amount);
//				}
//
//			}
//		} catch (Exception e) {
//			System.out.println("Pack_Manage_6_0 EXCEP 22:" + e.getMessage());
//		}
//	}
	@Transactional
	public void recharge_logDetectFromretailer(int castype, String smartcard, String expiry_date,
			SubscriberInfo subinfo, String remarks, String cas_response, String transaction_remarks, int retailer_id,
			double sublco_rate, int plantype, String plan, int useragent) {

		try {
			boolean s = false;

			System.out.println("deduct  subLCO---------------------- ");
			List<PackageInformation> mso = subinfo.getMsoIncomes();
			for (PackageInformation p : mso) {
				double new_balance = 0.0;
				RetailerRechargeLog srl = new RetailerRechargeLog();
				int days = p.getDays();
				PackageMaster pm = packagemasterRepository.findById(p.getPackageid());
				double product_rate = pm.getRate().doubleValue();
				double tax = pm.getTax();
				double lco_commision = pm.getLcocommission();
				double sum_of_lco_commision = (lco_commision / 30) * days;
				double sum_of_tax = (pm.getTax() / 30) * days;
				double sum_of_mrp = (product_rate / 30) * days;
				double selling_price = product_rate + tax;
				double lco_amount = selling_price - lco_commision; // going to mso accounts
				double day_amount = lco_amount / 30;
				double sum_of_lco_amount = days * day_amount;
				int opid = retailermasterRepository.getByRetailerId(retailer_id).getOperatorId();
				double discount_amount = 0;
				int baseid = 0;
				SmartcardAllocation sa = smartcardallocationRepository.findSmartcardAllocationBySmartcard(smartcard);
				boolean isEmi = sa.isIsemi();
				double Olddue_amount = 0;
				double New_due_amount = 0;
				double emi_amt = 0;
//				double addon_discount = 0;

				String EMIAmt = df3.format(c.getPerDayEMIAmt(smartcard) * p.getDays());
				emi_amt = Double.valueOf(EMIAmt);
				Olddue_amount = sa.getDueamount();
				if (emi_amt <= Olddue_amount) {
					New_due_amount = Olddue_amount - emi_amt;
				} else {
					New_due_amount = Olddue_amount - Olddue_amount; // 605-605
					emi_amt = Olddue_amount;
				}
				int subid = smartcardallocationRepository.findSmartcardAllocationBySmartcard(smartcard).getSubid();
				int reference_id = packagemasterRepository.findById(p.getPackageid()).getReferenceid();
				int area_id = subscribermstRepository.getAreaidBySubid(subid);
//				if (pm.getType() == 1) {
//
//					baseid = packagesRepository.findByOrderid(reference_id).getPackageid();
//					double pack_rate = packagemasterRepository.findById(p.getPackageid()).getLcocommission();
//
//					discount_amount = commonClass.getDiscountByOpAreaPack(opid, baseid, area_id, smartcard, pack_rate,
//							1);
//					discount_amount = (discount_amount / 30) * days;
//				}
//				// new addon discount
//				if (pm.getType() == 2) {
//
//					int addonid = c.getPackageIdByOrderidPackagetype(reference_id, 2);
//					double pack_rate = packagemasterRepository.findById(p.getPackageid()).getLcocommission();
//
//					addon_discount = commonClass.getDiscountByOpAreaPack(opid, addonid, area_id, smartcard, pack_rate,
//							2);
//					addon_discount = (addon_discount / 30) * days;
//				}
//				double bothdiscount = discount_amount + addon_discount;
				//

				List<Double> discountamounts = commonClass.GET_DISCOUNT_DETAILS(opid, smartcard,
						String.valueOf(p.getPackageid()), 0, plantype, plan, retailer_id, useragent, 0);
				double new_discount = discountamounts.get(2);// discount

				discount_amount = (new_discount / 30) * days;

				double ret_oldbalance = retailermasterRepository.getByRetailerId(retailer_id).getBalance()
						.doubleValue();
				System.out.println("ret_oldbalance******" + ret_oldbalance);
				int check_sublcorate = retailermasterRepository.getByRetailerId(retailer_id).getSublcoDiscount();
				double cus_amount = 0.0;
				double cus_amt_sublco = 0.0;
				if (isEmi) {
					cus_amount = (p.getCustomeramount().doubleValue() * days + emi_amt) - discount_amount;
					cus_amt_sublco = sublco_rate + subinfo.getWithoutBaseAmount() + emi_amt; // its doubt
				} else {
					cus_amount = (p.getCustomeramount().doubleValue() * days) - discount_amount;
					cus_amt_sublco = sublco_rate + subinfo.getWithoutBaseAmount();
				}

				System.out.println("cus amount in customer based -----------" + cus_amount);

				System.out.println("cus amount sublco =======" + cus_amt_sublco);
				if (check_sublcorate == 0) {
					new_balance = (ret_oldbalance - cus_amount);
				} else {
					new_balance = (ret_oldbalance - cus_amt_sublco);
				}
				System.out.println("newbalance******" + new_balance);
				srl.setRetailerid(retailer_id);
				srl.setMrp(sum_of_mrp);
				srl.setTax(sum_of_tax);
				srl.setCasresponse(cas_response);
				srl.setLcocommission(sum_of_lco_commision);

				if (cas_response.contains("Success")) {
					srl.setStatus(1);
					srl.setOldBalance(ret_oldbalance);
					srl.setNewbalance(new_balance);

				} else {
					srl.setStatus(2);
					srl.setOldBalance(ret_oldbalance);
					srl.setNewbalance(ret_oldbalance);
				}

				srl.setLcoamount(sum_of_lco_amount);

				String t_remarks = "";
				t_remarks = p.getProducttype() == 1 ? " Package Update"
						: (pm.getType() == 2 ? "Addon Update" : "Alacarte Update");
				if (transaction_remarks.length() > 0) {
					srl.setExtra1(transaction_remarks);

				} else {
					srl.setExtra1(t_remarks);
				}
				remarks = remarks + "(" + transaction_remarks + ")";

				srl.setProductid(p.getPackageid());
				srl.setProductname(pm.getProductname());
				srl.setProducttype(pm.getType());
				srl.setDays(days);
				srl.setExpirydate(expiry_date);
				srl.setTransactiongrouptype(pm.getType() + 1);
				srl.setRemarks(remarks);
				srl.setBoxid(smartcardallocationRepository.getBySmartcard(smartcard).getBoxid());
				srl.setSmartcard(smartcard);
				srl.setLcoid(opid);
				srl.setCastype(castype);
				srl.setTransactiontype(2); // debit
				if (check_sublcorate == 0) {
					srl.setCustomeramt(cus_amount);
				} else {
					srl.setCustomeramt(cus_amt_sublco);
				}
				srl.setTransactionremark(String.valueOf(Olddue_amount + " | " + New_due_amount));
				srl.setExtra2(String.valueOf(emi_amt));
				srl.setLogdate(Dateformat.getCurrentDatetime());
				s = retailerrechargelogRepository.save(srl) != null;
				if (s && cas_response.contains("Success")) {
					RetailerMaster rm = retailermasterRepository.getByRetailerId(retailer_id);
					rm.setBalance(BigDecimal.valueOf(new_balance));
					retailermasterRepository.save(rm);

//					retailermasterRepository.CreditBalance(retailer_id, new_balance);

					if (isEmi) {

//						smartcardallocationRepository.UpdateEmi(smartcard, New_due_amount);
						sa.setDueamount(New_due_amount);
						smartcardallocationRepository.save(sa);
					}

				}

			}

		} catch (Exception e) {
			System.out.println("Exception in package manage recharge_logDetectFromretailer:" + e.getMessage());
		}
	}

	@Transactional
	public void rechargeLogRefundToLco(String smartcard, int castype, List<PackageInformation> lco, String expiryDate,
			int userAgent, String userAgentRemarks, int retailerId, String remarks2, boolean isCollected, int plantype,
			String plan) {
		try {
			System.out.println("rechargelogrefundtolsot start******************");

			// Get the operator ID and subscriber ID based on the smartcard
			int lcoId = subscriberaccountsRepository.getOperatoridBySmartcard(smartcard);
			int subId = c.getSubId_By_Smartcard(smartcard);

			// Check if the operator is online
			Operator op = operatorrepo.getOperatorByOperatorId(lcoId);
			// Loop through each PackageInformation object in the lco list
			for (PackageInformation pf : lco) {
				boolean isLcoOnline = c.checkIsOnlineOperator(lcoId);
				// Create a new RechargeLog object for each iteration
				RechargeLog rl = new RechargeLog();
				rl.setReferenceId(smartcard);
				rl.setOperatorId(lcoId);
				rl.setLcoGroupId(op.getLcogroupid());
				rl.setCastype(castype);
				rl.setExtra3(String.valueOf(userAgent));
				rl.setExpiryDate(expiryDate);
				rl.setTransactionRemarks1(userAgentRemarks);
				rl.setCollected(isCollected);
				rl.setRefund(true);
				rl.setExtra1(String.valueOf(retailerId));
				rl.setTransactionDate(Dateformat.getcurrentdatetime());

				// Get the old balance of the operator
				double oldBalance = c.getOperatorBalance(lcoId);
				System.out.println("oldBalance:" + oldBalance);
				// Calculate the LCO amount for the refund
				System.out.println("msoamoutn:" + pf.getMsoamount());
				double lcoAmount = calculateLcoAmount(pf, userAgent, oldBalance, smartcard, lcoId, subId, plantype,
						plan);
				System.out.println("lcoamount:" + lcoAmount);
				// Update the RechargeLog object with the package details
				updateRechargeLog(rl, pf, oldBalance, lcoAmount, remarks2, userAgent, isLcoOnline, lcoAmount);

				// Log the insertion process
				System.out.println("Inserting recharge log before:******************");
				rechargeLogRepository.save(rl);
				System.out.println("rechargeloginserted after:******************");

				// If the RechargeLog is successfully created, update the operator balance
				if (rl != null) {
					updateOperatorBalance(lcoId, lcoAmount, isLcoOnline);

				}
			}

		} catch (Exception e) {
			System.out.println("Exception in Common class rechargeLogRefundToLco:" + e.getMessage());
		}
	}

//	public void rechargeLogRefundToLco(String smartcard, int castype, List<PackageInformation> lco, String expiryDate,
//			int userAgent, String userAgentRemarks, int retailerId, String remarks2, boolean isCollected) {
//		try {
//			System.out.println("rechargelogrefundtolsot start******************");
//			RechargeLog rl = new RechargeLog();
//			int lcoId = subscriberaccountsRepository.getOperatoridBySmartcard(smartcard);
//			rl.setReferenceId(smartcard);
//			rl.setOperatorId(lcoId);
//			rl.setLcoGroupId(c.getlcogroupid(lcoId));
//			rl.setCastype(castype);
//			rl.setExtra3(String.valueOf(userAgent));
//			rl.setExpiryDate(expiryDate);
//			rl.setTransactionRemarks1(userAgentRemarks);
//			rl.setCollected(isCollected);
//			rl.setRefund(true);
//			rl.setExtra1(String.valueOf(retailerId));
//			rl.setTransactionDate(Dateformat.getcurrentdatetime());
//			int lcoid = subscriberaccountsRepository.getOperatoridBySmartcard(smartcard);
//			int subid = c.getSubId_By_Smartcard(smartcard);
//			boolean isLcoOnline = c.checkIsOnlineOperator(lcoid);
//			System.out.println("packageinformation ******************");
//			for (PackageInformation pf : lco) {
//				System.out.println("packageinformation ******************" + pf.getPackageid());
//				double oldBalance = c.getOperatorBalance(lcoId);
//				double lcoAmount = calculateLcoAmount(pf, userAgent, oldBalance, smartcard, lcoid, subid);
//
//				updateRechargeLog(rl, pf, oldBalance, lcoAmount, remarks2, userAgent, isLcoOnline, lcoAmount);
//				System.out.println("rechargeloginserterd before:******************");
//				rechargeLogRepository.save(rl);
//				System.out.println("rechargeloginserterd after:******************");
//				if (rl != null) {
//					updateOperatorBalance(lcoId, lcoAmount, isLcoOnline);
//				}
//			}
//
//		} catch (Exception e) {
//			System.out.println("Common class : Exception:" + e.getMessage());
//		}
//	}

	private double calculateLcoAmount(PackageInformation pf, int userAgent, double oldBalance, String smartcard,
			int lcoid, int subid, int plantype, String plan) {
		double lco_amount = 0;
		double discount_amount = 0.0;
		boolean is_lco_online = c.checkIsOnlineOperator(lcoid);

		int reference_id = c.getPackageMasterByBase(pf.getPackageid()).getReferenceid();
		// table pakcage_master, field reference_id
		int baseid = c.getPackageIdByOrderid(reference_id);
		double commission = 0.00;
		double addon_discount = 0;
		// Table packages, Field- package_id

		int area_id = c.getSubscriberMstDetailsbySubId(subid).getAreaid();
		double pack_rate = c.getPackageMasterByBase(pf.getPackageid()).getLcocommission();
		if (userAgent == 5 || userAgent == 6 || userAgent == 7) {

			if (pf.getProducttype() == pt.basetype) {

				// Table Packagemaster - lcocommission

				discount_amount = c.getDiscountByOpAreaPack(lcoid, baseid, area_id, smartcard, pack_rate, 1);

				discount_amount = (discount_amount / 30) * pf.getDays();
				if (discount_amount > 0 || discount_amount > 0.00) {
					commission = c.getCommissionByOpAreaPack(lcoid, baseid, area_id, smartcard, 1);
				}

				System.out.println("commission:" + commission);

			}

			// new addon discount
			if (pf.getProducttype() == 2) {

				int addonid = c.getPackageIdByOrderidPackagetype(reference_id, 2);

				addon_discount = c.getDiscountByOpAreaPack(lcoid, addonid, area_id, smartcard, pack_rate, 2);

				addon_discount = (addon_discount / 30) * pf.getDays();
				if (addon_discount > 0 || addon_discount > 0.00) {
					commission = c.getCommissionByOpAreaPack(lcoid, addonid, area_id, smartcard, 2);
				}

			}
			double bothdiscount = discount_amount + addon_discount;

			//

			// if subscriber ?
			if (commission > 0 || commission > 0.00) {
				lco_amount = commission;
			} else {
				lco_amount = pf.getLcocommission() * pf.getDays();
			}

			if (is_lco_online) {

				lco_amount = (pf.getMsoamount().doubleValue() * pf.getDays());

			} else {

//				lco_amount = lco_amount - discount_amount;
				lco_amount = lco_amount;

			}
			System.out.println("lcoamount;" + lco_amount + "discount_amount:" + discount_amount + "msoamount:"
					+ pf.getMsoamount() + "bothdiscount:" + bothdiscount);

		} else {
			System.out.println("useragent 12345 refund operator ===========");
			// new
			double msoamount = pf.getMsoamount().doubleValue();
			System.out.println("msomaount*********:" + msoamount);
			if (plantype == 1) {

				int opid = c.getoperatorid(smartcard);
				int daysforplan = c.getPlanDays(Integer.parseInt(plan));

				int month = daysforplan / 30;
				double discount = c.getMsoDiscountByOperatorPackageidAndMonth(opid, String.valueOf(baseid), month, 1);
				System.out.println("discount:" + discount);
				discount = discount / daysforplan;
				System.out.println("perday discount :" + discount);
				msoamount = msoamount - discount;

			}
			lco_amount = msoamount * pf.getDays();
			// end new

			// lco_amount = (pf.getMsoamount().doubleValue() * pf.getDays());
			System.out.println("lco amount  deduct  " + lco_amount + "old_balance   -----" + oldBalance
					+ "mso amount get ----" + pf.getMsoamount());

		}
		return lco_amount;
	}

	private void updateRechargeLog(RechargeLog rl, PackageInformation pf, double oldBalance, double lcoAmount,
			String remarks2, int userAgent, boolean is_lco_online, double lco_amount) {

		if (userAgent == 4 || userAgent == 5 || userAgent == 6) {

			rl.setTransactionGroupType(pf.getProducttype() + pt.basetype);// for getting transaction group master id
																			// value
			if (is_lco_online) {
				rl.setTransactionType(pt.msoAmountDebitTransactionType); // MSO amount debit
				rl.setCurrentBalance(oldBalance - lco_amount);
			} else {
				rl.setTransactionType(pt.lcoCommissionCreditTransactionType);// LCO commission credit
				rl.setCurrentBalance(oldBalance + lco_amount);
			}
		} else {
			rl.setTransactionGroupType(pf.getProducttype() + pt.basetype);// for getting transaction group master id
																			// value
			rl.setTransactionType(pt.msoAmountCreditTransactionType);// MSO amount credit
			rl.setCurrentBalance(oldBalance + lco_amount);
		}
		PackageMaster pm = c.getPackageMasterByBase(pf.getPackageid());

		String remarks = pm.getType() == pt.basetype ? "BASE" : (pm.getType() == pt.addontype ? "ADDON" : "ALACARTE");
		rl.setTransactionRemarks2(remarks + " " + remarks2);
		double customer_amount = (pf.getCustomeramount().doubleValue() * pf.getDays());
		rl.setCustomerAmount(customer_amount);
		rl.setLcoAmount(lco_amount);
		rl.setPackageId(pf.getPackageid());
		rl.setDays(pf.getDays());
		rl.setOldBalance(oldBalance);
		rl.setCustomerAmount(customer_amount);
		rl.setMrp(lco_amount);
		rl.setExtra2(String.valueOf(0));// old due amount
		rl.setIp(String.valueOf(0)); // new due amount
		rl.setIsRefundRemarks(String.valueOf(0)); // emi amt

	}

	private void updateOperatorBalance(int lcoId, double lcoAmount, boolean islcoonline) {

		if (islcoonline) {
			Operator op = operatorrepo.getByOperatorid(lcoId);
			op.setBalance(BigDecimal.valueOf(op.getBalance().doubleValue() - lcoAmount));
			operatorrepo.save(op);
//			operatorrepo.debitBalance(lcoId, lcoAmount);
		} else {
			Operator op = operatorrepo.getByOperatorid(lcoId);
			op.setBalance(BigDecimal.valueOf(op.getBalance().doubleValue() + lcoAmount));
			operatorrepo.save(op);
			// operatorrepo.creditBalance(lcoId, lcoAmount);
		}
	}

	public PackageInformation localChannelCalculationExpiry(int service_id, String expirydate, int status) {
		PackageInformation p = new PackageInformation();
		try {
			// Parse and format expiry date

			String cur_date = Dateformat.getcurrentdate_ymd();
			expirydate = expirydate != null ? expirydate.substring(0, 19) : cur_date;
			System.out.println("expirydate:&&&&&&&&&&" + expirydate);

			// Calculate remaining days
//	        int remaining_days = c.getdifferdays(expiryDateTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")), currentDateTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
			int remaining_days = c.getdifferdays(expirydate, cur_date);
			PaymentChannelDTO s = paymentchannelRepository.getPaymentChannelBySeriviceId(service_id);
			System.out.println("payment expirydate:^^^^^^^^^^^" + expirydate);
			if (s == null) {
				throw new IllegalArgumentException("No payment channel found for service ID: " + service_id);
			}

			double lcoPrice = s.getLcoprice().doubleValue();
//			BigDecimal perDayPrice = lcoPrice.divide(BigDecimal.valueOf(30), RoundingMode.HALF_UP);
			double perDayPrice = lcoPrice / 30;
			double walletAmount = 0.00;
			double calcAmt = 0.00;
			double opBalance = s.getBalance();
			double totalAmt = 0.00;
			double fixedAmt = 0.0;
			String newExpiryDate;

			if (status == 1) {
				expirydate = s.getExpirydate();
				totalAmt = opBalance;
				System.out.println("days:");
				System.out.println("days:*******" + totalAmt + "perDayPrice:" + perDayPrice);
				double decimal_amt = 0.00;
				if (perDayPrice != 0.0) {
					decimal_amt = Double.valueOf(df2.format(totalAmt / perDayPrice));
				}
				System.out.println("days:*******");
				int days = (int) decimal_amt;
				System.out.println("days:" + days);
//				int days = (int) (totalAmt / perDayPrice.doubleValue());
				calcAmt = days * perDayPrice;
				fixedAmt = totalAmt - calcAmt;
				walletAmount = fixedAmt;
				String calexpirydate = expirydate.substring(0, 10);
				System.out.println("calexpirydate:" + calexpirydate);
				newExpiryDate = c.updateExpiryDate(calexpirydate, days);
				System.out.println("neexpirydate:" + newExpiryDate);
				newExpiryDate = newExpiryDate + " 23:59:59";
				System.out.println("neexpirydate:" + newExpiryDate);
//	            		c.updateExpiryDate(expiryDateTime.toLocalDate().toString(), days) + " 23:59:59";

			} else {
				calcAmt = remaining_days * perDayPrice;
				walletAmount = opBalance + calcAmt;
//	            newExpiryDate = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
				newExpiryDate = Dateformat.getcurrentdates();
			}
			System.out.println("newexpirydate:" + newExpiryDate);
// Set values to PackageInformation object
			p.setAddon(expirydate);
			p.setExpirydate(newExpiryDate);
			p.setProductname(s.getChannelname());
			p.setPackageid(s.getServiceid());
			p.setCasproductid(s.getChannelid());
			p.setLcocommission(opBalance);
			p.setRate(BigDecimal.valueOf(lcoPrice));
			p.setMsoamount(BigDecimal.valueOf(totalAmt));
			p.setCustomeramount(BigDecimal.valueOf(walletAmount));
			p.setTax(calcAmt);
			p.setProducttype((int) s.getId());
			p.setDays(remaining_days);
			p.setRechargetype(3);
			p.setSublcocommission(fixedAmt);
//	        p.setAlacarte(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
			p.setAlacarte(Dateformat.getcurrentdatetime());
			p.setStatus(status);

		} catch (Exception e) {
			System.out.println("Exception in channelCalculationExpiry:" + e.getMessage());
		}
		return p;
	}

	public String balanceUpdate(int service_id, double paid_amt, int useragent, boolean isboss, String mso_id,
			String pswd, int days, String newexpirydate) {
		String result = "";
		try {

			PaymentChannelDTO pc = paymentchannelRepository.getPaymentChannelBySeriviceId(service_id);
//	            double opold_balance = pc.getBalance();
//	            double pay_amt = paid_amt;
			double total_amt = 0.00;
//	            int days = 0;
			double fixed_amt = 0.0;
			double calc_amt = 0.00;
//			double decimal_amt = 0.00;
//	            String new_expiry_date = "";
//	            String old_expiry_date = "";
//	           
//	            double lco_price = pc.getLcoprice().doubleValue();
//	            double perday_price = lco_price / 30;
			String start_date = Dateformat.getcurrentdates();

			if (isboss) {
				total_amt = paid_amt;
//
//	                decimal_amt = Double.valueOf(df2.format(total_amt / perday_price));
//	                days = (int) decimal_amt;
////	          int days = calculatePerDayPrice(decimal_amt);
				calc_amt = days * pc.getLcoprice().doubleValue() / 30;
				if (calc_amt < total_amt) {
					fixed_amt = Double.valueOf(df2.format(total_amt - calc_amt));

				}
//	                old_expiry_date = pc.getExpirydate().substring(0, 10);
//	                new_expiry_date = c.updateExpiryDate(old_expiry_date, days);
//	                new_expiry_date = new_expiry_date + " 23:59:59";

				result = rc.paymentChannel(service_id, start_date, newexpirydate, mso_id, pswd);
			} else {
				total_amt = pc.getBalance() + paid_amt;
//
				if (total_amt > 0) {
//					decimal_amt = Double.valueOf(df2.format(total_amt / pc.getLcoprice().doubleValue() / 30));
//					days = (int) decimal_amt;
//					int days = calculatePerDayPrice(decimal_amt);
					calc_amt = days * pc.getLcoprice().doubleValue() / 30;

					if (calc_amt < total_amt) {
						fixed_amt = Double.valueOf(df2.format(total_amt - calc_amt));

					}
//	                    old_expiry_date = pc.getExpirydate().substring(0, 10);
//	                    new_expiry_date = c.updateExpiryDate(old_expiry_date, days);
//	                    new_expiry_date = new_expiry_date + " 23:59:59";

					result = rc.paymentChannel(service_id, start_date, newexpirydate, mso_id, pswd);

				} else {
					result = "Success";
				}
//	                
			}

//	            System.out.println("pay_may --" + pay_amt + "total_amt --" + total_amt + "lco_price --" + lco_price + "perday_price --" + perday_price + "decimal_amt --" + decimal_amt + "days--" + days + "calc_amt --" + calc_amt + "fixed amt --" + fixed_amt);

			PackageInformation p = new PackageInformation();
			p.setAddon(pc.getExpirydate()); // old_expiry_date
			p.setExpirydate(newexpirydate);
			p.setProductname(pc.getChannelname());
			p.setPackageid(pc.getServiceid());// service_id
			p.setCasproductid(pc.getLcn());

			p.setLcocommission(Double.valueOf(df2.format(pc.getBalance()))); // lco balance

			p.setRate(pc.getLcoprice()); // channel price for month
			p.setMsoamount(BigDecimal.valueOf(paid_amt)); // pay amunt price
			p.setCustomeramount(BigDecimal.valueOf(fixed_amt)); // lco ne_bal
			p.setTax(Double.valueOf(df2.format(calc_amt))); // calculation accurate amount
			p.setProducttype((int) pc.getId());
			p.setDays(days);
			p.setSublcocommission(fixed_amt);
			p.setAlacarte(start_date);
			if (isboss) {
				p.setRemarks("Credit");
			} else {
				p.setRemarks("Paid");
			}

			if (result.contains("Success")) {

				paymentchannelRepository.updatePaymentChannelDate(start_date, newexpirydate, pc.getId());

				if (isboss) {
					operatorrepo.debitBalance(pc.getOperatorid(), paid_amt);

				} else {
					if (total_amt > 0) {
						operatorrepo.updateCreditBalance(fixed_amt, pc.getOperatorid());

					} else {
						operatorrepo.updateCreditBalance(total_amt, pc.getOperatorid());

					}

				}
				c.insertPaymentChannelRechargeHistory(p, pc.getOperatorid(), useragent);

			}

			System.out.println("result here " + result);

		} catch (Exception e) {
			System.out.println("Exception in package manage payment channelbalance update:" + e.getMessage());
		}
		return result;
	}

	@Transactional
	public void recharge_logDetectFromDistributor(String smartcard, int castype, List<PackageInformation> lco,
			String expiry_date, int useragent, String useragent_remarks, int distributorid, int operatorid,
			String remarks2) {
		try {
			System.out.println("distributor start ---------------------------");

			// Loop through each PackageInformation in the lco list
			for (PackageInformation pf : lco) {
				// Create a new DistributorRechargeLog object for each iteration
				DistributorRechargeLog rl = new DistributorRechargeLog();

				// Set common properties for the DistributorRechargeLog
				rl.setSmartCard(smartcard);
				rl.setOperatorId(operatorid);
				Operator ope=operatorrepo.getOperatorByOperatorId(distributorid);
//				int groupid = Integer.parseInt(operatorrepo.getGroupid(distributorid));
//				System.out.println("groupid" + groupid);
				
				rl.setGroupId(ope.getLcogroupid());
				rl.setCaType(castype);
				rl.setDistributorId(distributorid);
				rl.setExpiryDate(expiry_date);

				// Calculate balance and other values for each package
				double old_balance = c.getOperatorBalance(distributorid);
				System.out.println("old_balance" + old_balance);
				double amount = 0.0;
				double new_balance = 0;
				int days = 0;
				days = pf.getDays();

				// If it is a calendar recharge, set days to 30
				if (pf.isCalendarrecharge()) {
					pf.setDays(30);
				}

				// Calculate commission and amount for the distributor
				double commission = pf.getLcocommission() * pf.getDays();
				int reference_id = c.getPackageMasterByBase(pf.getPackageid()).getReferenceid();
				int new_pack_id = c.getPackageIdByOrderid(reference_id);

				// Check if the distributor commission is already used for this package
				boolean ischecked = distributorcommissionRepository.checkIsUsed(operatorid, distributorid,
						new_pack_id) > 0;
				String opname = c.getoperatorname(operatorid);

				// Calculate the distributor commission if applicable
				if (ischecked) {
					amount = distributorcommissionRepository.getDistributorCommission(operatorid, distributorid,
							new_pack_id);
					amount = amount / 30; // Distribute over 30 days
					amount = amount * pf.getDays(); // Adjust for the number of days in the package
				}

				// Calculate the new balance after adding the distributor commission
				new_balance = old_balance + amount;

				// Log details for debugging
				System.out.println("lco amount deduct " + amount + " old_balance -----" + old_balance
						+ " new balance -----" + new_balance + " mso amount get ----" + pf.getMsoamount());

				// Set the transaction remarks based on product type
				String tremarks = pf.getProducttype() == 1 ? "BASE" : (pf.getProducttype() == 2 ? "ADDON" : "ALACARTE");

				// Calculate MRP, tax, and customer amount
				double mrp = pf.getRate().doubleValue() * pf.getDays();
				double tax = pf.getTax() * pf.getDays();
				double customer_amount = (pf.getCustomeramount().doubleValue() * pf.getDays());

				// Set remarks and other package details
				String remarks = opname + "(" + String.valueOf(operatorid) + ")";
				rl.setTransactionRemarks(tremarks + " " + remarks2);
				rl.setRemarks(remarks + " (" + useragent_remarks + ")");
				rl.setPackageId(pf.getPackageid());
				rl.setDays(days);
				rl.setCustomerAmount(BigDecimal.valueOf(customer_amount));
				rl.setCommission(BigDecimal.valueOf(commission));
				rl.setOldBalance(BigDecimal.valueOf(old_balance));
				rl.setTransactionGroupType((pf.getProducttype() + 1));
				rl.setAmount(BigDecimal.valueOf(amount));
				rl.setCurrentBalance(BigDecimal.valueOf(new_balance));
				rl.setMrp(BigDecimal.valueOf(mrp));
				rl.setIsRefund(false);
				rl.setLogDate(Dateformat.getCurrentDatetime());

				// Get the Box ID for the smartcard allocation (for auditing/logging purposes)
				String boxid = c.getSmartcardAllocationBySmartcard(smartcard).getBoxid();

				// Save the DistributorRechargeLog
				distributorrechargelogRepository.save(rl);

				// If the record was successfully saved, credit the distributor balance
				if (rl != null) {
					Operator op = operatorrepo.getByOperatorid(distributorid);
					op.setBalance(BigDecimal.valueOf(op.getBalance().doubleValue() + amount));
					operatorrepo.save(op);
//					operatorrepo.creditBalance(distributorid, amount);

				}
			}

		} catch (Exception e) {
			System.out.println("Package manage exception in insert distributor recharge log: " + e.getMessage());
		}
	}

//	public void recharge_logDetectFromDistributor(String smartcard, int castype, List<PackageInformation> lco,
//			String expiry_date, int useragent, String useragent_remarks, int distributorid, int operatorid,
//			String remarks2) {
//		try {
//			System.out.println("distributor staart ---------------------------");
//			DistributorRechargeLog rl = new DistributorRechargeLog();
//
//			rl.setSmartCard(smartcard);
//			rl.setOperatorId(operatorid);
//			int groupid = operatorrepo.getGroupid(operatorid);
//
//			rl.setGroupId(groupid);
//			rl.setCaType(castype);
//			rl.setDistributorId(distributorid);
//			rl.setExpiryDate(expiry_date);
//
//			for (PackageInformation pf : lco) {
//				double old_balance = c.getOperatorBalance(operatorid);
//
//				double amount = 0.0;
//				double new_balance = 0;
//				int days = 0;
//				days = pf.getDays();
//				if (pf.isCalendarrecharge()) {
//					pf.setDays(30);
//				}
//
//				double commission = pf.getLcocommission() * pf.getDays();
//				int reference_id = 0;
//				reference_id = c.getPackageMasterByBase(pf.getPackageid()).getReferenceid();
//				int new_pack_id = c.getPackageIdByOrderid(reference_id);
//
//				boolean ischecked = distributorcommissionRepository.checkIsUsed(operatorid, distributorid,
//						new_pack_id) > 0;
//
//				String opname = c.getoperatorname(operatorid);
//
//				if (ischecked) {
//					amount = distributorcommissionRepository.getDistributorCommission(operatorid, distributorid,
//							new_pack_id);
//
//					amount = amount / 30;
//					amount = amount * pf.getDays();
//				}
//
//				new_balance = old_balance + amount;
//				System.out.println("lco amount  deduct  " + amount + "old_balance   -----" + old_balance
//						+ "new balance -----" + new_balance + "mso amount get ----" + pf.getMsoamount());
//				String tremarks = pf.getProducttype() == 1 ? "BASE" : (pf.getProducttype() == 2 ? "ADDON" : "ALACARTE");
//				double mrp = pf.getRate().doubleValue() * pf.getDays();
//				double tax = pf.getTax() * pf.getDays();
//				double customer_amount = (pf.getCustomeramount().doubleValue() * pf.getDays());
//				String remarks = opname + "(" + String.valueOf(operatorid) + ")";
//				// double new_balance = old_balance - lco_amount;
//				rl.setTransactionRemarks(tremarks + " " + remarks2);
//				rl.setRemarks(remarks + " (" + useragent_remarks + ")");
//				rl.setPackageId(pf.getPackageid());
//
//				rl.setDays(days);
//				rl.setCustomerAmount(BigDecimal.valueOf(customer_amount));
//
//				rl.setCommission(BigDecimal.valueOf(commission));
//				rl.setOldBalance(BigDecimal.valueOf(old_balance));
//				rl.setTransactionGroupType((pf.getProducttype() + 1));
//				rl.setAmount(BigDecimal.valueOf(amount));
//
//				rl.setCurrentBalance(BigDecimal.valueOf(new_balance));
//				rl.setMrp(BigDecimal.valueOf(mrp));
//				rl.setIsRefund(false);
//				rl.setLogDate(Dateformat.getCurrentDatetime());
//				String boxid = c.getSmartcardAllocationBySmartcard(smartcard).getBoxid();
//				distributorrechargelogRepository.save(rl);
//				if (rl != null) {
//					operatorrepo.creditBalance(distributorid, amount);
//
//				}
//			}
//
//		} catch (Exception e) {
//			System.out.println("package manage exception in insert distributor recharge log:" + e.getMessage());
//		}
//	}

//	public PackageInformation channelCalculationExpiry(int service_id, String expirydate, int status) {
//		PackageInformation p = new PackageInformation();
//		try {
//			expirydate = expirydate.substring(0, 19);
//
//			String cur_date = Dateformat.getcurrentdate_ymd();
//
//			int remaining_days = c.getdifferdays(expirydate, cur_date);
//
//			PaymentChannelDTO s = paymentchannelRepository.getPaymentChannelBySeriviceId(service_id);
//
//			double day_per_view = s.getLcoprice().doubleValue() / 30;
//
//			String new_expiry_date = "";
//			double walletamount = 0.00;
//			double calc_amt = 0.00;
//			double op_balance = s.getBalance();
//			double lco_price = s.getLcoprice().doubleValue();
//			double perday_price = lco_price / 30;
//			double total_amt = 0.00;
//			double fixed_amt = 0.0;
//			String start_date = "";
//			start_date = Dateformat.getcurrentdates();
//			System.out.println("start date --" + start_date);
//			if (status == 1) {
//				expirydate = s.getExpirydate();
//
//				total_amt = op_balance;
//
//				double decimal_amt = Double.valueOf(df2.format(total_amt / perday_price));
//				int days = (int) decimal_amt;
//				calc_amt = days * perday_price;
//				if (calc_amt < total_amt) {
//					fixed_amt = Double.valueOf(df2.format(total_amt - calc_amt));
//				}
//				walletamount = fixed_amt;
//				String calexpirydate = expirydate.substring(0, 10);
//				System.out.println("11111111111111");
//				// Calculate the new expiry date
//
//				new_expiry_date = c.
//						c.updateExpiryDate(calexpirydate, days);
//				new_expiry_date = new_expiry_date + " 23:59:59";
//
//			} else {
//
//				calc_amt = remaining_days * perday_price;
//
//				walletamount = op_balance + calc_amt;
//				new_expiry_date = Dateformat.getcurrentdates();
//				System.out.println("status is 000000000" + new_expiry_date);
//			}
//			System.out.println("new expiry date --" + new_expiry_date + "status ---" + status);
//			double op_bal = c.getOperatorBalance(s.getOperatorid());
//
//			p.setAddon(expirydate); // old_expiry_date
//			p.setExpirydate(new_expiry_date);
//			p.setProductname(s.getChannelname());
//			p.setPackageid(s.getServiceid());// service_id
//			p.setCasproductid(s.getChannelid());
//			p.setLcocommission(Double.valueOf(df2.format(op_bal))); // lco balance
//			p.setRate(Double.valueOf(df2.format(s.getLcoprice()))); // channel price for month
//			p.setMsoamount(total_amt); // recharge amunt price
//			p.setCustomeramount(walletamount); // lco ne_bal
//			p.setTax(calc_amt);
//			p.setProducttype((int) s.getId());
//			p.setDays(remaining_days);
//			p.setRechargetype(3);
//			p.setSublcocommission(fixed_amt);
//			p.setAlacarte(start_date);
//			p.setStatus(status);
//
//		} catch (Exception e) {
//			System.out.println("Exception in package manage channel_calculation_recharge :" + e.getMessage());
//		}
//		return p;
//	}

//	public void recharge_logrefund_tolco(String smartcard, int castype, List<PackageInformation> lco,
//			String expiry_date, int user_agent, String useragent_remarks, int retailer_id, String remarks2,
//			boolean iscollected) {
//		try {
////	            System.out.println("refund to lco:Enter");
//
//			RechargeLog rl = new RechargeLog();
//
//			int lcoid = subscriberaccountsRepository.getOperatoridBySmartcard(smartcard);
//			int subid = c.getSubId_By_Smartcard(smartcard);
//			rl.setReferenceId(smartcard);
//			rl.setOperatorId(lcoid);
//			int lco_group_id = c.getlcogroupid(lcoid);
//
//			rl.setLcoGroupId(lco_group_id);
//			rl.setCastype(castype);
//			rl.setExtra3(String.valueOf(user_agent));
//			rl.setExpiryDate(expiry_date);
//			rl.setTransactionRemarks1(useragent_remarks);
//			rl.setCollected(iscollected);
//			rl.setRefund(true);
//
//			rl.setExtra1(String.valueOf(retailer_id));
//
//			for (PackageInformation pf : lco) {
//				double old_balance = c.getOperatorBalance(lcoid);
//
//				double lco_amount = 0;
//				double new_balance = 0;
//				double discount_amount = 0.0;
//
//				boolean is_lco_online = c.checkIsOnlineOperator(lcoid);
//
//				if (user_agent == 5 || user_agent == 6 || user_agent == 7) {
//
//					if (pf.getProducttype() == pt.basetype) {
//						int reference_id = c.getPackageMasterByBase(pf.getPackageid()).getReferenceid();
//						// table pakcage_master, field reference_id
//						int baseid = c.getPackageIdByOrderid(reference_id);
//						// Table packages, Field- package_id
//						double pack_rate = c.getPackageMasterByBase(pf.getPackageid()).getLcocommission();
//						// Table Packagemaster - lcocommission
//
//						int area_id = c.getSubscriberMstDetailsbySubId(subid).getAreaid();
//
//						discount_amount = c.getDiscountByOpAreaPack(lcoid, baseid, area_id, smartcard, pack_rate);
//
//						discount_amount = (discount_amount / 30) * pf.getDays();
//
//					}
//
//					// if subscriber ?
//					lco_amount = pf.getLcocommission() * pf.getDays();
//
//					rl.setTransactionGroupType(pf.getProducttype() + 1);
//					if (is_lco_online) {
//						rl.setTransactionType(pt.msoAmountDebitTransactionType); // 2 MSO amount debit
//
//						lco_amount = (pf.getMsoamount() * pf.getDays());
//						new_balance = old_balance - lco_amount;
//					} else {
//						rl.setTransactionType(pt.lcoCommissionCreditTransactionType);// LCO commission credit
//						lco_amount = lco_amount - discount_amount;
//						new_balance = old_balance + lco_amount;
//
//					}
//
//				} else {
//					System.out.println("useragent 12345 refund operator ===========");
//					rl.setTransactionGroupType(pf.getProducttype() + 1);
//					rl.setTransactionType(pt.msoAmountCreditTransactionType);// MSO amount credit
//					lco_amount = (pf.getMsoamount() * pf.getDays());
//					new_balance = old_balance + lco_amount;
//					System.out.println("lco amount  deduct  " + lco_amount + "old_balance   -----" + old_balance
//							+ "new balance -----" + new_balance + "mso amount get ----" + pf.getMsoamount());
//
//				}
//				PackageMaster pm = c.getPackageMasterByBase(pf.getPackageid());
//
//				String remarks = pm.getType() == pt.basetype ? "BASE" : (pm.getType() == 2 ? "ADDON" : "ALACARTE");
//
//				rl.setTransactionRemarks2(remarks + " " + remarks2);
//				double customer_amount = (pf.getCustomeramount() * pf.getDays());
//				rl.setPackageId(pf.getPackageid());
//				rl.setDays(pf.getDays());
//				rl.setOldBalance(old_balance);
//				rl.setCustomerAmount(customer_amount);
//				rl.setLcoAmount(lco_amount);
//				rl.setCurrentBalance(new_balance);
//				rl.setMrp(lco_amount);
//
//				rl.setExtra2(String.valueOf(0));// old due amount
//				rl.setIp(String.valueOf(0)); // new due amount
//				rl.setIsRefundRemarks(String.valueOf(0)); // emi amt
//				System.out.println("lco amount in recharge log ------" + lco_amount);
//				rechargeLogRepository.save(rl);
//				if (rl != null) {
//					if (is_lco_online) {
//						operatorrepo.debitBalance(lcoid, lco_amount);
//
//					} else {
//						operatorrepo.creditBalance(lcoid, lco_amount);
//
//					}
//				}
//			}
//
//		} catch (Exception e) {
//			System.out.println("Exception in recharge log refund to lco:" + e.getMessage());
//		}
//	}
	public void insert_bill_log(String smartcard, int sub_id, int op_id, double due_amount, double paidamount,
			String list, String expiry_date, int status, int useragent, String remarks, String retailer_id,
			String action) {
		try {

			SmartcardBillPayment object = new SmartcardBillPayment();
			double old_balance = subscriberaccountsRepository.getBillBalance(smartcard).doubleValue();// old balance

//	            System.out.println(" due_amount :" + due_amount + " Paid amount :" + paidamount);
			double new_balance = 0;
////	            System.out.println("Ol_balance:" + old_balance);

			new_balance = (old_balance + due_amount) - paidamount;

			System.out.println("old_balance is --" + old_balance + " new balance is " + new_balance + "due_amount  "
					+ due_amount + " paid amount  " + paidamount);

//	            String string = list;//pack_list.stream().map(String::valueOf).collect(Collectors.joining());
//	            System.out.println("productlist :" + string + " due_amount :" + due_amount + " Paid amount :" + paidamount + " New Balance:" + new_balance);
			String pack_name = packagemasterRepository.packagenameList(list);

			object.setPackages(pack_name);
			object.setStatus(status);
			object.setSmartcard(smartcard);
			object.setOldBalance(BigDecimal.valueOf(old_balance));
			object.setOperatorId(op_id);
			object.setSubId(sub_id);
			object.setDueAmount(BigDecimal.valueOf(due_amount));
			object.setPaidAmount(BigDecimal.valueOf(paidamount));
			object.setNewBalance(BigDecimal.valueOf(new_balance));
			object.setExpiryDate(expiry_date);
			object.setLogDate(Dateformat.getCurrentDatetime());
			object.setUseragent(String.valueOf(useragent));
			object.setRemarks(remarks);

//	            System.out.println("ACTICTION: " + action);
			String old_expiry_date = "";
			if (action.contains("RECHARGE ACTIVE")) {
				old_expiry_date = smartcardbillpaymentRepository.getoldexpirydatebysmartcard(smartcard);

				object.setDueDate(old_expiry_date);

			} else {
				old_expiry_date = Dateformat.getcurrentdatetime();

				object.setDueDate(old_expiry_date);
			}

			switch (useragent) {
			case 4:
				object.setUserAgentId(Integer.valueOf(retailer_id));
				break;
			case 5:
				object.setUserAgentId(sub_id);
				break;
			case 2:
			case 3:
				object.setUserAgentId(op_id);
				break;
			default:
				break;
			}

			smartcardbillpaymentRepository.save(object);
			if (object != null) {
				subscriberaccountsRepository.updatebill_balance(smartcard, new_balance);

			}

		} catch (Exception e) {
			System.out.println("Exception in package manage Insert bill log :" + e.getMessage());
		}
	}

	@Transactional
	public void deactivateproductremove_by_Distributor(String smartcard, int castype, List<PackageInformation> lco,
			String expiry_date, int user_agent, String useragent_remarks, int distributorid, int lcoid,
			String remarks) {
		try {
			System.out.println("distributor cancel start --------------");

			// Get the count of recharge logs for the smartcard
			Integer count = rechargeLogRepository.getCountBySmartcard(smartcard);
			count = count != null ? count : 0;
			// Check if any recharge log exists
			if (count != 0) {
				// Loop through each PackageInformation in the lco list
				for (PackageInformation pf : lco) {
					// Create a new DistributorRechargeLog for each package
					DistributorRechargeLog rl = new DistributorRechargeLog();
					rl.setSmartCard(smartcard);
					rl.setOperatorId(lcoid);

					int lco_group_id = c.getlcogroupid(lcoid);
					rl.setGroupId(lco_group_id);
					rl.setCaType(castype);
					rl.setExpiryDate(expiry_date);

					// Set distributor ID as the count from the recharge log
					rl.setDistributorId(count);
					rl.setIsRefund(true);

					// Get old balance of the distributor
					double old_balance = c.getOperatorBalance(distributorid);

					// Fetch the existing recharge log entry for the given package and distributor
					DistributorRechargeLog rl1 = distributorrechargelogRepository
							.getBySmartcardPackIdOpIdDisId(smartcard, lcoid, pf.getPackageid(), distributorid);

					// Calculate values based on the existing recharge log
					rl.setTransactionGroupType(pf.getProducttype() + 1);
					double oldamount = rl1 != null ? rl1.getAmount().doubleValue() : 0.00;
					double olddays = rl1 != null ? rl1.getDays() : 0;
					double daysperamount = oldamount / olddays;

					// Calculate the refund amount
					double lco_amount = 0;
					if (oldamount > 0) {
						lco_amount = (daysperamount * pf.getDays());
					}

					System.out.println("LCO get refund amount ----" + lco_amount);

					// Calculate the new balance after refund
					double new_balance = old_balance - lco_amount;

					// Get the package details for transaction logging
					PackageMaster pm = packagemasterRepository.getById(pf.getPackageid());
					String tremarks = pm.getType() == 1 ? "BASE" : (pm.getType() == 2 ? "ADDON" : "ALACARTE");
					double customer_amount = (pf.getCustomeramount().doubleValue() * pf.getDays());
					String opname = c.getoperatorname(lcoid);
					String remarkss = opname + "(" + String.valueOf(lcoid) + ")";

					// Set the transaction remarks and other details
					rl.setTransactionRemarks(tremarks + " " + remarks);
					rl.setRemarks(remarkss + " (" + useragent_remarks + ")");

					// Get box ID for the smartcard
					String boxid = c.getSubAccountsDetailsBySmartcard(smartcard).getBoxid();
					rl.setBoxId(boxid);

					// Set other package-related details for the recharge log
					rl.setPackageId(pf.getPackageid());
					rl.setDays(pf.getDays());
					rl.setOldBalance(BigDecimal.valueOf(old_balance));
					rl.setCustomerAmount(BigDecimal.valueOf(customer_amount));
					rl.setAmount(BigDecimal.valueOf(lco_amount));
					rl.setCurrentBalance(BigDecimal.valueOf(new_balance));
					rl.setMrp(pf.getCustomeramount());
					rl.setLogDate(Dateformat.getCurrentDatetime());

					// Save the new distributor recharge log
					distributorrechargelogRepository.save(rl);

					// Debit the distributor's balance if the record is successfully saved
					if (rl != null) {
						Operator op = operatorrepo.getByOperatorid(distributorid);
						op.setBalance(BigDecimal.valueOf(op.getBalance().doubleValue() - lco_amount));
						operatorrepo.save(op);
//						operatorrepo.debitBalance(distributorid, lco_amount);

					}
				}
			}

		} catch (Exception e) {
			System.out.println("Exception in package manage deactivateproductremove_by_Distributor :" + e.getMessage());
		}
	}

//	public void deactivateproductremove_by_Distributor(String smartcard, int castype, List<PackageInformation> lco,
//			String expiry_date, int user_agent, String useragent_remarks, int distributorid, int lcoid,
//			String remarks) {
//		try {
//			System.out.println("distributor cancel start --------------");
//			DistributorRechargeLog rl = new DistributorRechargeLog();
//
//			int count = rechargeLogRepository.getCountBySmartcard(smartcard);
//
//			if (count != 0) {
//				rl.setSmartCard(smartcard);
//				rl.setOperatorId(lcoid);
//				int lco_group_id = c.getlcogroupid(lcoid);
//
//				rl.setGroupId(lco_group_id);
//				rl.setCaType(castype);
//				rl.setExpiryDate(expiry_date);
//				distributorid = count;
//				System.out.println("distributorid here --" + distributorid);
//				rl.setDistributorId(distributorid);
//				rl.setIsRefund(true);
//				for (PackageInformation pf : lco) {
//					double old_balance = c.getOperatorBalance(distributorid);
//
//					double lco_amount = 0;
//					double new_balance = 0;
//					DistributorRechargeLog rl1 = distributorrechargelogRepository
//							.getBySmartcardPackIdOpIdDisId(smartcard, lcoid, pf.getPackageid(), distributorid);
//
//					rl.setTransactionGroupType(pf.getProducttype() + 1);
//					double olddays = 0;
//					double oldamount = 0;
//					double daysperamount = 0;
//					oldamount = rl1.getAmount().doubleValue();
//					olddays = rl1.getDays();
//					daysperamount = oldamount / olddays;
//
//					if (oldamount > 0) {
//						lco_amount = (daysperamount * pf.getDays());
//					}
//
//					System.out.println("lco get refund amount ----" + lco_amount);
//
//					System.out.println("oldLCO amount :" + rl1.getAmount() + "old olda days: " + rl1.getDays()
//							+ " NEW mso amount: " + lco.toString());
//					new_balance = old_balance - lco_amount;
//					PackageMaster pm = packagemasterRepository.getById(pf.getPackageid());
//
//					String tremarks = pm.getType() == 1 ? "BASE" : (pm.getType() == 2 ? "ADDON" : "ALACARTE");
//					double customer_amount = (pf.getCustomeramount().doubleValue() * pf.getDays());
//					String opname = c.getoperatorname(lcoid);
//
//					String remarkss = opname + "(" + String.valueOf(lcoid) + ")";
//					rl.setTransactionRemarks(tremarks + " " + remarks);
//					rl.setRemarks(remarkss + " (" + useragent_remarks + ")");
//					String boxid = c.getSubAccountsDetailsBySmartcard(smartcard).getBoxid();
//
//					rl.setBoxId(boxid);
//					rl.setRemarks(remarkss + " (" + useragent_remarks + ")");
//					rl.setPackageId(pf.getPackageid());
//					rl.setDays(pf.getDays());
//					rl.setOldBalance(BigDecimal.valueOf(old_balance));
//					rl.setCustomerAmount(BigDecimal.valueOf(customer_amount));
//					rl.setAmount(BigDecimal.valueOf(lco_amount));
//					rl.setCurrentBalance(BigDecimal.valueOf(new_balance));
//					rl.setMrp(pf.getCustomeramount());
//					rl.setLogDate(Dateformat.getCurrentDatetime());
//					distributorrechargelogRepository.save(rl);
//					if (rl != null) {
//						operatorrepo.debitBalance(distributorid, lco_amount);
//
//					}
//				}
//			}
//
//		} catch (Exception e) {
//			System.out.println("Exception in package manage deactivateproductremove_by_Distributor :" + e.getMessage());
//		}
//	}
	public String expiry_local_channelForBossSMS(int service_id, String expiry_date, int status,
			PackageInformation packinfo, int opid, String mso_id, String pswd) {
		String result = "";
		try {
			System.out.println("alacarte date:" + packinfo.getAlacarte() + "expirydate:" + packinfo.getExpirydate());

			result = rc.paymentChannel(service_id, packinfo.getAlacarte(), packinfo.getExpirydate(), mso_id, pswd);
			boolean res = false;
			boolean isactive = packinfo.getStatus() == 1 ? true : false;
			if (result.contains("Success")) {

				if (paymentchannelRepository.updateExpiryDateBoss(isactive, packinfo.getAlacarte(),
						packinfo.getExpirydate(), packinfo.getProducttype()) > 0) {

					PaymentChannelRechargeHistory pcrh = new PaymentChannelRechargeHistory();
					pcrh.setServiceId(packinfo.getPackageid());
					pcrh.setPaymentChannelId((long) (packinfo.getProducttype()));
					pcrh.setLcoId(opid);
					pcrh.setOldBalance(BigDecimal.valueOf(packinfo.getLcocommission()));
					pcrh.setRechargeAmount(packinfo.getMsoamount());
					pcrh.setNewBalance(packinfo.getCustomeramount());
					pcrh.setRechargeDate(Dateformat.getCurrentDatetime());
					pcrh.setExpiryDate(packinfo.getExpirydate());
					pcrh.setUserAgent(9);
					pcrh.setChannelId(packinfo.getDays());
					pcrh.setTransactionId(String.valueOf(packinfo.getTax()));
					pcrh.setRemarks1(packinfo.getRemarks());
					paymentchannelrechargehisRepository.save(pcrh);
					if (pcrh != null) {
						if (operatorrepo.updateCreditBalance(packinfo.getCustomeramount().doubleValue(), opid) > 0) {
							res = true;
						}
					}

				}
			}
			if (res) {
				result = result;
			} else {
				result = result;
			}
		} catch (Exception e) {
			System.out.println("Exception in packagemanage local channel boxxsms:" + e.getMessage());
		}
		return result;
	}

	@Transactional
	public void recharge_logUser(String smartcard, int castype, List<PackageInformation> lco, String expiry_date,
			int useragent, String useragent_remarks, int user_id, String remarks2, boolean iscollected, int plantype,
			String plan, int retailerid) {
		try {

			System.out.println("user before ---------");
			for (PackageInformation pf : lco) {

				RechargeLog rl = new RechargeLog();
				int lcoid = c.getSubscriberAccount(smartcard).getOpid();
				rl.setReferenceId(smartcard);
				rl.setOperatorId(lcoid);
				int lco_group_id = c.getlcogroupid(lcoid);
				rl.setLcoGroupId(lco_group_id);
				rl.setCastype(castype);
				rl.setExpiryDate(expiry_date);
				rl.setTransactionRemarks1(useragent_remarks);

				rl.setExtra3(String.valueOf(useragent));
				int subid = c.getSubId_By_Smartcard(smartcard);
				SubscriberRechargeLog subOnline = subscriberrechargelogRepository.get_Last_record(smartcard,
						String.valueOf(user_id), is.paymentsuccess);

				rl.setExtra1(String.valueOf(user_id));

				System.out.println("user after ---------");
				double lco_amount = 0;
				double new_balance = 0;
				double discount_amount = 0;
				double lco_commission = pf.getLcocommission() * pf.getDays();
//				double addon_discount = 0;
				System.out.println(
						"dayss " + pf.getDays() + "lco comm" + lco_commission + "mso comm" + pf.getMsoamount());
				SmartcardAllocation sa = c.getSmartcardAllocationBySmartcard(smartcard);

				boolean is_lco_online = c.checkIsOnlineOperator(lcoid);
				PackageMaster pm = c.getPackageMasterByBase(pf.getPackageid());// table package master,field
				// reference id

				int reference_id = pm.getReferenceid();
				double pack_rate = pm.getLcocommission();
//				int area_id = c.getSubscriberMstDetailsbySubId(subid).getAreaid();
//			if (pf.getProducttype() == 1) {
//
//					int baseid = c.getPackageIdByOrderid(reference_id); // Table packages, Field- package_id
//
//					discount_amount = c.getDiscountByOpAreaPack(lcoid, baseid, area_id, smartcard, pack_rate, 1);
//
//					discount_amount = (discount_amount / 30) * pf.getDays();
//				}
//				// new addon discount
//				if (pf.getProducttype() == 2) {
//	
//					int addonid = c.getPackageIdByOrderidPackagetype(reference_id, 2); // Table packages, Field-
//																						// package_id
//
//					addon_discount = c.getDiscountByOpAreaPack(lcoid, addonid, area_id, smartcard, pack_rate, 1);
//
//					addon_discount = (addon_discount / 30) * pf.getDays();
//
//				}
//				double bothdiscount = discount_amount + addon_discount;
				//

				List<Double> discountamounts = commonClass.GET_DISCOUNT_DETAILS(lcoid, smartcard,
						String.valueOf(pf.getPackageid()), 0, plantype, plan, retailerid, useragent, 0);
				double new_discount = discountamounts.get(2);// discount

				discount_amount = (new_discount / 30) * pf.getDays();

				boolean isEmi = c.checkEmiStatus(smartcard);

				double Olddue_amount = 0;
				double New_due_amount = 0;
				double emi_amt = 0;
				String EMIAmt = df3.format(c.getPerDayEMIAmt(smartcard) * pf.getDays());
				emi_amt = Double.valueOf(EMIAmt);
				System.out.println(" emi amount iss" + emi_amt);
				Olddue_amount = c.getDueAmount(smartcard);

				// 55 <=605
				if (emi_amt <= Olddue_amount) {
					New_due_amount = Olddue_amount - emi_amt;
				} else {
					System.out.println("else work");
					New_due_amount = Olddue_amount - Olddue_amount;
					emi_amt = Olddue_amount;
				}

				rl.setTransactionType(3); // mSO amount credit
				double old_balance = 0;

				old_balance = c.getOperatorBalance(lcoid);

				String OplabelEnabled = c.getOperator(lcoid).getLcolabel();
				System.out.println("oplabelenabled:" + OplabelEnabled);

				double customer_amount = (pf.getCustomeramount().doubleValue() * pf.getDays());
				System.out
						.println("lco commission in qr ---" + lco_amount + " customer pay amount  " + customer_amount);
				double submsocommission = pf.getMsoamount().doubleValue() * pf.getDays();
//				int reference_id = 0;

				boolean checkdisunderlco = operatorrepo.checkIsDistributorUnderLco(lcoid) > 0;
				if (checkdisunderlco) {

					int distributorid = operatorrepo.getDistributorId(lcoid);
					reference_id = c.getPackageMasterByBase(pf.getPackageid()).getReferenceid();
					int newpackid = c.getPackageIdByOrderid(reference_id);
					boolean ischecked = distributorcommissionRepository.checkIsUsed(lcoid, distributorid,
							newpackid) > 0;
					double commission = 0.00;
					if (ischecked) {
						commission = distributorcommissionRepository.getDistributorCommission(lcoid, distributorid,
								newpackid);
						commission = commission / 30;
						commission = commission * pf.getDays();
					}

					rl.setIsdistributor(true);
					rl.setBillNo(distributorid);

					if (OplabelEnabled == null || OplabelEnabled.trim().isEmpty()
							|| "NULL".equalsIgnoreCase(OplabelEnabled)) {
						if (discount_amount > 0 || discount_amount < 0) {
							customer_amount = customer_amount - discount_amount;
							lco_amount = customer_amount - (submsocommission + commission);
						} else {
							lco_amount = (pf.getLcocommission() * pf.getDays());
						}
//	                    lco_amount = (pf.getLco_commission() * pf.getDays());
//	                    lco_amount = lco_amount - discount_amount;
						new_balance = old_balance + lco_amount;
					} else {
						new_balance = old_balance - lco_amount;
					}

				} else {
					if (OplabelEnabled == null || OplabelEnabled.trim().isEmpty()
							|| "NULL".equalsIgnoreCase(OplabelEnabled)) {
						if (discount_amount > 0 || discount_amount < 0) {
							customer_amount = customer_amount - discount_amount;
							lco_amount = customer_amount - submsocommission;
						} else {
							lco_amount = (pf.getLcocommission() * pf.getDays());

						}
//	                    lco_amount = (pf.getLco_commission() * pf.getDays());
//	                    lco_amount = lco_amount - discount_amount;
						new_balance = old_balance + lco_amount;
					} else {
						new_balance = old_balance - lco_amount;
					}

				}

				System.out.println("lco commission in qr ---" + lco_amount);

				System.out.println("recharge_logDetectFromlco  : Old bal:" + old_balance + " LCO AMOUNT :L" + lco_amount
						+ " New balance :" + new_balance + "discount :" + discount_amount + "discount_amount:"
						+ discount_amount);
				double mrp = pf.getRate().doubleValue() * pf.getDays();
				double tax = pf.getTax() * pf.getDays();
//				double customer_amount = (pf.getCustomeramount().doubleValue() * pf.getDays());
				String remarks = pf.getProducttype() == 1 ? "BASE" : (pf.getProducttype() == 2 ? "ADDON" : "ALACARTE");
				rl.setTransactionRemarks2(remarks + " " + remarks2);
				rl.setPackageId(pf.getPackageid());
				rl.setDays(pf.getDays());
				rl.setOldBalance(old_balance);
				rl.setSubscriberDiscount(discount_amount);// for subscriber discount

				rl.setCustomerAmount(customer_amount);

				if (isEmi) {
					rl.setLcoCommission(lco_amount - emi_amt);
					rl.setSubmsocommission(submsocommission + emi_amt);
					rl.setLcoAmount(lco_amount - emi_amt);

				} else {
					rl.setLcoCommission(lco_amount);
					rl.setSubmsocommission(submsocommission * pf.getDays());
					rl.setLcoAmount(lco_amount);

				}
				rl.setTransactionGroupType((pf.getProducttype() + 1));
				rl.setCurrentBalance(new_balance);
				rl.setMrp(mrp);
				rl.setTax(tax);
				rl.setRefund(is.false_isactive);
				rl.setCollected(iscollected);
				rl.setTransactionDate(Dateformat.getCurrentDatetime());

				rl.setExtra2(String.valueOf(Olddue_amount));// old due amount
				rl.setIp(String.valueOf(New_due_amount)); // new due amount
				rl.setIsRefundRemarks(String.valueOf(emi_amt)); // emi amt
				rechargeLogRepository.save(rl);

				if (OplabelEnabled == null || OplabelEnabled.trim().isEmpty()
						|| "NULL".equalsIgnoreCase(OplabelEnabled)) {
					Operator op = operatorrepo.getByOperatorid(lcoid);
					op.setBalance(BigDecimal.valueOf(op.getBalance().doubleValue() + lco_amount));
					operatorrepo.save(op);

					if (isEmi) {
						sa.setDueamount(New_due_amount);
						smartcardallocationRepository.save(sa);

					}
				}
			}

		} catch (Exception e) {
			System.out.println("Exception in package manage insert userlog:" + e.getMessage());
		}
	}

	@Transactional
	public void insertSubscriberRechargeLogQR(int castype, String smartcard, String expiryDate,
			List<PackageInformation> lco, String remarks, String casResponse, int user_id, double customerAmount,
			int plantype, String plan, int useragent, int retailerid) {
		try {

			for (PackageInformation p : lco) {

				boolean isSuccess = false;
				SubscriberRechargeLog srl = new SubscriberRechargeLog();
				int subId = c.getSubId_By_Smartcard(smartcard);
				SubscriberRechargeLog subOnline = subscriberrechargelogRepository.get_Last_record(smartcard,
						String.valueOf(user_id), is.paymentsuccess);

				PackageMaster pm = c.getPackageMasterByBase(p.getPackageid());
				SubscriberAccounts sub = c.getSubAccountsDetailsBySmartcard(smartcard);
				double productRate = pm.getRate().doubleValue();
				double tax = pm.getTax();
				double lcoCommission = pm.getLcocommission();
				int days = p.getDays();

				double sumOfLcoCommission = (lcoCommission / 30) * days;
				double sumOfTax = (tax / 30) * days;
				double sumOfMrp = (productRate / 30) * days;
				double sellingPrice = productRate + tax;
				double dayAmountCustomer = sellingPrice / 30;
				double lcoAmount = sellingPrice - lcoCommission;
				double dayAmount = lcoAmount / 30;
				double sumOfLcoAmount = days * dayAmount;
				double discountAmount = 0.0;
				SubscriberMst content = c.getSubscriberMstDetailsbySubId(subId);
//				double addon_discount = 0;
				// Calculate discount if applicable
				int referenceId = pm.getReferenceid();
				double packRate = pm.getLcocommission();
				int areaId = content.getAreaid();
//				if (pm.getType() == 1) {
//
//					int baseId = c.getPackageIdByOrderid(referenceId);
//
//					discountAmount = (c.getDiscountByOpAreaPack(content.getOperatorid(), baseId, areaId, smartcard,
//							packRate, 1) / 30) * days;
//				}
//				// new addon discount
//				if (pm.getType() == 2) {
//					int addonid = c.getPackageIdByOrderidPackagetype(referenceId, 2);
//
//					addon_discount = (c.getDiscountByOpAreaPack(content.getOperatorid(), addonid, areaId, smartcard,
//							packRate, 2) / 30) * days;
//
//				}
//				double bothdiscount = discountAmount + addon_discount;
				//

				List<Double> discountamounts = commonClass.GET_DISCOUNT_DETAILS(content.getOperatorid(), smartcard,
						String.valueOf(p.getPackageid()), 0, plantype, plan, retailerid, useragent, 0);
				double new_discount = discountamounts.get(2);// discount

				discountAmount = (new_discount / 30) * days;

				double customerAmountTotal = (days * dayAmountCustomer) - discountAmount;
				double newBalance = content.getBalance() - customerAmountTotal;

				// Set values to SubscriberRechargeLog
				srl.setSubId(subId);
				srl.setMrp(sumOfMrp);
				srl.setTax(sumOfTax);
				srl.setCasResponse(casResponse);
				double lcocommission = (p.getLcocommission() * days) - discountAmount;
				srl.setStatus(10);
				double lco_account = 0;
				String OplabelEnabled = operatorrepo.findByOperatorids(content.getOperatorid()).getLcolabel();
				if (OplabelEnabled == null) {
					lco_account = (p.getLcocommission() * days) - discountAmount;
				}
				SmartcardAllocation sa = smartcardallocationRepository.findSmartcardAllocationBySmartcard(smartcard);

				srl.setLcoAmount(lco_account);
				srl.setOldBalance(content.getBalance());
				srl.setNewBalance(casResponse.contains("Success") ? newBalance : content.getBalance());
				boolean isEmi = sa.isIsemi();
				double Olddue_amount = sa.getDueamount();
				double emi_amt = 0;
				double New_due_amount = 0;

				// Calculate EMI based on the number of days
				String EMIAmt = df3.format(c.getPerDayEMIAmt(smartcard) * p.getDays());
				emi_amt = Double.valueOf(EMIAmt);
				double msoamount = p.getMsoamount().doubleValue() * days;
				if (emi_amt <= Olddue_amount) {
					New_due_amount = Olddue_amount - emi_amt;
				} else {
					New_due_amount = Olddue_amount - Olddue_amount; // EMI exceeds due amount
					emi_amt = Olddue_amount;
				}
				lco_account = customerAmountTotal - msoamount;
				if (isEmi) {
					srl.setLcoCommission(lco_account - emi_amt);
					srl.setMsoCommission(msoamount + emi_amt);
					srl.setLcoAmount(lco_account - emi_amt);

				} else {
					srl.setLcoCommission(lco_account);
					srl.setMsoCommission(msoamount);
					srl.setLcoAmount(lco_account);

				}

				srl.setExtra1(p.getProducttype() == 1 ? "Package Update"
						: (pm.getType() == 2 ? "Addon Update" : "Alacarte Update"));
				srl.setExtra2(subOnline.getExtra2());
				srl.setProductId(p.getPackageid());
				srl.setProductName(pm.getProductname());
				srl.setProductType(pm.getType());
				srl.setDays(days);
				srl.setExpiryDate(expiryDate); // Assuming you have a method to parse the string to Date
				srl.setTransactionGroupType(pm.getType() == 1 ? 2 : (pm.getType() == 2 ? 3 : 4));
				srl.setRemarks(remarks);
				srl.setBoxId(sub.getBoxid());
				srl.setSmartcard(smartcard);
				srl.setLcoId(content.getOperatorid());
				srl.setCastype(castype);
				srl.setCustomerAmt(customerAmountTotal);
				srl.setTransactionid(subOnline.getExtra1());
				srl.setLogDate(Dateformat.getcurrentdatetime());
				// Save to repository
				subscriberrechargelogRepository.save(srl);
				isSuccess = true;
				// Update subscriber balance if successful
				if (isSuccess && casResponse.contains("Success")) {

					content.setBalance(content.getBalance() - customerAmount);
					subscribermstRepository.save(content);
//					subscribermstRepository.debitBalanceSubscriber(customerAmount, subId);

				}
			}

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
	}

	@Transactional
	public void recharge_logDetectFromOperatortoProductAddCus(String smartcard, int castype,
			SubscriberInfo subscriberinfo, String expiry_date, int user_agent, String useragent_remarks,
			String retailer_id, String remarks2, boolean iscollected, int newPackageId, String comment) {

		try {

			List<PackageInformation> mso = subscriberinfo.getMsoIncomes();
			for (PackageInformation p : mso) {

				PackageMaster pm = packagemasterRepository.getByPackageId(p.getPackageid());
				RechargeLog rl = new RechargeLog();

				int lcoid = c.getoperatorid(smartcard);

				rl.setReferenceId(smartcard);
				rl.setOperatorId(lcoid);
				int lco_group_id = operatorrepo.getLcoGroupIdByOperatorId(lcoid);
				rl.setLcoGroupId(lco_group_id);
				rl.setCastype(castype);
				rl.setExtra3(String.valueOf(user_agent));
				rl.setExpiryDate(expiry_date);
				rl.setTransactionRemarks1(useragent_remarks);
				rl.setCollected(iscollected);
				rl.setRefund(is.false_isactive);
				int subid = c.getSubId_By_Smartcard(smartcard);
				rl.setExtra1(retailer_id);
				boolean isEmi = c.checkEmiStatus(smartcard);

				double Olddue_amount = 0;
				double New_due_amount = 0;
				double emi_amt = 0;

				String EMIAmt = df3.format(c.getPerDayEMIAmt(smartcard) * p.getDays());
				emi_amt = Double.valueOf(EMIAmt);
				Olddue_amount = c.getDueAmount(smartcard);

				if (emi_amt <= Olddue_amount) {
					New_due_amount = Olddue_amount - emi_amt;
				} else {
					New_due_amount = Olddue_amount - Olddue_amount; // 605-605
					emi_amt = Olddue_amount;
				}

//            rl.setTransaction_group_type(castype);
				double old_balance = c.getOperatorBalance(lcoid);

				double lco_amount = 0;
				double new_balance = 0;
				double discount_amount = 0.0;

				System.out.println("useragent 12345 refund operator ===========");
				rl.setTransactionType(0);// no amount credit
				lco_amount = 0;
				new_balance = old_balance + lco_amount;
				System.out.println("lco amount  deduct  " + lco_amount + "old_balance   -----" + old_balance
						+ "new balance -----" + new_balance + "mso amount get ----" + subscriberinfo.getLcoDetectAmt());

				String remarks = "";
				remarks = p.getProducttype() == 1 ? " Package Update"
						: (pm.getType() == 2 ? "Addon Update" : "Alacarte Update");
				rl.setTransactionRemarks2(remarks + " " + remarks2);
//                System.out.println("recharge_logrefund_tolco  : Old bal:" + old_balance + " LCO AMOUNT :L" + lco_amount + " New balance :" + new_balance + "discount :" + discount_amount);
				rl.setTransactionGroupType(p.getProducttype() + 1);
				rl.setPackageId(p.getPackageid());
				rl.setDays(p.getDays());
				rl.setOldBalance(old_balance);
				double customer_amount = (p.getCustomeramount().doubleValue() * p.getDays());
				rl.setCustomerAmount(customer_amount);
				rl.setLcoAmount(lco_amount);
				rl.setCurrentBalance(new_balance);
				rl.setMrp(lco_amount);
				rl.setExtra2(String.valueOf(Olddue_amount));// old due amount
				rl.setIp(String.valueOf(New_due_amount)); // new due amount
				rl.setIsRefundRemarks(String.valueOf(emi_amt)); // emi amt
				rl.setComment(comment);
				rl.setTransactionDate(Dateformat.getcurrentdatetime());
				rl.setCollectionDate(Dateformat.getcurrentdatetime());
				System.out.println("lco amount in recharge log ------" + lco_amount);
				rechargeLogRepository.save(rl);

			}
		} catch (Exception e) {
			System.out.println(
					"Exception in package manage recharge_logDetectFromOperatortoProductAddCus :" + e.getMessage());
		}
	}

	public void recharge_logDetectFromOperatortoProductAdd(String smartcard, int castype, SubscriberInfo subscriberinfo,
			String expiry_date, int user_agent, String useragent_remarks, String retailer_id, String remarks2,
			boolean iscollected, int newPackageId, String comment) {

		try {

			List<PackageInformation> mso = subscriberinfo.getSublcoIncomes();

			for (PackageInformation p : mso) {

				PackageMaster pm = packagemasterRepository.getByPackageId(p.getPackageid());

				RechargeLog rl = new RechargeLog();

				int lcoid = c.getoperatorid(smartcard);

				rl.setReferenceId(smartcard);
				rl.setOperatorId(lcoid);
				int lco_group_id = operatorrepo.getLcoGroupIdByOperatorId(lcoid);

				rl.setLcoGroupId(lco_group_id);
				rl.setCastype(castype);
				rl.setExtra3(String.valueOf(user_agent));
				rl.setExpiryDate(expiry_date);
				rl.setTransactionRemarks1(useragent_remarks);
				rl.setCollected(iscollected);
				rl.setRefund(is.false_isactive);
				int subid = c.getSubId_By_Smartcard(smartcard);
				rl.setExtra1(retailer_id);
				double old_balance = c.getOperatorBalance(lcoid);

				double lco_amount = 0;
				double new_balance = 0;
				double discount_amount = 0.0;

				System.out.println("useragent 12345 refund operator ===========");
				rl.setTransactionType(0);// no amount credit
				lco_amount = 0;
				new_balance = old_balance + lco_amount;
				System.out.println("lco amount  deduct  " + lco_amount + "old_balance   -----" + old_balance
						+ "new balance -----" + new_balance + "mso amount get ----" + subscriberinfo.getLcoDetectAmt());

				String remarks = "";
				remarks = p.getProducttype() == 1 ? " Package Update"
						: (pm.getType() == 2 ? "Addon Update" : "Alacarte Update");
				rl.setTransactionRemarks2(remarks + " " + remarks2);
//	                System.out.println("recharge_logrefund_tolco  : Old bal:" + old_balance + " LCO AMOUNT :L" + lco_amount + " New balance :" + new_balance + "discount :" + discount_amount);
				rl.setTransactionGroupType(p.getProducttype() + 1);
				rl.setPackageId(p.getPackageid());
				rl.setDays(p.getDays());
				rl.setOldBalance(old_balance);
				double customer_amount = (p.getCustomeramount().doubleValue() * p.getDays());
				rl.setCustomerAmount(customer_amount);
				rl.setLcoAmount(lco_amount);
				rl.setCurrentBalance(new_balance);
				rl.setMrp(lco_amount);
				rl.setComment(comment);
				rl.setTransactionDate(Dateformat.getcurrentdatetime());
				rl.setCollectionDate(Dateformat.getCurrentDatetime());
				System.out.println("lco amount in recharge log ------" + lco_amount);
				rechargeLogRepository.save(rl);

			}
		} catch (Exception e) {
			System.out.println(
					"Exception in package manage recharge_logDetectFromOperatortoProductAdd:" + e.getMessage());
		}
	}

	public void recharge_logDetectFromretailerWithAll(int castype, String smartcard, String expiry_date,
			SubscriberInfo subinfo, String remarks, String cas_response, String transaction_remarks, int retailer_id,
			double sublco_rate, int plantype, String plan, int useragent) {

		try {
			boolean s = false;
			double new_balance = 0.0;

			System.out.println("deduct  subLCO---------------------- " + sublco_rate + "subinfosublcoarate:"
					+ subinfo.getSublcoAmount());

			List<PackageInformation> sublco = subinfo.getSublcoIncomes();

			for (PackageInformation p : sublco) {

				RetailerRechargeLog srl = new RetailerRechargeLog();
				System.out.println("calendar base --" + p.isCalendarrecharge());
				int calendarday = p.getDays();
				if (p.isCalendarrecharge()) {
					p.setDays(30);
				}
				int days = p.getDays();
				System.out.println("days:" + days);
				PackageMaster pm = packagemasterRepository.getByPackageId(p.getPackageid());

				double product_rate = pm.getRate().doubleValue();
				double tax = pm.getTax();
				double lco_commision = pm.getLcocommission();

				double sum_of_lco_commision = (lco_commision / 30) * days;
				double sum_of_tax = (pm.getTax() / 30) * days;
				double sum_of_mrp = (pm.getRate().doubleValue() / 30) * days;
				double selling_price = product_rate + tax;

				double lco_amount = selling_price - lco_commision; // going to mso accounts
				double day_amount = lco_amount / 30;
				double sum_of_lco_amount = days * day_amount;
				RetailerMaster rm = retailermasterRepository.getByRetailerId(retailer_id);
				int opid = rm != null ? rm.getOperatorId() : 0;
				double ret_oldbalance = rm != null ? rm.getBalance().doubleValue() : 0;
				double discount_amount = 0;
				int baseid = 0;
				boolean isEmi = c.checkEmiStatus(smartcard);

				double Olddue_amount = 0;
				double New_due_amount = 0;
				double emi_amt = 0;
//				double addon_discount = 0;

				String EMIAmt = df3.format(c.getPerDayEMIAmt(smartcard) * p.getDays());
				emi_amt = Double.valueOf(EMIAmt);
				Olddue_amount = c.getDueAmount(smartcard);

				if (emi_amt <= Olddue_amount) {
					New_due_amount = Olddue_amount - emi_amt;
				} else {
					New_due_amount = Olddue_amount - Olddue_amount; // 605-605
					emi_amt = Olddue_amount;
				}
				System.out.println("old dueamt " + Olddue_amount + " new due amount  " + New_due_amount);
				int reference_id = pm.getReferenceid();
				int sub_id = c.getSubId_By_Smartcard(smartcard);
				double pack_rate = pm.getLcocommission();

				int area_id = subscribermstRepository.getAreaid(sub_id);
				if (pm.getType() == 1) {

					baseid = c.getPackageIdByOrderid(reference_id);
				}
//				if (pm.getType() == 1) {
//
//					baseid = c.getPackageIdByOrderid(reference_id);
//					discount_amount = c.getDiscountByOpAreaPack(opid, baseid, area_id, smartcard, pack_rate, 1);
//
//					discount_amount = (discount_amount / 30) * days;
//					System.out.println("discount_amount:" + discount_amount);
//				}
//				// new addon discount
//				if (pm.getType() == 2) {
//					int addonid = c.getPackageIdByOrderidPackagetype(reference_id, 2);
//					addon_discount = c.getDiscountByOpAreaPack(opid, addonid, area_id, smartcard, pack_rate, 2);
//
//					addon_discount = (addon_discount / 30) * days;
//					System.out.println("addon discount:" + addon_discount);
//
//				}
//				double bothdiscount = discount_amount + addon_discount;
				//

				List<Double> discountamounts = commonClass.GET_DISCOUNT_DETAILS(opid, smartcard,
						String.valueOf(p.getPackageid()), 0, plantype, plan, retailer_id, useragent, 0);
				double new_discount = discountamounts.get(2);// discount

				discount_amount = (new_discount / 30) * days;

				System.out.println("ret_oldbalance-------" + ret_oldbalance + "discount_amount:" + discount_amount);

				double cus_amount = 0.0;

				if (isEmi) {
					cus_amount = (p.getCustomeramount().doubleValue() * days + emi_amt) - discount_amount;

				} else {
					cus_amount = (p.getCustomeramount().doubleValue() * days) - discount_amount;
				}

				double customer_amount = (p.getCustomeramount().doubleValue() * days) - discount_amount;
				int check_sublcorate = rm != null ? rm.getSublcoDiscount() : 0;
				System.out.println("check_sublcorate:" + check_sublcorate);
				System.out.println("cus amount in customer based -----------" + cus_amount);
				if (check_sublcorate == 0) {
					customer_amount = (p.getCustomeramount().doubleValue() * days) - discount_amount;
				} else {
					System.out.println("msoamount:" + p.getMsoamount());
//					customer_amount = (p.getMsoamount().doubleValue() * days) - discount_amount;
					customer_amount = (p.getMsoamount().doubleValue() * days);
				}
				System.out.println("customer_amount*************:" + customer_amount);
				double cus_amt_sublco = 0.0;
				if (isEmi) {
					if (baseid == 0) {
						cus_amt_sublco = customer_amount + emi_amt;
					} else {
						cus_amt_sublco = sublco_rate + emi_amt;
					}
				} else {
					if (baseid == 0) {
						cus_amt_sublco = customer_amount;
					} else {
						cus_amt_sublco = sublco_rate;
					}
				}

				System.out.println("cus amount sublco =======" + cus_amt_sublco);
				if (check_sublcorate == 0) {
					new_balance = (ret_oldbalance - cus_amount);
				} else {
					new_balance = (ret_oldbalance - cus_amt_sublco);
				}
				System.out.println("new_balance--------" + new_balance);
//end ----------

				srl.setRetailerid(retailer_id);
				srl.setMrp(sum_of_mrp);
				srl.setTax(sum_of_tax);
				srl.setCasresponse(cas_response);
				srl.setLcocommission(sum_of_lco_commision);

				if (cas_response.contains("Success")) {
					srl.setStatus(1);
					srl.setOldBalance(ret_oldbalance);
					srl.setNewbalance(new_balance);

				} else {
					srl.setStatus(2);
					srl.setOldBalance(ret_oldbalance);
					srl.setNewbalance(ret_oldbalance);
				}

				srl.setLcoamount(sum_of_lco_amount);

				String t_remarks = "";
				t_remarks = p.getProducttype() == 1 ? " Package Update"
						: (pm.getType() == 2 ? "Addon Update" : "Alacarte Update");
				if (transaction_remarks.length() > 0) {
					srl.setExtra1(transaction_remarks);

				} else {
					srl.setExtra1(t_remarks);
				}
				remarks = remarks + "(" + transaction_remarks + ")";

				srl.setProductid(p.getPackageid());
				srl.setProductname(pm.getProductname());
				srl.setProducttype(pm.getType());
				srl.setDays(calendarday);
				srl.setExpirydate(expiry_date);
				srl.setTransactiongrouptype(pm.getType() + 1);
				srl.setRemarks(remarks);
				String boxid = subscriberaccountsRepository.getBoxidBySmartcard(smartcard);

				srl.setBoxid(boxid);
				srl.setSmartcard(smartcard);
				srl.setLcoid(opid);
				srl.setCastype(castype);
				srl.setTransactiontype(2); // debit
				srl.setTransactionremark(String.valueOf(Olddue_amount + " | " + New_due_amount));
				srl.setExtra2(String.valueOf(emi_amt));

				if (check_sublcorate == 0) {
					srl.setCustomeramt(cus_amount);
				} else {
					srl.setCustomeramt(cus_amt_sublco);
				}
				srl.setLogdate(Dateformat.getCurrentDatetime());

				s = retailerrechargelogRepository.save(srl) != null;
				if (s && cas_response.contains("Success")) {
					rm.setBalance(BigDecimal.valueOf(new_balance));
					retailermasterRepository.save(rm);

					if (isEmi) {
						SmartcardAllocation sl = smartcardallocationRepository.getBySmartcard(smartcard);
						sl.setDueamount(New_due_amount);
						sl.setUpdateddate(Dateformat.getcurrentdatetime());
						smartcardallocationRepository.save(sl);

					}
				}
			}

		} catch (Exception e) {
			System.out.println("Exception in common class recharge_logDetectFromretailerWithAll:" + e.getMessage());
		}
	}

	public void recharge_logrefund_tolcoTOsublco(String smartcard, int castype, List<PackageInformation> lco,
			String expiry_date, int user_agent, String useragent_remarks, int retailer_id, String remarks2,
			boolean iscollected) {
		try {
//            System.out.println("refund to lco:Enter");

			for (PackageInformation pf : lco) {
				RechargeLog rl = new RechargeLog();

				int lcoid = c.getOpertorIdBySmartcard(smartcard);

				rl.setReferenceId(smartcard);
				rl.setOperatorId(lcoid);
				int lco_group_id = operatorrepo.getlcogroupid(lcoid);

				rl.setLcoGroupId(lco_group_id);
				rl.setCastype(castype);
				rl.setExtra3(String.valueOf(user_agent));
				rl.setExpiryDate(expiry_date);
				rl.setTransactionRemarks1(useragent_remarks);
				rl.setCollected(iscollected);
				rl.setRefund(is.true_isactive);
				int subid = c.getSubId_By_Smartcard(smartcard);
				rl.setExtra1("0");

				double old_balance = c.getOperatorBalance(lcoid);
				double lco_amount = 0;
				double new_balance = 0;
				double discount_amount = 0.0;
				double addon_discount = 0;

				boolean is_lco_online = c.checkIsOnlineOperator(lcoid);
				PackageMaster pm = packagemasterRepository.getByPackageId(pf.getPackageid());
				int reference_id = pm != null ? pm.getReferenceid() : 0;// package master referenceid
				double pack_rate = pm != null ? pm.getLcocommission() : 0;// package master table lco commission

				int area_id = subscribermstRepository.getAreaid(subid);
				if (user_agent == 5 || user_agent == 6 || user_agent == 7) {

					if (pf.getProducttype() == 1) {

						Packages pk = packagesRepository.getByOrderid(reference_id);
						int baseid = pk != null ? pk.getPackageid() : 0;// packages field package_id

						discount_amount = c.getDiscountByOpAreaPack(lcoid, baseid, area_id, smartcard, pack_rate, 1);

						discount_amount = (discount_amount / 30) * pf.getDays();

					}
					// new addon discount
					if (pf.getProducttype() == 2) {
						int addonid = c.getPackageIdByOrderidPackagetype(reference_id, 2);

						addon_discount = c.getDiscountByOpAreaPack(lcoid, addonid, area_id, smartcard, pack_rate, 2);

						addon_discount = (addon_discount / 30) * pf.getDays();

					}

					double bothdiscount = discount_amount + addon_discount;
					//

					// if subscriber ?
					lco_amount = pf.getLcocommission() * pf.getDays();

					rl.setTransactionGroupType(pf.getProducttype() + 1);
					if (is_lco_online) {
						rl.setTransactionType(2); // MSO amount debit

//                        System.out.println("LCO onlien regidster Amount debit from LCO WALLET");
						lco_amount = (pf.getMsoamount().doubleValue() * pf.getDays());
//                        lco_amount = lco_amount - discount_amount;
						new_balance = old_balance - lco_amount;
//                        System.out.println(" LCO AMOUNT:" + lco_amount + " Product Name :" + pf.getProduct_name());
					} else {
						rl.setTransactionType(5);// LCO commission credit
//                        System.out.println("LCO Not register for Refund to LCo WALLTER");
						lco_amount = lco_amount - bothdiscount;
						new_balance = old_balance + lco_amount;

					}

				} else {
					System.out.println("useragent 12345 refund operator ===========");
					rl.setTransactionGroupType(pf.getProducttype() + 1);
					rl.setTransactionType(3);// MSO amount credit
					lco_amount = (pf.getMsoamount().doubleValue() * pf.getDays());
					new_balance = old_balance - lco_amount;
					System.out.println("lco amount  deduct  " + lco_amount + "old_balance   -----" + old_balance
							+ "new balance -----" + new_balance + "mso amount get ----" + pf.getMsoamount());

				}
				pm = packagemasterRepository.getByPackageId(pf.getPackageid());

				String remarks = pm.getType() == 1 ? "BASE" : (pm.getType() == 2 ? "ADDON" : "ALACARTE");

				rl.setTransactionRemarks2(remarks + " " + remarks2);
				double customer_amount = (pf.getCustomeramount().doubleValue() * pf.getDays());
				rl.setPackageId(pf.getPackageid());
				rl.setDays(pf.getDays());
				rl.setOldBalance(old_balance);
				rl.setCustomerAmount(customer_amount);
				rl.setLcoAmount(lco_amount);
				rl.setCurrentBalance(new_balance);
				rl.setMrp(lco_amount);
				System.out.println("lco amount in recharge log ------" + lco_amount);
				if (rechargeLogRepository.save(rl) != null) {

					Operator op = operatorrepo.getByOperatorid(lcoid);
					op.setBalance(BigDecimal.valueOf(op.getBalance().doubleValue() - lco_amount));
					operatorrepo.save(op);

				}
			}

		} catch (Exception e) {
			System.out.println("Exception in package manage recharge_logrefund_tolcoTOsublco:" + e.getMessage());
		}
	}

	public void insert_subscriber_recharge_log_package_refund(int castype, String smartcard, String expiry_date,
			List<PackageInformation> lco, String remarks, String cas_response) {

		try {

			for (PackageInformation p : lco) {

				SubscriberRechargeLog srl = new SubscriberRechargeLog();
				int days = p.getDays();
				PackageMaster pm = packagemasterRepository.getByPackageId(p.getPackageid());

				double product_rate = pm.getRate().doubleValue();
				double tax = pm.getTax();

				double lco_commision = pm.getLcocommission();
				double sum_of_lco_commision = (lco_commision / 30) * days;
				double sum_of_tax = (pm.getTax() / 30) * days;
				double sum_of_mrp = (pm.getRate().doubleValue() / 30) * days;
				double selling_price = product_rate + tax;

				double day_amount_customer = selling_price / 30;

				double lco_amount = selling_price - lco_commision; // going to mso accounts
				double day_amount = lco_amount / 30;
				double sum_of_lco_amount = days * day_amount; //
				int sub_id = c.getSubId_By_Smartcard(smartcard);
				double discount_amount = 0.0;
				double addon_discount = 0.0;
				SubscriberMst content = c.getSubscriberMstDetailsbySubId(sub_id);
				int reference_id = pm != null ? pm.getReferenceid() : 0;// package master referenceid
				double pack_rate = pm != null ? pm.getLcocommission() : 0;// package field package rate
				int area_id = subscribermstRepository.getAreaid(sub_id);
				if (pm.getType() == 1) {

					Packages pk = packagesRepository.getByOrderid(reference_id);
					int baseid = pk != null ? pk.getPackageid() : 0;// packages field package_id

					discount_amount = c.getDiscountByOpAreaPack(content.getOperatorid(), baseid, area_id, smartcard,
							pack_rate, 1);

					discount_amount = (discount_amount / 30) * days;

				}
				// new addon discount
				if (pm.getType() == 2) {

					int addonid = c.getPackageIdByOrderidPackagetype(reference_id, 2);

					addon_discount = c.getDiscountByOpAreaPack(content.getOperatorid(), addonid, area_id, smartcard,
							pack_rate, 2);

					addon_discount = (addon_discount / 30) * days;

				}
				double bothdiscount = discount_amount + addon_discount;
				System.out.println("addon_discount:" + addon_discount + "bothdiscount:" + bothdiscount);
				//

				double customer_amount = (days * day_amount_customer) - bothdiscount;
				double new_balance = (content.getBalance() + customer_amount);
				srl.setSubId(sub_id);
				srl.setMrp(sum_of_mrp);
				srl.setTax(sum_of_tax);
				srl.setCasResponse(cas_response);
				srl.setLcoCommission(sum_of_lco_commision);

				if (cas_response.contains("Success")) {
					srl.setStatus(1);
					srl.setOldBalance(content.getBalance());
					srl.setNewBalance(new_balance);

				} else {
					srl.setStatus(2);
					srl.setOldBalance(content.getBalance());
					srl.setNewBalance(content.getBalance());
				}

				srl.setLcoAmount(sum_of_lco_amount);
				String t_remarks = "Removed ";
				t_remarks += p.getProducttype() == 1 ? " Package " : (pm.getType() == 2 ? "Addon " : "Alacarte ");
				srl.setExtra1(t_remarks);
				srl.setProductId(p.getPackageid());
				srl.setProductName(pm.getProductname());
				srl.setProductType(pm.getType());
				srl.setDays(days);
				srl.setExpiryDate(expiry_date);
				srl.setTransactionGroupType(5);
				srl.setRemarks(remarks);
				String boxid = subscriberaccountsRepository.getBoxidBySmartcard(smartcard);
				srl.setBoxId(boxid);
				srl.setSmartcard(smartcard);
				srl.setLcoId(content.getOperatorid());
				srl.setOldBalance(content.getBalance());
				srl.setCastype(castype);
				srl.setCustomerAmt(customer_amount);
				srl.setLogDate(Dateformat.getcurrentdatetime());
				boolean b = subscriberrechargelogRepository.save(srl) != null;

				if (b && cas_response.contains("Success")) {
					SubscriberMst sub = subscribermstRepository.getSubscriberById(sub_id);
					sub.setBalance(new_balance);
					subscribermstRepository.save(sub);

				}
			}

		} catch (Exception e) {
			System.out.println("Common class : Exception:" + e.getMessage());
		}
	}

	public SubscriberInfo getMsoAmount(String smartcard, List<Integer> addonList, int useragent, int plantype,
			String plan) {
		SubscriberInfo subscriberInfo = new SubscriberInfo();
		try {
			SubscriberAccountsDTO object = c.getSubscriberAccount(smartcard);

			String new_addonlist = c.new_chanlist_productNew(smartcard, addonList);
			new_addonlist = new_addonlist.endsWith(",") ? new_addonlist.substring(0, new_addonlist.length() - 1)
					: new_addonlist;
			List<Integer> newpacklist = Arrays.stream(new_addonlist.split(",")).map(String::trim).map(Integer::parseInt)
					.collect(Collectors.toList());
			boolean checkdistributor = c.checkIsDistributor(object.getOpid());

			int packid = packagemasterRepository.getBasedIdBychannelist(new_addonlist, pt.basetype);

			int new_order_id = packagemasterRepository.getByPackageId(packid).getReferenceid();

			int new_pack_id = packagesRepository.getByOrderid(new_order_id).getPackageid();

			int dayscal = 1;

			if (checkdistributor) {
				boolean checkdisunderlco = operatorrepo.checkIsDistributorUnderLco(object.getOpid()) > 0;

				double commission = 0.00;
				if (checkdisunderlco) {
					int distributorid = operatorrepo.getDistributorId(object.getOpid());

					boolean ischecked = distributorcommissionRepository.checkIsUsed(object.getOpid(), distributorid,
							new_pack_id) > 0;

					if (ischecked) {
						commission = distributorcommissionRepository.getDistributorCommission(object.getOpid(),
								distributorid, new_pack_id);

						commission = commission / 30;
						commission = commission * dayscal;
					}
				}

//	                subscriberInfo.setMsoAmount(Double.parseDouble(df2.format(getTotalMsoAmountByDistributorGroup(String.valueOf(new_addonlist), dayscal, object.getLcogroupid(),plantype,plan,smartcard) + commission)));

				subscriberInfo.setMsoAmount(getTotalMsoAmountByDistributorGroup(String.valueOf(new_addonlist), dayscal,
						object.getLcogroupid(), plantype, plan, smartcard) + commission);
			} else {
				if (object.getLcogroupid() == 1) {
//	                    subscriberInfo.setMsoAmount(Double.parseDouble(df2.format(packagemasterRepository.getPerdayMsoamount(newpacklist) * dayscal)));
					subscriberInfo.setMsoAmount(packagemasterRepository.getPerdayMsoamount(newpacklist) * dayscal);
				} else {
//	                    subscriberInfo.setMsoAmount(Double.parseDouble(df2.format(getTotalMsoAmountByLcoGroup(new_addonlist, dayscal, object.getLcogroupid()))));
					subscriberInfo
							.setMsoAmount(getTotalMsoAmountByLcoGroup(new_addonlist, dayscal, object.getLcogroupid()));
				}
			}

		} catch (Exception e) {
			System.out.println("Exception in package manage getMsoAmount:" + e.getMessage());
		}
		System.out.println("msoamount:" + subscriberInfo.getMsoAmount() + "subinfo:" + subscriberInfo);
		return subscriberInfo;
	}

	public SubscriberInfo getSublcoAmount(String smartcard, List<Integer> addonList, double amount, int retid,
			int useragent, int plantype, String plan, int newviewableDays, MsoMaster ms) {
		SubscriberInfo subscriberInfo = new SubscriberInfo();
		try {
			System.out.println("newviesabledays:" + newviewableDays);
			SubscriberAccountsDTO object = c.getSubscriberAccount(smartcard);
			String new_addonlist = c.new_chanlist_productNew(smartcard, addonList);
			new_addonlist = new_addonlist.endsWith(",") ? new_addonlist.substring(0, new_addonlist.length() - 1)
					: new_addonlist;
			List<Integer> newpacklist = Arrays.stream(new_addonlist.split(",")).map(String::trim).map(Integer::parseInt)
					.collect(Collectors.toList());
			boolean checkdistributor = c.checkIsDistributor(object.getOpid());
			int packid = packagemasterRepository.getBasedIdBychannelist(new_addonlist, pt.basetype);
			int new_order_id = packagemasterRepository.getByPackageId(packid).getReferenceid();
			int new_pack_id = packagesRepository.getByOrderid(new_order_id).getPackageid();
//			double previous_balance = c.getcardbalance(smartcard, useragent);

//			smartcardRecharge oldobject = c.getSmartcardInfo(smartcard, useragent);
//			double newDayPerView = c.getPerDayAmountOfNewProductCustomerPrice(packid, smartcard, useragent);

//			int newviewableDays = (int) Math.round((amount) / newDayPerView);

			int dayscal = 0;
			dayscal = newviewableDays;

			if (plantype == 3 || plantype == 4) {
				if (ms.isCalendarrecharge()) {
					dayscal = 30;

				}
			}
			if (checkdistributor) {
				boolean checkdisunderlco = operatorrepo.checkIsDistributorUnderLco(object.getOpid()) > 0;
				double commission = 0.00;
				if (checkdisunderlco) {
					int distributorid = operatorrepo.getDistributorId(object.getOpid());
					boolean ischecked = distributorcommissionRepository.checkIsUsed(object.getOpid(), distributorid,
							new_pack_id) > 0;
					if (ischecked) {
						commission = distributorcommissionRepository.getDistributorCommission(object.getOpid(),
								distributorid, new_pack_id);
						commission = commission / 30;
						commission = commission * dayscal;
					}
				}
				subscriberInfo.setMsoAmount(getTotalMsoAmountByDistributorGroup(String.valueOf(new_addonlist), dayscal,
						object.getLcogroupid(), plantype, plan, smartcard) + commission);

			} else {
				if (object.getLcogroupid() == 1) {
					subscriberInfo.setMsoAmount(packagemasterRepository.getPerdayMsoamount(newpacklist) * dayscal);
				} else {
					subscriberInfo
							.setMsoAmount(getTotalMsoAmountByLcoGroup(new_addonlist, dayscal, object.getLcogroupid()));
				}
			}

			double new_mrp = packagemasterRepository.getByPackageId(packid).getLcocommission();

			int area_id = subscribermstRepository.getAreaid(object.getSubid());

			double new_discount = c.getDiscountByOpAreaPack(object.getOpid(), new_pack_id, area_id, smartcard, new_mrp,
					1);

			double days_discount = (new_discount / 30) * dayscal;
			System.out.println("new_discount: " + new_discount + " ::: newviewableDays: " + newviewableDays
					+ " ::: days_discount: " + days_discount);
			double cus_amount = ((packagemasterRepository.findSumCustomerAmount(new_addonlist)) * dayscal);
			double sub_payamount = cus_amount - days_discount;
			System.out.println("sub_payamount: " + sub_payamount);
			int check_sublcorate = retailermasterRepository.checkIsSublcoDiscount(retid);

//	                sublco = new package_masterDB().getPerDayAmountBysublco(new_addonlist, newviewableDays, box_obj.getCastype(), retid);

			subscriberInfo.setWithoutBaseAmount(Double
					.valueOf(df2.format((c.getPerdayMsoAmountWithoutBase(new_addonlist, dayscal, check_sublcorate)))));

			subscriberInfo.setSublcoAmount(
					c.getSublcoRate(object.getOpid(), retid, new_pack_id, dayscal, object.getLcogroupid(), packid));
			subscriberInfo.setLcoDetectAmt(c.getsublcorateDedecttoLco(object.getOpid(), retid, new_pack_id, dayscal,
					object.getLcogroupid(), packid));

		} catch (Exception e) {
			System.out.println("Exception in getSublcoAmount:" + e.getMessage());
		}
		return subscriberInfo;
	}

}
