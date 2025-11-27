package com.ridsys.rsms.DTO;

import javax.persistence.ColumnResult;

import lombok.Data;

@Data
public class OperatorDashboardTotalDTO {
	
		
	private String expirydate;
	private String activationdate;
	private String customernamelast;
	private int areaid;
	private String photo;
	private boolean islock;
	private String username;
	private String password;
	private int operatorid;
	private String operatorname;
	private int subid;
	private String casname;
	private String smartcard;
	private boolean isblockbox;
	private int status;
	private String boxid;
	private String customername;
	private String address;
	private String mobileno;
	private String areaname;
	private String statusdisplay;
	private String cottonbox;
	private String hybridid;
	private Long hybid;
	public OperatorDashboardTotalDTO(String expirydate, String activationdate, String customernamelast, int areaid,
			String photo, boolean islock, String username, String password, int operatorid, String operatorname,
			int subid, String casname, String smartcard, boolean isblockbox, int status, String boxid,
			String customername, String address, String mobileno, String areaname, String statusdisplay,String cottonbox,Long hybid) {
		super();
		this.expirydate = expirydate;
		this.activationdate = activationdate;
		this.customernamelast = customernamelast;
		this.areaid = areaid;
		this.photo = photo;
		this.islock = islock;
		this.username = username;
		this.password = password;
		this.operatorid = operatorid;
		this.operatorname = operatorname;
		this.subid = subid;
		this.casname = casname;
		this.smartcard = smartcard;
		this.isblockbox = isblockbox;
		this.status = status;
		this.boxid = boxid;
		this.customername = customername;
		this.address = address;
		this.mobileno = mobileno;
		this.areaname = areaname;
		this.statusdisplay = statusdisplay;
		this.cottonbox=cottonbox;
		this.hybridid=String.valueOf(hybid);//for mobile app convert
	}
	
	
	
}
