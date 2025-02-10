package com.ridsys.rsms.DTO;

import javax.persistence.ColumnResult;

import lombok.Data;

@Data
public class DashboardCustomerBoxDTO {
	
	private String smartcard;
	private String boxid;
	private String casname;
	private boolean isallocated;
	private String statusdisplay;
	private String operatorname;
	private String customername;
	private String mobilno;
	public DashboardCustomerBoxDTO(String smartcard, String boxid, String casname, boolean isallocated,
			String statusdisplay, String operatorname, String customername, String mobilno) {
		super();
		this.smartcard = smartcard;
		this.boxid = boxid;
		this.casname = casname;
		this.isallocated = isallocated;
		this.statusdisplay = statusdisplay;
		this.operatorname = operatorname;
		this.customername = customername;
		this.mobilno = mobilno;
	}
	
	
}
