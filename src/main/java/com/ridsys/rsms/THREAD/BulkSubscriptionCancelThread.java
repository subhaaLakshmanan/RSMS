package com.ridsys.rsms.THREAD;

import java.util.ArrayList;
import java.util.List;

import com.ridsys.rsms.DTO.SubscriberInfo;
import com.ridsys.rsms.RCAS.CASAPI;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.models.BulkServiceHistory;
import com.ridsys.rsms.repository.BulkServiceHistoryRepository;
import com.ridsys.rsms.service.ProductTypeService;
import com.ridsys.rsms.service.Impl.PackageManage;

public class BulkSubscriptionCancelThread extends Thread {
	private final BulkServiceHistoryRepository bulkservicehistoryRepository;
	private final ProductTypeService pt;
	private final CASAPI casapi;
	private final CommonClass c;
	private final PackageManage pm;
	private int retailerid;
	private int useragent;
	private String ip;
	private int type;
	private String role;
	private String remarks;
	Thread t;
	String name;
	private String comments;
	List<String> smartcard = new ArrayList<>();

	public BulkSubscriptionCancelThread(String thread, List<String> smartcard, int useragent, int retailerid, int type,
			String ip, BulkServiceHistoryRepository bulkservicehistoryRepository, ProductTypeService pt, CommonClass c,
			CASAPI casapi, PackageManage pm, String role, String remarks,String comments) {

		this.name = thread;
//		t = new Thread(this, name);
		this.smartcard = new ArrayList<>(smartcard);
		this.useragent = useragent;
		this.retailerid = retailerid;
		this.ip = ip;
		this.type = type;
		this.bulkservicehistoryRepository = bulkservicehistoryRepository;
		this.pt = pt;
		this.c = c;
		this.casapi = casapi;
		this.pm = pm;
		this.role = role;
		this.remarks = remarks;
		this.comments=comments;
//		t.start();
	}

	@Override
	public void run() {
		try {
			Thread.sleep(250);
			for (String s : smartcard) {
				String result = "";
				int packageid=0;
				if (c.getCountBySmartcard(s) == 1) {
					if (c.checkSmartcardExpiryStatus(s)) {
						boolean isEmi = c.checkEmiStatus(s);

						SubscriberInfo subinfo = pm.getSubscriberInfo(s, role, retailerid, type, ip, remarks);
						 packageid = c.getSmartcardPackage(s).getPackageid();

						result = casapi.cancelSubscription(s, packageid, subinfo, useragent, remarks, retailerid,
								isEmi,comments,0,"0");//plantype 0 and plan 0
					} else {

						result = "Already Expired";
					}
				} else {
					result = "Smartcard Not Exist";
				}

				System.out.println("result:"+result);
				BulkServiceHistory blog = new BulkServiceHistory();
				blog.setAddingpackageid(String.valueOf(packageid));
				blog.setStatus(result);
				blog.setRemarks(pt.bulkSubscriptionCancelFilterRemarks);
				blog.setSmartcard(s);
				blog.setCreateddate(Dateformat.getcurrentdatetime());
				bulkservicehistoryRepository.save(blog);
				
			}

		} catch (Exception e) {
			System.out.println("Exception in bulksubscription cancel thread:" + e.getMessage());
		}
	}
}
