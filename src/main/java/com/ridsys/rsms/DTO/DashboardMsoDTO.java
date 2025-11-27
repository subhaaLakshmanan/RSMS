package com.ridsys.rsms.DTO;

import javax.persistence.ColumnResult;

import lombok.Data;

@Data
public class DashboardMsoDTO {
	
	
	private String cottonboxdisplay;
	private String smartcard;
	private String boxid;
	private String casname;
	private boolean isallocated;
	private String statusdisplay;
	private String cottonbox;
	public DashboardMsoDTO(String cottonboxdisplay, String smartcard, String boxid, String casname, boolean isallocated,
			String statusdisplay,String cottonbox) {
		super();
		this.cottonboxdisplay = cottonboxdisplay;
		this.smartcard = smartcard;
		this.boxid = boxid;
		this.casname = casname;
		this.isallocated = isallocated;
		this.statusdisplay = statusdisplay;
		this.cottonbox=cottonbox;
	}
	

}
