package com.ridsys.rsms.DTO;

import java.math.BigDecimal;

import javax.persistence.ColumnResult;

import lombok.Data;

@Data
public class OpDashboardRetailerDTO {
	
	private int retailerid;
	private String retailername;
	private String mobileno;
	private String areaname;
	private String username;
	private BigDecimal balance;
	private String statusdisplay;
	
	public OpDashboardRetailerDTO(int retailerid, String retailername, String mobileno,String areaname, String username,
			BigDecimal balance, String statusdisplay) {
		super();
		this.retailerid = retailerid;
		this.retailername = retailername;
		this.mobileno = mobileno;
		this.username = username;
		this.balance = balance;
		this.statusdisplay = statusdisplay;
		this.areaname=areaname;
	}
	
}
