package com.ridsys.rsms.THREAD;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.ridsys.rsms.DTO.SubscriberInfo;
import com.ridsys.rsms.RCAS.CASAPI;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.models.AmountCalculationByPlan;
import com.ridsys.rsms.models.BulkServiceHistory;
import com.ridsys.rsms.models.PackageMaster;
import com.ridsys.rsms.models.SubscriberAccounts;
import com.ridsys.rsms.models.SubscriberMst;
import com.ridsys.rsms.repository.BulkServiceHistoryRepository;
import com.ridsys.rsms.repository.PackageMasterRepository;
import com.ridsys.rsms.request.SubscriptionActivation;
import com.ridsys.rsms.service.ProductTypeService;
import com.ridsys.rsms.service.Impl.PackageManage;

@Component
@Scope("prototype")
public class BulkActivationTask implements Runnable {
	private final CommonClass c;
	private final BulkServiceHistoryRepository bulkservicehistoryRepository;
	private final PackageMasterRepository packagemasterRepository;
	private final PackageManage packmag;
	private final CASAPI ca;
	private final ProductTypeService pt;

	// Dynamic fields for each task run
	private List<String> smartcardlist;
	private int base_package_id;
	private String plan;
	private int plantype;
	private String role;
	private int type;
	private String remarks;
	private String ip;
	private int retailerid;
	private boolean iscollected;
	private int billtype;

	// Constructor injection
	public BulkActivationTask(CommonClass c, BulkServiceHistoryRepository bulkservicehistoryRepository,
			PackageMasterRepository packagemasterRepository, PackageManage packmag, CASAPI ca, ProductTypeService pt) {
		this.c = c;
		this.bulkservicehistoryRepository = bulkservicehistoryRepository;
		this.packagemasterRepository = packagemasterRepository;
		this.packmag = packmag;
		this.ca = ca;
		this.pt = pt;
	}

	// Setter for dynamic values
	public void init(List<String> smartcardlist, int base_package_id, String plan, int plantype, String role, int type,
			String remarks, String ip, int retailerid, boolean iscollected, int billtype) {
		this.smartcardlist = new ArrayList<>(smartcardlist);
		this.base_package_id = base_package_id;
		this.plan = plan;
		this.plantype = plantype;
		this.role = role;
		this.type = type;
		this.remarks = remarks;
		this.ip = ip;
		this.retailerid = retailerid;
		this.iscollected = iscollected;
		this.billtype = billtype;
	}

//    @Override
//    public void run() {
//        System.out.println("BulkActivationTask started by thread: " + Thread.currentThread().getName());
//        try {
//            Thread.sleep(250);
//            
//
//            List<SubscriptionActivation> sublist = new ArrayList<>();
//            for (String smartcard : smartcardlist) {
//            	System.out.println("Processing card: " + smartcard + " at " + System.currentTimeMillis());
//            	System.out.println("[" + Thread.currentThread().getName() + "] Processing smartcard: " + smartcard);
//                String result;
//                int packid = 0;
//
//                if (c.checkSmartcardStatus(smartcard)) {
//                    SubscriptionActivation sa = new SubscriptionActivation();
//                    SubscriberAccounts sub = c.getSubAccountsDetailsBySmartcard(smartcard);
//                    SubscriberMst s = c.getSubscriberMstDetailsbySubId(sub.getSubid());
//                    int castype = sub != null ? sub.getCastype() : 0;
//
//                    PackageMaster pm = c.getpackagemasterByCastypeTypeOrderId(base_package_id, castype, 1);
//                    packid = pm != null ? pm.getId() : 0;
//
//                    AmountCalculationByPlan amounc = c.getAmountCalculationByPlan(
//                            plantype, String.valueOf(packid), plan, type, "", smartcard);
//
//                    sa.setPackageid(packid);
//                    sa.setSmartcard(smartcard);
//                    sa.setPlantype(plantype);
//                    sa.setPlan(plan);
//                    sa.setRole(role);
//                    sa.setType(type);
//                    sa.setRetailerid(retailerid);
//                    sa.setUseragentremarks(remarks);
//                    sa.setBilltype(billtype);
//                    sa.setDueamt(amounc.getAmount());
//                    sa.setPaidamt(0.0);
//                    sa.setIscollected(iscollected);
//
//                    sublist.add(sa);
//                  
//                    int useragent = c.getUseragentByRole(role);
//                    boolean checkbal;
//
//                    SubscriberInfo subinfo = packmag.firsttimeactivation(smartcard, packid, amounc.getAmount(),
//                            useragent, retailerid, type, amounc.getViewabledays(), amounc.getDayperview(),
//                            ip, remarks, new ArrayList<>(), plantype, plan);
//
//                    if (useragent == pt.userAgent5) {
//                        checkbal = c.checkSubscriberBalanceforUpdation(sub.getSubid(),
//                                packagemasterRepository.getCustomerAmount(String.valueOf(packid)));
//                    } else if (useragent == pt.userAgent4) {
//                        boolean isretailer_wallet = c.checkWalletBalance(retailerid);
//                        checkbal = isretailer_wallet && (
//                                c.CheckSublcoDiscount(retailerid) == 0 ?
//                                        c.checkBalanceRetailer(retailerid, packagemasterRepository.getCustomerAmount(String.valueOf(packid))) :
//                                        c.checkBalanceRetailer(retailerid, subinfo.getSublcoAmount())
//                        );
//                    } else {
//                        checkbal = c.checkOperatorBalanceForUpdation(s.getOperatorid(), subinfo.getMsoAmount());
//                    }
//
//                    result = checkbal ? ca.FirsttimeActivation(sublist, ip) : "Please Recharge";
//                    if (result.contains("success")) {
//                        result = "BOX IS ACTIVATED SUCCESSFULLY";
//                    }
//                } else {
//                    result = "BOX IS ALREADY ACTIVATED";
//                }
//
//                BulkServiceHistory blog = new BulkServiceHistory(smartcard, result, remarks,
//                        Dateformat.getcurrentdatetime(), packid);
//                bulkservicehistoryRepository.save(blog);
//            }
//
//        } catch (Exception e) {
//            System.out.println("Exception in BulkActivationTask: " + e.getMessage());
//            e.printStackTrace();
//        }
//    }

	@Override
	public void run() {
		System.out.println("BulkActivationTask started by thread: " + Thread.currentThread().getName());
		 try {
	            Thread.sleep(250);

	            List<SubscriptionActivation> sublist = new ArrayList<>();

	            for (String smartcard : smartcardlist) {
	                try {
	                    System.out.println("Processing smartcard: " + smartcard);

	                    if (!c.checkSmartcardStatus(smartcard)) {
	                       c.saveResult(smartcard, "BOX IS ALREADY ACTIVATED", remarks, 0);
	                        continue;
	                    }

	                    SubscriberAccounts sub = c.getSubAccountsDetailsBySmartcard(smartcard);
	                   
	                    SubscriberMst s = c.getSubscriberMstDetailsbySubId(sub.getSubid());
	                    int castype = sub.getCastype();
	                    PackageMaster pm = c.getpackagemasterByCastypeTypeOrderId(base_package_id, castype, 1);
	                    int packid = pm.getId();
	                    AmountCalculationByPlan amounc = c.getAmountCalculationByPlan(
	                            plantype, String.valueOf(packid), plan, type, "", smartcard);

	                    int useragent = c.getUseragentByRole(role);
	                    SubscriberInfo subinfo = packmag.firsttimeactivation(
	                            smartcard, packid, amounc.getAmount(), useragent, retailerid, type,
	                            amounc.getViewabledays(), amounc.getDayperview(), ip, remarks, new ArrayList<>(), plantype, plan
	                    );

	                    boolean checkbal = false;
	                    if (useragent == pt.userAgent5) {
	                        checkbal = c.checkSubscriberBalanceforUpdation(
	                                sub.getSubid(), packagemasterRepository.getCustomerAmount(String.valueOf(packid)));
	                    } else if (useragent == pt.userAgent4) {
	                        boolean walletOk = c.checkWalletBalance(retailerid);
	                        checkbal = walletOk && (
	                                c.CheckSublcoDiscount(retailerid) == 0
	                                        ? c.checkBalanceRetailer(retailerid, packagemasterRepository.getCustomerAmount(String.valueOf(packid)))
	                                        : c.checkBalanceRetailer(retailerid, subinfo.getSublcoAmount()));
	                    } else {
	                        checkbal = c.checkOperatorBalanceForUpdation(s.getOperatorid(), subinfo.getMsoAmount());
	                    }

	                    if (checkbal) {
	                        SubscriptionActivation sa = new SubscriptionActivation();
	                        sa.setSmartcard(smartcard);
	                        sa.setPackageid(packid);
	                        sa.setPlantype(plantype);
	                        sa.setPlan(plan);
	                        sa.setRole(role);
	                        sa.setType(type);
	                        sa.setRetailerid(retailerid);
	                        sa.setUseragentremarks(remarks);
	                        sa.setBilltype(billtype);
	                        sa.setDueamt(amounc.getAmount());
	                        sa.setPaidamt(0.0);
	                        sa.setIscollected(iscollected);
	                        sublist.add(sa);
	                    } else {
	                        c.saveResult(smartcard, "Insufficient Balance", remarks, packid);
	                    }

	                } catch (Exception ex) {
	                   c.saveResult(smartcard, "Error: " + ex.getMessage(), remarks, 0);
	                }
	            }

	            // Activate all valid smartcards in batch
	            if (!sublist.isEmpty()) {
	            	Map<String, String>   result = ca.FirsttimeActivation(sublist, ip);
//	                boolean success = result.contains("Success");

	                for (SubscriptionActivation sa : sublist) {
	                	String smartcard=sa.getSmartcard();
	                	String finalResult = result.getOrDefault(smartcard, "UNKNOWN ERROR");
	                	
//	                    String finalResult = success ? "BOX IS ACTIVATED SUCCESSFULLY" : result;
	                    
	                   c.saveResult(sa.getSmartcard(), finalResult, remarks, sa.getPackageid());
	                }
	            }

	        } catch (Exception e) {
	            System.out.println("Exception in BulkActivationTask: " + e.getMessage());
	            e.printStackTrace();
	        }
	    }

//	    private void saveResult(String smartcard, String result, String remarks, int packid) {
//	        BulkServiceHistory log = new BulkServiceHistory(
//	                smartcard, result, remarks,
//	                Dateformat.getcurrentdatetime(), packid
//	        );
//	        bulkservicehistoryRepository.save(log);
//	    }
	

}
