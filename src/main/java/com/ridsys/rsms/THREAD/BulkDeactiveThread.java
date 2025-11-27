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

	}

	@Override
	public void run() {
		try {
			if (!smartcardlist.isEmpty()) {
				System.out.println("deactive start smartcardlist: " + smartcardlist.size());
//				List<String> smart = smartcardlist;

//				String smt = smartcardlist.stream().collect(Collectors.joining(",")).toString();
//				String smartcardarray[]=smt.split(",");
//				System.out.println("---------------------------------------------------------------------" + smt);

//				System.out.println("smartsize:" + smart.size());
				for (String s : smartcardlist) {

					System.out.println("---------------------------------------------------------------------" + s);
					processDeactivation(s);

				}

			}
		} catch (Exception e) {
			System.out.println("Exception in deactivation thread:" + e.getMessage());
		}

	}

	private void processDeactivation(String smartcard) {
		try {
			System.out.println("Deactivating smartcard: " + smartcard);

			int force_status = 0;
			String useragentremarks = role + ip + remarks;
			int packid = c.getexistingpackage_id(smartcard);
			String expirydate = c.getexistingPackageExpiryDate(smartcard);
			int days = c.get_days(expirydate, Dateformat.getCurrentDatetime());

			System.out.println("Days till expiration: " + days);

			String result = casapi.deactivation(smartcard, useragent, useragentremarks, force_status, type, ip, remarks,
					"No Comments");
			System.out.println("Deactivation result: " + result);

			if (result.contains("Success")) {
				result = "Deactivation Successfully";
			} else {
				result = "Deactivation failed";
			}

			// Create and save the history record
			BulkServiceHistory history = new BulkServiceHistory(smartcard, result, deactivationremarks,
					Dateformat.getcurrentdatetime(), packid, days);
			bulkservicehistoryRepository.save(history);
			System.out.println("Deactivation successful for smartcard: " + smartcard);

		} catch (Exception e) {
			System.err.println("Exception while processing smartcard " + smartcard + ": " + e.getMessage());
		}
	}
}
