package com.ridsys.rsms.THREAD;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.ridsys.rsms.RCAS.CASAPI;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.models.BulkServiceHistory;
import com.ridsys.rsms.repository.BulkServiceHistoryRepository;

@Component
@Scope("prototype")
public class BulkDeactivationTask implements Runnable {

	private List<String> smartcardlist;
	private String remarks;
	private String role;
	private int type;
	private int forcestatus;
	private int useragent;
	private String ip;
	private String deactivationremarks;

	private final CommonClass c;
	private final CASAPI casapi;
	private final BulkServiceHistoryRepository bulkservicehistoryRepository;

	// Inject dependencies via constructor
	public BulkDeactivationTask(CommonClass c, CASAPI casapi,
			BulkServiceHistoryRepository bulkservicehistoryRepository) {
		this.c = c;
		this.casapi = casapi;
		this.bulkservicehistoryRepository = bulkservicehistoryRepository;
	}

	// Initialization method (since we use prototype)
	public void init(List<String> smartcardlist, String role, int type, String remarks, int useragent, int forcestatus,
			String ip, String deactivationremarks) {
		this.smartcardlist = new ArrayList<>(smartcardlist); // defensive copy
		this.role = role;
		this.type = type;
		this.remarks = remarks;
		this.useragent = useragent;
		this.forcestatus = forcestatus;
		this.ip = ip;
		this.deactivationremarks = deactivationremarks;
	}

	@Override
	public void run() {
		try {
			if (smartcardlist == null || smartcardlist.isEmpty()) {
				System.out.println("[Thread " + Thread.currentThread().getName() + "] No smartcards to deactivate.");
				return;
			}

			System.out.println("[Thread " + Thread.currentThread().getName() + "] Starting bulk deactivation, count: "
					+ smartcardlist.size());
			List<BulkServiceHistory> historyList = new ArrayList<>();
			String currentDatetime = Dateformat.getcurrentdatetime();

			for (String smartcard : smartcardlist) {
				BulkServiceHistory history = processDeactivation(smartcard, currentDatetime);
				if (history != null) {
					historyList.add(history);
				}
			}

			// Save all records in one DB call
			if (!historyList.isEmpty()) {
				bulkservicehistoryRepository.saveAll(historyList);
				System.out.println("[Thread " + Thread.currentThread().getName() + "] Bulk deactivation completed.");
			}

		} catch (Exception e) {
			System.err.println("Exception in BulkDeactivationTask: " + e.getMessage());
			e.printStackTrace();
		}
	}

	private BulkServiceHistory processDeactivation(String smartcard, String currentDatetime) {
		try {
			System.out
					.println("[Thread " + Thread.currentThread().getName() + "] Deactivating smartcard: " + smartcard);
			String useragentremarks = role + ip + remarks;

			int packid = c.getexistingpackage_id(smartcard);
			String expirydate = c.getexistingPackageExpiryDate(smartcard);
			int days = c.get_days(expirydate, currentDatetime);

			String result = casapi.deactivation(smartcard, useragent, useragentremarks, forcestatus, type, ip, remarks,
					"No Comments");

			result = result.contains("Success") ? "Deactivation Successfully" : "Deactivation failed";

			return new BulkServiceHistory(smartcard, result, deactivationremarks, currentDatetime, packid, days);

		} catch (Exception e) {
			System.err.println("Error deactivating smartcard " + smartcard + ": " + e.getMessage());
			return null;
		}
	}

//	    @Override
//	    public void run() {
//	        try {
//	            if (!smartcardlist.isEmpty()) {
//	                System.out.println("Starting bulk deactivation, count: " + smartcardlist.size());
//	                for (String smartcard : smartcardlist) {
//	                    processDeactivation(smartcard);
//	                }
//	            }
//	        } catch (Exception e) {
//	            System.err.println("Exception in deactivation task: " + e.getMessage());
//	            e.printStackTrace();
//	        }
//	    }
//
//	    private void processDeactivation(String smartcard) {
//	        try {
//	            System.out.println("Deactivating smartcard: " + smartcard);
//	            String useragentremarks = role + ip + remarks;
//
//	            int packid = c.getexistingpackage_id(smartcard);
//	            String expirydate = c.getexistingPackageExpiryDate(smartcard);
//	            int days = c.get_days(expirydate, Dateformat.getCurrentDatetime());
//
//	            String result = casapi.deactivation(smartcard, useragent, useragentremarks,
//	                    forcestatus, type, ip, remarks, "No Comments");
//
//	            result = result.contains("Success") ? "Deactivation Successfully" : "Deactivation failed";
//
//	            BulkServiceHistory history = new BulkServiceHistory(
//	                    smartcard, result, deactivationremarks,
//	                    Dateformat.getcurrentdatetime(), packid, days
//	            );
//	            bulkservicehistoryRepository.save(history);
//	        } catch (Exception e) {
//	            System.err.println("Error deactivating " + smartcard + ": " + e.getMessage());
//	        }
//	    }
}
