package com.ridsys.rsms.DTO;

import javax.persistence.ColumnResult;

import lombok.Data;

@Data
public class DashboardNotExpiryDTO {
		
	private String operatorname;
	private String productname;
	private String customername;
	private int subid;
	private String smartcard;
	private String expirydate;
	private String updateddate;
	private String casname;
	private int casproductid;
	private String boxid;
	private String activationdate;
	public DashboardNotExpiryDTO(String operatorname, String productname, String customeranme, int subid,
			String smartcard, String expirydate, String updateddate, String casname, int casproductid, String boxid,String activationdate) {
		super();
		this.operatorname = operatorname;
		this.productname = productname;
		this.customername = customeranme;
		this.subid = subid;
		this.smartcard = smartcard;
		this.expirydate = expirydate;
		this.updateddate = updateddate;
		this.casname = casname;
		this.casproductid = casproductid;
		this.boxid = boxid;
		this.activationdate=activationdate;
	}
	
}
