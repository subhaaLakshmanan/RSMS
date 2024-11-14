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

public class BulkSubscriptionExtendThread implements Runnable {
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
	List<String> smartcard = new ArrayList<>();
	List<String> extend_date = new ArrayList<>();
	int days;

	public BulkSubscriptionExtendThread(String thread, List<String> smartcard, int days, int useragent, int retailerid,
			boolean iscollected, int type, String ip,BulkServiceHistoryRepository bulkservicehistoryRepository,ProductTypeService pt,CommonClass c,CASAPI casapi) {
		this.name = thread;
		t = new Thread(this, name);
		this.smartcard = smartcard;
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

		t.start();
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

				if (c.getCountBySmartcard(smartcard_one) == 1) {
					new_expiry_date = Dateformat.adddaysbyexpdate(bsobj.getExtenddate(), days) + " 23:59:59";

					System.out.println("smartcard: " + smartcard_one + " new_expiry_date: " + new_expiry_date);

					List<Integer> plist = new ArrayList<>();
					String productlist = c.GetCardCurrentChannellist(smartcard_one, useragent);
					for (String s : Arrays.asList(productlist.split("\\s*,\\s*"))) {
						plist.add(Integer.parseInt(s));
						System.out.println("  split aaitu varuthunga ==============   :  " + s);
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
								pt.bulkSubscriptionExtendRemarks, retailerid, type, iscollected, ip, dayper_view, days);

						System.out.println(
								smartcard_one + " - ************************************************* " + result);

					} else {
						type=pt.managecaltypeforexpiry;//expiry type get subinfo type is 11
						result = casapi.ExpiryManagePackageUpdation(smartcard_one, plist, amount, useragent,
								pt.bulkSubscriptionExtendRemarks, retailerid, iscollected, type, ip, days, dayper_view);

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
