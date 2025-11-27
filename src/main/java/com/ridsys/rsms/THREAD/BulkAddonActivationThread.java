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

public class BulkAddonActivationThread extends Thread {

	private final BulkServiceHistoryRepository bulkservicehistoryRepository;
	private final ProductTypeService pt;
	private final CommonClass c;
	private final CASAPI casapi;

	Thread t;
	String name;
	List<String> smartcardlist;
//	    int addon_package_id;
//	    List<Integer> addonlist = new ArrayList<>();
	private int userAgent;
	private int retailerid;
	private boolean iscollected;
	private int type;
	private String ip;
	private double dueamount;
	private double paidamount;
	private String remarks;
	private String comments;
	private int billtype;
	
	

	public BulkAddonActivationThread(String thread, List<String> smartcardlist, int userAgent, int retailerid,
			boolean iscollected, int type, String ip,BulkServiceHistoryRepository bulkservicehistoryRepository,ProductTypeService pt,CommonClass c,CASAPI casapi,
			double dueamount,double paidamount,String comments,String remarks,int billtype) {
		this.name = thread;
//        System.out.println("111111111111");
//		t = new Thread(this, name);
		this.smartcardlist = new ArrayList<>(smartcardlist);

//        this.addon_package_id = addon_package_id;
		this.retailerid = retailerid;
		this.userAgent = userAgent;
		this.iscollected = iscollected;
		this.type = type;
		this.ip = ip;
		this.bulkservicehistoryRepository=bulkservicehistoryRepository;
		this.pt=pt;
		this.c=c;
		this.casapi=casapi;
		this.dueamount=dueamount;
		this.paidamount=paidamount;
		this.remarks=remarks;
		this.comments=comments;
		this.billtype=billtype;

//        addonlist.add(addon_package_id);

//		t.start();
	}

	@Override
	public void run() {
		try {

			System.out.println("smartcardlist: " + smartcardlist.size());
			Thread.sleep(250);

			for (String smartcard : smartcardlist) {
				String result = "";
				System.out.println("smartcard");
				BulkServiceHistory bsobj = bulkservicehistoryRepository
						.getBulkServiceHistoryBySmartcardAndRemarks(smartcard, "%" + pt.bulkAddonfilterRemarks + "%");
				if (c.getCountBySmartcard(smartcard) == 1) {
					if (c.checkSmartcardExpiryStatus(smartcard)) {

						if (bsobj.getPackageid() != null) {
							if (!bsobj.getPackageid().equals("0")) {
								int days = c.getRemainingCardDays(smartcard);
								double amount = c.getPerdayCustomerAmount(String.valueOf(bsobj.getPackageid())) * days;
								List<Integer> addon_list = Arrays.stream(bsobj.getPackageid().split(","))
										.map(Integer::parseInt).collect(Collectors.toList());

								System.out.println("addon_list  :  " + addon_list);
								result = casapi.product_add_activestatus(smartcard, addon_list, amount, userAgent,
										remarks+pt.bulkAddonActivationRemarks, retailerid, iscollected, ip, type,amount,paidamount,comments,billtype,0,"0");// 0 is plantype, 0 plan
								System.out.println("result  " + result);
							} else {
								result = "ADDON ALREADY EXIST";
							}

						} else {
							result = "ADDON ALREADY EXIST";
						}
					} else {
						result = "SMARTCARD HAVING EXPIRY STATUS";
					}
				} else {
					result = "  SMARTCARD NOT EXIST ";
				}

				int id = bulkservicehistoryRepository.getMaxIdFromBulkServiceHistory(smartcard,
						"%" + pt.bulkAddonfilterRemarks + "%");
				System.out.println("maxid:"+id+"bsobjid:"+bsobj.getId());
				bulkservicehistoryRepository.updateBulkAddonServiceStatus(result, id);

			}
		} catch (Exception e) {
			System.out.println("Exception in bulk addon add Thread:" + e.getMessage());
		}

	}
}
