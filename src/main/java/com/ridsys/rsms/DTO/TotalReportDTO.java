package com.ridsys.rsms.DTO;

import lombok.Data;

@Data
public class TotalReportDTO {
	
	private String status;
	private String casformid;
	private String email;
	private String landline;
	private String installaddress;
	private String username;
	private String password;
	private String lockstatus;
	private int subid;
	private String createddate;
	private String productname;
	private String customername;
	private String mobileno;
	private String boxid;
	private String address;
	private String smartcard;
	private String chipid;
	private String operatorname;
	private String casname;
	public TotalReportDTO(String status, String casformid, String email, String landline, String installaddress,
			String username, String password, String lockstatus, int subid, String createddate, String productname,
			String customername, String mobileno, String boxid, String address, String smartcard,String chipid,String operatorname,String casname) {
		super();
		this.status = status;
		this.casformid = casformid;
		this.email = email;
		this.landline = landline;
		this.installaddress = installaddress;
		this.username = username;
		this.password = password;
		this.lockstatus = lockstatus;
		this.subid = subid;
		this.createddate = createddate;
		this.productname = productname;
		this.customername = customername;
		this.mobileno = mobileno;
		this.boxid = boxid;
		this.address = address;
		this.smartcard = smartcard;
		this.chipid=chipid;
		this.operatorname=operatorname;
		this.casname=casname;
	}
	
	
	

}
