package com.ridsys.rsms.DTO;

import lombok.Data;

@Data
public class DashboardNewDTO {
	private String operatorname;
	private String smartcard;
	private String boxid;
	private String createddate;
	private String casname;
	private int subid;
	private String customername;
	public DashboardNewDTO(String operatorname, String smartcard, String boxid, String createddate, String casname,
			int subid, String customername) {
		super();
		this.operatorname = operatorname;
		this.smartcard = smartcard;
		this.boxid = boxid;
		this.createddate = createddate;
		this.casname = casname;
		this.subid = subid;
		this.customername = customername;
	}
	
}
