package com.ridsys.rsms.DTO;

import javax.persistence.ColumnResult;

import lombok.Data;

@Data
public class SuspendReportDTO {
	
private boolean issuspend;
	private String smartcard;
	private int remainingdays;
	private int dayssuspend;
	private String status;
	private String createddate;
	private String updatedate;
	private String oldexpirydate;
	private String newexpirydate;
	private int subid;
	private String casname;
	private String customername;
	private String mobileno;
	private String productname;
	private String boxid;
	private int packageid;
	public SuspendReportDTO(boolean issuspend, String smartcard, int remainingdays, int dayssuspend, String status,
			String createddate, String updatedate, String oldexpirydate, String newexpirydate, int subid,
			String casname, String customername, String mobileno, String productname, String boxid, int packageid) {
		super();
//		System.out.println("********************smartcard:"+smartcard);
		this.issuspend = issuspend;
		this.smartcard = smartcard;
		this.remainingdays = remainingdays;
		this.dayssuspend = dayssuspend;
		this.status = status;
		this.createddate = createddate;
		this.updatedate = updatedate;
		this.oldexpirydate = oldexpirydate;
		this.newexpirydate = newexpirydate;
		this.subid = subid;
		this.casname = casname;
		this.customername = customername;
		this.mobileno = mobileno;
		this.productname = productname;
		this.boxid = boxid;
		this.packageid = packageid;
	}
	
//	public SuspendReportDTO(String smartcard, String newexpirydate, int subid, String casname, String customername,
//			String mobileno, String productname, String boxid, int packageid) {
//		super();
//		System.out.println("********************smartcard:"+smartcard);
//		this.smartcard = smartcard;
//		this.newexpirydate = newexpirydate;
//		this.subid = subid;
//		this.casname = casname;
//		this.customername = customername;
//		this.mobileno = mobileno;
//		this.productname = productname;
//		this.boxid = boxid;
//		this.packageid = packageid;
//	}
	
	
	
}
