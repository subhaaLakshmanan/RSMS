package com.ridsys.rsms.THREAD;

import java.util.ArrayList;
import java.util.List;
import com.ridsys.rsms.RCAS.CASAPI;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.models.BulkServiceHistory;
import com.ridsys.rsms.repository.BulkServiceHistoryRepository;

public class BulkDeactiveThread extends Thread {
	Thread t;
	String name;
	List<String> smartcardlist;
	String remarks;
	String role;
	int type;
	int forcestatus;
	int useragent;
	String ip;
	String deactivationremarks;
	private final CommonClass c;

	private final CASAPI casapi;

	private final BulkServiceHistoryRepository bulkservicehistoryRepository;

	public BulkDeactiveThread(String thread, List<String> smartcardlist, String role, int type, String remarks,
			int useragent, int forcestatus, String ip, String deactivationremarks, CASAPI casapi,
			BulkServiceHistoryRepository bulkServiceHistoryRepository, CommonClass c) {
		this.name = thread;

		this.smartcardlist = new ArrayList<>(smartcardlist);
		this.role = role;
		this.type = type;
		this.remarks = remarks;
		this.useragent = useragent;
		this.forcestatus = forcestatus;
		this.ip = ip;
		this.deactivationremarks = deactivationremarks;
		this.bulkservicehistoryRepository = bulkServiceHistoryRepository;
		this.casapi = casapi;
		this.c = c;
//		t = new Thread(this, name);
//		t.start();

	}

	@Override
	public void run() {
		try {
			if (smartcardlist.size() > 0) {
				System.out.println("deactive start smartcardlist: " + smartcardlist.size());
//				List<String> smart = smartcardlist;

//				String smt = smartcardlist.stream().collect(Collectors.joining(",")).toString();
//				String smartcardarray[]=smt.split(",");
//				System.out.println("---------------------------------------------------------------------" + smt);

//				System.out.println("smartsize:" + smart.size());
				for (String s : smartcardlist) {
					try {
						System.out
								.println("---------------------------------------------------------------------" + s);

						System.out.println("bulk deactivation start*******:" + s);
						int force_status = 0;
						String result = "";
						String useragentremarks = role + ip + remarks;
						int packid = c.getexistingpackage_id(s);
						String expirydate=c.getexistingPackageExpiryDate(s);
						int days=c.get_days(expirydate, Dateformat.getCurrentDatetime());
						System.out.println("days:"+days);
						result = casapi.deactivation(s, useragent, useragentremarks, force_status, type, ip, remarks);
						System.out.println("result*******:" + result);
						if (result.contains("Success")) {
							result = "Deactivation Successfully";
						} else {
							result = "Deactivation failed";
						}
						if (result.contains("Success")) {
							System.out.println("1");
							BulkServiceHistory blog = new BulkServiceHistory(s, result, deactivationremarks,
									Dateformat.getcurrentdatetime(), packid,days);
							System.out.println("2");

							bulkservicehistoryRepository.save(blog);
							System.out.println("3");

						}
					} catch (Exception e) {
						System.out.println("Exception in deactivation inner loop thread:" + e.getMessage());
					}
					

				}
			
			}
		} catch (Exception e) {
			System.out.println("Exception in deactivation thread:" + e.getMessage());
		}

	}

}
