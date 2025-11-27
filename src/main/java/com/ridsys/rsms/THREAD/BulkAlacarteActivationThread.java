package com.ridsys.rsms.THREAD;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import com.ridsys.rsms.RCAS.CASAPI;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.models.BulkServiceHistory;
import com.ridsys.rsms.repository.BulkServiceHistoryRepository;
import com.ridsys.rsms.service.ProductTypeService;

public class BulkAlacarteActivationThread extends Thread {

	Thread t;
	String name;
	List<String> smartcardlist;
//	    int addon_package_id;
//	    List<Integer> addonlist = new ArrayList<>();
	int userAgent;
	int retailerid;
	boolean iscollected;
	int type;
	String ip;
	private final BulkServiceHistoryRepository bulkservicehistoryRepository;
	private final ProductTypeService pt;
	private final CommonClass c;
	private final CASAPI casapi;
	private double dueamount;
	private double paidamount;
	private String remarks;
	private String comments;
	private int billtype;
	

	public BulkAlacarteActivationThread(String thread, List<String> smartcardlist, int userAgent, int retailerid,
			boolean iscollected, int type, String ip, BulkServiceHistoryRepository bulkservicehistoryRepository,
			ProductTypeService pt, CommonClass c, CASAPI casapi,double dueamount,double paidamount,String remarks,String comments,int billtype) {
		this.name = thread;
//      System.out.println("111111111111");
//		t = new Thread(this, name);
		this.smartcardlist = new ArrayList<>(smartcardlist);

//      this.addon_package_id = addon_package_id;
		this.userAgent = userAgent;
		this.retailerid = retailerid;
		this.iscollected = iscollected;
		this.type = type;
		this.ip = ip;
		this.bulkservicehistoryRepository = bulkservicehistoryRepository;
		this.pt = pt;
		this.c = c;
		this.casapi = casapi;
		this.dueamount=dueamount;
		this.paidamount=paidamount;
		this.remarks=remarks;
		this.comments=comments;
		this.billtype=billtype;
//      addonlist.add(addon_package_id);

	}

	@Override
	public void run() {

		try {
			System.out.println("smartcardlist: " + smartcardlist.size());

//			List<BulkServiceHistory> objlist = new ArrayList();
//
//			for (String smartcard : smartcardlist) {
//				objlist.add(bulkservicehistoryRepository.getBulkServiceHistoryBySmartcardAndRemarks(smartcard,
//						"%" + pt.bulkAlacartefilterRemarks + "%"));
//			}

//	            Thread.sleep(250);
			for (String  s : smartcardlist) {
				try {
					String smartcard = s;
					System.out.println("start alacarte bulk*************" + smartcard);
					String result = "";
					BulkServiceHistory bsobj = bulkservicehistoryRepository.getBulkServiceHistoryBySmartcardAndRemarks(
							smartcard, "%" + pt.bulkAlacartefilterRemarks + "%");
					System.out.println("bsobj---------------------" + bsobj);
					if (c.getCountBySmartcard(smartcard) == 1) {
						System.out.println("smartcard: is there");
						if (c.checkSmartcardExpiryStatus(smartcard)) {
							System.out.println("smartcard is not expiry");
							if (bsobj.getPackageid() != null) {

								if (!bsobj.getPackageid().equals("0")) {
									System.out.println("package is present");
									int days = c.getRemainingCardDays(smartcard);
									System.out.println("days---------------------" + days);

									double amount = c.getPerdayCustomerAmount(bsobj.getPackageid()) * days;
									System.out.println("amount---------------------" + amount);

									List<Integer> alacarte_list = Arrays.stream(bsobj.getPackageid().split(","))
											.map(Integer::parseInt).collect(Collectors.toList());
									System.out.println("smartcard is not expiry" + alacarte_list);
									result = casapi.product_add_activestatus(smartcard, alacarte_list, amount,
											userAgent, remarks+ pt.bulkAlacarteActivationRemarks, retailerid, iscollected, ip,
											type,amount,paidamount,comments,billtype,0,"0");// plantype 0 and plan 0
									System.out.println(
											"result******************************************************************: "
													+ result);

								} else {
									result = "ALACARTE ALREADY EXIST";
								}

							} else {
								result = "ALACARTE ALREADY EXIST";
							}

						} else {
							result = "SMARTCARD HAVING EXPIRY STATUS";
						}

					} else {
						result = "SMARTCARD NOT EXIST";
					}

					bulkservicehistoryRepository.updateBulkAddonServiceStatus(result, bsobj.getId());
					System.out.println("result final:" + result);
					System.out.println("result final:" + smartcardlist.size());

				} catch (Exception e) {
					System.out.println("Exception at thread for loop:  " + e.getMessage());
				}
			}

		} catch (Exception e) {
			System.out.println("Exception in bulk alacarte activation thread:" + e.getMessage());
		}
	}
}
