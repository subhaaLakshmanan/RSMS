package com.ridsys.rsms.THREAD;

import java.util.ArrayList;
import java.util.List;

import com.ridsys.rsms.DTO.SubscriberInfo;
import com.ridsys.rsms.RCAS.CASAPI;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.RCAS.RSMSAPI;
import com.ridsys.rsms.repository.SubscriberAccountsRepository;
import com.ridsys.rsms.service.IsactiveService;
import com.ridsys.rsms.service.Impl.PackageManage;

public class BulkLcoChangeThread extends Thread {
	Thread t;
	String name;
	List<String> smartcard;
	int operatorid;
	int areaid;
	int streetid;
	int useragent;
	String msoid;
	String pswd;
	int type;
	int retailerid;
	String role;
	String ip;
	String remarks;
	private final CommonClass c;
	private final RSMSAPI a;
	private final IsactiveService is;
	private final SubscriberAccountsRepository subscriberaccountsRepository;
	private final PackageManage pm;

	public BulkLcoChangeThread(String thread, List<String> smartcard, int operatorid, int areaid, int streetid,
			int useragent, String msoid, String pswd, int type, int retailerid, String role, String ip, String remarks,
			CommonClass c, RSMSAPI a, IsactiveService is, SubscriberAccountsRepository subscriberaccountsRepository,
			PackageManage pm) {
		this.name = thread;
//		t = new Thread(this, name);
		this.smartcard = new ArrayList<>(smartcard);
		this.operatorid = operatorid;
		this.areaid = areaid;
		this.streetid = streetid;
		this.c = c;
		this.a = a;
		this.is = is;
		this.useragent = useragent;
		this.msoid = msoid;
		this.pswd = pswd;
		this.type = type;
		this.retailerid = retailerid;
		this.role = role;
		this.ip = ip;
		this.remarks = remarks;
		this.subscriberaccountsRepository = subscriberaccountsRepository;
		this.pm = pm;
//		t.start();

	}

	@Override
	public void run() {
		try {

			Thread.sleep(250);
			for (String s : smartcard) {
				String result = "";
				int oldopid = 0;
				int subid = 0;
				if (c.getCountBySmartcard(s) == 1) {
					 oldopid = c.getoperatorid(s);
					 subid = subscriberaccountsRepository.getBySmartcard(s).getSubid();
					if (operatorid != c.getOpertorIdBySmartcard(s)) {

						SubscriberInfo subinfo = pm.getSubscriberInfo(s, role, retailerid, type, ip, remarks);
						result = a.changeLco(s, areaid, streetid, is.intendto, operatorid, oldopid, subid, subid,
								useragent, msoid, pswd, subinfo,is.false_isactive);

					} else {

						c.insertOperatorUpdateHistory(s, oldopid, operatorid, subid, areaid, streetid,subid);
						c.insertSmarctardOperatorUpdateHistory(s, subid, oldopid, operatorid, subid, remarks);
						c.updateSmartcardAllocationOpSub(s, subid, operatorid, oldopid);
						if (c.updateSubMstChangeLco(operatorid, areaid, streetid, subid)) {

							result = "Success";
						}
//						result = "Already transfered";
						System.out.println("RESULT: Already transfered" + result);
					}
				} else {
					result = "Smartcard Not Exist";
					System.out.println("result  " + result);
				}
			}

		} catch (Exception e) {
			System.out.println("Exception in bulk lco transfer" + e.getMessage());
		}
	}
}
