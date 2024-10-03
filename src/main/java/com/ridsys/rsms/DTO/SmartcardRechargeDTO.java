package com.ridsys.rsms.DTO;

import jakarta.persistence.ColumnResult;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class SmartcardRechargeDTO {

	private String base;
	private String addon;
	private String alacarte;
	
	//remaining field not used refer and remove the below field and constructor method
	private String expirydate;
	private int status;
	private String lastrechargedate;
	private int subid;
	private int operatorid;
	private int castype;
	private String mobile;
	private String lcocontact;
	private String operatorname;
	private String cusname;
	private String smartcard;
	private String boxid;
	private boolean isblockbox;
	private String address;
	private int lcogroupid;
	private double billbalance;
	private int packageid;
	private String updateddate;
	
	
	

	public SmartcardRechargeDTO(String base, String addon, String alacarte) {
		super();
		this.base = base;
		this.addon = addon;
		this.alacarte = alacarte;

	}

	public SmartcardRechargeDTO(int operatorid, int subid, String cusname, int castype, String lcocontact,
			String operatorname, String address, int status, String mobile, String smartcard, String boxid,
			boolean isblockbox, String casname,int lcogroupid,double billbalance) {
		super();
		this.operatorid = operatorid;
		this.subid = subid;
		this.castype = castype;
		this.cusname = cusname;
		this.lcocontact = lcocontact;
		this.operatorname = operatorname;
		this.address = address;
		this.status = status;
		this.mobile = mobile;
		this.smartcard = smartcard;
		this.boxid = boxid;
		this.isblockbox = isblockbox;
		this.cusname = casname;
		this.lcogroupid=lcogroupid;
		this.billbalance=billbalance;

	}
	public SmartcardRechargeDTO(int operatorid, int subid, String cusname, int castype, String lcocontact,
			String operatorname, String address, int status, String mobile, String smartcard, String boxid,
			boolean isblockbox, String casname,int lcogroupid,double billbalance,int packageid,String updateddate,String expirydate) {
		super();
		this.operatorid = operatorid;
		this.subid = subid;
		this.castype = castype;
		this.cusname = cusname;
		this.lcocontact = lcocontact;
		this.operatorname = operatorname;
		this.address = address;
		this.status = status;
		this.mobile = mobile;
		this.smartcard = smartcard;
		this.boxid = boxid;
		this.isblockbox = isblockbox;
		this.cusname = casname;
		this.lcogroupid=lcogroupid;
		this.billbalance=billbalance;
		this.packageid=packageid;
		this.updateddate=updateddate;
		this.expirydate=expirydate;

	}
}
