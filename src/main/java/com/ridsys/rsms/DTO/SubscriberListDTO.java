package com.ridsys.rsms.DTO;

import javax.persistence.ColumnResult;

import lombok.Data;

@Data
public class SubscriberListDTO {
		
	private int id;
	private double balance;
	private String smartcard;
	private String customername;
	private String username;
	private String password;
	private boolean islock;
	private int areaid;
	private String vstatus_display;
	private int verificationstatus;
	private int operatorid;
	private int streetid;
	private String email;
	private String address;
	private String mobileno;
	private int employeeid;
	private String streetname;
	private String operatorname;
	private String areaname;
	private String productname;
	public SubscriberListDTO(int id, double balance, String smartcard, String customername, String username,
			String password, boolean islock, int areaid, String vstatus_display, int verificationstatus, int operatorid,
			int streetid, String email, String address, String mobileno, int employeeid, String streetname,
			String operatorname, String areaname, String productname) {
		super();
		this.id = id;
		this.balance = balance;
		this.smartcard = smartcard;
		this.customername = customername;
		this.username = username;
		this.password = password;
		this.islock = islock;
		this.areaid = areaid;
		this.vstatus_display = vstatus_display;
		this.verificationstatus = verificationstatus;
		this.operatorid = operatorid;
		this.streetid = streetid;
		this.email = email;
		this.address = address;
		this.mobileno = mobileno;
		this.employeeid = employeeid;
		this.streetname = streetname;
		this.operatorname = operatorname;
		this.areaname = areaname;
		this.productname = productname;
	}
	
	public SubscriberListDTO(int id, double balance, String customername, String username, String password, boolean islock,
			int areaid, String vstatus_display, int verificationstatus, int operatorid, int streetid, String email,
			String address, String mobileno, int employeeid, String streetname, String operatorname, String areaname) {
		super();
		this.id = id;
		this.customername = customername;
		this.email = email;
		this.mobileno = mobileno;
		this.employeeid = employeeid;
		this.areaid = areaid;
		this.streetid = streetid;
		this.operatorid = operatorid;
		this.verificationstatus = verificationstatus;
		this.balance = balance;
		this.username = username;
		this.password = password;
		this.islock = islock;
		this.vstatus_display = vstatus_display;
		this.areaname = areaname;
		this.streetname = streetname;
		this.operatorname = operatorname;
		this.address = address;
	}
	

}
