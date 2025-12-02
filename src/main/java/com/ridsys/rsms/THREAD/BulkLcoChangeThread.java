package com.ridsys.rsms.THREAD;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;

import com.ridsys.rsms.DTO.SubscriberInfo;
import com.ridsys.rsms.RCAS.CASAPI;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.RCAS.RSMSAPI;
import com.ridsys.rsms.models.MsoMaster;
import com.ridsys.rsms.models.SubscriberMst;
import com.ridsys.rsms.repository.AreaMstRepository;
import com.ridsys.rsms.repository.OperatorRepository;
import com.ridsys.rsms.repository.SubscriberAccountsRepository;
import com.ridsys.rsms.repository.SubscriberMstRepository;
import com.ridsys.rsms.service.HybridClient;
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
	private final SubscriberMstRepository submstRepository;
	private final OperatorRepository opRepository;
	private final HybridClient hybrdClient;
	private final String username;
	private final AreaMstRepository areamstRepository;

	public BulkLcoChangeThread(String thread, List<String> smartcard, int operatorid, int areaid, int streetid,
			int useragent, String msoid, String pswd, int type, int retailerid, String role, String ip, String remarks,
			CommonClass c, RSMSAPI a, IsactiveService is, SubscriberAccountsRepository subscriberaccountsRepository,
			PackageManage pm, SubscriberMstRepository submstRepository, OperatorRepository opRepository,
			HybridClient hybrdClient, String username, AreaMstRepository areamstRepository) {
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
		this.submstRepository = submstRepository;
		this.opRepository = opRepository;
		this.hybrdClient = hybrdClient;
		this.username = username;
		this.areamstRepository = areamstRepository;
//		t.start();

	}

	@Override
	public void run() {
		try {

			Thread.sleep(250);
			if (smartcard.size() > 0) {
				MsoMaster ma = c.getMsoMaster();
				for (String s : smartcard) {
					String result = "";
					int oldopid = 0;
					int subid = 0;
					List<Long> hybrduserids = new ArrayList<>();
					if (c.getCountBySmartcard(s) == 1) {
						oldopid = c.getoperatorid(s);
						subid = subscriberaccountsRepository.getBySmartcard(s).getSubid();
						int subcount = subscriberaccountsRepository.getSubCount(subid);
						Long oldophybrdid = opRepository.getHybrididByOpid(oldopid);
						Long newophybrid = opRepository.getHybrididByOpid(operatorid);
						SubscriberMst sub = c.getSubscriberMstDetailsbySubId(subid);
						String areaname = areamstRepository.getAreanameByid(sub.getAreaid());
						if (subcount == 1) {
							if (operatorid != c.getOpertorIdBySmartcard(s)) {

								SubscriberInfo subinfo = pm.getSubscriberInfo(s, role, retailerid, type, ip, remarks);
								result = a.changeLco(s, areaid, streetid, is.intendto, operatorid, oldopid, subid,
										subid, useragent, msoid, pswd, subinfo, is.false_isactive, username);
								if (ma.isIshybridmso()) {
									Long subhybrdid = submstRepository.getHybridIdBySubid(subid);
									hybrduserids.add(subhybrdid);
									String hybrduser = hybrduserids.stream().map(String::valueOf)
											.collect(Collectors.joining(","));

									ResponseEntity<?> response = hybrdClient.TransferLco(role, username, newophybrid,
											oldophybrdid, hybrduser,areaname);
									System.out.println("response:" + response);
								}

							} else {
								Long subhybrdid = submstRepository.getHybridIdBySubid(subid);
								hybrduserids.add(subhybrdid);
								String hybrduser = hybrduserids.stream().map(String::valueOf)
										.collect(Collectors.joining(","));
								SubscriberMst subs = submstRepository.getSubscriberById(subid);
								c.insertOperatorUpdateHistory(s, oldopid, operatorid, subid, areaid, streetid,
										subs.getId(), username, subs.getAreaid(), subs.getStreetid());
								c.insertSmarctardOperatorUpdateHistory(s, subid, oldopid, operatorid, subid, remarks);
								c.updateSmartcardAllocationOpSub(s, subid, operatorid, oldopid);
								if (c.updateSubMstChangeLco(operatorid, areaid, streetid, subid)) {

									result = "Success";
									if (ma.isIshybridmso()) {
									ResponseEntity<?> response = hybrdClient.TransferLco(role, username, newophybrid,
											oldophybrdid, hybrduser,areaname);
									System.out.println("response:" + response);
									}
								}
//						result = "Already transfered";
								System.out.println("RESULT: Already transfered" + result);
							}

						} else {
							result = "Given Smartcard Subscriber count is more than one";
						}

					} else {
						result = "Smartcard Not Exist";
						System.out.println("result  " + result);
					}

					c.InsertBulkServiceHistory(areaid, streetid, result, s, is.bulklcoremarks);
				}
			} else {
				c.InsertBulkServiceHistory(areaid, streetid, "No Data Available", "", is.bulklcoremarks);

			}

		} catch (Exception e) {
			System.out.println("Exception in bulk lco transfer" + e.getMessage());
		}
	}
}
