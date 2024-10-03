package com.ridsys.rsms.THREAD;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ridsys.rsms.RCAS.CASAPI;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.models.BulkServiceHistory;
import com.ridsys.rsms.repository.BulkServiceHistoryRepository;
import com.ridsys.rsms.service.IsactiveService;

import jakarta.servlet.http.HttpServletRequest;

public class BulkDeactiveThread implements Runnable {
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

	private final CASAPI casapi;

	private final BulkServiceHistoryRepository bulkservicehistoryRepository;

	public BulkDeactiveThread(String thread, List<String> smartcardlist, String role, int type, String remarks,
			int useragent, int forcestatus, String ip, String deactivationremarks, CASAPI casapi,
			BulkServiceHistoryRepository bulkServiceHistoryRepository) {
		this.name = thread;
		t = new Thread(this, name);
		this.smartcardlist = smartcardlist;
		this.role = role;
		this.type = type;
		this.remarks = remarks;
		this.useragent = useragent;
		this.forcestatus = forcestatus;
		this.ip = ip;
		this.deactivationremarks = deactivationremarks;
		this.bulkservicehistoryRepository = bulkServiceHistoryRepository;
		this.casapi = casapi;

		t.start();

	}

	@Override
	public void run() {
		try {

			for (String s : smartcardlist) {
				System.out.println("bulk deactivation start*******:"+s);
				int force_status = 0;
				String result = "";
				String useragentremarks = role + ip + remarks;
				result = casapi.deactivation(s, useragent, useragentremarks, force_status, type, ip, remarks);
				System.out.println("result*******:"+result);
				if (result.contains("Success")) {
					result = "Deactivation Successfully";
				} else {
					result = "Deactivation failed";
				}
				if (result.contains("Success")) {
					BulkServiceHistory blog = new BulkServiceHistory(s, result, deactivationremarks,
							Dateformat.getcurrentdatetime());
					bulkservicehistoryRepository.save(blog);
				}
			}

		} catch (Exception e) {
			System.out.println("Exception in deactivation thread:" + e.getMessage());
		}

	}

}
