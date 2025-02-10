package com.ridsys.rsms.DTO;

import javax.persistence.ColumnResult;

import lombok.Data;

@Data
public class DashboardLcoBoxDTO {
	
	
	private String cottonboxdisplay;
	private String smartcard;
	private String boxid;
	private String casname;
	private boolean isallocated;
	private String statusdisplay;
	private String operatorname;
	public DashboardLcoBoxDTO(String cottonboxdisplay, String smartcard, String boxid, String casname,
			boolean isallocated, String statusdisplay, String operatorname) {
		super();
		this.cottonboxdisplay = cottonboxdisplay;
		this.smartcard = smartcard;
		this.boxid = boxid;
		this.casname = casname;
		this.isallocated = isallocated;
		this.statusdisplay = statusdisplay;
		this.operatorname = operatorname;
	}
	
	
}
