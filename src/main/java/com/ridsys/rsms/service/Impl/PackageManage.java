package com.ridsys.rsms.service.Impl;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.ridsys.rsms.DTO.PackageInformation;
import com.ridsys.rsms.DTO.SmartcardPackageDTO;
import com.ridsys.rsms.DTO.SmartcardRechargeDTO;
import com.ridsys.rsms.DTO.SubscriberAccountsDTO;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.models.MsoMaster;
import com.ridsys.rsms.models.Operator;
import com.ridsys.rsms.models.PackageMaster;
import com.ridsys.rsms.models.RechargeLog;
import com.ridsys.rsms.models.SmartcardAllocation;
import com.ridsys.rsms.models.SmartcardPackage;
import com.ridsys.rsms.models.SubscriberPvrInfo;
import com.ridsys.rsms.models.smartcardRecharge;
import com.ridsys.rsms.repository.MsoMasterRepository;
import com.ridsys.rsms.repository.OperatorRepository;
import com.ridsys.rsms.repository.PackageMasterRepository;
import com.ridsys.rsms.repository.PackagesRepository;
import com.ridsys.rsms.repository.RechargeLogRepository;
import com.ridsys.rsms.repository.RoleRepository;
import com.ridsys.rsms.repository.SmartcardAllocationRepository;
import com.ridsys.rsms.repository.SmartcardPackageRepository;
import com.ridsys.rsms.repository.SmartcardRechargeRepository;
import com.ridsys.rsms.repository.SubscriberAccountsRepository;
import com.ridsys.rsms.repository.SubscriberMstRepository;
import com.ridsys.rsms.repository.SubscriberPVRInforRepository;
import com.ridsys.rsms.repository.UserRepository;
import com.ridsys.rsms.repository.UserRoleRepository;
import com.ridsys.rsms.service.IsactiveService;
import com.ridsys.rsms.service.ProductTypeService;

@Service
public class PackageManage {

	@Autowired
	private SmartcardRechargeRepository smartcardrechargeRepository;
	@Autowired
	private SubscriberAccountsRepository subscriberaccountsRepository;
	@Autowired
	private PackageMasterRepository packagemasterRepository;
	@Autowired
	private SmartcardAllocationRepository smartcardallocationRepository;
	@Autowired
	private Dateformat dateFormatClass;
	@Autowired
	private CommonClass commonClass;
	@Autowired
	private SubscriberMstRepository subscribermstRepository;
	@Autowired
	private PackagesRepository packagesRepository;
	@Autowired
	private SubscriberPVRInforRepository subspvrinforepo;
	@Autowired
	private MsoMasterRepository msomasterrepo;
	@Autowired
	private OperatorRepository operatorrepo;
	@Autowired
	private RechargeLogRepository rechargeLogRepository;
	@Autowired
	private SmartcardPackageRepository smartcardpackageRepository;
	@Autowired
	private ProductTypeService pt;
	@Autowired
	private RoleRepository roleRepository;
	@Autowired
	private IsactiveService iss;

	DecimalFormat df2 = new DecimalFormat("#.##");
	DecimalFormat df3 = new DecimalFormat(".###");

	public com.ridsys.rsms.DTO.SubscriberInfo firsttimeactivation(String smartcard, int newPackageId, double amount,
			int userAgent, int retailer_id) {
		com.ridsys.rsms.DTO.SubscriberInfo subscriberInfo = new com.ridsys.rsms.DTO.SubscriberInfo();

		try {
			smartcardRecharge oldobject = commonClass.getsmartcardinfo(smartcard);
			SubscriberAccountsDTO object = commonClass.getSubscriberAccount(smartcard);
			int remainingDays = commonClass.getRemainingCardDays(smartcard);

			double newDayPerView = packagemasterRepository.findSumCustomerAmount(String.valueOf(newPackageId));
			int viewableDays = (int) Math.round(amount / newDayPerView);
			String expiryDate = Dateformat.getExpiryDateUsingViewableDays(viewableDays - 1);

			List<PackageInformation> mso = calculateMso(userAgent, newPackageId, viewableDays, object, smartcard);
			List<PackageInformation> lco = calculateMso(userAgent, newPackageId, viewableDays, object, smartcard);

//			double subPayAmount = calculateSubPayAmount(amount, viewableDays, newPackageId, object, remainingDays,oldobject,smartcard);

			subscriberInfo = buildSubscriberInfo(userAgent, subscriberInfo, object, remainingDays, newDayPerView,
					amount, expiryDate, mso, lco, smartcard, newPackageId, retailer_id, viewableDays, oldobject);

		} catch (Exception e) {
			System.out.println("Pack_Manage_6_0 EXCEP firsttimeactivation E206 :" + e.getMessage());
		}
		return subscriberInfo;
	}

	private List<PackageInformation> calculateMso(int userAgent, int newPackageId, int viewableDays,
			SubscriberAccountsDTO object, String smartcard) {
		List<PackageInformation> mso = new ArrayList<>();
		List<PackageInformation> lco = new ArrayList<>();
		String newChannelList = String.valueOf(newPackageId);
		try {
			SmartcardAllocation box_obj = smartcardallocationRepository.findSmartcardAllocationBySmartcard(smartcard);

			if (userAgent <= 4) { // for userAgents 0, 1, 2, 3, 4
				mso = getPerDayAmountByLcoGroup(newChannelList, viewableDays, object.getLcogroupid());

			} else if (userAgent == 5 || userAgent == 6 || userAgent == 7) {
				lco = getPerDayAmountByLcoGroup(newChannelList, viewableDays, object.getLcogroupid());

			}
		} catch (Exception e) {
			System.out.println("An error occurred while calculating MSO: " + e.getMessage());
			e.printStackTrace();
		}
		return mso.isEmpty() ? lco : mso;
	}

	// list of pack values
	public List<PackageInformation> getPerDayAmountByLcoGroup(String channellist, int days, int lcoGroupId) {
		List<PackageInformation> content = new ArrayList<>();
		try {
			channellist = channellist.endsWith(",") ? channellist.substring(0, channellist.length() - 1) : channellist;
			String[] items = channellist.split(",");
			Integer[] trimmedArray = new Integer[items.length];
			for (int i = 0; i < items.length; i++) {
				trimmedArray[i] = Integer.parseInt(items[i].trim());
			}
			Set<Integer> set = new HashSet<>();
			Collections.addAll(set, trimmedArray);

			for (int id : set) {
				if (id != 0) {
					int isChecked = packagemasterRepository.checkPackUnderLcoGroup(lcoGroupId, id);
					if (isChecked == 1) {
						content.add(commonClass.getPerDayAmountUnderLcoGroup(id, days, lcoGroupId));
					} else {
						content.add(commonClass.getPerDayAmount(id, days));
					}
				}
			}
		} catch (Exception e) {
			System.out.println("getPerDayAmountByLcoGroup E:" + e.getMessage());
		}
		return content;
	}

	// total amount of mso
	public double getTotalMsoAmountByLcoGroup(String channelList, int days, int lcoGroupId) {
		double amount = 0.0;
		try {
			channelList = channelList.endsWith(",") ? channelList.substring(0, channelList.length() - 1) : channelList;
			String[] items = channelList.split(",");
			for (String s : items) {
				int id = Integer.parseInt(s);
				if (id != 0) {
					int isChecked = packagemasterRepository.checkPackUnderLcoGroup(lcoGroupId, id);
					if (isChecked == 1) {
						amount += packagemasterRepository.getTotalMsoAmountUnderLcoGroup(id, lcoGroupId);
					} else {
						amount += packagemasterRepository.getTotalMsoAmountComm(id);
					}
				}
			}

			amount = amount * days;
		} catch (Exception e) {
			System.out.println("getTotalMsoAmountByLcoGroup: " + e.getMessage());
		}
		return amount;
	}

	private double Getmsoamount(int userAgent, int newPackageId, int viewableDays, SubscriberAccountsDTO object) {
		double msoamount = 0.00;
		String newChannelList = String.valueOf(newPackageId);

		try {
			if (userAgent <= 4) { // for userAgents 0, 1, 2, 3, 4
				msoamount = (Double.valueOf(
						df2.format(getTotalMsoAmountByLcoGroup(newChannelList, viewableDays, object.getLcogroupid())
								* viewableDays)));

			} else if (userAgent == 5 || userAgent == 6 || userAgent == 7) {
				msoamount = (Double.valueOf(
						df2.format(getTotalMsoAmountByLcoGroup(newChannelList, viewableDays, object.getLcogroupid())
								* viewableDays)));

			}
		} catch (Exception e) {
			System.out.println("EXCEPTION IN MSOAMOUNT" + e.getMessage());
		}
		return msoamount;
	}

	private com.ridsys.rsms.DTO.SubscriberInfo buildSubscriberInfo(int userAgent,
			com.ridsys.rsms.DTO.SubscriberInfo subscriberInfo, SubscriberAccountsDTO object, int remainingDays,
			double newDayPerView, double amount, String expiryDate, List<PackageInformation> mso,
			List<PackageInformation> lco, String smartcard, int newPackageId, int retailer_id, int viewableDays,
			smartcardRecharge oldobject) {
		int area_id = subscribermstRepository.findAreaIdById(oldobject.getSubId());
		int new_order_id = packagemasterRepository.findReferenceIdById(newPackageId);
		int new_pack_id = packagesRepository.findPackageIdByOrderid(new_order_id);
		double new_mrp = packagemasterRepository.findLcoCommissionById(newPackageId);
		double new_discount = commonClass.getDiscountByOpAreaPack(object.getOpid(), new_pack_id, area_id, smartcard,
				new_mrp);
		double days_discount = (new_discount / 30) * viewableDays;
		double subpayamount = amount - days_discount;
		subscriberInfo.setCustomerPayAmount(Double.valueOf(df2.format(subpayamount)));
		String currentdatetime = Dateformat.getCurrentDatetime();

		double msoamount = Getmsoamount(userAgent, newPackageId, viewableDays, object);
		subscriberInfo.setMsoAmount(msoamount);
		List<PackageInformation> sublco = new ArrayList<>();
		if (userAgent == 4) {

//             sublco = new package_masterDB().getPerDayAmountBysublco(new_channelist, viewableDays, box_obj.getCastype(), retailer_id);
			subscriberInfo.setSublcoAmount(Double.valueOf(df2.format(commonClass.getSublcoRate(object.getOpid(),
					retailer_id, new_pack_id, viewableDays, object.getLcogroupid(), newPackageId)))); // mso amount
			subscriberInfo
					.setLcoDetectAmt(Double.valueOf(df2.format(commonClass.getsublcorateDedecttoLco(object.getOpid(),
							retailer_id, new_pack_id, viewableDays, object.getLcogroupid(), newPackageId)))); // lco
																												// commission
																												// amount
		}

		subscriberInfo.setTotalAmountRecharge(Double.valueOf(df2.format(amount)));
		subscriberInfo.setLastUpdatedDate(currentdatetime);
		subscriberInfo.setCustomerPayRate(Double.valueOf(df2
				.format(packagemasterRepository.getCustomerPerDayRate(String.valueOf(newPackageId)) * viewableDays)));
		subscriberInfo.setCustomerPayTax(Double.valueOf(
				df2.format(packagemasterRepository.getCustomerPerDayTax(String.valueOf(newPackageId)) * viewableDays)));
		subscriberInfo.setRechargeAmount(amount);
		subscriberInfo.setOpId(object.getOpid());
		subscriberInfo.setIntendTo("cardonly");
		subscriberInfo.setIntendId(smartcard);
		subscriberInfo.setOldRemainingDays(remainingDays);
		SubscriberPvrInfo p = subspvrinforepo.getPVRInfo(smartcard);

		MsoMaster ms = msomasterrepo.getMsoMasterDetails();
		subscriberInfo.setPvr(p.isPvrsupport() ? 1 : 0);
		subscriberInfo.setHdPvr(p.isHdpvrsupport() ? 1 : 0);
		subscriberInfo.setHdStatus(p.isHdsupport() ? 1 : 0);
		subscriberInfo.setSublcoIncomes(sublco);
		subscriberInfo.setOldDayPerView(oldobject.getNewDayPerView());
		subscriberInfo.setOldExpiryDate(oldobject.getNewExpiryDate());
		subscriberInfo.setDays(viewableDays);
		subscriberInfo.setRmn(object.getMobile());
		subscriberInfo.setTollFreeNumber(ms.getTollFree());
		subscriberInfo.setOpContactNumber(object.getLcocontact());
		subscriberInfo.setSubscriberId(object.getSubid());
		subscriberInfo.setSmsCode(ms.getSmsCode());
		subscriberInfo.setBalance(Double.valueOf(df2.format(amount)));
		subscriberInfo.setMonthlyRental(Double.valueOf(df2.format(newDayPerView * 30)));
		subscriberInfo.setDayPerView(newDayPerView);
		subscriberInfo.setLastRechargedAmount(Double.valueOf(df2.format(amount)));
		subscriberInfo.setLastRechargedDate(currentdatetime);
		subscriberInfo.setExpiryDate(expiryDate);
		subscriberInfo.setSuspendFlag(0);
		subscriberInfo.setCasType(object.getCastype());
		subscriberInfo.setNewProductList(String.valueOf(newPackageId));
		subscriberInfo.setNewProductListLog(String.valueOf(newPackageId));

		// Set package info based on LCO_GROUP
		List<PackageInformation> packInfo = getPerDayAmountByLcoGroup(String.valueOf(newPackageId), viewableDays,
				object.getLcogroupid());
		subscriberInfo.setPackageInfo(packInfo);

		subscriberInfo.setRemovePackageInfo(new ArrayList<>());
		subscriberInfo.setLcoIncomes(lco);
		subscriberInfo.setMsoIncomes(mso);
		return subscriberInfo;
	}

	public void rechargeLogRefundToLco(String smartcard, int castype, List<PackageInformation> lco, String expiryDate,
			int userAgent, String useragentRemarks, String retailerId, String remarks2, boolean isCollected) {
		try {

			RechargeLog rl = new RechargeLog();
			SmartcardAllocation sa = smartcardallocationRepository.findSmartcardAllocationBySmartcard(smartcard);
			int lcoId = sa.getOperatorid();

			Operator op = operatorrepo.findByOperatorids(lcoId);
			rl.setReferenceId(smartcard);
			rl.setOperatorId(lcoId);
			int lcoGroupId = op.getLcogroupid();
			rl.setLcoGroupId(lcoGroupId);
			rl.setCastype(castype);
			rl.setExtra3(String.valueOf(userAgent));
			rl.setExpiryDate(expiryDate);
			rl.setTransactionRemarks1(useragentRemarks);
			rl.setCollected(isCollected);
			rl.setRefund(true);
			int subId = sa.getSubid();
			rl.setExtra1(retailerId);
			for (PackageInformation pf : lco) {
				double old_balance = op.getBalance();
				double lco_amount = 0;
				double new_balance = 0;
				double discount_amount = 0.0;
				if (userAgent == 5 || userAgent == 6 || userAgent == 7) {
					if (pf.getProducttype() == 1) {
						int area_id = subscribermstRepository.findAreaIdById(subId);
						int new_order_id = packagemasterRepository.findReferenceIdById(pf.getPackageid());
						int new_pack_id = packagesRepository.findPackageIdByOrderid(new_order_id);
						double new_mrp = packagemasterRepository.findLcoCommissionById(pf.getPackageid());
						double new_discount = commonClass.getDiscountByOpAreaPack(lcoId, new_pack_id, area_id,
								smartcard, new_mrp);
						double days_discount = (new_discount / 30) * pf.getDays();
					}
					// if subscriber ?
					lco_amount = pf.getLcocommission() * pf.getDays();

					rl.setTransactionGroupType(pf.getProducttype() + 1);
					rl.setTransactionType(5);// LCO commission credit
					lco_amount = lco_amount - discount_amount;
					new_balance = old_balance + lco_amount;
				} else {
					rl.setTransactionGroupType(pf.getProducttype() + 1);
					rl.setTransactionType(3);// MSO amount credit
					lco_amount = (pf.getMsoamount() * pf.getDays());
					new_balance = old_balance + lco_amount;
					System.out.println("lco amount  deduct  " + lco_amount + "old_balance   -----" + old_balance
							+ "new balance -----" + new_balance + "mso amount get ----" + pf.getMsoamount());
				}
				PackageMaster pm = packagemasterRepository.findById(pf.getPackageid());
				String remarks = pm.getType() == 1 ? "BASE" : (pm.getType() == 2 ? "ADDON" : "ALACARTE");
				rl.setTransactionRemarks2(remarks + " " + remarks2);
				double customer_amount = (pf.getCustomeramount() * pf.getDays());
				rl.setPackageId(pf.getPackageid());
				rl.setDays(pf.getDays());
				rl.setOldBalance(old_balance);
				rl.setCustomerAmount(customer_amount);
				rl.setLcoAmount(lco_amount);
				rl.setCurrentBalance(new_balance);
				rl.setMrp(lco_amount);
				rl.setExtra2(String.valueOf(0));// old due amount
				rl.setIp(String.valueOf(0)); // new due amount
				System.out.println("lco amount in recharge log ------" + lco_amount);
				if (rechargeLogRepository.save(rl) != null) {
					operatorrepo.CreditBalance(lcoId, lco_amount);
				}
			}
		} catch (Exception e) {
			System.out.println("Exception in rechargeLogRefundToLco: " + e.getMessage());
		}
	}

	public void recharge_logDetectFromlco(String smartcard, int castype, List<PackageInformation> lco,
			String expiryDate, int useragent, String useragentRemarks, String retailerId, String remarks2,
			boolean iscollected, String comment) {
		try {

			RechargeLog rl = new RechargeLog();
			SmartcardAllocation sa = smartcardallocationRepository.findSmartcardAllocationBySmartcard(smartcard);
			int lcoId = sa.getOperatorid();

			Operator op = operatorrepo.findByOperatorids(lcoId);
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
			int subId = sa.getSubid();
			rl.setExtra1(retailerId);
			boolean isEmi = sa.isIsemi();
			for (PackageInformation pf : lco) {
				double old_balance = op.getBalance();
				double lco_amount = 0;
				double new_balance = 0;
				double discount_amount = 0;
				double Olddue_amount = 0;
				double New_due_amount = 0;
				double emi_amt = 0;
				double lco_commission = pf.getLcocommission() * pf.getDays();
				String EMIAmt = df3.format(smartcardallocationRepository.getPerDayEMIAmt(smartcard) * pf.getDays());
				emi_amt = Double.valueOf(EMIAmt);
				System.out.println(" emi amount iss" + emi_amt);
				Olddue_amount = sa.getDueamount();
				// 55 <=605
				if (emi_amt <= Olddue_amount) {
					New_due_amount = Olddue_amount - emi_amt;
				} else {
					System.out.println("else work");
					New_due_amount = Olddue_amount - Olddue_amount;
					emi_amt = Olddue_amount;
				}
				System.out.println(
						"old dueamt " + Olddue_amount + " new due amount  " + New_due_amount + "emi amt " + emi_amt);
				if (pf.getProducttype() == 1) {
					int area_id = subscribermstRepository.findAreaIdById(subId);
					int new_order_id = packagemasterRepository.findReferenceIdById(pf.getPackageid());
					int new_pack_id = packagesRepository.findPackageIdByOrderid(new_order_id);
					double new_mrp = packagemasterRepository.findLcoCommissionById(pf.getPackageid());
					double new_discount = commonClass.getDiscountByOpAreaPack(lcoId, new_pack_id, area_id, smartcard,
							new_mrp);
					double days_discount = (new_discount / 30) * pf.getDays();
				}
				if (useragent == 5 || useragent == 6 || useragent == 7) {
					lco_amount = (pf.getLcocommission() * pf.getDays());
					lco_amount = lco_amount - discount_amount;
					new_balance = old_balance - lco_amount;
					rl.setTransactionType(4);// LCO COmmission credit
				} else {
					rl.setTransactionType(2); // mSO AMOUNT debit
					if (isEmi) {
						lco_amount = (pf.getMsoamount() * pf.getDays()) + emi_amt;
					} else {
						lco_amount = (pf.getMsoamount() * pf.getDays());
					}
					new_balance = old_balance - lco_amount;
					System.out.println("lco amount  deduct  " + lco_amount + "old_balance   -----" + old_balance
							+ "new balance -----" + new_balance + "mso amount get ----" + pf.getMsoamount());
				}
				double mrp = pf.getRate() * pf.getDays();
				double tax = pf.getTax() * pf.getDays();
				double customer_amount = (pf.getCustomeramount() * pf.getDays());
				String remarks = pf.getProducttype() == 1 ? "BASE" : (pf.getProducttype() == 2 ? "ADDON" : "ALACARTE");
				rl.setTransactionRemarks2(remarks + " " + remarks2);
				// double new_balance = old_balance - lco_amount;
				rl.setPackageId(pf.getPackageid());
				rl.setDays(pf.getDays());
				rl.setSubscriberDiscount(discount_amount);// for subscriber discount
				rl.setCustomerAmount(customer_amount);
				rl.setLcoCommission(lco_commission);
				rl.setOldBalance(old_balance);
				rl.setTransactionGroupType((pf.getProducttype() + 1));
				rl.setLcoAmount(lco_amount);
				rl.setCurrentBalance(new_balance);
				rl.setMrp(mrp);
				rl.setTax(tax);
				rl.setComment(comment);
				rl.setExtra2(String.valueOf(Olddue_amount));// old due amount
				rl.setIp(String.valueOf(New_due_amount)); // new due amount
				rl.setIsRefundRemarks(String.valueOf(emi_amt)); // emi amt
				rl.setRefund(false);
				rl.setCollected(iscollected);
				if (rechargeLogRepository.save(rl) != null) {
					if (useragent == 5) {
						operatorrepo.CreditBalance(lcoId, lco_amount);
					} else {
						operatorrepo.DebitBalance(lcoId, lco_amount);
						if (isEmi) {
							smartcardallocationRepository.UpdateEmi(smartcard, New_due_amount);
						}
					}
				}

			}

		} catch (Exception e) {
			System.out.println("Exception in recharge_logDetectFromlco:" + e.getMessage());
		}
	}

	public boolean InsertSmartcardRechargeNew(String smartcard, String role) {
		boolean result = false;
		try {
			 // Initialize the required data
	        smartcardRecharge sr = new smartcardRecharge();
	        int smartcardStatus = subscriberaccountsRepository.getStatusBySmartcard(smartcard);
	        SubscriberAccountsDTO subacc = subscriberaccountsRepository.getCardDetailNewStatus(smartcard);
	        MsoMaster mso = msomasterrepo.getMsoMasterDetails();
	        String currentDate = Dateformat.getCurrentDatetime();

	        SmartcardRechargeDTO newPackInfo = new SmartcardRechargeDTO();
	        double lastRechargeAmount = 0.0;
	        double dailyViewAmount = 0.0;
	        int remainingDays = 0;
	        String expiryDate = currentDate;

	        String newAlacarte = "0";
	        String newAddon = "0";
	        int newBase = 0;

	        String oldAlacarte = "0";
	        String oldAddon = "0";
	        String remarks = pt.smartrechargeRemarks;
	        String lastRechargeDate = currentDate;

	        List<SmartcardPackageDTO> activeProductList = new ArrayList<>();

	        if (smartcardStatus != 0) {
	            subacc = subscriberaccountsRepository.getCardDetailStatus(smartcard);

	            expiryDate = subacc.getExpiryDate();
	            String activeProductListStr = "";

	            activeProductList = smartcardpackageRepository.getActiveProductList_OldRecord(smartcard, subacc.getCastype());

	            for (SmartcardPackageDTO pkg : activeProductList) {
	                activeProductListStr += pkg.getPackageid() + ",";
	            }
	            activeProductListStr = activeProductListStr.endsWith(",")
	                ? activeProductListStr.substring(0, activeProductListStr.length() - 1)
	                : activeProductListStr;

	            newPackInfo = smartcardrechargeRepository.getBaseAddonAlacarte(activeProductListStr);

	            dailyViewAmount = packagemasterRepository.findSumCustomerAmount(activeProductListStr);

	            remainingDays = Dateformat.betweenDates_String(currentDate, expiryDate);
	            remainingDays = Math.max(remainingDays, 0);  // Ensure non-negative days

	            if (commonClass.is_not_expierd(expiryDate)) {
	                newBase = Integer.parseInt(newPackInfo.getBase());
	                newAlacarte = "," + newPackInfo.getAlacarte() + ",";
	                newAddon = "," + newPackInfo.getAddon() + ",";
	            } else {
	                newBase = Integer.parseInt(newPackInfo.getBase());
	                oldAddon = "," + newPackInfo.getAlacarte() + ",";
	                oldAlacarte = "," + newPackInfo.getAddon() + ",";
	            }

	            if (subacc.getStatus() == 2) {
	                newBase = 0;
	            }

	            lastRechargeDate = subacc.getUpdatedDate();
	            remarks = "Existing card first-time insert";
	        }

	        // Calculate the last recharge amount and balance
	        lastRechargeAmount = packagemasterRepository.findSumCustomerAmount(newPackInfo.getBase());
	        double balance = remainingDays * dailyViewAmount;

	        int userAgent = roleRepository.getUseragentByRolename(role);


			sr = new smartcardRecharge(dailyViewAmount, smartcard, subacc.getSubid(), subacc.getOpid(), dailyViewAmount,
					userAgent, remarks, expiryDate, iss.initial_integer_value, subacc.getCastype(), oldAddon,
					oldAlacarte, newBase, newAddon, newAlacarte, iss.initial_double_value, iss.initial_double_value,
					balance, subacc.getMobile(), subacc.getLcocontact(), subacc.getOpname(), mso.getSmsCode(),
					mso.getTollFree(), lastRechargeDate, lastRechargeAmount);

			smartcardrechargeRepository.save(sr);
			result=sr!=null;
			
		} catch (Exception e) {
			System.out.println("Exception in smartcard recharge new:" + e.getMessage());
		}
		return result;
	}

	public smartcardRecharge getSmartcardInfo(String smartcard, String role) {
		//check condition
		if(smartcard==null || smartcard.isEmpty()|| role.isEmpty())
		{
			System.out.println(smartcard+"role:"+role);
			return null;
		}
		smartcardRecharge smartrecharge = new smartcardRecharge();
		try {
			if (checkSmartcard(smartcard)) {
				smartrecharge = smartcardrechargeRepository.getBySmartcardLastRecord(smartcard);
			} else {
				if (InsertSmartcardRechargeNew(smartcard, role)) {
					smartrecharge = smartcardrechargeRepository.getBySmartcardLastRecord(smartcard);
				}
			}

		} catch (Exception e) {
			System.out.println("Exception in get smartcard recharge info :" + e.getMessage());
		}
		return smartrecharge;
	}

	public boolean checkSmartcard(String smartcard) {
		boolean result = false;
		try {
			result = smartcardrechargeRepository.checkIsExistsSmartcard(smartcard);
		} catch (Exception e) {
			System.out.println("Exception in package manage check smartcard exists:" + e.getMessage());
		}
		return result;
	}

}
