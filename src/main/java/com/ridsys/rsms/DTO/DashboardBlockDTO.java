package com.ridsys.rsms.DTO;

import javax.persistence.ColumnResult;

import lombok.Data;

@Data
public class DashboardBlockDTO {
		
	private String operatorname;
	private String customername;
	private String mobileno;
	private String smartcard;
	private String blockeddate;
	private int subid;
	private String boxid;
	private String casname;
	private int packageid;
	private String expirydate;
	private String productname;
	private String activationdate;
	public DashboardBlockDTO(String operatorname, String customername, String mobileno, String smartcard,
			String blockeddate, int subid, String boxid, String casname, int packageid, String expirydate,
			String productname,String activationdate) {
		super();
		this.operatorname = operatorname;
		this.customername = customername;
		this.mobileno = mobileno;
		this.smartcard = smartcard;
		this.blockeddate = blockeddate;
		this.subid = subid;
		this.boxid = boxid;
		this.casname = casname;
		this.packageid = packageid;
		this.expirydate = expirydate;
		this.productname = productname;
		this.activationdate=activationdate;
	}
	
	
}
