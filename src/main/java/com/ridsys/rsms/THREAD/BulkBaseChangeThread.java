package com.ridsys.rsms.THREAD;

import java.util.ArrayList;
import java.util.List;

import com.ridsys.rsms.RCAS.CASAPI;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.models.BulkServiceHistory;
import com.ridsys.rsms.models.PackageMaster;
import com.ridsys.rsms.models.SmartcardPackage;
import com.ridsys.rsms.models.SubscriberAccounts;
import com.ridsys.rsms.models.smartcardRecharge;
import com.ridsys.rsms.repository.BulkServiceHistoryRepository;
import com.ridsys.rsms.repository.PackageMasterRepository;
import com.ridsys.rsms.service.ProductTypeService;

import javax.servlet.http.HttpServletRequest;

public class BulkBaseChangeThread extends Thread {

	private final CommonClass c;
	private final ProductTypeService pt;
	private final BulkServiceHistoryRepository bulkservicehistoryRepository;
	private final CASAPI casapi;
	Thread t;
	String name;
	List<String> smartcard = new ArrayList<>();
	int packageId;
	private int useragent;
	private int retailerid;
	private int billtype;
	private String ip;
	private int type;
	private double dueamount;
	private double paidamount;
	private String comments;
	private boolean iscollected;
	private String remarks;

	public BulkBaseChangeThread(String thread, List<String> smartcard, int packageId, int useragent, int retailerid,
			int billtype, String ip, int type, double dueamount, double paidamount,
			BulkServiceHistoryRepository bulkservicehistoryRepository, ProductTypeService pt, CommonClass c,
			CASAPI casapi,String comments,boolean iscollected,String remarks) {
		this.name = thread;
//		t = new Thread(this, name);
		this.smartcard =new ArrayList<>(smartcard);
		this.packageId = packageId;
		this.useragent = useragent;
		this.billtype = billtype;
		this.retailerid = retailerid;
		this.ip = ip;
		this.type = type;
		this.bulkservicehistoryRepository = bulkservicehistoryRepository;
		this.pt = pt;
		this.c = c;
		this.casapi = casapi;
		this.paidamount = paidamount;
		this.dueamount = dueamount;
		this.comments=comments;
		this.iscollected=iscollected;
		this.remarks=remarks;

//		t.start();
	}

	@Override
	public void run() {

		try {
			System.out.println("smartcardlist: " + smartcard.size() + "packageId   " + packageId+"type:"+type);

			Thread.sleep(250);

			for (String smartcard_one : smartcard) {
				System.out.println("smartcard:" + smartcard);
				SubscriberAccounts sub=c.getSubAccountsDetailsBySmartcard(smartcard_one);
				
				PackageMaster pm=c.getpackagemasterByCastypeTypeOrderId(packageId, sub.getCastype(), 1);//1 for base getting packageid
				System.out.println("pacakgeid:"+pm.getId());
				int packageid=pm!=null?pm.getId():0;

				String result = "";
				
				smartcardRecharge smart_info = c.getSmartcardInfo(smartcard_one, useragent);
				if (c.is_not_expired(Dateformat.ymdhmss(smart_info.getNewExpiryDate()))) { // change base for active

					result = casapi.changeBaseNotExpiry(smartcard_one, packageid, useragent,remarks+ pt.bulkBaseChangeRemarks,
							retailerid, paidamount, dueamount, billtype, ip, type,comments,0,"0",iscollected);//plantype 0 and plan 0

				} else {
					result = " BOX IS ALREDY ACTIVATED ";
				}
				SmartcardPackage sp = c.getSmartcardPackage(smartcard_one);
				System.out.println("result:" + result);
				BulkServiceHistory blog = new BulkServiceHistory();
				blog.setStatus(result);
				blog.setPackageid(String.valueOf(packageid));
				blog.setRemarks(pt.bulkBaseChangeFilterRemarks);
				blog.setSmartcard(smartcard_one);
				blog.setExtenddate(sp.getExpirydate());
				blog.setCreateddate(Dateformat.getcurrentdatetime());

				bulkservicehistoryRepository.save(blog);
				System.out.println("bulk base change:");

			}

		} catch (Exception e) {
			System.out.println("Exception in bulk base change thread:" + e.getMessage());
		}
	}

}
