package com.ridsys.rsms.THREAD;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.ridsys.rsms.RCAS.CASAPI;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.models.BulkServiceHistory;
import com.ridsys.rsms.models.SmartcardPackage;
import com.ridsys.rsms.repository.BulkServiceHistoryRepository;
import com.ridsys.rsms.repository.SmartcardPackageRepository;
import com.ridsys.rsms.service.IsactiveService;

@Component
@Scope("prototype")
public class BulkSmartcardRefresh implements Runnable {

	private final CASAPI ca;
	private final BulkServiceHistoryRepository bulkserhisRepository;
	private final SmartcardPackageRepository smartpackRepository;
	private final IsactiveService is;

	private List<String> smartcardlist;
	private String role;
	private int type;
	private String remarks;
	private String ip;
	private int retailerid;

	public BulkSmartcardRefresh(CASAPI ca, BulkServiceHistoryRepository bulkserhisRepository,SmartcardPackageRepository smartpackPackageRepository,IsactiveService is)

	{
		this.ca = ca;
		this.bulkserhisRepository = bulkserhisRepository;
		this.smartpackRepository=smartpackPackageRepository;
		this.is=is;

	}

	public void init(List<String> smartcardlist, String role, int type, String remarks, String ip, int retailerid) {
		this.smartcardlist = new ArrayList<>(smartcardlist);
		this.role = role;
		this.type = type;
		this.remarks = remarks;
		this.ip = ip;
		this.retailerid = retailerid;

	}

	@Override
	public void run() {
		System.out.println("smartcard refresh is start**************");
		try {
			for (String smartcard : smartcardlist) {
				System.out.println("[" + Thread.currentThread().getName() + "] Processing smartcard: " + smartcard);
				String result = "";

				result = ca.Smartcard_Refresh(smartcard, retailerid, type, role, ip, remarks);
				int packid=smartpackRepository.getExistingPackageId(smartcard);
				BulkServiceHistory blog = new BulkServiceHistory(smartcard, result, is.bulkSmatRefreshRemarks,
						Dateformat.getcurrentdatetime(), packid);
				bulkserhisRepository.save(blog);

			}
		} catch (Exception e) {
			System.out.println("Exception in bulk smartcard refresh:" + e.getMessage());
		}

	}

}
