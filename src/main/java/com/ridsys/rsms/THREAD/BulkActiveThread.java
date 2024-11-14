package com.ridsys.rsms.THREAD;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.ridsys.rsms.RCAS.CASAPI;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.models.BulkServiceHistory;
import com.ridsys.rsms.repository.BulkServiceHistoryRepository;
import com.ridsys.rsms.request.SubscriptionActivation;
import com.ridsys.rsms.service.IsactiveService;

import javax.servlet.http.HttpServletRequest;

public class BulkActiveThread implements Runnable {

	private final CommonClass c;
	private final BulkServiceHistoryRepository bulkservicehistoryRepository;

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

	public BulkActiveThread(String thread, List<String> smartcardlist, int base_package_id, String plan, int plantype,
			String role, int type, String remarks, String ip, CommonClass c, CASAPI ca,
			BulkServiceHistoryRepository bulkservicehistoryRepository) {
		this.name = thread;
		t = new Thread(this, name);
		this.smartcardlist = smartcardlist;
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

		t.start();
	}

	@Override
	public void run() {
		try {

			Thread.sleep(250);
			List<SubscriptionActivation> sublist = new ArrayList<>();

			for (String smartcard : smartcardlist) {

				String result = "";

				if (c.checkSmartcardStatus(smartcard)) {

					SubscriptionActivation sa = new SubscriptionActivation();
					sa.setSmartcard(smartcard);
					sa.setPackageid(base_package_id);
					sa.setPlantype(plantype);
					sa.setPlan(plan);
					sa.setRole(role);
					sa.setType(type);
					sublist.add(sa);
					
					result = ca.FirsttimeActivation(sublist, ip);
					
					
//					result = ca.FirsttimeActivation_6_6(smartcard, base_package_id, amount, 1,"Firsttime Activation @B", "0", 0, 0, days, 0, "0", "NO COMMEMT");

					System.out.println("Activation: " + result);
					if (result.contains("success")) {
						result = "BOX IS ACTIVATED SUCCESSFULLY";
					}
				} else {
					result = " BOX IS ALREDY ACTIVATED";
					System.out.println(smartcard + " BOX IS ALREDY ACTIVATED");
				}
				System.out.println("result bulk activation" + result);
				if (result.contains("Success")) {
					BulkServiceHistory blog = new BulkServiceHistory(smartcard, result, remarks,
							Dateformat.getcurrentdatetime());
					bulkservicehistoryRepository.save(blog);
					sublist = new ArrayList<>();
				}
			}

		} catch (Exception e) {
			System.out.println("Exception in bulk activation thread:" + e.getMessage());
		}
	}
}
