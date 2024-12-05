package com.ridsys.rsms.DTO;

import javax.persistence.ColumnResult;

import lombok.Data;

@Data
public class WeeklySubscriptionDTO {
		
	private String type;
	private String customername;
	private String casname;
	private String productname;
	private int casproductid;
	private int subid;
	private String smartcard;
	private String boxid;
	private String expirydate;
	private String logdate;
	public WeeklySubscriptionDTO(String type, String customername, String casname, String productname, int casproductid,
			int subid, String smartcard, String boxid, String expirydate, String logdate) {
		super();
		this.type = type;
		this.customername = customername;
		this.casname = casname;
		this.productname = productname;
		this.casproductid = casproductid;
		this.subid = subid;
		this.smartcard = smartcard;
		this.boxid = boxid;
		this.expirydate = expirydate;
		this.logdate = logdate;
	}
	
	
}
