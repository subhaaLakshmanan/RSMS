package com.ridsys.rsms.DTO;

import javax.persistence.ColumnResult;

import lombok.Data;

@Data
public class OperatorDashboardBoxDTO {

	private String smartcard;
	private String boxid;
	private String casname;
	private String connectiondate;

	public OperatorDashboardBoxDTO(String smartcard, String boxid, String casname, String connectiondate) {
		super();
		this.smartcard = smartcard;
		this.boxid = boxid;
		this.casname = casname;
		this.connectiondate = connectiondate;
	}

}
