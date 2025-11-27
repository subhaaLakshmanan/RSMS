package com.ridsys.rsms.DTO;

import java.util.Date;

import javax.persistence.ColumnResult;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class SubscriberDetails {
	private String smartcard;
	private String operatorname;
	private String customername;
	private Integer areaid;
	private String mobileno;
	private String address;
	private Integer id;
	private String expirydate;
	private String packageid;
	private String productname;
	private String boxid;
	private String customerno;
	private int dummyarea;
	private int newpackageid;
	private String casname;
	private int addoncount;
	private int alacartecount;
	private int castype;
	private Long smartpackid;
	private int operatorid;
	private double balance;
	private String areaname;
	private String streetname;
	private String activationdate;

	public SubscriberDetails(String smartcard, String operatorname, String customername, Integer areaid,
			String mobileno, String address, Integer id, String expirydate, String packageid, String productname,
			String boxid,String areaname,String streetname,String activationdate) {
		super();
		this.smartcard = smartcard;
		this.operatorname = operatorname;
		this.customername = customername;
		this.areaid = areaid;
		this.mobileno = mobileno;
		this.address = address;
		this.id = id;
		this.expirydate = expirydate;
		this.packageid = packageid;
		this.productname = productname;
		this.boxid = boxid;
		this.areaname=areaname;
		this.streetname=streetname;
		this.activationdate=activationdate;
	}

	public SubscriberDetails(String smartcard, String customerno, String operatorname, String customername,
			Integer areaid, String mobileno, String address, Integer id, String expirydate, String packageid,
			String productname, String boxid, int dummyarea,String activationdate) {
		super();
		this.smartcard = smartcard;
		this.operatorname = operatorname;
		this.customerno = customerno;
		this.customername = customername;
		this.areaid = areaid;
		this.mobileno = mobileno;
		this.address = address;
		this.id = id;
		this.expirydate = expirydate;
		this.packageid = packageid;
		this.productname = productname;
		this.boxid = boxid;
		this.dummyarea = dummyarea;
		this.activationdate=activationdate;
	}

	public SubscriberDetails(String smartcard, int addoncount, int alacartecount, String casname, int castype,
			String customername, String boxid, Long smartpackid, String productname, String address, String mobileno,
			String expirydate, String packageid, int operatorid, String operatorname, double balance) {
		super();
		this.smartcard = smartcard;
		this.customername = customername;
		this.mobileno = mobileno;
		this.address = address;
		this.smartpackid = smartpackid;
		this.expirydate = expirydate;
		this.packageid = packageid;
		this.productname = productname;
		this.boxid = boxid;
		this.casname = casname;
		this.addoncount = addoncount;
		this.alacartecount = alacartecount;
		this.castype = castype;
		this.operatorid = operatorid;
		this.operatorname = operatorname;
		this.balance = balance;
	}

}
