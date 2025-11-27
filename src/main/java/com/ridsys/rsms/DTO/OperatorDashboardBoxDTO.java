package com.ridsys.rsms.DTO;

import javax.persistence.ColumnResult;

import lombok.Data;

@Data
public class OperatorDashboardBoxDTO {

	private String smartcard;
	private String boxid;
	private String casname;
	private String connectiondate;
	private String cottonbox;
	private String allocationdate;

	public OperatorDashboardBoxDTO(String smartcard, String boxid, String casname, String connectiondate,
			String cottonbox,String allocationdate) {
		super();
		this.smartcard = smartcard;
		this.boxid = boxid;
		this.casname = casname;
		this.connectiondate = connectiondate;
		this.cottonbox = cottonbox;
		this.allocationdate=allocationdate;
	}

}
