package com.ridsys.rsms.THREAD;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.hibernate.Hibernate;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;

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
import com.ridsys.rsms.service.IsactiveService;
import com.ridsys.rsms.service.ProductTypeService;
import com.ridsys.rsms.service.Impl.PackageManage;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

public class BulkActiveThread extends Thread {

	private final CommonClass c;
	private final BulkServiceHistoryRepository bulkservicehistoryRepository;
	private final PackageMasterRepository packagemasterRepository;
	private final PackageManage packmag;
	private final CASAPI ca;

	Thread t;
	String name;
	List<String> smartcardlist;
	int base_package_id;
	String plan;
	int plantype;
	String role;
	int type;
	String remarks;

	String ip;
	int retailerid;
	ProductTypeService pt;
	private boolean iscollected;
	private int billtype;

	public BulkActiveThread(String thread, List<String> smartcardlist, int base_package_id, String plan, int plantype,
			String role, int type, String remarks, String ip, CommonClass c, CASAPI ca,
			BulkServiceHistoryRepository bulkservicehistoryRepository, int retailerid, ProductTypeService pt,
			PackageMasterRepository packagemasterRepository, PackageManage packmag, HttpSession session,
			EntityManager entityManager,boolean iscollected,int billtype) {
		this.name = thread;
		this.smartcardlist = new ArrayList<>(smartcardlist); // Creating a copy of the list to avoid shared access
		this.base_package_id = base_package_id;
		this.plan = plan;
		this.plantype = plantype;
		this.role = role;
		this.type = type;
		this.ip = ip;
		this.c = c;
		this.ca = ca;
		this.remarks = remarks;
		this.bulkservicehistoryRepository = bulkservicehistoryRepository;
		this.retailerid = retailerid;
		this.pt = pt;
		this.packagemasterRepository = packagemasterRepository;
		this.packmag = packmag;
		this.iscollected=iscollected;
		this.billtype=billtype;
//		t = new Thread(this, name);
//		t.start();
	}

	@Override
	public void run() {
		try {
			Thread.sleep(250); // Initial delay before starting processing
			System.out.println("Thread started: " + name + " at " + new Date());

			List<SubscriptionActivation> sublist = new ArrayList<>();

			for (String smartcard : smartcardlist) {
				String result = "";
				int packid = 0;
				if (c.checkSmartcardStatus(smartcard)) {
					SubscriptionActivation sa = new SubscriptionActivation();
					SubscriberAccounts sub = c.getSubAccountsDetailsBySmartcard(smartcard);
					SubscriberMst s = c.getSubscriberMstDetailsbySubId(sub.getSubid());
					int castype = sub != null ? sub.getCastype() : 0;

					// Get package master by castype and base package ID
					PackageMaster pm = c.getpackagemasterByCastypeTypeOrderId(base_package_id, castype, 1); // 1 for
																											// base
																											// package
					packid = pm != null ? pm.getId() : 0;
					AmountCalculationByPlan amounc = c.getAmountCalculationByPlan(plantype, String.valueOf(packid),
							plan, type, "", smartcard);
					System.out.println("amount****" + amounc.getAmount());
					sa.setPackageid(packid);
					sa.setSmartcard(smartcard);
					sa.setPlantype(plantype);
					sa.setPlan(plan);
					sa.setRole(role);
					sa.setType(type);
					sa.setRetailerid(retailerid);
					sa.setUseragentremarks(remarks);
					sa.setBilltype(billtype);//un paid
					sa.setDueamt(amounc.getAmount());
					sa.setPaidamt(0.0);//bulk no amount paid
					sa.setIscollected(iscollected);
					sublist.add(sa);
					int useragent = c.getUseragentByRole(role);
					boolean checkbal = false;
					boolean isretailer_wallet = false;
					
					List<Integer> packlist = new ArrayList<>();
					
					SubscriberInfo subinfo = packmag.firsttimeactivation(smartcard, packid, amounc.getAmount(),
							useragent, retailerid, type, amounc.getViewabledays(), amounc.getDayperview(), ip, remarks,
							packlist, plantype,plan);
					if (useragent == pt.userAgent5) {
						checkbal = c.checkSubscriberBalanceforUpdation(sub.getSubid(),
								packagemasterRepository.getCustomerAmount(String.valueOf(packid)));
					}
					if (useragent == pt.userAgent4) {
						isretailer_wallet = c.checkWalletBalance(retailerid);

					}
					if (useragent == 4 && isretailer_wallet) {
						if (c.CheckSublcoDiscount(retailerid) == 0) {
							checkbal = c.checkBalanceRetailer(retailerid,
									packagemasterRepository.getCustomerAmount(String.valueOf(packid)));
						} else {
							checkbal = c.checkBalanceRetailer(retailerid, subinfo.getSublcoAmount());
						}
					} else {
						checkbal = c.checkOperatorBalanceForUpdation(s.getOperatorid(), subinfo.getMsoAmount());
					}

					System.out.println("checkbal****" + checkbal);
					// Perform the first time activation
					Map<String, String> resultMap = checkbal ? ca.FirsttimeActivation(sublist, ip) : Collections.singletonMap(smartcard,"Please Recharge");
					String finalResult = resultMap.getOrDefault(smartcard, "UNKNOWN ERROR");
					if (finalResult.contains("Success")) {
						result = "BOX IS ACTIVATED SUCCESSFULLY";
					}

				} else {
					result = "BOX IS ALREADY ACTIVATED";
				}

				// Log result
				System.out.println("Result for bulk activation: " + result);

//                if (result.contains("Success")) {
				BulkServiceHistory blog = new BulkServiceHistory(smartcard, result, remarks,
						Dateformat.getcurrentdatetime(), packid);
				bulkservicehistoryRepository.save(blog);
				sublist.clear(); // Reset the sublist after saving
//                }
			}

		} catch (InterruptedException e) {
			System.out.println("Thread interrupted: " + e.getMessage());
			e.printStackTrace(); // Log the stack trace for better debugging
		} catch (Exception e) {
			System.out.println("Exception in bulk activation thread: " + e.getMessage());
			e.printStackTrace(); // Log the stack trace for better debugging
		}
	}
//	public void run() {
//		try {
//
//			Thread.sleep(50);
//			List<SubscriptionActivation> sublist = new ArrayList<>();
//
//			for (String smartcard : smartcardlist) {
//
//				String result = "";
//				int packid = 0;
//				if (c.checkSmartcardStatus(smartcard)) {
//
//					SubscriptionActivation sa = new SubscriptionActivation();
//
//					// finding package id
//					SubscriberAccounts sub = c.getSubAccountsDetailsBySmartcard(smartcard);
//					int castype = sub != null ? sub.getCastype() : 0;
//					System.out.println("baseid: " + base_package_id);
//					PackageMaster pm = c.getpackagemasterByCastypeTypeOrderId(base_package_id, castype, 1);// 1 for base
//
//					System.out.println("castype bulk activation:" + castype + "packid:" + pm.getId() + "plan:" + plan
//							+ "type:" + type + "plantype:" + plantype);
//
//					packid = pm != null ? pm.getId() : 0;
//					// type
//
//					sa.setPackageid(packid);
//					sa.setSmartcard(smartcard);
//					sa.setPlantype(plantype);
//					sa.setPlan(plan);
//					sa.setRole(role);
//					sa.setType(type);
//					sublist.add(sa);
//
//					result = ca.FirsttimeActivation(sublist, ip);
//
////					result = ca.FirsttimeActivation_6_6(smartcard, base_package_id, amount, 1,"Firsttime Activation @B", "0", 0, 0, days, 0, "0", "NO COMMEMT");
//
//					System.out.println("Activation: " + result);
//					if (result.contains("success")) {
//						result = "BOX IS ACTIVATED SUCCESSFULLY";
//					}
//				} else {
//					result = " BOX IS ALREDY ACTIVATED";
//					System.out.println(smartcard + " BOX IS ALREDY ACTIVATED");
//				}
//				System.out.println("result bulk activation" + result);
//				if (result.contains("Success")) {
//					BulkServiceHistory blog = new BulkServiceHistory(smartcard, result, remarks,
//							Dateformat.getcurrentdatetime(), packid);
//					bulkservicehistoryRepository.save(blog);
//					sublist.clear();
//				}
//			}
//
//		} catch (Exception e) {
//			System.out.println("Exception in bulk activation thread:" + e.getMessage());
//		}
//	}

}
