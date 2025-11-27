package com.ridsys.rsms.THREAD;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.ridsys.rsms.RCAS.CASAPI;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.models.BulkServiceHistory;
import com.ridsys.rsms.repository.BulkServiceHistoryRepository;
import com.ridsys.rsms.service.ProductTypeService;

public class BulkSubscriptionExtendThread extends Thread {
	private final BulkServiceHistoryRepository bulkservicehistoryRepository;
	private final ProductTypeService pt;
	private final CASAPI casapi;
	private final CommonClass c;
	private boolean iscollected;
	private int retailerid;
	private int useragent;
		private String ip;
	private int type;
	Thread t;
	String name;
	private String comments;
	private double dueamount;
	private double paidamount;
	private int billtype;
	private String remarks;
	List<String> smartcard = new ArrayList<>();
	List<String> extend_date = new ArrayList<>();
	int days;
	private Long userid;
	private String username;

	public BulkSubscriptionExtendThread(String thread, List<String> smartcard, int days, int useragent, int retailerid,
			boolean iscollected, int type, String ip,BulkServiceHistoryRepository bulkservicehistoryRepository,ProductTypeService pt,CommonClass c,CASAPI casapi,String comments,double dueamount,double paidamount,int billtype,String remarks,Long userid,String username) {
		this.name = thread;
//		t = new Thread(this, name);
		this.smartcard = new ArrayList<>(smartcard);
		this.days = days;
		this.useragent = useragent;
		this.retailerid = retailerid;
		this.iscollected = iscollected;
		this.ip = ip;
		this.type = type;
		this.bulkservicehistoryRepository=bulkservicehistoryRepository;
		this.pt=pt;
		this.c=c;
		this.casapi=casapi;
		this.comments=comments;
		this.dueamount=dueamount;
		this.paidamount=paidamount;
		this.billtype=billtype;
		this.remarks=remarks;
		this.userid=userid;
		this.username=username;

//		t.start();
	}

	@Override
	public void run() {
		try {
			Thread.sleep(250);
			for (String smartcard_one : smartcard) {
				BulkServiceHistory bsobj = bulkservicehistoryRepository.getBulkServiceHistoryBySmartcardAndRemarks(
						smartcard_one, pt.bulkSubscriptionExtendFilterRemarks);
				System.out.println("getExtend_date    :  " + bsobj.getExtenddate());
				String result = "NotSend";
				String new_expiry_date = "";
				System.out.println("smartcard: " + smartcard_one);
				if (c.getCountBySmartcard(smartcard_one) == 1) {
					new_expiry_date = Dateformat.adddaysbyexpdate(bsobj.getExtenddate(), days) + " 23:59:59";
					String newexpirydate=Dateformat.adddaysbyexpdate(bsobj.getExtenddate(), days);
					System.out.println("smartcard: " + smartcard_one + " new_expiry_date: " + new_expiry_date);

					List<Integer> plist = new ArrayList<>();
					String productlist = c.GetCardCurrentChannellist(smartcard_one, useragent);
					for (String s : Arrays.asList(productlist.split("\\s*,\\s*"))) {
						plist.add(Integer.parseInt(s));
						
					}
					String expirydate = c.getexistingSmartcardRechargeExpiryDate(smartcard_one);

					expirydate = Dateformat.convertdate(expirydate) + " 00:00:00";

					System.out.println("expirydate   :  " + expirydate + ":::new_expiry_date:::" + new_expiry_date);
					int days = c.get_days(new_expiry_date, expirydate);
					System.out.println("days ::  " + days);
					double dayper_view = c.getPerdayCustomerAmount(productlist);

					double amount = dayper_view * days;
					if (c.checkSmartcardExpiryStatus(smartcard_one)) {

						result = casapi.NotExpiryManagagePackageUpdation(smartcard_one, plist, amount, useragent,
								remarks +pt.bulkSubscriptionExtendRemarks, retailerid, type, iscollected, ip, dayper_view, days,pt.commandid0,2,newexpirydate,comments,dueamount,paidamount,billtype,userid,username);//0 for user_id user_id only for ridpay user

						System.out.println(
								smartcard_one + " - ************************************************* " + result);

					} else {
						type=pt.managecaltypeforexpiry;//expiry type get subinfo type is 11
						result = casapi.ExpiryManagePackageUpdation(smartcard_one, plist, amount, useragent,
								remarks +pt.bulkSubscriptionExtendRemarks, retailerid, iscollected, type, ip, days, dayper_view,pt.commandid0,2,newexpirydate,comments,dueamount,paidamount,billtype,userid,username);//0 for plantype because bulk i based on plan only,1 for default plan 1 

						System.out.println("result   :   " + result);
					}

				} else {
					result = "SMARTCARD NOT EXIST";
				}

				bulkservicehistoryRepository.UpdateBulksubscriptionStatus(result, new_expiry_date, bsobj.getId());

			}

		} catch (Exception e) {
			System.out.println("Exception in bulk subscription thread:" + e.getMessage());
		}

	}

}
